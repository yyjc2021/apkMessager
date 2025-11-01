package p000X;

import com.facebook.proxygen.TraceFieldType;

/* renamed from: X.68b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1295068b implements C68G {
    public static final C1295068b A00 = new C1295068b();
    public static final InterfaceC21907AcR A01 = C1295168c.A00;

    @Override // p000X.C68G
    public InterfaceC21907AcR Auz() {
        return A01;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C68G
    public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
        Integer nullableInteger;
        Object objBPU;
        Object objBPU2;
        if (c6dj != 0) {
            ECS ecs = (ECS) c6dj;
            if (ecs.mResultSet.getCount() == 0 || c6dj.AZp(0) != 7 || (((nullableInteger = ecs.mResultSet.getNullableInteger(0, 37)) == null && ((objBPU2 = c6dj.BPU()) == null || (nullableInteger = AbstractC93744aC.A0X(TraceFieldType.ContentType, ((AbstractC187648sH) objBPU2).A00)) == null)) || (nullableInteger.intValue() == 3006 && ((objBPU = c6dj.BPU()) == null || (nullableInteger = Integer.valueOf(((AbstractC187648sH) objBPU).A00.optInt(TraceFieldType.ContentType))) == null)))) {
                return null;
            }
            return new C186228pe(nullableInteger.intValue(), 0);
        }
        return null;
    }

    @Override // p000X.C68G
    public Integer BAX() {
        return null;
    }
}
