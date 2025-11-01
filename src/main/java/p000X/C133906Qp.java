package p000X;

import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.6Qp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C133906Qp implements C67T {
    public static final C133906Qp A01 = new C133906Qp();
    public static final C273418w A00 = C273518x.A00(65574);

    @Override // p000X.C67T
    public /* bridge */ /* synthetic */ AbstractC187598s8 A4p(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC21890AcA interfaceC21890AcA, Capabilities capabilities, C6D4 c6d4, int i, int i2) {
        Integer numBAD;
        C24750yX.A0G(interfaceC165077nI, 1);
        if (!C6DK.A02(interfaceC165077nI, i) || (numBAD = interfaceC165077nI.BAD(i)) == null || numBAD.intValue() != 1) {
            return null;
        }
        String strBIV = interfaceC165077nI.BIV(i);
        if (strBIV != null && strBIV.length() != 0) {
            return null;
        }
        C113905Vz c113905Vz = new C113905Vz();
        c113905Vz.A02 = AbstractC93744aC.A06(A00).getText(2132019516);
        return c113905Vz;
    }
}
