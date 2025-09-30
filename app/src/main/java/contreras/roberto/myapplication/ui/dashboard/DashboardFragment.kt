package contreras.roberto.myapplication.ui.dashboard

import android.app.TimePickerDialog
import android.icu.util.Calendar
import android.os.Build
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.annotation.RequiresApi
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import contreras.roberto.myapplication.Recordatorio
import contreras.roberto.myapplication.databinding.FragmentDashboardBinding
import contreras.roberto.myapplication.ui.home.HomeFragment
import java.text.SimpleDateFormat

class DashboardFragment : Fragment() {

    private var _binding: FragmentDashboardBinding? = null

    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!

    @RequiresApi(Build.VERSION_CODES.N)
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val dashboardViewModel =
            ViewModelProvider(this).get(DashboardViewModel::class.java)

        _binding = FragmentDashboardBinding.inflate(inflater, container, false)
        val root: View = binding.root

        dashboardViewModel.text.observe(viewLifecycleOwner) {

        }

        val btnTime: Button = binding.btnTime
        val btnDone: Button = binding.btnDone
        val txtName: EditText = binding.txtName

        btnTime.setOnClickListener {
            val cal = Calendar.getInstance()
            val timeSetListener = TimePickerDialog.OnTimeSetListener { view, hourOfDay, minute ->
                cal.set(Calendar.HOUR_OF_DAY, hourOfDay)
                cal.set(Calendar.MINUTE, minute)

                btnTime.text = SimpleDateFormat("HH:mm").format(cal.time)
            }

            TimePickerDialog(root.context, timeSetListener, cal.get(Calendar.HOUR_OF_DAY), cal.get(Calendar.MINUTE), true).show()
        }

        btnDone.setOnClickListener {
            var title = txtName.text.toString()
            var time = btnTime.text.toString()

            var days = ArrayList<String>()

            if (binding.ceckMon.isChecked)
                days.add("Monday")
            if (binding.ceckTue.isChecked)
                days.add("Tuesday")
            if (binding.ceckWed.isChecked)
                days.add("Wednesday")
            if (binding.ceckThu.isChecked)
                days.add("Thursday")
            if (binding.ceckFri.isChecked)
                days.add("Friday")
            if (binding.ceckSat.isChecked)
                days.add("Saturday")
            if (binding.ceckSun.isChecked)
                days.add("Sunday")

            var recordatorio = Recordatorio(title, days, time)
            HomeFragment.recordatorios.add(recordatorio)

            Toast.makeText(root.context, "New task added", Toast.LENGTH_SHORT).show()

        }

        return root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}