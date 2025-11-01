package p000X;

import com.facebook.proxygen.TraceFieldType;

/* renamed from: X.69I, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C69I implements C68G {
    public static final C69I A00 = new C69I();
    public static final InterfaceC21907AcR A01 = C69J.A00;

    @Override // p000X.C68G
    public InterfaceC21907AcR Auz() {
        return A01;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C68G
    public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
        Integer numBPX;
        Object objBPU;
        if (c6dj != 0) {
            ECS ecs = (ECS) c6dj;
            if (ecs.mResultSet.getCount() != 0 && c6dj.AZp(0) == 7 && (((numBPX = c6dj.BPX()) != null || (numBPX = ecs.mResultSet.getNullableInteger(0, 37)) != null || ((objBPU = c6dj.BPU()) != null && (numBPX = AbstractC93744aC.A0X(TraceFieldType.ContentType, ((AbstractC187648sH) objBPU).A00)) != null)) && numBPX.intValue() == 2000)) {
                return C159627e7.A00;
            }
        }
        return null;
    }

    @Override // p000X.C68G
    public Integer BAX() {
        return null;
    }
}
