package contreras.roberto.myapplication.ui.home

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.GridView
import android.widget.ImageView
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import contreras.roberto.myapplication.R
import contreras.roberto.myapplication.Recordatorio
import contreras.roberto.myapplication.databinding.FragmentHomeBinding

class HomeFragment : Fragment() {
    var adaptador: RecordatorioAdapter? = null

    companion object {
        var recordatorios: ArrayList<Recordatorio> = ArrayList<Recordatorio>()
    }

    private var _binding: FragmentHomeBinding? = null

    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val homeViewModel =
            ViewModelProvider(this).get(HomeViewModel::class.java)

        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        val root: View = binding.root

        homeViewModel.text.observe(viewLifecycleOwner) {
        }

        if (recordatorios.isEmpty())
            llenarRecordatorios()

        adaptador = RecordatorioAdapter(binding.root.context, recordatorios)
        binding.gridView.adapter = adaptador

        return root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    fun llenarRecordatorios() {
        recordatorios.add(Recordatorio("Practice 1", arrayListOf("Tuesday"), "17:30"))
        recordatorios.add(Recordatorio("Practice 2", arrayListOf("Monday", "Sunday"), "17:00"))
        recordatorios.add(Recordatorio("Practice 3", arrayListOf("Wednesday"), "14:00"))
        recordatorios.add(Recordatorio("Practice 4", arrayListOf("Saturday"), "11:00"))
        recordatorios.add(Recordatorio("Practice 5", arrayListOf("Friday"), "13:00"))
        recordatorios.add(Recordatorio("Practice 6", arrayListOf("Thursday"), "10:40"))
        recordatorios.add(Recordatorio("Practice 7", arrayListOf("Monday"), "12:00"))
    }
}

class RecordatorioAdapter: BaseAdapter {
    var recordatorios = ArrayList<Recordatorio>()
    var context: Context? = null

    constructor(context: Context, recordatorios: ArrayList<Recordatorio>) {
        this.context = context
        this.recordatorios = recordatorios
    }

    override fun getCount(): Int {
        return recordatorios.size
    }

    override fun getItem(position: Int): Any {
        return recordatorios[position]
    }

    override fun getItemId(position: Int): Long {
        return position.toLong()
    }

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        var recordatorio = recordatorios[position]
        var inflator = context!!.getSystemService(Context.LAYOUT_INFLATER_SERVICE) as LayoutInflater
        var vista = inflator.inflate(R.layout.recordatorio, null)

        var nme = vista.findViewById(R.id.txtNombreRecordatorio) as TextView
        var dia = vista.findViewById(R.id.txtDiasRecordatorio) as TextView
        var hra = vista.findViewById(R.id.txtTiempoRecordatorio) as TextView

        nme.setText(recordatorio.nombre)
        dia.setText(recordatorio.dias.toString())
        hra.setText(recordatorio.tiempo)

        return vista
    }
}