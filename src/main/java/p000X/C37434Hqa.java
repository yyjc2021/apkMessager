package p000X;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.TextView;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import com.google.android.material.datepicker.CalendarConstraints;
import com.google.android.material.datepicker.DateSelector;
import com.google.android.material.datepicker.Month;
import com.google.android.material.datepicker.SingleDateSelector;
import com.google.android.material.internal.CheckableImageButton;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Locale;
import redex.C$StoreFenceHelper;

/* renamed from: X.Hqa */
/* loaded from: classes8.dex */
public final class C37434Hqa extends C09Z {
    public static final String __redex_internal_original_name = "MaterialDatePicker";
    public int A00;
    public int A01;
    public Button A02;
    public DateSelector A03;
    public CheckableImageButton A04;
    public int A05;
    public TextView A06;
    public CalendarConstraints A07;
    public C39312Imk A08;
    public AbstractC37435Hqb A09;
    public C125895wF A0A;
    public CharSequence A0B;
    public boolean A0C;
    public static final Object A0I = "CONFIRM_BUTTON_TAG";
    public static final Object A0H = "CANCEL_BUTTON_TAG";
    public static final Object A0J = "TOGGLE_BUTTON_TAG";
    public final LinkedHashSet A0E = AbstractC165607oQ.A1B();
    public final LinkedHashSet A0D = AbstractC165607oQ.A1B();
    public final LinkedHashSet A0F = AbstractC165607oQ.A1B();
    public final LinkedHashSet A0G = AbstractC165607oQ.A1B();

    public static int A05(Context context) throws Resources.NotFoundException {
        Resources resources = context.getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(C01882._name_removed__res_0x7f19001b);
        int i = new Month(AbstractC41945JsE.A00()).A02;
        return (dimensionPixelOffset * 2) + (resources.getDimensionPixelSize(R.dimen._name_removed__res_0x7f070043) * i) + ((i - 1) * resources.getDimensionPixelOffset(R.dimen._name_removed__res_0x7f07004a));
    }

    public static void A06(C37434Hqa c37434Hqa) throws Resources.NotFoundException {
        Context contextRequireContext = c37434Hqa.requireContext();
        int iA00 = c37434Hqa.A01;
        if (iA00 == 0) {
            iA00 = AbstractC41120JcV.A00(contextRequireContext, C37434Hqa.class.getCanonicalName(), R.attr._name_removed__res_0x7f0409b3);
        }
        DateSelector dateSelector = c37434Hqa.A03;
        CalendarConstraints calendarConstraints = c37434Hqa.A07;
        C39312Imk c39312Imk = new C39312Imk();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putInt("THEME_RES_ID_KEY", iA00);
        bundleA0G.putParcelable("GRID_SELECTOR_KEY", dateSelector);
        bundleA0G.putParcelable("CALENDAR_CONSTRAINTS_KEY", calendarConstraints);
        bundleA0G.putParcelable("CURRENT_MONTH_KEY", calendarConstraints.A00);
        c39312Imk.setArguments(bundleA0G);
        c37434Hqa.A08 = c39312Imk;
        AbstractC37435Hqb abstractC37435Hqb = c39312Imk;
        if (c37434Hqa.A04.isChecked()) {
            DateSelector dateSelector2 = c37434Hqa.A03;
            CalendarConstraints calendarConstraints2 = c37434Hqa.A07;
            AbstractC37435Hqb c39311Imj = new C39311Imj();
            Bundle bundleA0G2 = C18N.A0G();
            bundleA0G2.putInt("THEME_RES_ID_KEY", iA00);
            bundleA0G2.putParcelable("DATE_SELECTOR_KEY", dateSelector2);
            bundleA0G2.putParcelable("CALENDAR_CONSTRAINTS_KEY", calendarConstraints2);
            c39311Imj.setArguments(bundleA0G2);
            abstractC37435Hqb = c39311Imj;
        }
        c37434Hqa.A09 = abstractC37435Hqb;
        A07(c37434Hqa);
        C0A7 c0a7A0L = AbstractC22358AkJ.A0L(c37434Hqa);
        c0a7A0L.A0P(c37434Hqa.A09, R.id._name_removed__res_0x7f0b0f09);
        c0a7A0L.A08();
        AbstractC37435Hqb abstractC37435Hqb2 = c37434Hqa.A09;
        abstractC37435Hqb2.A00.add(new C39309Imh(c37434Hqa));
    }

