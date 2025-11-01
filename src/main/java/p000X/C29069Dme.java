package p000X;

import kotlin.jvm.functions.Function2;

/* renamed from: X.Dme, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final /* synthetic */ class C29069Dme extends C0L1 implements Function2 {
    public static final C29069Dme A00 = new C29069Dme();

    public C29069Dme() {
        super(2, C23018AvX.class, "setCornerRadius", "setCornerRadius(F)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        C23018AvX c23018AvX = (C23018AvX) obj;
        float fA01 = (int) (AbstractC22360AkL.A01(obj2, c23018AvX) + 0.5f);
        if (c23018AvX.A00 != fA01) {
            c23018AvX.A00 = fA01;
            c23018AvX.A02 = true;
            c23018AvX.invalidateSelf();
        }
        return C0Es.A00;
    }
}
