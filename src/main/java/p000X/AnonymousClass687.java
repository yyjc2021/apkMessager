package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.687, reason: invalid class name */
/* loaded from: classes4.dex */
public final class AnonymousClass687 implements C67T {
    public static final AnonymousClass687 A00 = new AnonymousClass687();

    public C113905Vz A00(InterfaceC165077nI interfaceC165077nI, int i) {
        int length;
        int iA00;
        EnumC1283562n enumC1283562n;
        C24750yX.A0G(interfaceC165077nI, 1);
        String strBIV = interfaceC165077nI.BIV(i);
        if (strBIV != null && (length = strBIV.length()) != 0) {
            Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
            C24750yX.A0C(contextA00);
            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
            FbUserSession fbUserSession = C19p.A07;
            C1BN.A06(interfaceC90234Iy);
            int iAxI = (int) ((MobileConfigUnsafeContext) C1CO.A03()).AxI(72622884748592312L);
            if (length > iAxI) {
                strBIV = C0CQ.A02(strBIV, iAxI);
            }
            Integer numArr = interfaceC165077nI.Arr(i);
            int iIntValue = numArr != null ? numArr.intValue() : 0;
            if (C6DK.A02(interfaceC165077nI, i)) {
                C113905Vz c113905Vz = new C113905Vz();
                c113905Vz.A02 = strBIV;
                Integer numValueOf = Integer.valueOf(iIntValue);
                C6DU c6du = (C6DU) AbstractC272018e.A05(69088);
                if (numValueOf == null) {
                    iA00 = 0;
                } else {
                    int iIntValue2 = numValueOf.intValue();
                    if (iIntValue2 == 1) {
                        enumC1283562n = EnumC1283562n.A04;
                    } else if (iIntValue2 == 2) {
                        enumC1283562n = EnumC1283562n.A03;
                    } else {
                        if (iIntValue2 == 3) {
                            enumC1283562n = EnumC1283562n.A02;
                        }
                        iA00 = 0;
                    }
                    iA00 = c6du.A00(enumC1283562n);
                }
                c113905Vz.A00 = iA00;
                return c113905Vz;
            }
        }
        return null;
    }

    @Override // p000X.C67T
    public /* bridge */ /* synthetic */ AbstractC187598s8 A4p(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC21890AcA interfaceC21890AcA, Capabilities capabilities, C6D4 c6d4, int i, int i2) {
        return A00(interfaceC165077nI, i);
    }
}
