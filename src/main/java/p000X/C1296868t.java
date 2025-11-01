package p000X;

/* renamed from: X.68t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1296868t implements C68G {
    public static final C1296868t A00 = new C1296868t();
    public static final InterfaceC21907AcR A01 = C1296968u.A00;

    @Override // p000X.C68G
    public InterfaceC21907AcR Auz() {
        return A01;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0053  */
    @Override // p000X.C68G
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
        Float fValueOf;
        AbstractC187648sH abstractC187648sHA02;
        C24750yX.A0G(interfaceC163177k1, 5);
        C24750yX.A0G(c6d4, 6);
        if (c6dj == 0 || ((ECS) c6dj).mResultSet.getCount() == 0 || c6dj.AZp(0) != 4) {
            return null;
        }
        Object objB8s = interfaceC163177k1.B8s();
        if (objB8s == null || (abstractC187648sHA02 = ((AbstractC187648sH) objB8s).A02(C188578ui.class, "video")) == null) {
            fValueOf = null;
        } else {
            float fOptDouble = (float) abstractC187648sHA02.A00.optDouble("unified_upload_mos");
            fValueOf = Float.valueOf(fOptDouble);
            if (Float.isNaN(fOptDouble)) {
            }
        }
        Long l = c6d4.A0D;
        return new C140766iF(l != null ? l.toString() : null, fValueOf);
    }

    @Override // p000X.C68G
    public Integer BAX() {
        return null;
    }
}
