package p000X;

import kotlin.jvm.functions.Function2;

/* renamed from: X.Dmf, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final /* synthetic */ class C29070Dmf extends C0L1 implements Function2 {
    public static final C29070Dmf A00 = new C29070Dmf();

    public C29070Dmf() {
        super(2, C23020AvZ.class, "setShadowSize", "setShadowSize(F)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        C23020AvZ c23020AvZ = (C23020AvZ) obj;
        float fA01 = AbstractC22360AkL.A01(obj2, c23020AvZ);
        if (fA01 < 0.0f) {
            throw AnonymousClass001.A0L("invalid shadow size");
        }
        int i = (int) (fA01 + 0.5f);
        if (i % 2 == 1) {
            i--;
        }
        float f = i;
        if (c23020AvZ.A05 != f) {
            c23020AvZ.A05 = f;
            c23020AvZ.A08 = true;
            c23020AvZ.invalidateSelf();
        }
        return C0Es.A00;
    }
}
