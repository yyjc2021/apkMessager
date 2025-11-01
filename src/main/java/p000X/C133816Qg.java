package p000X;

import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.6Qg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C133816Qg implements C67T {
    public static final C133816Qg A00 = new C133816Qg();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C67T
    public /* bridge */ /* synthetic */ AbstractC187598s8 A4p(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC21890AcA interfaceC21890AcA, Capabilities capabilities, C6D4 c6d4, int i, int i2) {
        C24750yX.A0G(interfaceC165077nI, 1);
        Long lBFk = interfaceC165077nI.BFk(i);
        String strA0o = null;
        if (lBFk == null || !C6DK.A02(interfaceC165077nI, i)) {
            return null;
        }
        C6FP c6fp = new C6FP();
        c6fp.A05(lBFk.toString());
        if (c6dj != 0) {
            ECS ecs = (ECS) c6dj;
            if (C18N.A04(ecs) > 0) {
                strA0o = AbstractC93744aC.A0o(ecs, 0);
            }
        }
        c6fp.A02 = strA0o;
        return c6fp;
    }
}
