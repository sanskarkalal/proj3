package course.examples.Fragments.DynamicLayout;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

//Several Activity and Fragment lifecycle methods are instrumented to emit LogCat output
//so you can follow the class' lifecycle
// MH 7/7/2020 -- Changed deprecated Fragment class to support.v4 version.
// Added as dependency in gradle module build file
public class QuotesFragment extends Fragment {

	private static final String TAG = "QuotesFragment";

	private TextView mQuoteView = null;
	private int mCurrIdx = -1;
	private int mQuoteArrayLen;
	private ListViewModel mModel;

	public QuotesFragment() {
		super() ;
		Log.i("QuotesFragment", "I got created!") ;
	}

	// Used to be called by QuoteViewerActivity under the old
	// interfragment communication model
	int getShownIndex() {
		return mCurrIdx;
	}

	// Show the Quote string at position newIndex
	// Used to be called by QuoteViewerActivity under the old
	// interfragment communication model
	void showQuoteAtIndex(int newIndex) {
		if (newIndex < 0 || newIndex >= mQuoteArrayLen)
			return;
		mCurrIdx = newIndex;
		mQuoteView.setText(QuoteViewerActivity.mQuoteArray[mCurrIdx]);
	}
	
	@Override
	public void onAttach(@NonNull Context activity) {
		Log.i(TAG, getClass().getSimpleName() + ":entered onAttach()");
		super.onAttach(activity);
	}

	@Override
	public void onCreate(Bundle savedInstanceState) {
		Log.i(TAG, getClass().getSimpleName() + ":entered onCreate()");
		super.onCreate(savedInstanceState);
	}

	// Called to create the content view for this Fragment
	@Override
	public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
		Log.i(TAG, getClass().getSimpleName() + ":entered onCreateView()");

		// Inflate the layout defined in quote_fragment.xml
		// The last parameter is false because the returned view does not need
		// to be attached to the container ViewGroup
		return inflater.inflate(R.layout.quote_fragment,
				container, false);
	}

	@Override
	public void onViewCreated (View view, Bundle savedInstanceState){

		Log.i(TAG, getClass().getSimpleName() + ":entered onViewCreated()");
		super.onViewCreated(view,savedInstanceState);

		mModel = new ViewModelProvider(requireActivity()).get(ListViewModel.class);

		// retains last quote shown on config change
		mModel.getSelectedItem().observe(getViewLifecycleOwner(), item -> {
			// UB: 2/19/2022 -- No need to update UI if same item reselected in TitlesFragment

			Log.i("Ugo says", "Entered QuoteFragment observe()") ;
			if (item == mCurrIdx || item < 0 || item >= mQuoteArrayLen)
				return;

			// Otherwise, make sure quotes fragment is visible

			// Update UI
			mCurrIdx = item;
			mQuoteView.setText(QuoteViewerActivity.mQuoteArray[mCurrIdx]);
		});

		mQuoteView = (TextView) getActivity().findViewById(R.id.quoteView);
		mQuoteArrayLen = QuoteViewerActivity.mQuoteArray.length;
	}

	// Set up some information about the mQuoteView TextView
	// UB: 2/19/2022 -- This is now deprecated
//	@Override
//	public void onActivityCreated(Bundle savedInstanceState) {
//		Log.i(TAG, getClass().getSimpleName() + ":entered onActivityCreated()");
//		super.onActivityCreated(savedInstanceState);
//
//		mQuoteView = (TextView) getActivity().findViewById(R.id.quoteView);
//		mQuoteArrLen = QuoteViewerActivity.mQuoteArray.length;
//	}

	@Override
	public void onStart() {
		Log.i(TAG, getClass().getSimpleName() + ":entered onStart()");
		super.onStart();
	}
	
	@Override
	public void onResume() {
		Log.i(TAG, getClass().getSimpleName() + ":entered onResume()");
		super.onResume();
	}

	
	@Override
	public void onPause() {
		Log.i(TAG, getClass().getSimpleName() + ":entered onPause()");
		super.onPause();
	}

	@Override
	public void onStop() {
		Log.i(TAG, getClass().getSimpleName() + ":entered onStop()");
		super.onStop();
	}
	
	@Override
	public void onDetach() {
		Log.i(TAG, getClass().getSimpleName() + ":entered onDetach()");
		super.onDetach();
	}

	
	@Override
	public void onDestroy() {
		Log.i(TAG, getClass().getSimpleName() + ":entered onDestroy()");
		super.onDestroy();
	}

	@Override
	public void onDestroyView() {
		Log.i(TAG, getClass().getSimpleName() + ":entered onDestroyView()");
		super.onDestroyView();
	}

}
