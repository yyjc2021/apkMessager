package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import dalvik.annotation.optimization.NeverInline;
import java.util.Collections;
import java.util.List;

/* renamed from: X.Arg */
/* loaded from: classes6.dex */
public final class C22789Arg extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A00;

    @Comparable(type = 6)
    @Prop(optional = true, resType = EnumC680238d.NONE, varArg = "child")
    public List A01;

    public C22789Arg() {
        super("SpacedColumn");
        this.A01 = Collections.emptyList();
    }

    @NeverInline
    public static C22790Arh A05(C41681s6 c41681s6) {
        C22789Arg c22789Arg = new C22789Arg();
        C22790Arh c22790Arh = new C22790Arh(c22789Arg, c41681s6, 0, 0);
        c22790Arh.A01 = c22789Arg;
        c22790Arh.A00 = c41681s6;
        return c22790Arh;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        List list = this.A01;
        int i = this.A00;
        C24750yX.A0G(c41681s6, 0);
        if (list == null || list.isEmpty()) {
            return null;
        }
        C26u c26uA00 = C26D.A00(c41681s6);
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            C1GB c1gb = (C1GB) list.get(i2);
            if (i2 != 0) {
                C2GO c2goA00 = C2GL.A00(c41681s6);
                c2goA00.A2P(c1gb);
                c2goA00.A1y(AnonymousClass277.TOP, i);
                c26uA00.A2O(c2goA00);
            } else {
                c26uA00.A2P(c1gb);
            }
        }
        return c26uA00.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{Integer.valueOf(this.A00), this.A01};
    }
}
