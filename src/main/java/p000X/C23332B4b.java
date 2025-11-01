package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.p104rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.B4b */
/* loaded from: classes6.dex */
public final class C23332B4b extends C62082rd {
    public static final String __redex_internal_original_name = "AiVoiceStatusBarFragment";
    public LithoView A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C2JA A06;
    public final C41803Jns A07;
    public final C0K4 A08;
    public final C0K4 A09;
    public final C273418w A0A;

    public C23332B4b() {
        Integer num = C0RG.A0C;
        this.A09 = C22392Aks.A00(num, this, 15);
        this.A08 = C22392Aks.A00(num, this, 14);
        this.A04 = AbstractC22354AkF.A0V(this);
        this.A03 = AbstractC22358AkJ.A0R(this.A08, 68393);
        this.A0A = AbstractC22358AkJ.A0R(this.A08, 66035);
        this.A02 = C273518x.A00(67782);
        this.A01 = AbstractC22354AkF.A0G();
        this.A06 = (C2JA) C272118f.A01(68515);
        this.A05 = AbstractC22358AkJ.A0R(this.A08, 82614);
        this.A07 = JHN.A00(AbstractC165617oR.A0i(this.A08.getValue()), null);
    }

    public static final C2ON A01(C23332B4b c23332B4b) {
        BRT brt;
        C2ON c2on;
        MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSessionA0i = AbstractC22360AkL.A0i(c23332B4b);
        return (metaAiRsysSdkRealTimeSessionA0i == null || (brt = metaAiRsysSdkRealTimeSessionA0i.A02) == null || (c2on = brt.A01) == null) ? C2ON.A0x : c2on;
    }

    public static final C43021uj A02(C23332B4b c23332B4b) {
        return (C43021uj) C273418w.A0D(c23332B4b.A0A);
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A03(C23332B4b c23332B4b) {
        String str;
        C0M4 c0m4A0I = AbstractC165607oQ.A0I(c23332B4b.A02);
        C0K4 c0k4 = c23332B4b.A08;
        String str2 = C18N.A1X(C1CO.A0A(c0k4.getValue()), 36323964352418843L) ? (String) A02(c23332B4b).A0S.getValue() : "";
        String str3 = (String) A02(c23332B4b).A0Z.getValue();
        if (str3 == null) {
            str3 = "0:00";
        }
        MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSessionA0i = AbstractC22360AkL.A0i(c23332B4b);
        if (metaAiRsysSdkRealTimeSessionA0i == null) {
            str = "";
        } else {
            C23894BPw c23894BPw = (C23894BPw) ((C27333Csr) metaAiRsysSdkRealTimeSessionA0i.A0H.getValue()).A03.getValue();
            if (c23894BPw == null || (str = c23894BPw.A01) == null) {
                C23894BPw c23894BPw2 = (C23894BPw) ((C27333Csr) metaAiRsysSdkRealTimeSessionA0i.A0H.getValue()).A02.getValue();
                if (c23894BPw2 != null) {
                    str = c23894BPw2.A01;
                    if (str == null) {
                    }
                }
                str = "";
            } else if (str == null) {
            }
        }
        boolean zA09 = ((C40501pk) c0m4A0I.get()).A09(AbstractC165607oQ.A0C(c0k4));
        boolean z = false;
        if (zA09 && C41889JrA.A0C.A0B.getValue() == EnumC39747IuG.A03) {
            z = true;
        }
        LithoView lithoView = c23332B4b.A00;
        if (lithoView != null) {
            FbUserSession fbUserSessionA0C = AbstractC165607oQ.A0C(c0k4);
            MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(c23332B4b.A04);
            boolean zA00 = ((C33151bO) C273418w.A0D(c23332B4b.A03)).A00();
            boolean zA04 = A04(c23332B4b);
            C22615AoZ c22615AoZA0w = AbstractC22352AkD.A0w(c23332B4b, 69);
            C22615AoZ c22615AoZA0w2 = AbstractC22352AkD.A0w(c23332B4b, 70);
            C22615AoZ c22615AoZA0w3 = AbstractC22352AkD.A0w(c23332B4b, 71);
            C22615AoZ c22615AoZA0w4 = AbstractC22352AkD.A0w(c23332B4b, 72);
            C29100Dn9 c29100Dn9 = new C29100Dn9(c23332B4b, z);
            C18P.A1I(fbUserSessionA0C, migColorSchemeA0o);
            C24750yX.A0G(str2, 6);
            C24841BmI c24841BmI = new C24841BmI();
            c24841BmI.A00 = fbUserSessionA0C;
            c24841BmI.A01 = migColorSchemeA0o;
            c24841BmI.A0A = zA00;
            c24841BmI.A0B = zA04;
            c24841BmI.A04 = str3;
            c24841BmI.A03 = str2;
            c24841BmI.A02 = str;
            c24841BmI.A05 = c22615AoZA0w;
            c24841BmI.A06 = c22615AoZA0w2;
            c24841BmI.A08 = c22615AoZA0w3;
            c24841BmI.A09 = c22615AoZA0w4;
            c24841BmI.A0C = zA09;
            c24841BmI.A0D = z;
            c24841BmI.A07 = c29100Dn9;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            lithoView.A11(c24841BmI);
        }
    }

    public static final boolean A04(C23332B4b c23332B4b) {
        MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSessionA0i = AbstractC22360AkL.A0i(c23332B4b);
        return metaAiRsysSdkRealTimeSessionA0i != null && AbstractC22359AkK.A1b(AbstractC22355AkG.A0h(metaAiRsysSdkRealTimeSessionA0i).A08);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1205742762);
        LithoView lithoViewA0N = AbstractC22364AkP.A0N(this);
        this.A00 = lithoViewA0N;
        C0DX.A08(-87963674, iA02);
        return lithoViewA0N;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        C22436Ala.A03(this, AbstractC22355AkG.A0E(this), 42);
    }
}
