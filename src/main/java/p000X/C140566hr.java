package p000X;

import kotlin.jvm.functions.Function2;

/* renamed from: X.6hr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final /* synthetic */ class C140566hr extends C0L1 implements Function2 {
    public static final C140566hr A00 = new C140566hr();

    public C140566hr() {
        super(2, C170627xu.class, "setCorners", "setCorners(Lcom/facebook/messaging/threadview/message/util/common/Corners;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        C170627xu c170627xu = (C170627xu) obj;
        C1290065y c1290065y = (C1290065y) obj2;
        C24750yX.A0G(c170627xu, 0);
        if (!C24750yX.areEqual(c1290065y, c170627xu.A00)) {
            c170627xu.A00 = c1290065y;
            C170627xu.A00(c170627xu);
            c170627xu.invalidateSelf();
        }
        return C0Es.A00;
    }
}
