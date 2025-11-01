package p000X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.banner.BasicBannerNotificationView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$layout.C01932;
import com.google.common.base.Objects;

/* renamed from: X.1pM */
/* loaded from: classes2.dex */
public final class C40261pM extends C4LP {
    public Context A00;
    public Context A01;
    public FbUserSession A02;
    public BasicBannerNotificationView A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public C0M4 A07;
    public C0M4 A08;
    public C0M4 A09;
    public C0M4 A0A;
    public C0M4 A0B;
    public C0M4 A0C;
    public C4J9 A0D;
    public MigColorScheme A0E;
    public C1ZI A0F;
    public Integer A0G;
    public Integer A0H;
    public Integer A0I;
    public Integer A0J;
    public String A0K;

    public static void A00(FbUserSession fbUserSession, C40261pM c40261pM, Integer num) {
        Integer num2 = c40261pM.A0H;
        c40261pM.A0I = num2;
        c40261pM.A0H = num;
        if (num.equals(num2)) {
            return;
        }
        Object obj = C0RG.A0N;
        if (num2.equals(obj) && num.equals(C0RG.A0Y)) {
            return;
        }
        if (!(num2.equals(C0RG.A0Y) && num.equals(obj)) && C18N.A1X(C1CO.A08(), 36313287068490741L)) {
            A01(fbUserSession, c40261pM, false);
        }
    }

    public static void A01(final FbUserSession fbUserSession, final C40261pM c40261pM, final boolean z) {
        boolean z2;
        C0M4 c0m4;
        BasicBannerNotificationView basicBannerNotificationView;
        C79693n5 c79693n5AYV;
        if (c40261pM.A03 == null || c40261pM.A0H == C0RG.A00) {
            return;
        }
        boolean zBV9 = ((C4F2) c40261pM.A06.get()).BV9();
        Integer num = c40261pM.A0G;
        Integer num2 = C0RG.A01;
        if (num == num2 && C18N.A1X(C18N.A0N(c40261pM.A0B), 36313287068031985L)) {
            z2 = true;
            c0m4 = c40261pM.A08;
        } else {
            z2 = false;
            c0m4 = c40261pM.A0C;
        }
        InterfaceC76463fM interfaceC76463fM = (InterfaceC76463fM) c0m4.get();
        switch (c40261pM.A0H.intValue()) {
            case 1:
                basicBannerNotificationView = c40261pM.A03;
                c79693n5AYV = interfaceC76463fM.B26(c40261pM.A0E, zBV9);
                basicBannerNotificationView.A0F(c79693n5AYV);
                break;
            case 2:
                basicBannerNotificationView = c40261pM.A03;
                c79693n5AYV = interfaceC76463fM.Afv(c40261pM.A0E);
                basicBannerNotificationView.A0F(c79693n5AYV);
                break;
            case 3:
                basicBannerNotificationView = c40261pM.A03;
                c79693n5AYV = interfaceC76463fM.BOT(c40261pM.A0E);
                basicBannerNotificationView.A0F(c79693n5AYV);
                break;
            case 4:
                basicBannerNotificationView = c40261pM.A03;
                c79693n5AYV = interfaceC76463fM.Afx(c40261pM.A0E);
                basicBannerNotificationView.A0F(c79693n5AYV);
                break;
            case 5:
                basicBannerNotificationView = c40261pM.A03;
                c79693n5AYV = interfaceC76463fM.AYV(c40261pM.A0E);
                basicBannerNotificationView.A0F(c79693n5AYV);
                break;
            case 6:
                c40261pM.A03.A0F(interfaceC76463fM.Ae8(c40261pM.A0E));
                if (!z2) {
                    c40261pM.A03.A00 = new InterfaceC93264Ym() { // from class: X.3OB
                        @Override // p000X.InterfaceC93264Ym
                        public final void Br5() {
                            C40261pM c40261pM2 = c40261pM;
                            ((C472025r) c40261pM2.A05.get()).A09(fbUserSession, c40261pM2.A01);
                        }
                    };
                    break;
                }
                break;
        }
        c40261pM.A0J = c40261pM.A0H;
        if (c40261pM.A0G == num2) {
            StringBuilder sbA0o = AnonymousClass001.A0o(AbstractC120495m6.A00(c40261pM.A0I));
            sbA0o.append("->");
            sbA0o.append(AbstractC120495m6.A00(c40261pM.A0H));
            sbA0o.append("; show_reason=");
            A02(c40261pM, c40261pM.A0K, sbA0o);
        }
        final C1W8 c1w8 = (C1W8) c40261pM.A04.get();
        final String strA00 = AbstractC120485m5.A00(num);
        final String strA002 = AbstractC120495m6.A00(c40261pM.A0H);
        C24750yX.A0G(fbUserSession, 0);
        if (c1w8.A0E) {
            C273418w.A0E(c1w8.A08).execute(new Runnable() { // from class: X.3Zx
                public static final String __redex_internal_original_name = "ConnectionBannerLogger$logBannerViewRendered$1";

                @Override // java.lang.Runnable
                public final void run() {
                    C1W8 c1w82 = c1w8;
                    boolean z3 = z;
                    String str = strA00;
                    String str2 = strA002;
                    int iA00 = C1W8.A00(str);
                    BSh bShA01 = C1W8.A01(c1w82, iA00);
                    if (C1W8.A02(c1w82).isMarkerOn(729362838, iA00)) {
                        int i = bShA01.A01;
                        if (i == 0) {
                            C1W8.A02(c1w82).markerPoint(729362838, iA00, "display_on_screen");
                            C1W8.A02(c1w82).markerAnnotate(729362838, iA00, "displayed_on_screen_status", str2);
                            C1W8.A02(c1w82).markerAnnotate(729362838, iA00, "displayed_on_screen_is_new_banner", z3);
                        } else if (i <= 5) {
                            C1W8.A02(c1w82).markerAnnotate(729362838, iA00, AbstractC10760Rg.A0V("displayed_on_screen_status_", bShA01.A01), str2);
                        }
                        bShA01.A01++;
                    }
                }
            });
        }
    }

