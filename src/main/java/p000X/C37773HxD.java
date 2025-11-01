package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.businessintegrity.gdpr.consents.GDPRConsentsActivity;
import com.facebook.litho.LithoView;
import com.facebook.orca.R$style.C01942;
import java.util.BitSet;
import java.util.Collections;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.HxD */
/* loaded from: classes8.dex */
public final class C37773HxD extends C62082rd {
    public static final String __redex_internal_original_name = "GDPRConsentDetailFragment";
    public FbUserSession A01;
    public C58462jc A02;
    public C58462jc A03;
    public String A04;
    public final C0M4 A08 = C271918d.A00(115293);
    public final C0M4 A07 = new C27801Bb(this, 114764);
    public final C0M4 A06 = C271918d.A00(98563);
    public long A00 = -1;
    public boolean A05 = false;

    private C38677IUs A01(C124755u4 c124755u4, C41681s6 c41681s6, String str) {
        C38393IJq c38393IJqA05 = C38677IUs.A05(c41681s6);
        c38393IJqA05.A2P(c124755u4);
        c38393IJqA05.A29(str);
        this.A06.get();
        C1BN.A0A();
        if (C18N.A1X(C1CO.A08(), 36313772394421851L)) {
            c38393IJqA05.A0L();
        }
        return c38393IJqA05.A2N();
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A01 = AbstractC35491g3.A00(this, (InterfaceC90234Iy) AbstractC165617oR.A0l(this, 65552));
        Bundle bundleRequireArguments = requireArguments();
        if (bundleRequireArguments.containsKey("consent_nt_data")) {
            this.A03 = (C58462jc) NQ3.A02(bundleRequireArguments, "consent_nt_data");
        } else if (bundleRequireArguments.containsKey("checkup_nt_data")) {
            this.A02 = (C58462jc) NQ3.A02(bundleRequireArguments, "checkup_nt_data");
        }
    }

