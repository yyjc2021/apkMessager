package androidx.appcompat.widget;

import android.app.PendingIntent;
import android.app.SearchableInfo;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.customview.view.AbsSavedState;
import com.facebook.common.dextricks.Constants;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import p000X.AbstractC1072351x;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165627oS;
import p000X.AbstractC165647oU;
import p000X.AbstractC22351AkC;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36437HSs;
import p000X.AbstractC36438HSt;
import p000X.AbstractC36439HSu;
import p000X.AbstractC37283HmO;
import p000X.AbstractC37416HqA;
import p000X.AbstractC40999JaW;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0AH;
import p000X.C0DX;
import p000X.C1072451y;
import p000X.C18N;
import p000X.C37036HhV;
import p000X.C37041Hha;
import p000X.C37225Hki;
import p000X.C41602JkI;
import p000X.C42122Jvp;
import p000X.C42131JyC;
import p000X.C42274K1f;
import p000X.HUV;
import p000X.HV2;
import p000X.HVD;
import p000X.HVi;
import p000X.InterfaceC44073Kqe;
import p000X.InterfaceC44203Ksl;
import p000X.InterfaceC44404Kw8;
import p000X.InterfaceC44411KwF;
import p000X.K09;
import p000X.K0F;
import p000X.K0K;
import p000X.K1H;
import p000X.K1L;
import p000X.KQT;
import p000X.ViewOnClickListenerC37415Hq9;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public class SearchView extends LinearLayoutCompat implements InterfaceC44404Kw8 {
    public static final boolean DBG = false;
    public static final String IME_OPTION_NO_MICROPHONE = "nm";
    public static final String LOG_TAG = "SearchView";
    public static final C41602JkI PRE_API_29_HIDDEN_METHOD_INVOKER;
    public Bundle mAppSearchData;
    public boolean mClearingFocus;
    public final ImageView mCloseButton;
    public final ImageView mCollapsedIcon;
    public int mCollapsedImeOptions;
    public final CharSequence mDefaultQueryHint;
    public final View mDropDownAnchor;
    public boolean mExpandedInActionView;
    public final ImageView mGoButton;
    public boolean mIconified;
    public boolean mIconifiedByDefault;
    public int mMaxWidth;
    public CharSequence mOldQueryText;
    public final View.OnClickListener mOnClickListener;
    public InterfaceC44203Ksl mOnCloseListener;
    public final TextView.OnEditorActionListener mOnEditorActionListener;
    public final AdapterView.OnItemClickListener mOnItemClickListener;
    public final AdapterView.OnItemSelectedListener mOnItemSelectedListener;
    public InterfaceC44411KwF mOnQueryChangeListener;
    public View.OnFocusChangeListener mOnQueryTextFocusChangeListener;
    public View.OnClickListener mOnSearchClickListener;
    public InterfaceC44073Kqe mOnSuggestionListener;
    public final WeakHashMap mOutsideDrawablesCache;
    public CharSequence mQueryHint;
    public boolean mQueryRefinement;
    public Runnable mReleaseCursorRunnable;
    public final ImageView mSearchButton;
    public final View mSearchEditFrame;
    public final Drawable mSearchHintIcon;
    public final View mSearchPlate;
    public final SearchAutoComplete mSearchSrcTextView;
    public Rect mSearchSrcTextViewBounds;
    public Rect mSearchSrtTextViewBoundsExpanded;
    public SearchableInfo mSearchable;
    public final View mSubmitArea;
    public boolean mSubmitButtonEnabled;
    public final int mSuggestionCommitIconResId;
    public final int mSuggestionRowLayout;
    public AbstractC37283HmO mSuggestionsAdapter;
    public int[] mTemp;
    public int[] mTemp2;
    public View.OnKeyListener mTextKeyListener;
    public TextWatcher mTextWatcher;
    public C37225Hki mTouchDelegate;
    public final Runnable mUpdateDrawableStateRunnable;
    public CharSequence mUserQuery;
    public final Intent mVoiceAppSearchIntent;
    public final ImageView mVoiceButton;
    public boolean mVoiceButtonEnabled;
    public final Intent mVoiceWebSearchIntent;

    public final class SavedState extends AbsSavedState {
        public static final Parcelable.Creator CREATOR = new C42122Jvp(0);
        public boolean A00;

        public String toString() {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            AnonymousClass001.A1C(this, "SearchView.SavedState{", sbA0k);
            sbA0k.append(" isIconified=");
            return AbstractC165647oU.A0c(sbA0k, this.A00);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            AbstractC36439HSu.A18(parcel, this.A00);
        }
    }

    static {
        PRE_API_29_HIDDEN_METHOD_INVOKER = Build.VERSION.SDK_INT < 29 ? new C41602JkI() : null;
    }

    public SearchView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mSearchSrcTextViewBounds = AbstractC36435HSq.A0Y();
        this.mSearchSrtTextViewBoundsExpanded = AbstractC36435HSq.A0Y();
        this.mTemp = new int[2];
        this.mTemp2 = new int[2];
        this.mUpdateDrawableStateRunnable = new HVi(this);
        this.mReleaseCursorRunnable = new HUV(this);
        this.mOutsideDrawablesCache = new WeakHashMap();
        K09 k09A00 = K09.A00(this, 1);
        this.mOnClickListener = k09A00;
        this.mTextKeyListener = new K0F(this, 0);
        C42274K1f c42274K1f = new C42274K1f(this, 0);
        this.mOnEditorActionListener = c42274K1f;
        K1H k1h = new K1H(this, 0);
        this.mOnItemClickListener = k1h;
        K1L k1l = new K1L(this, 1);
        this.mOnItemSelectedListener = k1l;
        this.mTextWatcher = new C42131JyC(this, 0);
        int[] iArr = AbstractC1072351x.A0K;
        C1072451y c1072451yA0b = AbstractC36437HSs.A0b(context, attributeSet, iArr, i, 0);
        TypedArray typedArray = c1072451yA0b.A02;
        C0AH.A07(context, typedArray, attributeSet, this, iArr, i, 0);
        LayoutInflater.from(context).inflate(typedArray.getResourceId(9, C01932._name_removed__res_0x7f1e0031), (ViewGroup) this, true);
        SearchAutoComplete searchAutoComplete = (SearchAutoComplete) findViewById(R.id._name_removed__res_0x7f0b13e2);
        this.mSearchSrcTextView = searchAutoComplete;
        searchAutoComplete.A00 = this;
        this.mSearchEditFrame = findViewById(R.id._name_removed__res_0x7f0b13d0);
        View viewFindViewById = findViewById(R.id._name_removed__res_0x7f0b13dd);
        this.mSearchPlate = viewFindViewById;
        View viewFindViewById2 = findViewById(R.id._name_removed__res_0x7f0b15be);
        this.mSubmitArea = viewFindViewById2;
        ImageView imageViewA0k = AbstractC36435HSq.A0k(this, R.id._name_removed__res_0x7f0b13cd);
        this.mSearchButton = imageViewA0k;
        ImageView imageViewA0k2 = AbstractC36435HSq.A0k(this, R.id._name_removed__res_0x7f0b13d5);
        this.mGoButton = imageViewA0k2;
        ImageView imageViewA0k3 = AbstractC36435HSq.A0k(this, R.id._name_removed__res_0x7f0b13ce);
        this.mCloseButton = imageViewA0k3;
        ImageView imageViewA0k4 = AbstractC36435HSq.A0k(this, R.id._name_removed__res_0x7f0b13e5);
        this.mVoiceButton = imageViewA0k4;
        ImageView imageViewA0k5 = AbstractC36435HSq.A0k(this, R.id._name_removed__res_0x7f0b13dc);
        this.mCollapsedIcon = imageViewA0k5;
        viewFindViewById.setBackground(c1072451yA0b.A01(10));
        viewFindViewById2.setBackground(c1072451yA0b.A01(14));
        imageViewA0k.setImageDrawable(c1072451yA0b.A01(13));
        imageViewA0k2.setImageDrawable(c1072451yA0b.A01(7));
        imageViewA0k3.setImageDrawable(c1072451yA0b.A01(4));
        imageViewA0k4.setImageDrawable(c1072451yA0b.A01(16));
        imageViewA0k5.setImageDrawable(c1072451yA0b.A01(13));
        this.mSearchHintIcon = c1072451yA0b.A01(12);
        imageViewA0k.setTooltipText(getResources().getString(2132017740));
        this.mSuggestionRowLayout = typedArray.getResourceId(15, C01932._name_removed__res_0x7f1e0030);
        this.mSuggestionCommitIconResId = typedArray.getResourceId(5, 0);
        imageViewA0k.setOnClickListener(k09A00);
        imageViewA0k3.setOnClickListener(k09A00);
        imageViewA0k2.setOnClickListener(k09A00);
        imageViewA0k4.setOnClickListener(k09A00);
        searchAutoComplete.setOnClickListener(k09A00);
        searchAutoComplete.addTextChangedListener(this.mTextWatcher);
        searchAutoComplete.setOnEditorActionListener(c42274K1f);
        searchAutoComplete.setOnItemClickListener(k1h);
        searchAutoComplete.setOnItemSelectedListener(k1l);
        searchAutoComplete.setOnKeyListener(this.mTextKeyListener);
        searchAutoComplete.setOnFocusChangeListener(new HV2(this, 0));
        setIconifiedByDefault(typedArray.getBoolean(8, true));
        int dimensionPixelSize = typedArray.getDimensionPixelSize(1, -1);
        if (dimensionPixelSize != -1) {
            setMaxWidth(dimensionPixelSize);
        }
        this.mDefaultQueryHint = typedArray.getText(6);
        this.mQueryHint = typedArray.getText(11);
        int i2 = typedArray.getInt(3, -1);
        if (i2 != -1) {
            setImeOptions(i2);
        }
        int i3 = typedArray.getInt(2, -1);
        if (i3 != -1) {
            setInputType(i3);
        }
        setFocusable(typedArray.getBoolean(0, true));
        typedArray.recycle();
        Intent intent = new Intent("android.speech.action.WEB_SEARCH");
        this.mVoiceWebSearchIntent = intent;
        intent.addFlags(268435456);
        intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "web_search");
        Intent intent2 = new Intent(AbstractC22351AkC.A00(446));
        this.mVoiceAppSearchIntent = intent2;
        intent2.addFlags(268435456);
        View viewFindViewById3 = findViewById(searchAutoComplete.getDropDownAnchor());
        this.mDropDownAnchor = viewFindViewById3;
        if (viewFindViewById3 != null) {
            K0K.A00(viewFindViewById3, this, 0);
        }
        updateViewsVisibility(this.mIconifiedByDefault);
        updateQueryHint();
    }

    private Intent createIntent(String str, Uri uri, String str2, String str3, int i, String str4) {
        Intent intent = new Intent(str);
        intent.addFlags(268435456);
        if (uri != null) {
            intent.setData(uri);
        }
        intent.putExtra("user_query", this.mUserQuery);
        if (str3 != null) {
            intent.putExtra("query", str3);
        }
        if (str2 != null) {
            intent.putExtra("intent_extra_data_key", str2);
        }
        Bundle bundle = this.mAppSearchData;
        if (bundle != null) {
            intent.putExtra("app_data", bundle);
        }
        if (i != 0) {
            intent.putExtra("action_key", i);
            intent.putExtra("action_msg", str4);
        }
        intent.setComponent(this.mSearchable.getSearchActivity());
        return intent;
    }

    private Intent createIntentFromSuggestion(Cursor cursor, int i, String str) {
        int position;
        String strA01;
        Intent intentCreateIntent = null;
        try {
            String strA012 = ViewOnClickListenerC37415Hq9.A01(cursor, cursor.getColumnIndex("suggest_intent_action"));
            if (strA012 == null) {
                strA012 = this.mSearchable.getSuggestIntentAction();
            }
            if (strA012 == null) {
                strA012 = "android.intent.action.SEARCH";
            }
            String strA013 = ViewOnClickListenerC37415Hq9.A01(cursor, cursor.getColumnIndex("suggest_intent_data"));
            if (strA013 == null) {
                strA013 = this.mSearchable.getSuggestIntentData();
            }
            if (strA013 != null && (strA01 = ViewOnClickListenerC37415Hq9.A01(cursor, cursor.getColumnIndex("suggest_intent_data_id"))) != null) {
                strA013 = AbstractC10760Rg.A0k(strA013, "/", Uri.encode(strA01));
            }
            intentCreateIntent = createIntent(strA012, strA013 == null ? null : Uri.parse(strA013), ViewOnClickListenerC37415Hq9.A01(cursor, cursor.getColumnIndex("suggest_intent_extra_data")), ViewOnClickListenerC37415Hq9.A01(cursor, cursor.getColumnIndex("suggest_intent_query")), i, str);
            return intentCreateIntent;
        } catch (RuntimeException e) {
            try {
                position = cursor.getPosition();
            } catch (RuntimeException unused) {
                position = -1;
            }
            Log.w(LOG_TAG, AbstractC10760Rg.A0i("Search suggestions cursor at row ", " returned exception.", position), e);
            return intentCreateIntent;
        }
    }

    private Intent createVoiceAppSearchIntent(Intent intent, SearchableInfo searchableInfo) {
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        Intent intent2 = new Intent("android.intent.action.SEARCH");
        intent2.setComponent(searchActivity);
        PendingIntent activity = PendingIntent.getActivity(getContext(), 0, intent2, 1107296256);
        Bundle bundleA0G = C18N.A0G();
        Bundle bundle = this.mAppSearchData;
        if (bundle != null) {
            bundleA0G.putParcelable("app_data", bundle);
        }
        Intent intent3 = new Intent(intent);
        Resources resources = getResources();
        String string = searchableInfo.getVoiceLanguageModeId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageModeId()) : "free_form";
        String string2 = searchableInfo.getVoicePromptTextId() != 0 ? resources.getString(searchableInfo.getVoicePromptTextId()) : null;
        String string3 = searchableInfo.getVoiceLanguageId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageId()) : null;
        int voiceMaxResults = searchableInfo.getVoiceMaxResults() != 0 ? searchableInfo.getVoiceMaxResults() : 1;
        intent3.putExtra("android.speech.extra.LANGUAGE_MODEL", string);
        intent3.putExtra("android.speech.extra.PROMPT", string2);
        intent3.putExtra(AbstractC22351AkC.A00(447), string3);
        intent3.putExtra(AbstractC22351AkC.A00(448), voiceMaxResults);
        intent3.putExtra("calling_package", searchActivity != null ? searchActivity.flattenToShortString() : null);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT", activity);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT_BUNDLE", bundleA0G);
        return intent3;
    }

    private Intent createVoiceWebSearchIntent(Intent intent, SearchableInfo searchableInfo) {
        Intent intent2 = new Intent(intent);
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        intent2.putExtra("calling_package", searchActivity == null ? null : searchActivity.flattenToShortString());
        return intent2;
    }

    private void dismissSuggestions() {
        this.mSearchSrcTextView.dismissDropDown();
    }

    private void getChildBoundsWithinSearchView(View view, Rect rect) {
        view.getLocationInWindow(this.mTemp);
        getLocationInWindow(this.mTemp2);
        int[] iArr = this.mTemp;
        int i = iArr[1];
        int[] iArr2 = this.mTemp2;
        int i2 = i - iArr2[1];
        int i3 = iArr[0] - iArr2[0];
        rect.set(i3, i2, view.getWidth() + i3, view.getHeight() + i2);
    }

    private CharSequence getDecoratedHint(CharSequence charSequence) {
        if (!this.mIconifiedByDefault || this.mSearchHintIcon == null) {
            return charSequence;
        }
        int textSize = (int) (this.mSearchSrcTextView.getTextSize() * 1.25d);
        this.mSearchHintIcon.setBounds(0, 0, textSize, textSize);
        SpannableStringBuilder spannableStringBuilderA0A = AbstractC165607oQ.A0A("   ");
        spannableStringBuilderA0A.setSpan(new ImageSpan(this.mSearchHintIcon), 1, 2, 33);
        spannableStringBuilderA0A.append(charSequence);
        return spannableStringBuilderA0A;
    }

    private int getPreferredHeight() {
        return AbstractC36436HSr.A08(AbstractC36437HSs.A0S(this));
    }

    private int getPreferredWidth() {
        return AbstractC36437HSs.A0S(this).getDimensionPixelSize(C01882._name_removed__res_0x7f190013);
    }

    private boolean hasVoiceSearch() {
        Intent intent;
        SearchableInfo searchableInfo = this.mSearchable;
        if (searchableInfo == null || !searchableInfo.getVoiceSearchEnabled()) {
            return false;
        }
        if (this.mSearchable.getVoiceSearchLaunchWebSearch()) {
            intent = this.mVoiceWebSearchIntent;
        } else {
            if (!this.mSearchable.getVoiceSearchLaunchRecognizer()) {
                return false;
            }
            intent = this.mVoiceAppSearchIntent;
        }
        return (intent == null || getContext().getPackageManager().resolveActivity(intent, 65536) == null) ? false : true;
    }

    public static boolean isLandscapeMode(Context context) {
        return AbstractC22358AkJ.A04(context) == 2;
    }

    private boolean isSubmitAreaEnabled() {
        return (this.mSubmitButtonEnabled || this.mVoiceButtonEnabled) && !this.mIconified;
    }

    private void launchIntent(Intent intent) {
        if (intent != null) {
            try {
                getContext().startActivity(intent);
            } catch (RuntimeException e) {
                Log.e(LOG_TAG, AnonymousClass001.A0Z(intent, "Failed launch activity: ", AnonymousClass001.A0k()), e);
            }
        }
    }

    private boolean launchSuggestion(int i, int i2, String str) {
        Cursor cursor = this.mSuggestionsAdapter.A02;
        if (cursor == null || !cursor.moveToPosition(i)) {
            return false;
        }
        launchIntent(createIntentFromSuggestion(cursor, i2, str));
        return true;
    }

    private void postUpdateFocusedState() {
        post(this.mUpdateDrawableStateRunnable);
    }

    private void rewriteQueryFromSuggestion(int i) {
        CharSequence charSequenceAIW;
        Editable text = this.mSearchSrcTextView.getText();
        Cursor cursor = this.mSuggestionsAdapter.A02;
        if (cursor != null) {
            if (!cursor.moveToPosition(i) || (charSequenceAIW = this.mSuggestionsAdapter.AIW(cursor)) == null) {
                setQuery(text);
            } else {
                setQuery(charSequenceAIW);
            }
        }
    }

    private void updateCloseButton() {
        boolean zIsEmpty = TextUtils.isEmpty(this.mSearchSrcTextView.getText());
        this.mCloseButton.setVisibility(!zIsEmpty || (this.mIconifiedByDefault && !this.mExpandedInActionView) ? 0 : 8);
        Drawable drawable = this.mCloseButton.getDrawable();
        if (drawable != null) {
            drawable.setState(!zIsEmpty ? View.ENABLED_STATE_SET : View.EMPTY_STATE_SET);
        }
    }

    private void updateQueryHint() {
        CharSequence queryHint = getQueryHint();
        SearchAutoComplete searchAutoComplete = this.mSearchSrcTextView;
        if (queryHint == null) {
            queryHint = "";
        }
        searchAutoComplete.setHint(getDecoratedHint(queryHint));
    }

    private void updateSearchAutoComplete() {
        this.mSearchSrcTextView.setThreshold(this.mSearchable.getSuggestThreshold());
        this.mSearchSrcTextView.setImeOptions(this.mSearchable.getImeOptions());
        int inputType = this.mSearchable.getInputType();
        if ((inputType & 15) == 1) {
            inputType &= -65537;
            if (this.mSearchable.getSuggestAuthority() != null) {
                inputType = inputType | 65536 | Constants.LOAD_RESULT_WITH_VDEX_ODEX;
            }
        }
        this.mSearchSrcTextView.setInputType(inputType);
        AbstractC37283HmO abstractC37283HmO = this.mSuggestionsAdapter;
        if (abstractC37283HmO != null) {
            abstractC37283HmO.AEU(null);
        }
        if (this.mSearchable.getSuggestAuthority() != null) {
            Context context = getContext();
            SearchableInfo searchableInfo = this.mSearchable;
            WeakHashMap weakHashMap = this.mOutsideDrawablesCache;
            int i = this.mSuggestionRowLayout;
            ViewOnClickListenerC37415Hq9 viewOnClickListenerC37415Hq9 = new ViewOnClickListenerC37415Hq9();
            ((AbstractC37283HmO) viewOnClickListenerC37415Hq9).A05 = true;
            ((AbstractC37283HmO) viewOnClickListenerC37415Hq9).A02 = null;
            ((AbstractC37283HmO) viewOnClickListenerC37415Hq9).A06 = false;
            ((AbstractC37283HmO) viewOnClickListenerC37415Hq9).A01 = context;
            ((AbstractC37283HmO) viewOnClickListenerC37415Hq9).A00 = -1;
            ((AbstractC37283HmO) viewOnClickListenerC37415Hq9).A04 = new C37036HhV(viewOnClickListenerC37415Hq9);
            ((AbstractC37283HmO) viewOnClickListenerC37415Hq9).A03 = new C37041Hha(viewOnClickListenerC37415Hq9);
            ((AbstractC37416HqA) viewOnClickListenerC37415Hq9).A00 = i;
            ((AbstractC37416HqA) viewOnClickListenerC37415Hq9).A01 = i;
            ((AbstractC37416HqA) viewOnClickListenerC37415Hq9).A02 = (LayoutInflater) context.getSystemService("layout_inflater");
            viewOnClickListenerC37415Hq9.A04 = 1;
            viewOnClickListenerC37415Hq9.A05 = -1;
            viewOnClickListenerC37415Hq9.A06 = -1;
            viewOnClickListenerC37415Hq9.A07 = -1;
            viewOnClickListenerC37415Hq9.A02 = -1;
            viewOnClickListenerC37415Hq9.A03 = -1;
            viewOnClickListenerC37415Hq9.A01 = -1;
            viewOnClickListenerC37415Hq9.A0B = this;
            viewOnClickListenerC37415Hq9.A08 = searchableInfo;
            viewOnClickListenerC37415Hq9.A00 = this.mSuggestionCommitIconResId;
            viewOnClickListenerC37415Hq9.A09 = context;
            viewOnClickListenerC37415Hq9.A0C = weakHashMap;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.mSuggestionsAdapter = viewOnClickListenerC37415Hq9;
            this.mSearchSrcTextView.setAdapter(viewOnClickListenerC37415Hq9);
            ((ViewOnClickListenerC37415Hq9) this.mSuggestionsAdapter).A04 = this.mQueryRefinement ? 2 : 1;
        }
    }

    private void updateSubmitArea() {
        this.mSubmitArea.setVisibility((isSubmitAreaEnabled() && (this.mGoButton.getVisibility() == 0 || this.mVoiceButton.getVisibility() == 0)) ? 0 : 8);
    }

    private void updateSubmitButton(boolean z) {
        this.mGoButton.setVisibility((this.mSubmitButtonEnabled && isSubmitAreaEnabled() && hasFocus() && (z || !this.mVoiceButtonEnabled)) ? 0 : 8);
    }

    private void updateViewsVisibility(boolean z) {
        this.mIconified = z;
        int iA01 = AbstractC165627oS.A01(z ? 1 : 0);
        boolean z2 = !TextUtils.isEmpty(this.mSearchSrcTextView.getText());
        this.mSearchButton.setVisibility(iA01);
        updateSubmitButton(z2);
        this.mSearchEditFrame.setVisibility(AbstractC36437HSs.A04(z ? 1 : 0));
        this.mCollapsedIcon.setVisibility((this.mCollapsedIcon.getDrawable() == null || this.mIconifiedByDefault) ? 8 : 0);
        updateCloseButton();
        updateVoiceButton(!z2);
        updateSubmitArea();
    }

    private void updateVoiceButton(boolean z) {
        int i = 8;
        if (this.mVoiceButtonEnabled && !this.mIconified && z) {
            this.mGoButton.setVisibility(8);
            i = 0;
        }
        this.mVoiceButton.setVisibility(i);
    }

    public void adjustDropDownSizeAndPosition() {
        if (this.mDropDownAnchor.getWidth() > 1) {
            Resources resourcesA0S = AbstractC36437HSs.A0S(this);
            int paddingLeft = this.mSearchPlate.getPaddingLeft();
            Rect rectA0Y = AbstractC36435HSq.A0Y();
            boolean zA1T = AbstractC93754aD.A1T(getLayoutDirection(), 1);
            int dimensionPixelSize = this.mIconifiedByDefault ? resourcesA0S.getDimensionPixelSize(C01882._name_removed__res_0x7f19000b) + resourcesA0S.getDimensionPixelSize(2132344837) : 0;
            this.mSearchSrcTextView.getDropDownBackground().getPadding(rectA0Y);
            int i = rectA0Y.left;
            int i2 = -i;
            if (!zA1T) {
                i2 = paddingLeft - (i + dimensionPixelSize);
            }
            this.mSearchSrcTextView.setDropDownHorizontalOffset(i2);
            this.mSearchSrcTextView.setDropDownWidth((((this.mDropDownAnchor.getWidth() + rectA0Y.left) + rectA0Y.right) + dimensionPixelSize) - paddingLeft);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void clearFocus() {
        this.mClearingFocus = true;
        super.clearFocus();
        this.mSearchSrcTextView.clearFocus();
        this.mSearchSrcTextView.A01(false);
        this.mClearingFocus = false;
    }

    public void forceSuggestionQuery() {
        if (Build.VERSION.SDK_INT >= 29) {
            AbstractC40999JaW.A00(this.mSearchSrcTextView);
            return;
        }
        C41602JkI c41602JkI = PRE_API_29_HIDDEN_METHOD_INVOKER;
        SearchAutoComplete searchAutoComplete = this.mSearchSrcTextView;
        C41602JkI.A00();
        Method method = c41602JkI.A01;
        if (method != null) {
            try {
                method.invoke(searchAutoComplete, null);
            } catch (Exception unused) {
            }
        }
        SearchAutoComplete searchAutoComplete2 = this.mSearchSrcTextView;
        C41602JkI.A00();
        Method method2 = c41602JkI.A00;
        if (method2 != null) {
            try {
                method2.invoke(searchAutoComplete2, null);
            } catch (Exception unused2) {
            }
        }
    }

    public int getImeOptions() {
        return this.mSearchSrcTextView.getImeOptions();
    }

    public int getInputType() {
        return this.mSearchSrcTextView.getInputType();
    }

    public int getMaxWidth() {
        return this.mMaxWidth;
    }

    public CharSequence getQuery() {
        return this.mSearchSrcTextView.getText();
    }

    public CharSequence getQueryHint() {
        CharSequence charSequence = this.mQueryHint;
        if (charSequence != null) {
            return charSequence;
        }
        SearchableInfo searchableInfo = this.mSearchable;
        return (searchableInfo == null || searchableInfo.getHintId() == 0) ? this.mDefaultQueryHint : getContext().getText(this.mSearchable.getHintId());
    }

    public int getSuggestionCommitIconResId() {
        return this.mSuggestionCommitIconResId;
    }

    public int getSuggestionRowLayout() {
        return this.mSuggestionRowLayout;
    }

    public AbstractC37283HmO getSuggestionsAdapter() {
        return this.mSuggestionsAdapter;
    }

    public boolean isIconfiedByDefault() {
        return this.mIconifiedByDefault;
    }

    public boolean isIconified() {
        return this.mIconified;
    }

    public boolean isQueryRefinementEnabled() {
        return this.mQueryRefinement;
    }

    public boolean isSubmitButtonEnabled() {
        return this.mSubmitButtonEnabled;
    }

    public void launchQuerySearch(int i, String str, String str2) {
        getContext().startActivity(createIntent("android.intent.action.SEARCH", null, null, str2, i, str));
    }

    @Override // p000X.InterfaceC44404Kw8
    public void onActionViewCollapsed() {
        setQuery("", false);
        clearFocus();
        updateViewsVisibility(true);
        this.mSearchSrcTextView.setImeOptions(this.mCollapsedImeOptions);
        this.mExpandedInActionView = false;
    }

    @Override // p000X.InterfaceC44404Kw8
    public void onActionViewExpanded() {
        if (this.mExpandedInActionView) {
            return;
        }
        this.mExpandedInActionView = true;
        int imeOptions = this.mSearchSrcTextView.getImeOptions();
        this.mCollapsedImeOptions = imeOptions;
        this.mSearchSrcTextView.setImeOptions(imeOptions | 33554432);
        this.mSearchSrcTextView.setText("");
        onSearchClicked();
    }

    public void onCloseClicked() {
        if (!TextUtils.isEmpty(this.mSearchSrcTextView.getText())) {
            this.mSearchSrcTextView.setText("");
            this.mSearchSrcTextView.requestFocus();
            this.mSearchSrcTextView.A01(true);
        } else if (this.mIconifiedByDefault) {
            InterfaceC44203Ksl interfaceC44203Ksl = this.mOnCloseListener;
            if (interfaceC44203Ksl != null) {
                interfaceC44203Ksl.Bvo();
            }
            clearFocus();
            updateViewsVisibility(true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(333466634);
        removeCallbacks(this.mUpdateDrawableStateRunnable);
        post(this.mReleaseCursorRunnable);
        super.onDetachedFromWindow();
        C0DX.A0C(512637819, iA06);
    }

    public boolean onItemClicked(int i, int i2, String str) {
        launchSuggestion(i, 0, null);
        this.mSearchSrcTextView.A01(false);
        dismissSuggestions();
        return true;
    }

    public boolean onItemSelected(int i) {
        rewriteQueryFromSuggestion(i);
        return true;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            getChildBoundsWithinSearchView(this.mSearchSrcTextView, this.mSearchSrcTextViewBounds);
            Rect rect = this.mSearchSrtTextViewBoundsExpanded;
            Rect rect2 = this.mSearchSrcTextViewBounds;
            rect.set(rect2.left, 0, rect2.right, i4 - i2);
            C37225Hki c37225Hki = this.mTouchDelegate;
            Rect rect3 = this.mSearchSrtTextViewBoundsExpanded;
            Rect rect4 = this.mSearchSrcTextViewBounds;
            if (c37225Hki != null) {
                c37225Hki.A03.set(rect3);
                Rect rect5 = c37225Hki.A02;
                rect5.set(rect3);
                int i5 = -c37225Hki.A00;
                rect5.inset(i5, i5);
                c37225Hki.A01.set(rect4);
                return;
            }
            SearchAutoComplete searchAutoComplete = this.mSearchSrcTextView;
            C37225Hki c37225Hki2 = new C37225Hki(rect3, searchAutoComplete);
            c37225Hki2.A00 = AbstractC36437HSs.A08(searchAutoComplete.getContext());
            c37225Hki2.A03 = AbstractC36435HSq.A0Y();
            c37225Hki2.A02 = AbstractC36435HSq.A0Y();
            c37225Hki2.A01 = AbstractC36435HSq.A0Y();
            c37225Hki2.A03.set(rect3);
            Rect rect6 = c37225Hki2.A02;
            rect6.set(rect3);
            int i6 = -c37225Hki2.A00;
            rect6.inset(i6, i6);
            c37225Hki2.A01.set(rect4);
            c37225Hki2.A04 = searchAutoComplete;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.mTouchDelegate = c37225Hki2;
            setTouchDelegate(c37225Hki2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0042  */
    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onMeasure(int i, int i2) {
        int preferredWidth;
        int mode;
        if (this.mIconified) {
            super.onMeasure(i, i2);
            return;
        }
        int mode2 = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode2 != Integer.MIN_VALUE) {
            if (mode2 == 0) {
                size = this.mMaxWidth;
                if (size <= 0) {
                    size = getPreferredWidth();
                }
            } else if (mode2 == 1073741824 && (preferredWidth = this.mMaxWidth) > 0) {
            }
            mode = View.MeasureSpec.getMode(i2);
            int size2 = View.MeasureSpec.getSize(i2);
            if (mode != Integer.MIN_VALUE) {
                size2 = Math.min(AbstractC36436HSr.A08(AbstractC36437HSs.A0S(this)), size2);
            } else if (mode == 0) {
                size2 = AbstractC36436HSr.A08(AbstractC36437HSs.A0S(this));
            }
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING), View.MeasureSpec.makeMeasureSpec(size2, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING));
        }
        preferredWidth = this.mMaxWidth;
        if (preferredWidth <= 0) {
            preferredWidth = getPreferredWidth();
        }
        size = Math.min(preferredWidth, size);
        mode = View.MeasureSpec.getMode(i2);
        int size22 = View.MeasureSpec.getSize(i2);
        if (mode != Integer.MIN_VALUE) {
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING), View.MeasureSpec.makeMeasureSpec(size22, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING));
    }

    public void onQueryRefine(CharSequence charSequence) {
        setQuery(charSequence);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(((AbsSavedState) savedState).A00);
        updateViewsVisibility(savedState.A00);
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.A00 = this.mIconified;
        return savedState;
    }

    public void onSearchClicked() {
        updateViewsVisibility(false);
        this.mSearchSrcTextView.requestFocus();
        this.mSearchSrcTextView.A01(true);
        View.OnClickListener onClickListener = this.mOnSearchClickListener;
        if (onClickListener != null) {
            onClickListener.onClick(this);
        }
    }

    public void onSubmitQuery() {
        Editable text = this.mSearchSrcTextView.getText();
        if (text == null || TextUtils.getTrimmedLength(text) <= 0) {
            return;
        }
        InterfaceC44411KwF interfaceC44411KwF = this.mOnQueryChangeListener;
        if (interfaceC44411KwF == null || !interfaceC44411KwF.onQueryTextSubmit(text.toString())) {
            if (this.mSearchable != null) {
                launchQuerySearch(0, null, text.toString());
            }
            this.mSearchSrcTextView.A01(false);
            dismissSuggestions();
        }
    }

    public boolean onSuggestionsKey(View view, int i, KeyEvent keyEvent) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        int length;
        if (this.mSearchable != null && this.mSuggestionsAdapter != null && keyEvent.getAction() == 0 && keyEvent.hasNoModifiers()) {
            if (i == 66 || i == 84 || i == 61) {
                return onItemClicked(this.mSearchSrcTextView.getListSelection(), 0, null);
            }
            if (i == 21) {
                length = 0;
            } else if (i == 22) {
                length = this.mSearchSrcTextView.length();
            } else if (i == 19) {
                this.mSearchSrcTextView.getListSelection();
            }
            this.mSearchSrcTextView.setSelection(length);
            this.mSearchSrcTextView.setListSelection(0);
            this.mSearchSrcTextView.clearListSelection();
            this.mSearchSrcTextView.A00();
            return true;
        }
        return false;
    }

    public void onTextChanged(CharSequence charSequence) {
        Editable text = this.mSearchSrcTextView.getText();
        this.mUserQuery = text;
        boolean z = !TextUtils.isEmpty(text);
        updateSubmitButton(z);
        updateVoiceButton(!z);
        updateCloseButton();
        updateSubmitArea();
        if (this.mOnQueryChangeListener != null && !TextUtils.equals(charSequence, this.mOldQueryText)) {
            this.mOnQueryChangeListener.CNa(charSequence.toString());
        }
        this.mOldQueryText = charSequence.toString();
    }

    public void onTextFocusChanged() {
        updateViewsVisibility(this.mIconified);
        postUpdateFocusedState();
        if (this.mSearchSrcTextView.hasFocus()) {
            forceSuggestionQuery();
        }
    }

    public void onVoiceClicked() {
        SearchableInfo searchableInfo = this.mSearchable;
        if (searchableInfo != null) {
            try {
                if (searchableInfo.getVoiceSearchLaunchWebSearch()) {
                    getContext().startActivity(createVoiceWebSearchIntent(this.mVoiceWebSearchIntent, searchableInfo));
                } else if (searchableInfo.getVoiceSearchLaunchRecognizer()) {
                    getContext().startActivity(createVoiceAppSearchIntent(this.mVoiceAppSearchIntent, searchableInfo));
                }
            } catch (ActivityNotFoundException unused) {
                Log.w(LOG_TAG, "Could not find voice search activity");
            }
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        int iA06 = C0DX.A06(-747092472);
        super.onWindowFocusChanged(z);
        postUpdateFocusedState();
        C0DX.A0C(1559626855, iA06);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean requestFocus(int i, Rect rect) {
        if (this.mClearingFocus || !isFocusable()) {
            return false;
        }
        if (this.mIconified) {
            return super.requestFocus(i, rect);
        }
        boolean zRequestFocus = this.mSearchSrcTextView.requestFocus(i, rect);
        if (zRequestFocus) {
            updateViewsVisibility(false);
        }
        return zRequestFocus;
    }

    public void setAppSearchData(Bundle bundle) {
        this.mAppSearchData = bundle;
    }

    public void setIconified(boolean z) {
        if (z) {
            onCloseClicked();
        } else {
            onSearchClicked();
        }
    }

    public void setIconifiedByDefault(boolean z) {
        if (this.mIconifiedByDefault != z) {
            this.mIconifiedByDefault = z;
            updateViewsVisibility(z);
            updateQueryHint();
        }
    }

    public void setImeOptions(int i) {
        this.mSearchSrcTextView.setImeOptions(i);
    }

    public void setInputType(int i) {
        this.mSearchSrcTextView.setInputType(i);
    }

    public void setMaxWidth(int i) {
        this.mMaxWidth = i;
        requestLayout();
    }

    public void setOnCloseListener(InterfaceC44203Ksl interfaceC44203Ksl) {
        this.mOnCloseListener = interfaceC44203Ksl;
    }

    public void setOnQueryTextFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.mOnQueryTextFocusChangeListener = onFocusChangeListener;
    }

    public void setOnQueryTextListener(InterfaceC44411KwF interfaceC44411KwF) {
        this.mOnQueryChangeListener = interfaceC44411KwF;
    }

    public void setOnSearchClickListener(View.OnClickListener onClickListener) {
        this.mOnSearchClickListener = onClickListener;
    }

    public void setOnSuggestionListener(InterfaceC44073Kqe interfaceC44073Kqe) {
        this.mOnSuggestionListener = interfaceC44073Kqe;
    }

    public void setQuery(CharSequence charSequence, boolean z) {
        this.mSearchSrcTextView.setText(charSequence);
        if (charSequence != null) {
            SearchAutoComplete searchAutoComplete = this.mSearchSrcTextView;
            searchAutoComplete.setSelection(searchAutoComplete.length());
            this.mUserQuery = charSequence;
        }
        if (!z || TextUtils.isEmpty(charSequence)) {
            return;
        }
        onSubmitQuery();
    }

    public void setQueryHint(CharSequence charSequence) {
        this.mQueryHint = charSequence;
        updateQueryHint();
    }

    public void setQueryRefinementEnabled(boolean z) {
        this.mQueryRefinement = z;
        AbstractC37283HmO abstractC37283HmO = this.mSuggestionsAdapter;
        if (abstractC37283HmO instanceof ViewOnClickListenerC37415Hq9) {
            ((ViewOnClickListenerC37415Hq9) abstractC37283HmO).A04 = z ? 2 : 1;
        }
    }

    public void setSearchableInfo(SearchableInfo searchableInfo) {
        this.mSearchable = searchableInfo;
        if (searchableInfo != null) {
            updateSearchAutoComplete();
            updateQueryHint();
        }
        boolean zHasVoiceSearch = hasVoiceSearch();
        this.mVoiceButtonEnabled = zHasVoiceSearch;
        if (zHasVoiceSearch) {
            this.mSearchSrcTextView.setPrivateImeOptions(IME_OPTION_NO_MICROPHONE);
        }
        updateViewsVisibility(this.mIconified);
    }

    public void setSubmitButtonEnabled(boolean z) {
        this.mSubmitButtonEnabled = z;
        updateViewsVisibility(this.mIconified);
    }

    public void setSuggestionsAdapter(AbstractC37283HmO abstractC37283HmO) {
        this.mSuggestionsAdapter = abstractC37283HmO;
        this.mSearchSrcTextView.setAdapter(abstractC37283HmO);
    }

    public void updateFocusedState() {
        int[] iArr = this.mSearchSrcTextView.hasFocus() ? View.FOCUSED_STATE_SET : View.EMPTY_STATE_SET;
        Drawable background = this.mSearchPlate.getBackground();
        if (background != null) {
            background.setState(iArr);
        }
        Drawable background2 = this.mSubmitArea.getBackground();
        if (background2 != null) {
            background2.setState(iArr);
        }
        invalidate();
    }

    public class SearchAutoComplete extends HVD {
        public SearchView A00;
        public boolean A01;
        public int A02;
        public final Runnable A03;

        public SearchAutoComplete(Context context, AttributeSet attributeSet, int i) {
            super(context, attributeSet, i);
            this.A03 = new KQT(this);
            this.A02 = getThreshold();
        }

        public void A00() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            if (Build.VERSION.SDK_INT >= 29) {
                AbstractC40999JaW.A01(this);
                if (enoughToFilter()) {
                    showDropDown();
                    return;
                }
                return;
            }
            C41602JkI c41602JkI = SearchView.PRE_API_29_HIDDEN_METHOD_INVOKER;
            C41602JkI.A00();
            Method method = c41602JkI.A02;
            if (method != null) {
                try {
                    method.invoke(this, true);
                } catch (Exception unused) {
                }
            }
        }

        public void A01(boolean z) {
            InputMethodManager inputMethodManager = (InputMethodManager) AbstractC36438HSt.A0q(this);
            if (!z) {
                this.A01 = false;
                removeCallbacks(this.A03);
                inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
            } else {
                if (!inputMethodManager.isActive(this)) {
                    this.A01 = true;
                    return;
                }
                this.A01 = false;
                removeCallbacks(this.A03);
                inputMethodManager.showSoftInput(this, 0);
            }
        }

        @Override // android.widget.AutoCompleteTextView
        public boolean enoughToFilter() {
            return this.A02 <= 0 || super.enoughToFilter();
        }

        @Override // p000X.HVD, android.widget.TextView, android.view.View
        public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
            InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
            if (this.A01) {
                Runnable runnable = this.A03;
                removeCallbacks(runnable);
                post(runnable);
            }
            return inputConnectionOnCreateInputConnection;
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x0029  */
        @Override // android.view.View
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void onFinishInflate() {
            int i;
            int iA06 = C0DX.A06(-1147866047);
            super.onFinishInflate();
            Resources resources = getResources();
            DisplayMetrics displayMetrics = resources.getDisplayMetrics();
            Configuration configuration = resources.getConfiguration();
            int i2 = configuration.screenWidthDp;
            int i3 = configuration.screenHeightDp;
            if (i2 < 960) {
                i = 160;
                if (i2 >= 600) {
                }
            } else if (i3 >= 720) {
                i = 256;
                if (configuration.orientation != 2) {
                    i = 192;
                }
            }
            setMinWidth((int) TypedValue.applyDimension(1, i, displayMetrics));
            C0DX.A0C(-1089760421, iA06);
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public void onFocusChanged(boolean z, int i, Rect rect) {
            int iA06 = C0DX.A06(-1522809998);
            super.onFocusChanged(z, i, rect);
            this.A00.onTextFocusChanged();
            C0DX.A0C(1905687993, iA06);
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public boolean onKeyPreIme(int i, KeyEvent keyEvent) {
            if (i == 4) {
                if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                    KeyEvent.DispatcherState keyDispatcherState = getKeyDispatcherState();
                    if (keyDispatcherState != null) {
                        keyDispatcherState.startTracking(keyEvent, this);
                    }
                    return true;
                }
                if (keyEvent.getAction() == 1) {
                    KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                    if (keyDispatcherState2 != null) {
                        keyDispatcherState2.handleUpEvent(keyEvent);
                    }
                    if (keyEvent.isTracking() && !keyEvent.isCanceled()) {
                        this.A00.clearFocus();
                        A01(false);
                        return true;
                    }
                }
            }
            return super.onKeyPreIme(i, keyEvent);
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public void onWindowFocusChanged(boolean z) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            int iA06 = C0DX.A06(1982325531);
            super.onWindowFocusChanged(z);
            if (z && this.A00.hasFocus() && getVisibility() == 0) {
                this.A01 = true;
                if (SearchView.isLandscapeMode(getContext())) {
                    A00();
                }
            }
            C0DX.A0C(1323365746, iA06);
        }

        @Override // android.widget.AutoCompleteTextView
        public void performCompletion() {
        }

        @Override // android.widget.AutoCompleteTextView
        public void replaceText(CharSequence charSequence) {
        }

        @Override // android.widget.AutoCompleteTextView
        public void setThreshold(int i) {
            super.setThreshold(i);
            this.A02 = i;
        }

        public SearchAutoComplete(Context context) {
            this(context, null);
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet) {
            this(context, attributeSet, R.attr._name_removed__res_0x7f04008b);
        }
    }

    public SearchView(Context context) {
        this(context, null);
    }

    private void setQuery(CharSequence charSequence) {
        int length;
        this.mSearchSrcTextView.setText(charSequence);
        SearchAutoComplete searchAutoComplete = this.mSearchSrcTextView;
        if (TextUtils.isEmpty(charSequence)) {
            length = 0;
        } else {
            length = charSequence.length();
        }
        searchAutoComplete.setSelection(length);
    }

    public SearchView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr._name_removed__res_0x7f040bb7);
    }
}
