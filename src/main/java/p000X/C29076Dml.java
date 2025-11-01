package p000X;

import kotlin.jvm.functions.Function2;

/* renamed from: X.Dml, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final /* synthetic */ class C29076Dml extends C0L1 implements Function2 {
    public static final C29076Dml A00 = new C29076Dml();

    public C29076Dml() {
        super(2, C23020AvZ.class, "setShadowDy", "setShadowDy(F)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        C23020AvZ c23020AvZ = (C23020AvZ) obj;
        float fA01 = AbstractC22360AkL.A01(obj2, c23020AvZ);
        if (fA01 != c23020AvZ.A02) {
            c23020AvZ.A02 = fA01;
            c23020AvZ.A08 = true;
            c23020AvZ.invalidateSelf();
        }
        return C0Es.A00;
    }
}
