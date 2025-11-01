package p000X;

import android.content.Context;
import android.content.pm.PackageManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.prefs.shared.FbSharedPreferences;
import java.text.SimpleDateFormat;
import java.util.Date;

/* renamed from: X.8br */
/* loaded from: classes5.dex */
public final class C179328br implements InterfaceC22171Agz {
    public int A00;
    public final long A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C28051Cd A08;
    public final C28051Cd A09;
    public final String A0A;
    public final FbUserSession A0B;
    public final C1Ae A0C;
    public final boolean A0D;

    public C179328br(C1Ae c1Ae) {
        this.A0C = c1Ae;
        InterfaceC76673fl interfaceC76673fl = c1Ae.A00.A00;
        this.A04 = C273318u.A03(interfaceC76673fl, 67683);
        this.A06 = C273518x.A00(3);
        this.A02 = C273318u.A03(interfaceC76673fl, 66026);
        this.A07 = C273518x.A00(66024);
        C28051Cd c28051Cd = C1DM.A4t;
        this.A08 = c28051Cd;
        C28051Cd c28051Cd2 = C1DM.A4u;
        this.A09 = c28051Cd2;
        this.A03 = C273518x.A00(65663);
        C271918d c271918d = new C271918d(interfaceC76673fl, 65552);
        FbUserSession fbUserSession = C19p.A07;
        this.A0B = C1BN.A06((InterfaceC90234Iy) c271918d.get());
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        C1DO c1do = C1DO.A0A;
        this.A01 = ((MobileConfigUnsafeContext) interfaceC90164IoA08).AxU(c1do, 36602913887558086L);
        this.A00 = ((FbSharedPreferences) this.A03.A00.get()).Atr(c28051Cd, 0);
        String strBGH = ((FbSharedPreferences) this.A03.A00.get()).BGH(c28051Cd2);
        this.A0A = strBGH == null ? "14/08/2023" : strBGH;
        this.A05 = C273518x.A00(16469);
        this.A0D = ((MobileConfigUnsafeContext) C1CO.A08()).AcD(c1do, 36321438910924390L);
    }

    @Override // p000X.InterfaceC22171Agz
    public C1GB ALE(C0X0 c0x0, FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC187048r6 interfaceC187048r6, InterfaceC141096ir interfaceC141096ir, C181488gO c181488gO) {
        C24750yX.A0G(c41681s6, 0);
        C18Q.A0J(1, fbUserSession, c181488gO, interfaceC187048r6, c0x0);
        if (D8m(fbUserSession, c181488gO)) {
            C5w7 c5w7 = (C5w7) C273418w.A0D(this.A07);
            Message message = c181488gO.A03;
            C24750yX.A0B(message);
            c5w7.A0I((Context) C273418w.A0D(this.A02), EnumC125845w6.A0X, message, null);
        }
        String str = new SimpleDateFormat("MM/dd/yyyy", ((C1D3) C273418w.A0D(this.A05)).A04()).format(new Date());
        if (!C24750yX.areEqual(str, this.A0A)) {
            this.A00++;
            C0M4 c0m4 = this.A03.A00;
            C48c c48cA0U = C18P.A0U(c0m4);
            c48cA0U.Ck8(this.A08, this.A00);
            c48cA0U.commit();
            C48c c48cA0U2 = C18P.A0U(c0m4);
            c48cA0U2.CkF(this.A09, str);
            c48cA0U2.commit();
        }
        MigColorScheme migColorSchemeA0m = AbstractC93734aB.A0m(interfaceC187048r6);
        String strA0P = c41681s6.A0P(2132023232);
        boolean z = c181488gO.A0a;
        return new C25071Bq0(fbUserSession, C29V.A07, C29T.A05, new C21248AEd(5, c41681s6, c181488gO, fbUserSession, this), migColorSchemeA0m, strA0P, AYP.A00, z);
    }

    @Override // p000X.InterfaceC22171Agz
    public void BgH(FbUserSession fbUserSession, C181488gO c181488gO) {
    }

    @Override // p000X.InterfaceC22171Agz
    public boolean D8m(FbUserSession fbUserSession, C181488gO c181488gO) {
        C24750yX.A0G(c181488gO, 1);
        if (c181488gO.A04.A02("threads_xma_nux_eligibility") && (!this.A0D || this.A00 <= this.A01)) {
            PackageManager packageManager = ((Context) C273418w.A0D(this.A02)).getPackageManager();
            C273418w.A0G(this.A04);
            if (!C111455Kn.A05(packageManager, "com.instagram.barcelona")) {
                return true;
            }
        }
        return false;
    }
}