    public void A1X() {
        String strA0t;
        C58462jc c58462jc = this.A02;
        if (c58462jc == null && this.A03 == null) {
            return;
        }
        C58462jc c58462jc2 = this.A03;
        if (c58462jc2 != null) {
            strA0t = c58462jc2.A0t(2034962521);
        } else {
            AnonymousClass066.A00(c58462jc);
            strA0t = c58462jc.A0t(2034962521);
        }
        this.A08.get();
        AnonymousClass066.A00(this.A01);
        C41927Jrs.A01(strA0t, -1, -1L);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x01f5  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C1GB c1gbA2N;
        C2GO c2goA00;
        C118825ig c118825ig;
        int iA02 = C0DX.A02(-455198949);
        Context context = getContext();
        C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(context);
        LithoView lithoView = new LithoView(context);
        Bundle bundleRequireArguments = requireArguments();
        if (this.A03 != null) {
            IG8 ig8A05 = IUU.A05(c41681s6A0L);
            ig8A05.A00.A03 = AbstractC165627oS.A0U(A01(AbstractC36435HSq.A0r(this.A03, 2003265650), c41681s6A0L, "gdpr_consent_header"));
            ig8A05.A02.set(2);
            C124755u4 c124755u4A0r = AbstractC36435HSq.A0r(this.A03, -1230951122);
            C44121wm c44121wm = new C44121wm();
            c44121wm.A03 = new C44141wo(getContext(), 1, false, false);
            C44291x3 c44291x3A00 = c44121wm.A00(c41681s6A0L);
            c44291x3A00.A0Z(AbstractC22354AkF.A0d(A01(c124755u4A0r, c41681s6A0L, "gdpr_consent_content"), new C2Q5()), 0);
            c44291x3A00.A0Y(new KAI(this), true);
            C2GO c2goA002 = C2GL.A00(c41681s6A0L);
            c2goA002.A2P(new C52202Sz(c44291x3A00));
            c2goA002.A0K();
            c2goA002.A29("gdpr_consent_content");
            ig8A05.A00.A01 = c2goA002.A2N().makeShallowCopy();
            ig8A05.A02.set(0);
            ig8A05.A00.A02 = AbstractC165627oS.A0U(A01(AbstractC36435HSq.A0r(this.A03, 1917668900), c41681s6A0L, "gdpr_consent_footer"));
            BitSet bitSet = ig8A05.A02;
            bitSet.set(1);
            ig8A05.A00.A00 = new K40(this);
            AbstractC88894Cm.A03(bitSet, ig8A05.A03);
            ig8A05.A0D();
            lithoView.A10(ig8A05.A00);
            this.A06.get();
            C1BN.A0A();
            if (C18N.A1X(C1CO.A08(), 2342156781608050266L)) {
                lithoView.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserverOnPreDrawListenerC36989Hgd(1, this, lithoView, this));
            } else {
                Window window = requireActivity().getWindow();
                AnonymousClass066.A00(window);
                window.clearFlags(16);
            }
        } else {
            if (this.A02 != null) {
                IG8 ig8A052 = IUU.A05(c41681s6A0L);
                ig8A052.A00.A03 = AbstractC165627oS.A0U(A01(AbstractC36435HSq.A0r(this.A02, -1233357701), c41681s6A0L, "gdpr_checkup_header"));
                ig8A052.A02.set(2);
                C124755u4 c124755u4A0r2 = AbstractC36435HSq.A0r(this.A02, -1963741247);
                String strA0t = c124755u4A0r2.A0t(-538310583);
                FragmentActivity activity = getActivity();
                if (activity != null) {
                    C40978Ja8 c40978Ja8 = ((GDPRConsentsActivity) activity).A02;
                    C06D.A02(c40978Ja8);
                    Map map = ((C40206J4u) c40978Ja8.A05.get()).A03;
                    if (!map.containsKey(strA0t) || (c118825ig = (C118825ig) map.get(strA0t)) == null) {
                        C36705Hbs c36705Hbs = (C36705Hbs) this.A07.get();
                        FbUserSession fbUserSession = this.A01;
                        AnonymousClass066.A00(fbUserSession);
                        C118825ig c118825igA00 = c36705Hbs.A01(fbUserSession, __redex_internal_original_name).A00(c36705Hbs.A00);
                        Context context2 = getContext();
                        C38750IXn c38750IXn = new C38750IXn(context2, new LinearLayoutManager(context2), new C38752IXp());
                        c38750IXn.A01 = Collections.emptyList();
                        c38750IXn.A00 = c118825igA00;
                        AbstractC42032JuC.A02(c118825igA00).A02 = c38750IXn;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        AbstractC42003Jtb.A05(C41935Js1.A00(new C41623Jke(), c124755u4A0r2, c118825igA00), c118825igA00);
                        c2goA00 = C2GL.A00(c41681s6A0L);
                        c2goA00.A2P(new C52202Sz(c38750IXn));
                        c2goA00.A0K();
                    } else {
                        C44121wm c44121wm2 = new C44121wm();
                        c44121wm2.A03 = new C44141wo(getContext(), 1, false, false);
                        C44291x3 c44291x3A002 = c44121wm2.A00(c41681s6A0L);
                        II8 ii8A05 = IUY.A05(c41681s6A0L);
                        ii8A05.A01.A01 = c118825ig;
                        ii8A05.A02.set(0);
                        AbstractC88894Cm.A01(ii8A05.A02, ii8A05.A03);
                        ii8A05.A0D();
                        c44291x3A002.A0Z(AbstractC22354AkF.A0d(ii8A05.A01, new C2Q5()), 0);
                        c2goA00 = C2GL.A00(c41681s6A0L);
                        c2goA00.A2P(new C52202Sz(c44291x3A002));
                        c2goA00.A0K();
                        c2goA00.A29("gdpr_checkup_content");
                    }
                    ig8A052.A00.A01 = c2goA00.A2N().makeShallowCopy();
                    ig8A052.A02.set(0);
                    ig8A052.A00.A02 = AbstractC165627oS.A0U(A01(AbstractC36435HSq.A0r(this.A02, -1318954451), c41681s6A0L, "gdpr_checkup_footer"));
                    BitSet bitSet2 = ig8A052.A02;
                    bitSet2.set(1);
                    ig8A052.A00.A00 = new K41(this);
                    AbstractC88894Cm.A03(bitSet2, ig8A052.A03);
                    ig8A052.A0D();
                    c1gbA2N = ig8A052.A00;
                }
            } else if (bundleRequireArguments.containsKey("loading_error")) {
                C38380IJd c38380IJdA05 = IVF.A05(c41681s6A0L);
                c38380IJdA05.A2P(2132023194);
                IVF ivf = c38380IJdA05.A01;
                ivf.A01 = C01942._name_removed__res_0x7f1f047b;
                ivf.A02 = EnumC49622Gn.CENTER;
                ivf.A00 = 0;
                ivf.A04 = true;
                c1gbA2N = c38380IJdA05.A2N();
            } else {
                C1287364s c1287364sA05 = C1287264r.A05(c41681s6A0L);
                c1287364sA05.A0D();
                c1gbA2N = c1287364sA05.A01;
            }
            lithoView.A10(c1gbA2N);
        }
        C0DX.A08(-872885245, iA02);
        return lithoView;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (z) {
            return;
        }
        A1X();
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        view.setClickable(true);
        super.onViewCreated(view, bundle);
    }
}
