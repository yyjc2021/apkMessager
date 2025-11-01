package p000X;

import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.6Qh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C133826Qh implements C67T {
    public static final C133826Qh A00 = new C133826Qh();

    @Override // p000X.C67T
    public /* bridge */ /* synthetic */ AbstractC187598s8 A4p(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC21890AcA interfaceC21890AcA, Capabilities capabilities, C6D4 c6d4, int i, int i2) {
        Integer numB9x;
        C24750yX.A0G(interfaceC165077nI, 1);
        Long lB9w = interfaceC165077nI.B9w(i);
        Integer numBAD = interfaceC165077nI.BAD(i);
        if (numBAD == null || numBAD.intValue() != 1 || (numB9x = interfaceC165077nI.B9x(i)) == null || numB9x.intValue() != 4 || lB9w == null || !C6DK.A02(interfaceC165077nI, i)) {
            return null;
        }
        C6FP c6fp = new C6FP();
        c6fp.A05(lB9w.toString());
        return c6fp;
    }
}
