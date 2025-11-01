package p000X;

import kotlin.jvm.functions.Function2;

/* renamed from: X.Dmn, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final /* synthetic */ class C29078Dmn extends C0L1 implements Function2 {
    public static final C29078Dmn A00 = new C29078Dmn();

    public C29078Dmn() {
        super(2, C23020AvZ.class, "setShadowEndColor", "setShadowEndColor(I)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        C23020AvZ c23020AvZ = (C23020AvZ) obj;
        int iA06 = AbstractC22360AkL.A06(obj2, c23020AvZ);
        if (c23020AvZ.A06 != iA06) {
            c23020AvZ.A06 = iA06;
            c23020AvZ.A08 = true;
            c23020AvZ.invalidateSelf();
        }
        return C0Es.A00;
    }
}
