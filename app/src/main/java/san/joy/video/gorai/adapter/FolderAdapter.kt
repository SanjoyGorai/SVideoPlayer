package san.joy.video.gorai.adapter

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.bottomsheet.BottomSheetDialog
import san.joy.video.gorai.R
import san.joy.video.gorai.databinding.FolderViewBinding
import san.joy.video.gorai.model.Folder

class FolderAdapter(private val context: Context, private val folderList: ArrayList<Folder>) :
    RecyclerView.Adapter<FolderAdapter.MyViewHolder>() {
    class MyViewHolder(binding: FolderViewBinding) : RecyclerView.ViewHolder(binding.root) {
        val folderName = binding.folderName
        val folderPath = binding.folderPath
        val more = binding.folderMore
        val root = binding.root
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FolderAdapter.MyViewHolder {
        return MyViewHolder(FolderViewBinding.inflate(LayoutInflater.from(context), parent, false))
    }

    override fun onBindViewHolder(holder: FolderAdapter.MyViewHolder, position: Int) {
        holder.folderName.text = folderList[position].name


//        holder.root.setOnClickListener {
//            val intent = Intent(context, FolderActivity::class.java)
//            intent.putExtra("title", folderList[position].name)
//            intent.putExtra("index", position)
//            context.startActivity(intent)
//        }


    }

    override fun getItemCount(): Int {
        return folderList.size
    }
}