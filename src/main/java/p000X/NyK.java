package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.inject.FbInjector;
import java.util.Locale;

/* loaded from: classes9.dex */
public final class NyK implements InterfaceC50539OXn {
    public final C61612qq A01;
    public final C4G1 A02;
    public final InterfaceC50466OUd A03;
    public final C32171Yi A04;
    public final C02S A07 = AbstractC44812L6r.A0N();
    public final Context A00 = FbInjector.A00();
    public final C5J9 A08 = (C5J9) C272118f.A01(49267);
    public final FbNetworkManager A06 = (FbNetworkManager) C272118f.A01(65824);
    public final C5JA A05 = (C5JA) C272118f.A01(49268);

    public NyK() {
        C32141Yf c32141Yf = (C32141Yf) C272118f.A01(16639);
        C32151Yg c32151Yg = (C32151Yg) C272118f.A01(16640);
        this.A01 = (C61612qq) AbstractC272018e.A05(16930);
        AbstractC93764aE.A0i();
        EnumC32161Yh enumC32161Yh = EnumC32161Yh.NNA;
        this.A04 = c32141Yf.A00(enumC32161Yh);
        this.A02 = c32151Yg.A00(enumC32161Yh);
        this.A03 = new L8U(this, 1);
    }

    public static Intent A00(NyK nyK, Integer num) {
        String str;
        Intent intentA08 = AnonymousClass001.A08("com.nokia.pushnotifications.intent.REGISTER");
        if (C0RG.A01.equals(num)) {
            intentA08 = AnonymousClass001.A08("com.nokia.pushnotifications.intent.UNREGISTER");
        }
        C072409y c072409y = new C072409y();
        c072409y.A0D = true;
        intentA08.putExtra("app", c072409y.A02(nyK.A00, 0, 0));
        C02S c02s = nyK.A07;
        C02P c02p = C02P.A0Q;
        C02P c02p2 = c02s.A02;
        if (!c02p.equals(c02p2)) {
            str = C02P.A0D.equals(c02p2) ? "fb-app-aol" : "fb-messenger-aol";
            intentA08.setPackage(AbstractC76793hO.A00(423));
            return intentA08;
        }
        intentA08.putExtra("sender", str);
        intentA08.setPackage(AbstractC76793hO.A00(423));
        return intentA08;
    }

    public void A01(FbUserSession fbUserSession, boolean z) {
        Integer num;
        String str;
        C32171Yi c32171Yi = this.A04;
        if (AbstractC29281Ij.A0A(c32171Yi.A04())) {
            num = C0RG.A0C;
        } else {
            num = this.A01.A05(FbInjector.A00(), this.A02, EnumC32161Yh.NNA, c32171Yi).A03(604800L, 172800L) > 0 ? C0RG.A01 : C0RG.A00;
        }
        int iIntValue = num.intValue();
        switch (iIntValue) {
            case 0:
                str = "CURRENT";
                break;
            case 1:
                str = "EXPIRED";
                break;
            default:
                str = "NONE";
                break;
        }
        this.A08.A01(EnumC110885Ia.A0F.toString(), str, c32171Yi.A04());
        if (iIntValue != 0) {
            if (iIntValue != 1 || this.A06.A0R()) {
                Cm4(fbUserSession);
                return;
            }
            return;
        }
        C5JA c5ja = this.A05;
        EnumC32161Yh enumC32161Yh = EnumC32161Yh.NNA;
        InterfaceC50466OUd interfaceC50466OUd = this.A03;
        if (z) {
            c5ja.A09(fbUserSession, interfaceC50466OUd, enumC32161Yh);
        } else {
            c5ja.A08(fbUserSession, interfaceC50466OUd, enumC32161Yh);
        }
    }

    @Override // p000X.InterfaceC50539OXn
    public InterfaceC50466OUd AdO() {
        return this.A03;
    }

    @Override // p000X.InterfaceC50539OXn
    public EnumC32161Yh BDM() {
        return EnumC32161Yh.NNA;
    }

    @Override // p000X.InterfaceC50539OXn
    public void Cm4(FbUserSession fbUserSession) {
        C5JF c5jfA05 = this.A01.A05(FbInjector.A00(), this.A02, EnumC32161Yh.NNA, this.A04);
        c5jfA05.A08("ATTEMPT", null);
        c5jfA05.A06();
        try {
            if (this.A00.startService(A00(this, C0RG.A00)) == null) {
                c5jfA05.A08("MISSING_COMPONENT", null);
            }
        } catch (SecurityException e) {
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            c5jfA05.A08("FAILED", message.toLowerCase(Locale.US));
        }
    }
}
