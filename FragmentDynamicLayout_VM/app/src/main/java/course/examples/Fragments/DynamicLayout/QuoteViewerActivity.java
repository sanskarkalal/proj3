package course.examples.Fragments.DynamicLayout;

import android.os.Bundle;
import android.util.Log;
import android.widget.FrameLayout;
import android.widget.LinearLayout;

import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.ViewModelProvider;

//Several Activity lifecycle methods are instrumented to emit LogCat output
//so you can follow this class' lifecycle
//MH 7//7/2020 original Fragment class is deprecated.
// Added the support library in the gradle module build file
public class QuoteViewerActivity
        extends FragmentActivity {

	public static String[] mTitleArray;
	public static String[] mQuoteArray;


	private final QuotesFragment mQuoteFragment = new QuotesFragment();

	// UB 2/24/2019 -- Android Pie twist: Original FragmentManager class is now deprecated.
	// MH 7/7/2020 added support library in gradle module build file

	FragmentManager mFragmentManager;

	private FrameLayout mTitleFrameLayout, mQuotesFrameLayout;
	private static final int MATCH_PARENT = LinearLayout.LayoutParams.MATCH_PARENT;
	private static final String TAG = "QuoteViewerActivity";

	private ListViewModel mModel ;

	@Override
	protected void onCreate(Bundle savedInstanceState) {
		
		Log.i(TAG, getClass().getSimpleName() + ": entered onCreate()");

		super.onCreate(savedInstanceState);

		// Get the string arrays with the titles and qutoes
		mTitleArray = getResources().getStringArray(R.array.Titles);
		mQuoteArray = getResources().getStringArray(R.array.Quotes);

		setContentView(R.layout.main);

		// Get references to the TitleFragment and to the QuotesFragment
		mTitleFrameLayout =  findViewById(R.id.title_fragment_container);
		mQuotesFrameLayout = findViewById(R.id.quote_fragment_container);


		// Get a reference to the SupportFragmentManager instead of original FragmentManager
		mFragmentManager = getSupportFragmentManager();

		// Start a new FragmentTransaction
		final FragmentTransaction fragmentTransaction = mFragmentManager.beginTransaction();

		// Add the TitleFragment to the layout
		// UB: 10/2/2016 Changed add() to replace() to avoid overlapping fragments
		fragmentTransaction.replace(
		        R.id.title_fragment_container,
				new TitlesFragment());
		
		// Commit the FragmentTransaction
		fragmentTransaction.commit();

		// Add a OnBackStackChangedListener to reset the layout when the back stack changes
		mFragmentManager.addOnBackStackChangedListener(
		        // UB 2/24/2019 -- Use support version of Listener
				new FragmentManager.OnBackStackChangedListener() {
					public void onBackStackChanged() {
						setLayout();
					}
				});

		// set up model observer to add and remove quotes fragment
		// Note: the fragment object never gets deleted, it just gets removed when the user
		// presses the "back" button
		mModel = new ViewModelProvider(this).get(ListViewModel.class) ;
		mModel.getSelectedItem().observe(this, item -> {
			if (!mQuoteFragment.isAdded()) {
				FragmentTransaction fragmentTransaction2 = mFragmentManager.beginTransaction() ;

				// add quote fragment to display
				fragmentTransaction2.add(R.id.quote_fragment_container,
					mQuoteFragment);

				// Add this FragmentTransaction to the backstack
				fragmentTransaction2.addToBackStack(null);

				// Commit the FragmentTransaction
				fragmentTransaction2.commit();

				// Force Android to execute the committed FragmentTransaction
				mFragmentManager.executePendingTransactions();
			}
		});
		setLayout() ;
	}

	private void setLayout() {
		
		// Determine whether the QuoteFragment has been added
		if (!mQuoteFragment.isAdded()) {
			
			// Make the TitleFragment occupy the entire layout 
			mTitleFrameLayout.setLayoutParams(new LinearLayout.LayoutParams(
					MATCH_PARENT, MATCH_PARENT));
			mQuotesFrameLayout.setLayoutParams(new LinearLayout.LayoutParams(0,
					MATCH_PARENT));
		} else {

			// Make the TitleLayout take 1/3 of the layout's width
			mTitleFrameLayout.setLayoutParams(new LinearLayout.LayoutParams(0,
					MATCH_PARENT, 1f));
			
			// Make the QuoteLayout take 2/3's of the layout's width
			mQuotesFrameLayout.setLayoutParams(new LinearLayout.LayoutParams(0,
					MATCH_PARENT, 2f));
		}
	}

	@Override
	protected void onDestroy() {
		Log.i(TAG, getClass().getSimpleName() + ":entered onDestroy()");
		super.onDestroy();
	}

	@Override
	protected void onPause() {
		Log.i(TAG, getClass().getSimpleName() + ":entered onPause()");
		super.onPause();
	}

	@Override
	protected void onRestart() {
		Log.i(TAG, getClass().getSimpleName() + ":entered onRestart()");
		super.onRestart();
	}

	@Override
	protected void onResume() {
		Log.i(TAG, getClass().getSimpleName() + ":entered onResume()");
		super.onResume();
	}

	@Override
	protected void onStart() {
		Log.i(TAG, getClass().getSimpleName() + ":entered onStart()");
		super.onStart();
	}

	@Override
	protected void onStop() {
		Log.i(TAG, getClass().getSimpleName() + ":entered onStop()");
		super.onStop();
	}

}