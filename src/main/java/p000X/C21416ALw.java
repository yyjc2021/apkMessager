package p000X;

/* renamed from: X.ALw, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21416ALw implements C68G {
    public static final C21416ALw A00 = new C21416ALw();
    public static final InterfaceC21907AcR A01 = AM4.A00;

    @Override // p000X.C68G
    public InterfaceC21907AcR Auz() {
        return A01;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0061  */
    @Override // p000X.C68G
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
        Integer nullableInteger;
        int iIntValue;
        if (c6dj == 0) {
            return null;
        }
        ECS ecs = (ECS) c6dj;
        if (C18N.A04(ecs) == 0 || c6dj.AZp(0) != 7 || (nullableInteger = ecs.mResultSet.getNullableInteger(0, 38)) == null || nullableInteger.intValue() != 14) {
            return null;
        }
        Long nullableLong = ecs.mResultSet.getNullableLong(0, 94);
        if (nullableLong != null) {
            long jLongValue = nullableLong.longValue();
            Integer numValueOf = Integer.valueOf(jLongValue > 2147483647L ? Integer.MAX_VALUE : jLongValue < -2147483648L ? Integer.MIN_VALUE : (int) jLongValue);
            iIntValue = numValueOf != null ? numValueOf.intValue() : 0;
        }
        return new C9IR(iIntValue, ecs.mResultSet.getString(0, 76));
    }

    @Override // p000X.C68G
    public Integer BAX() {
        return null;
    }
}
