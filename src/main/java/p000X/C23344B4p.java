package p000X;

import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.B4p, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23344B4p extends C62082rd implements C4AH {
    public static final String __redex_internal_original_name = "InteropCreateThreadFlowFragment";
    public long A00;
    public FbUserSession A01;
    public LithoView A02;
    public ThreadSummary A03;
    public MigColorScheme A04;
    public boolean A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C52082Sn A08;
    public final GoU A09;
    public final C0K4 A0A;

    public C23344B4p() {
        C22475AmF c22475AmF = new C22475AmF(this, 32);
        C0K4 c0k4A06 = C22475AmF.A06(C0RG.A0C, new C22475AmF(this, 29), 30);
        this.A0A = AbstractC22352AkD.A0C(new C22475AmF(c0k4A06, 31), c22475AmF, C29677DwW.A00(c0k4A06, null, 8), AbstractC93734aB.A1G(C23142Axt.class));
        this.A06 = AbstractC22354AkF.A0O();
        this.A07 = AbstractC22354AkF.A0B();
        this.A08 = new C52082Sn();
        this.A09 = new GoU(this, 1);
    }

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A1L(Bundle bundle) {
        C02M.A00(1148587928);
        C29054DmG.A04(this, null, AbstractC22355AkG.A0E(this), 25);
        C29054DmG.A04(this, null, AbstractC22355AkG.A0E(this), 27);
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        Parcelable.Creator creator;
        this.A01 = C18P.A0L(this);
        Bundle bundle2 = this.mArguments;
        this.A00 = bundle2 != null ? bundle2.getLong("user_flow_id", 0L) : 0L;
        AbstractC93744aC.A0O(this.A07).flowMarkPoint(this.A00, "3p_app_selector_impression");
        Bundle bundle3 = this.mArguments;
        this.A05 = bundle3 != null ? AbstractC165627oS.A1V(bundle3.getBoolean("is_group_thread", false) ? 1 : 0) : false;
        Bundle bundle4 = this.mArguments;
        ThreadSummary threadSummary = null;
        if (bundle4 != null) {
            Object objA0r = AbstractC22355AkG.A0r(ThreadSummary.class);
            if (!(objA0r instanceof Parcelable.Creator) || (creator = (Parcelable.Creator) objA0r) == null) {
                throw AbstractC22361AkM.A0i(ThreadSummary.class);
            }
            threadSummary = (ThreadSummary) AbstractC22358AkJ.A0I(bundle4, creator, ThreadSummary.class, "thread_summary");
        }
        this.A03 = threadSummary;
        this.A04 = AbstractC22361AkM.A0V(this);
    }

    @Override // p000X.C4AH
    public boolean Bqr() {
        return AbstractC22356AkH.A0S(this).A00();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1544276305);
        LithoView lithoViewA0Q = AbstractC22360AkL.A0Q(this);
        this.A02 = lithoViewA0Q;
        C0DX.A08(-54912163, iA02);
        return lithoViewA0Q;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(-1218845827);
        super.onDestroy();
        AbstractC93744aC.A0O(this.A07).flowEndSuccess(this.A00);
        C0DX.A08(2015522724, iA02);
    }
}
