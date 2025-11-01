package p000X;

import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.67f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1292867f implements C67T {
    public static final C1292867f A00 = new C1292867f();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C67T
    public /* bridge */ /* synthetic */ AbstractC187598s8 A4p(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC21890AcA interfaceC21890AcA, Capabilities capabilities, C6D4 c6d4, int i, int i2) {
        String string;
        if (c6dj == 0) {
            return null;
        }
        ECS ecs = (ECS) c6dj;
        if (ecs.mResultSet.getCount() <= 0 || c6dj.AZp(0) != 7 || !C24750yX.areEqual(ecs.mResultSet.getNullableBoolean(0, 181), true) || (string = ecs.mResultSet.getString(0, 183)) == null || string.length() == 0) {
            return null;
        }
        C131206Fh c131206Fh = new C131206Fh();
        String strA16 = AbstractC93734aB.A16(ecs, 0, 183);
        if (strA16 == null) {
            throw C18N.A0j();
        }
        c131206Fh.A00 = strA16;
        return c131206Fh;
    }
}