    public static void A07(C37434Hqa c37434Hqa) throws Resources.NotFoundException {
        String strA0l;
        DateSelector dateSelector = c37434Hqa.A03;
        Resources resources = c37434Hqa.getContext().getResources();
        Long l = ((SingleDateSelector) dateSelector).A00;
        if (l == null) {
            strA0l = resources.getString(2132028752);
        } else {
            strA0l = AbstractC93744aC.A0l(resources, AbstractC36441HSw.A0F("yMMMd", Locale.getDefault(), l.longValue()), 2132028750);
        }
        c37434Hqa.A06.setContentDescription(String.format(c37434Hqa.getString(2132028749), strA0l));
        c37434Hqa.A06.setText(strA0l);
    }

    public static boolean A08(Context context, int i) throws Resources.NotFoundException {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(AbstractC41120JcV.A00(context, C39312Imk.class.getCanonicalName(), R.attr._name_removed__res_0x7f0409b2), new int[]{i});
        boolean z = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        return z;
    }

    @Override // p000X.C09Z
    public final Dialog A0y(Bundle bundle) {
        Context contextRequireContext = requireContext();
        Context contextRequireContext2 = requireContext();
        int iA00 = this.A01;
        if (iA00 == 0) {
            iA00 = AbstractC41120JcV.A00(contextRequireContext2, C37434Hqa.class.getCanonicalName(), R.attr._name_removed__res_0x7f0409b3);
        }
        Dialog dialog = new Dialog(contextRequireContext, iA00);
        Context context = dialog.getContext();
        this.A0C = A08(context, android.R.attr.windowFullscreen);
        int iA002 = AbstractC41120JcV.A00(context, C37434Hqa.class.getCanonicalName(), R.attr._name_removed__res_0x7f04024f);
        Paint paint = C125895wF.A0M;
        C125895wF c125895wF = new C125895wF(new C5Z5(C5Z5.A02(context, null, R.attr._name_removed__res_0x7f0409b2, C01942._name_removed__res_0x7f1f0602)));
        this.A0A = c125895wF;
        c125895wF.A09(context);
        this.A0A.A0A(ColorStateList.valueOf(iA002));
        this.A0A.A08(dialog.getWindow().getDecorView().getElevation());
        return dialog;
    }

