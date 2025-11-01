package p000X;

import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function3;

/* renamed from: X.2Fl */
/* loaded from: classes2.dex */
public final class C49352Fl extends C479229a {
    public boolean A00;

    public static final void A00(C45441zC c45441zC, C49412Fr c49412Fr, Object obj, C0K0 c0k0) {
        c49412Fr.A02(new HU1(c45441zC, obj, new C03G(), c0k0, c0k0), new Object[]{c45441zC});
    }

    @NeverInline
    public static final void A01(C45441zC c45441zC, C49412Fr c49412Fr, Function3 function3) {
        C27429Cuw c27429Cuw = c45441zC != null ? new C27429Cuw() : null;
        c49412Fr.A02(new E4C(0, c45441zC, new C03G(), c27429Cuw, function3, c27429Cuw), new Object[]{c45441zC});
    }

    public final long A02() {
        C41681s6 c41681s6 = this.A06;
        C20G c20g = c41681s6.A03.A00;
        if (c20g != null) {
            return c20g.A00(c41681s6.A0O(), 0);
        }
        throw AnonymousClass001.A0P("Attempt to use a released RenderStateContext");
    }
}
