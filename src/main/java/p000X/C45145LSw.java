package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.locale.Country;
import com.facebook.common.locale.LocaleMember;
import com.facebook.payments.common.country.PaymentsCountrySelectorViewParams;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.LSw, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C45145LSw extends C62082rd {
    public static final String __redex_internal_original_name = "PaymentsCountrySelectorComponentController";
    public Country A00;
    public I00 A01;
    public FbUserSession A02;
    public HTL A03;
    public PaymentsCountrySelectorViewParams A04;
    public TS1 A05;
    public final List A06 = AnonymousClass001.A0t();

    public static void A01(Country country, C45145LSw c45145LSw, boolean z) {
        Country country2 = c45145LSw.A00;
        if (country2 == null || !LocaleMember.A01(country2).equals(LocaleMember.A01(country)) || z) {
            c45145LSw.A00 = country;
            Iterator it = c45145LSw.A06.iterator();
            while (it.hasNext()) {
                ((OUA) it.next()).ByU(c45145LSw.A00);
            }
        }
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A02 = AbstractC44815L6u.A0B(this);
        this.A03 = AbstractC36435HSq.A0s(643);
        this.A05 = (TS1) AbstractC272018e.A05(164032);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        int iA02 = C0DX.A02(-1303053908);
        super.onActivityCreated(bundle);
        this.A04 = (PaymentsCountrySelectorViewParams) requireArguments().getParcelable("view_params");
        HTL htl = this.A03;
        Context context = getContext();
        TS1 ts1 = this.A05;
        FbUserSession fbUserSession = this.A02;
        AnonymousClass066.A00(fbUserSession);
        this.A01 = htl.A1W(context, ts1.A01(fbUserSession, this.A04.A01), false);
        A01(bundle != null ? (Country) bundle.getParcelable("selected_country") : this.A04.A00(), this, true);
        C0DX.A08(452696148, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putParcelable("selected_country", this.A00);
    }
}
