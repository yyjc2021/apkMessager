package p000X;

import kotlin.jvm.functions.Function2;

/* renamed from: X.6hs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final /* synthetic */ class C140576hs extends C0L1 implements Function2 {
    public static final C140576hs A00 = new C140576hs();

    public C140576hs() {
        super(2, C170737y6.class, "setCorners", "setCorners(Lcom/facebook/messaging/threadview/message/util/common/Corners;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        C170737y6 c170737y6 = (C170737y6) obj;
        C1290065y c1290065y = (C1290065y) obj2;
        C24750yX.A0G(c170737y6, 0);
        if (!C24750yX.areEqual(c1290065y, c170737y6.A00)) {
            c170737y6.A00 = c1290065y;
            c170737y6.invalidateSelf();
        }
        return C0Es.A00;
    }
}
