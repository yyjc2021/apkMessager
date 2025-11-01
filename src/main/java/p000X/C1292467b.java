package p000X;

import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.67b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1292467b implements C67T {
    public static final C1292467b A00 = new C1292467b();

    @Override // p000X.C67T
    public /* bridge */ /* synthetic */ AbstractC187598s8 A4p(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC21890AcA interfaceC21890AcA, Capabilities capabilities, C6D4 c6d4, int i, int i2) {
        C24750yX.A0G(interfaceC165077nI, 1);
        Integer numBIf = interfaceC165077nI.BIf(i);
        if (numBIf == null) {
            return null;
        }
        int iIntValue = numBIf.intValue();
        String strBIV = interfaceC165077nI.BIV(i);
        if (strBIV != null) {
            return C6DQ.A00(strBIV, iIntValue);
        }
        return null;
    }
}
