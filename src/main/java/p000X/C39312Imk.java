package p000X;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.orca.R$layout.C01932;
import com.google.android.material.datepicker.CalendarConstraints;
import com.google.android.material.datepicker.DateSelector;
import com.google.android.material.datepicker.Month;
import java.io.IOException;
import redex.C$StoreFenceHelper;

/* renamed from: X.Imk, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39312Imk extends AbstractC37435Hqb {
    public static final String __redex_internal_original_name = "MaterialCalendar";
    public View A00;
    public View A01;
    public RecyclerView A02;
    public RecyclerView A03;
    public CalendarConstraints A04;
    public JUG A05;
    public DateSelector A06;
    public Month A07;
    public Integer A08;
    public int A09;
    public static final Object A0A = "MONTHS_VIEW_GROUP_TAG";
    public static final Object A0C = "NAVIGATION_PREV_TAG";
    public static final Object A0B = "NAVIGATION_NEXT_TAG";
    public static final Object A0D = "SELECTOR_TOGGLE_TAG";

    public void A00(Month month) {
        RecyclerView recyclerView = this.A02;
        C37511Hs6 c37511Hs6 = (C37511Hs6) recyclerView.A0H;
        int iA0J = c37511Hs6.A0J(month);
        int iA0J2 = iA0J - c37511Hs6.A0J(this.A07);
        boolean zA1W = AbstractC165627oS.A1W(Math.abs(iA0J2), 3);
        boolean z = iA0J2 > 0;
        this.A07 = month;
        if (zA1W) {
            int i = iA0J + 3;
            if (z) {
                i = iA0J - 3;
            }
            recyclerView.A0w(i);
        }
        this.A02.post(new RunnableC43027KVb(this, iA0J));
    }

    public void A01(Integer num) {
        this.A08 = num;
        if (num != C0RG.A01) {
            if (num == C0RG.A00) {
                this.A01.setVisibility(8);
                this.A00.setVisibility(0);
                A00(this.A07);
                return;
            }
            return;
        }
        RecyclerView recyclerView = this.A03;
        recyclerView.A0K.A1T(this.A07.A04 - ((C37494Hrp) recyclerView.A0H).A00.A04.A05.A04);
        this.A01.setVisibility(0);
        this.A00.setVisibility(8);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) throws IOException {
        int iA02 = C0DX.A02(-1119060977);
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = this.mArguments;
        }
        this.A09 = bundle.getInt("THEME_RES_ID_KEY");
        this.A06 = (DateSelector) bundle.getParcelable("GRID_SELECTOR_KEY");
        this.A04 = (CalendarConstraints) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.A07 = (Month) bundle.getParcelable("CURRENT_MONTH_KEY");
        C0DX.A08(505573587, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws Resources.NotFoundException {
        int iA02 = C0DX.A02(-299430201);
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(getContext(), this.A09);
        this.A05 = new JUG(contextThemeWrapper);
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(contextThemeWrapper);
        Month month = this.A04.A05;
        boolean zA08 = C37434Hqa.A08(contextThemeWrapper, R.attr.windowFullscreen);
        int i = C01932._name_removed__res_0x7f1e0502;
        int i2 = 0;
        if (zA08) {
            i = C01932._name_removed__res_0x7f1e0507;
            i2 = 1;
        }
        View viewInflate = layoutInflaterCloneInContext.inflate(i, viewGroup, false);
        GridView gridView = (GridView) viewInflate.findViewById(com.facebook.orca.R.id._name_removed__res_0x7f0b0f08);
        AbstractC36437HSs.A1K(gridView, this, 12);
        gridView.setAdapter((ListAdapter) new C37277HmI());
        gridView.setNumColumns(month.A02);
        gridView.setEnabled(false);
        this.A02 = (RecyclerView) viewInflate.findViewById(com.facebook.orca.R.id._name_removed__res_0x7f0b0f0b);
        this.A02.A1G(new C37488Hrj(getContext(), this, i2, i2));
        this.A02.setTag("MONTHS_VIEW_GROUP_TAG");
        DateSelector dateSelector = this.A06;
        CalendarConstraints calendarConstraints = this.A04;
        C42711KIj c42711KIj = new C42711KIj(this);
        C37511Hs6 c37511Hs6 = new C37511Hs6();
        Month month2 = calendarConstraints.A05;
        Month month3 = calendarConstraints.A04;
        Month month4 = calendarConstraints.A00;
        if (month2.A06.compareTo(month4.A06) > 0) {
            throw AnonymousClass001.A0L("firstPage cannot be after currentPage");
        }
        if (month4.A06.compareTo(month3.A06) > 0) {
            throw AnonymousClass001.A0L("currentPage cannot be after lastPage");
        }
        int dimensionPixelSize = C37280HmL.A05 * contextThemeWrapper.getResources().getDimensionPixelSize(com.facebook.orca.R.dimen._name_removed__res_0x7f070040);
        int iA09 = C37434Hqa.A08(contextThemeWrapper, R.attr.windowFullscreen) ? AbstractC36437HSs.A09(contextThemeWrapper, com.facebook.orca.R.dimen._name_removed__res_0x7f070040) : 0;
        c37511Hs6.A01 = contextThemeWrapper;
        c37511Hs6.A00 = dimensionPixelSize + iA09;
        c37511Hs6.A02 = calendarConstraints;
        c37511Hs6.A03 = dateSelector;
        c37511Hs6.A04 = c42711KIj;
        c37511Hs6.A0D(true);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A02.A19(c37511Hs6);
        contextThemeWrapper.getResources();
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(com.facebook.orca.R.id._name_removed__res_0x7f0b0f0e);
        this.A03 = recyclerView;
        if (recyclerView != null) {
            recyclerView.A0Y = true;
            recyclerView.A1G(new GridLayoutManager((Context) contextThemeWrapper, false, 3, 1));
            RecyclerView recyclerView2 = this.A03;
            C37494Hrp c37494Hrp = new C37494Hrp();
            c37494Hrp.A00 = this;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            recyclerView2.A19(c37494Hrp);
            this.A03.A1E(new C37544Hsd(this));
        }
        if (viewInflate.findViewById(com.facebook.orca.R.id._name_removed__res_0x7f0b0ec7) != null) {
            TextView textViewA0D = ECF.A0D(viewInflate, com.facebook.orca.R.id._name_removed__res_0x7f0b0ec7);
            textViewA0D.setTag("SELECTOR_TOGGLE_TAG");
            AbstractC36437HSs.A1K(textViewA0D, this, 13);
            View viewFindViewById = viewInflate.findViewById(com.facebook.orca.R.id._name_removed__res_0x7f0b0ec9);
            viewFindViewById.setTag("NAVIGATION_PREV_TAG");
            View viewFindViewById2 = viewInflate.findViewById(com.facebook.orca.R.id._name_removed__res_0x7f0b0ec8);
            viewFindViewById2.setTag("NAVIGATION_NEXT_TAG");
            this.A01 = viewInflate.findViewById(com.facebook.orca.R.id._name_removed__res_0x7f0b0f0e);
            this.A00 = viewInflate.findViewById(com.facebook.orca.R.id._name_removed__res_0x7f0b0f07);
            A01(C0RG.A00);
            textViewA0D.setText(this.A07.A02(viewInflate.getContext()));
            this.A02.A1J(new C37557Hsq(0, this, textViewA0D, c37511Hs6));
            K07.A01(textViewA0D, this, 97);
            K0A.A02(viewFindViewById2, c37511Hs6, this, 87);
            K0A.A02(viewFindViewById, c37511Hs6, this, 88);
        }
        if (!C37434Hqa.A08(contextThemeWrapper, R.attr.windowFullscreen)) {
            new C51553OvL().A04(this.A02);
        }
        this.A02.A0w(c37511Hs6.A0J(this.A07));
        C0DX.A08(1761182305, iA02);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        bundle.putInt("THEME_RES_ID_KEY", this.A09);
        bundle.putParcelable("GRID_SELECTOR_KEY", this.A06);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.A04);
        bundle.putParcelable("CURRENT_MONTH_KEY", this.A07);
    }
}
