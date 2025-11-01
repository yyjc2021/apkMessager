package p000X;

import kotlin.jvm.functions.Function2;

/* renamed from: X.Dmk, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final /* synthetic */ class C29075Dmk extends C0L1 implements Function2 {
    public static final C29075Dmk A00 = new C29075Dmk();

    public C29075Dmk() {
        super(2, C23020AvZ.class, "setShadowDx", "setShadowDx(F)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        C23020AvZ c23020AvZ = (C23020AvZ) obj;
        float fA01 = AbstractC22360AkL.A01(obj2, c23020AvZ);
        if (fA01 != c23020AvZ.A01) {
            c23020AvZ.A01 = fA01;
            c23020AvZ.A08 = true;
            c23020AvZ.invalidateSelf();
        }
        return C0Es.A00;
    }
}
