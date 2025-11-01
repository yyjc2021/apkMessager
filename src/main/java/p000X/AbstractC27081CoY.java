package p000X;

import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.CoY */
/* loaded from: classes6.dex */
public abstract class AbstractC27081CoY {
    public static final Set A01;
    public String A00;

    static {
        C3J c3j = C3J.A00;
        C3C c3c = C3C.A00;
        C3F c3f = C3F.A00;
        C3K c3k = new C3K();
        ((AbstractC27081CoY) c3k).A00 = "AwaitingConfirmation";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c3k.A00 = 1L;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C3H c3h = new C3H("ConfirmationRejected");
        c3h.A00 = 1L;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C3L c3l = new C3L();
        ((AbstractC27081CoY) c3l).A00 = "GeneratingCode";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c3l.A00 = 1L;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C3D c3d = C3D.A00;
        C3G c3g = new C3G("CodeGenerationCancelled");
        c3g.A00 = 1L;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C3M c3m = new C3M("", 0L, 1L);
        C3I c3i = new C3I("FlowSuccess");
        c3i.A00 = 1L;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A01 = AbstractC12100Xa.A0x(AbstractC16250gj.A1H(c3j, c3c, c3f, c3k, c3h, c3l, c3d, c3g, c3m, c3i, C3E.A00));
    }
}
