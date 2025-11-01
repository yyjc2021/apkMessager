package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.Collections;
import java.util.List;

/* renamed from: X.2GI */
/* loaded from: classes2.dex */
public final class C2GI extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A00;

    @Comparable(type = 6)
    @Prop(optional = true, resType = EnumC680238d.NONE, varArg = "child")
    public List A01;

    public C2GI() {
        super("SpacedRow");
        this.A01 = Collections.emptyList();
    }

    public static C2GK A05(C41681s6 c41681s6) {
        C2GI c2gi = new C2GI();
        C2GK c2gk = new C2GK(c2gi, c41681s6, 0, 0);
        c2gk.A01 = c2gi;
        c2gk.A00 = c41681s6;
        return c2gk;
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
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A2R(C28u.CENTER);
        int i3 = 0;
        for (Object obj : list) {
            i2++;
            if (i3 < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            C1GB c1gb = (C1GB) obj;
            if (i3 == 0) {
                anonymousClass273A01.A2P(c1gb);
            } else {
                C2GO c2goA00 = C2GL.A00(c41681s6);
                c2goA00.A2P(c1gb);
                c2goA00.A1y(AnonymousClass277.START, i);
                anonymousClass273A01.A2O(c2goA00);
            }
            i3 = i2;
        }
        return anonymousClass273A01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{Integer.valueOf(this.A00), this.A01};
    }
}
