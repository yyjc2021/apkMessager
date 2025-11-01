package p000X;

/* renamed from: X.67w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1294567w implements InterfaceC163167k0 {
    public static final C1294567w A00 = new C1294567w();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC163167k0
    public /* bridge */ /* synthetic */ AbstractC187598s8 A4n(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, C6D4 c6d4, int i) {
        if (c6dj == 0) {
            return null;
        }
        ECS ecs = (ECS) c6dj;
        if (ecs.mResultSet.getCount() == 0 || c6dj.AZp(0) != 7 || C24750yX.areEqual(ecs.mResultSet.getNullableBoolean(0, 181), false)) {
            return null;
        }
        C131206Fh c131206Fh = new C131206Fh();
        String string = ecs.mResultSet.getString(0, 183);
        if (string == null) {
            string = "";
        }
        c131206Fh.A00 = string;
        return c131206Fh;
    }
}
