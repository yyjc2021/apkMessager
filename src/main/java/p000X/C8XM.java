package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.8XM, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8XM implements InterfaceC22208Ahj {
    public final InterfaceC187048r6 A00;

    public C8XM(InterfaceC187048r6 interfaceC187048r6) {
        C24750yX.A0G(interfaceC187048r6, 1);
        this.A00 = interfaceC187048r6;
    }

    @Override // p000X.InterfaceC22208Ahj
    public int B8j(Context context) {
        return this.A00.B0P().BCP();
    }

    @Override // p000X.InterfaceC22208Ahj
    public int B8n(Context context, Integer num, boolean z) {
        InterfaceC187048r6 interfaceC187048r6 = this.A00;
        EnumC84603wV enumC84603wV = EnumC84603wV.A02;
        Integer num2 = C0RG.A01;
        Integer num3 = C0RG.A00;
        int iAcT = interfaceC187048r6.AcT(enumC84603wV, num2, num3);
        if (!z) {
            return interfaceC187048r6.BJE() == iAcT ? interfaceC187048r6.AcT(enumC84603wV, num3, num3) : iAcT;
        }
        int iAjM = interfaceC187048r6.BIk().A08;
        if (iAjM == 0) {
            iAjM = interfaceC187048r6.B0P().AjM();
        }
        return AbstractC43351vP.A06(iAjM, 77);
    }

    @Override // p000X.InterfaceC22208Ahj
    public int B8o(Context context) {
        return this.A00.B0P().BHB();
    }

    @Override // p000X.InterfaceC22208Ahj
    public int B8p(Context context, FbUserSession fbUserSession, Integer num, boolean z) {
        InterfaceC187048r6 interfaceC187048r6 = this.A00;
        int iAjM = interfaceC187048r6.BIk().A08;
        if (iAjM == 0) {
            iAjM = interfaceC187048r6.B0P().AjM();
        }
        return !z ? interfaceC187048r6.B0P().BCT() : AbstractC43351vP.A05(1291845632, iAjM);
    }
}
