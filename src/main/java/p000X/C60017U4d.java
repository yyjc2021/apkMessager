package p000X;

import kotlin.jvm.functions.Function2;

/* renamed from: X.U4d, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C60017U4d extends C0RQ implements Function2 {
    public static final C60017U4d A00 = new C60017U4d();

    public C60017U4d() {
        super(2);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0012 A[PHI: r2
      0x0012: PHI (r2v2 java.lang.String) = (r2v0 java.lang.String), (r2v3 java.lang.String) binds: [B:7:0x000c, B:9:0x0010] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x000e A[PHI: r2
      0x000e: PHI (r2v3 java.lang.String) = (r2v0 java.lang.String), (r2v4 java.lang.String) binds: [B:7:0x000c, B:5:0x0008] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        String str;
        C0RO c0ro;
        TGV tgv = (TGV) obj;
        TGV tgv2 = (TGV) obj2;
        if (tgv == null || (str = tgv.A00) == null) {
            str = tgv2.A00;
            if (tgv != null) {
                c0ro = tgv.A01;
                if (c0ro == null) {
                    c0ro = tgv2.A01;
                }
            }
        }
        return new TGV(str, c0ro);
    }
}
