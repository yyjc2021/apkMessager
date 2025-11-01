package p000X;

import kotlin.jvm.functions.Function2;

/* renamed from: X.Dmm, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final /* synthetic */ class C29077Dmm extends C0L1 implements Function2 {
    public static final C29077Dmm A00 = new C29077Dmm();

    public C29077Dmm() {
        super(2, C23020AvZ.class, "setShadowStartColor", "setShadowStartColor(I)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        C23020AvZ c23020AvZ = (C23020AvZ) obj;
        int iA06 = AbstractC22360AkL.A06(obj2, c23020AvZ);
        if (c23020AvZ.A07 != iA06) {
            c23020AvZ.A07 = iA06;
            c23020AvZ.A08 = true;
            c23020AvZ.invalidateSelf();
        }
        return C0Es.A00;
    }
}
