package san.joy.video.gorai.fragments

import android.opengl.Visibility
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import san.joy.video.gorai.MainActivity
import san.joy.video.gorai.R
import san.joy.video.gorai.adapter.FolderAdapter
import san.joy.video.gorai.databinding.FragmentVideoBinding

class VideoFragment : Fragment() {

    lateinit var binding: FragmentVideoBinding
    lateinit var folderAdapter: FolderAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentVideoBinding.inflate(layoutInflater, container, false)

        if (MainActivity.folderList.size > 0) {
            folderAdapter = FolderAdapter(requireContext(), MainActivity.folderList)
            binding.videoRv.adapter = folderAdapter
            binding.videoRv.layoutManager = LinearLayoutManager(requireContext())
        } else{
            binding.noFile.visibility = View.VISIBLE
        }



            return binding.root
    }

}