package p000X;

import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.683, reason: invalid class name */
/* loaded from: classes4.dex */
public final class AnonymousClass683 implements C67T {
    public static final AnonymousClass683 A00 = new AnonymousClass683();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C67T
    public /* bridge */ /* synthetic */ AbstractC187598s8 A4p(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC21890AcA interfaceC21890AcA, Capabilities capabilities, C6D4 c6d4, int i, int i2) {
        C24750yX.A0G(interfaceC165077nI, 1);
        if (!C6DK.A02(interfaceC165077nI, i) || c6dj == 0) {
            return null;
        }
        ECS ecs = (ECS) c6dj;
        if (C18N.A04(ecs) == 0 || c6dj.AZp(0) != 7) {
            return null;
        }
        String string = ecs.mResultSet.getString(0, 164);
        String strA0M = (string == null || string.length() == 0) ? "" : AbstractC10760Rg.A0M(string, ' ');
        C113905Vz c113905Vz = new C113905Vz();
        c113905Vz.A02 = AbstractC10760Rg.A0Z(strA0M, c6dj.AjB());
        return c113905Vz;
    }
}
