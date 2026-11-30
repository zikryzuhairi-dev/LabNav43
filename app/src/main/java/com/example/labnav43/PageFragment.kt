package com.example.labnav43

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.activityViewModels
import com.example.labnav43.databinding.FragmentPageBinding

class PageFragment : Fragment() {
    private var _binding: FragmentPageBinding? = null
    private val binding get() = _binding!!
    private val viewModel: NavViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPageBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val title = requireArguments().getString("TITLE") ?: "Untitled"
        binding.tvPage.text = "This is the $title page"
        binding.btnGo.setOnClickListener {
            viewModel.navigateTo(R.id.nav_settings)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        fun newInstance(title: String, navId: Int): PageFragment {
            return PageFragment().apply {
                arguments = Bundle().apply {
                    putString("TITLE", title)
                    putInt("NAV_ID", navId)
                }
            }
        }
    }
}