    public static void A02(C40261pM c40261pM, String str, StringBuilder sb) {
        sb.append(str);
        sb.append("; monitor_status=");
        C0M4 c0m4 = c40261pM.A06;
        sb.append(((C4F2) c0m4.get()).Ag3().name());
        sb.append("; was_connected=");
        sb.append(((C4F2) c0m4.get()).DLU());
        c40261pM.A0F.Bet("connectivity_banner", sb.toString());
    }

    @Override // p000X.C4LP, p000X.AnonymousClass482
    public String AYw() {
        return ((C472025r) this.A05.get()).A07(this.A02);
    }

    @Override // p000X.AnonymousClass482
    public View BNq(ViewGroup viewGroup) {
        this.A03 = (BasicBannerNotificationView) ((LayoutInflater) this.A09.get()).inflate(C01932._name_removed__res_0x7f1e00a0, viewGroup, false);
        A01(this.A02, this, true);
        ((C123635rw) this.A07.get()).A01(this.A0G, this.A0H);
        return this.A03;
    }

    @Override // p000X.C4LP, p000X.AnonymousClass482
    public void BwE(MigColorScheme migColorScheme) {
        FbUserSession fbUserSession = this.A02;
        if (Objects.equal(this.A0E, migColorScheme)) {
            return;
        }
        this.A0E = migColorScheme;
        if (this.A03 != null) {
            A01(fbUserSession, this, false);
        }
    }

    @Override // p000X.C4LP, p000X.AnonymousClass482
    public void onPause() {
        C0M4 c0m4 = this.A05;
        C472025r c472025r = (C472025r) c0m4.get();
        FbUserSession fbUserSession = this.A02;
        c472025r.A08(fbUserSession);
        ((C1W8) this.A04.get()).A04(fbUserSession, AbstractC120485m5.A00(this.A0G), "background", ((C472025r) c0m4.get()).A06(fbUserSession).name(), ((C472025r) c0m4.get()).A05(fbUserSession).name(), AbstractC120495m6.A00(this.A0J), "none", -1);
    }

    @Override // p000X.C4LP, p000X.AnonymousClass482
    public void onResume() throws Throwable {
        ((C472025r) this.A05.get()).A0A(this.A02, this.A0D, "on_resume");
    }
}
