package p000X;

import kotlin.jvm.functions.Function2;

/* renamed from: X.Dmo, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final /* synthetic */ class C29079Dmo extends C0L1 implements Function2 {
    public static final C29079Dmo A00 = new C29079Dmo();

    public C29079Dmo() {
        super(2, C23020AvZ.class, "setCornerRadius", "setCornerRadius(F)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        C23020AvZ c23020AvZ = (C23020AvZ) obj;
        float fA01 = (int) (AbstractC22360AkL.A01(obj2, c23020AvZ) + 0.5f);
        if (c23020AvZ.A00 != fA01) {
            c23020AvZ.A00 = fA01;
            c23020AvZ.A08 = true;
            c23020AvZ.invalidateSelf();
        }
        return C0Es.A00;
    }
}