    @Override // p000X.C09Z, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        Iterator it = this.A0F.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnCancelListener) it.next()).onCancel(dialogInterface);
        }
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) throws IOException {
        int iA02 = C0DX.A02(1316240623);
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = this.mArguments;
        }
        this.A01 = bundle.getInt("OVERRIDE_THEME_RES_ID");
        this.A03 = (DateSelector) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.A07 = (CalendarConstraints) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.A05 = bundle.getInt("TITLE_TEXT_RES_ID_KEY");
        this.A0B = bundle.getCharSequence("TITLE_TEXT_KEY");
        this.A00 = bundle.getInt("INPUT_MODE_KEY");
        C0DX.A08(-1993790631, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws Resources.NotFoundException {
        int iA02 = C0DX.A02(-1099987934);
        boolean z = this.A0C;
        int i = C01932._name_removed__res_0x7f1e050b;
        if (z) {
            i = C01932._name_removed__res_0x7f1e050c;
        }
        View viewInflate = layoutInflater.inflate(i, viewGroup);
        Context context = viewInflate.getContext();
        if (this.A0C) {
            AbstractC36437HSs.A1J(viewInflate.findViewById(R.id._name_removed__res_0x7f0b0f09), A05(context), -2);
        } else {
            View viewFindViewById = viewInflate.findViewById(R.id._name_removed__res_0x7f0b0f0a);
            View viewFindViewById2 = viewInflate.findViewById(R.id._name_removed__res_0x7f0b0f09);
            AbstractC36437HSs.A1J(viewFindViewById, A05(context), -1);
            Resources resourcesA05 = AbstractC93744aC.A05(this);
            int iA08 = AbstractC36436HSr.A08(resourcesA05) + resourcesA05.getDimensionPixelOffset(2132344832) + resourcesA05.getDimensionPixelOffset(2132344832);
            int dimensionPixelSize = resourcesA05.getDimensionPixelSize(R.dimen._name_removed__res_0x7f070044);
            int i2 = C37280HmL.A05;
            viewFindViewById2.setMinimumHeight(iA08 + dimensionPixelSize + (i2 * resourcesA05.getDimensionPixelSize(R.dimen._name_removed__res_0x7f070040)) + ((i2 - 1) * resourcesA05.getDimensionPixelOffset(C01882._name_removed__res_0x7f190019)) + resourcesA05.getDimensionPixelOffset(R.dimen._name_removed__res_0x7f07003e));
        }
        TextView textViewA0D = ECF.A0D(viewInflate, R.id._name_removed__res_0x7f0b0f11);
        this.A06 = textViewA0D;
        textViewA0D.setAccessibilityLiveRegion(1);
        this.A04 = (CheckableImageButton) viewInflate.findViewById(R.id._name_removed__res_0x7f0b0f13);
        TextView textViewA0D2 = ECF.A0D(viewInflate, R.id._name_removed__res_0x7f0b0f15);
        CharSequence charSequence = this.A0B;
        if (charSequence != null) {
            textViewA0D2.setText(charSequence);
        } else {
            textViewA0D2.setText(this.A05);
        }
        this.A04.setTag("TOGGLE_BUTTON_TAG");
        CheckableImageButton checkableImageButton = this.A04;
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{android.R.attr.state_checked}, AbstractC36437HSs.A0U(context, C01903.material_ic_calendar_black_24dp));
        stateListDrawable.addState(new int[0], AbstractC36437HSs.A0U(context, C01903.material_ic_edit_black_24dp));
        checkableImageButton.setImageDrawable(stateListDrawable);
        this.A04.setChecked(AnonymousClass001.A1N(this.A00));
        C0AH.A0B(this.A04, null);
        CheckableImageButton checkableImageButton2 = this.A04;
        this.A04.setContentDescription(checkableImageButton2.getContext().getString(checkableImageButton2.isChecked() ? 2132028764 : 2132028766));
        K07.A01(this.A04, this, 100);
        Button button = (Button) viewInflate.findViewById(R.id._name_removed__res_0x7f0b054e);
        this.A02 = button;
        button.setEnabled(((SingleDateSelector) this.A03).A00 != null);
        this.A02.setTag("CONFIRM_BUTTON_TAG");
        K07.A01(this.A02, this, 98);
        View viewFindViewById3 = viewInflate.findViewById(R.id._name_removed__res_0x7f0b03de);
        viewFindViewById3.setTag("CANCEL_BUTTON_TAG");
        K07.A01(viewFindViewById3, this, 99);
        C0DX.A08(1583396865, iA02);
        return viewInflate;
    }

    @Override // p000X.C09Z, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Iterator it = this.A0G.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnDismissListener) it.next()).onDismiss(dialogInterface);
        }
        ViewGroup viewGroup = (ViewGroup) this.mView;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        super.onDismiss(dialogInterface);
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("OVERRIDE_THEME_RES_ID", this.A01);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.A03);
        CalendarConstraints calendarConstraints = this.A07;
        long j = AbstractC41554JjW.A01;
        long j2 = calendarConstraints.A05.A05;
        long j3 = calendarConstraints.A04.A05;
        Long lValueOf = Long.valueOf(calendarConstraints.A00.A05);
        CalendarConstraints.DateValidator dateValidator = calendarConstraints.A03;
        Month month = this.A08.A07;
        if (month != null) {
            lValueOf = Long.valueOf(month.A05);
        }
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", AbstractC41554JjW.A00(dateValidator, lValueOf, j3, j2));
        bundle.putInt("TITLE_TEXT_RES_ID_KEY", this.A05);
        bundle.putCharSequence("TITLE_TEXT_KEY", this.A0B);
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onStart() throws Resources.NotFoundException {
        int iA02 = C0DX.A02(-2027684562);
        super.onStart();
        Window window = A0o().getWindow();
        if (this.A0C) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(this.A0A);
        } else {
            window.setLayout(-2, -2);
            int dimensionPixelOffset = AbstractC93744aC.A05(this).getDimensionPixelOffset(C01882._name_removed__res_0x7f19000e);
            Rect rect = new Rect(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
            window.setBackgroundDrawable(new InsetDrawable((Drawable) this.A0A, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset));
            View decorView = window.getDecorView();
            Dialog dialogA0o = A0o();
            K0R k0r = new K0R();
            k0r.A02 = dialogA0o;
            k0r.A00 = rect.left;
            k0r.A01 = rect.top;
            ViewConfiguration.get(dialogA0o.getContext()).getScaledWindowTouchSlop();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            decorView.setOnTouchListener(k0r);
        }
        A06(this);
        C0DX.A08(746596892, iA02);
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onStop() {
        int iA02 = C0DX.A02(371867806);
        this.A09.A00.clear();
        super.onStop();
        C0DX.A08(422764048, iA02);
    }
}
