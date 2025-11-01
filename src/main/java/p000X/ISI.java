package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.Collections;
import java.util.List;

/* loaded from: classes8.dex */
public final class ISI extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A00;

    @Comparable(type = 6)
    @Prop(optional = true, resType = EnumC680238d.NONE, varArg = "child")
    public List A01;

    public ISI() {
        super("SpacedRow");
        this.A01 = Collections.emptyList();
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        return AbstractC165637oT.A0W(c45111yW);
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        List list = this.A01;
        int i = this.A00;
        C24750yX.A0G(c41681s6, 0);
        if (list == null || list.isEmpty()) {
            return null;
        }
        int i2 = 0;
        AnonymousClass273 anonymousClass273A00 = AbstractC474926y.A00(c41681s6);
        anonymousClass273A00.A2U();
        int i3 = 0;
        for (Object obj : list) {
            i2++;
            if (i3 < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            C1GB c1gbA2N = (C1GB) obj;
            if (i3 != 0) {
                C2GO c2goA0e = AbstractC165607oQ.A0e(c1gbA2N, c41681s6);
                c2goA0e.A1y(AnonymousClass277.LEFT, i);
                c1gbA2N = c2goA0e.A2N();
            }
            anonymousClass273A00.A2P(c1gbA2N);
            i3 = i2;
        }
        return anonymousClass273A00.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{Integer.valueOf(this.A00), this.A01};
    }
}
