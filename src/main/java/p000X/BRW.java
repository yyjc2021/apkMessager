package p000X;

import com.facebook.messaging.highlightstab.model.HighlightsFeedContent;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class BRW extends C0JW {
    public static final BRW A01;
    public List A00;

    static {
        C17700kr c17700kr = C17700kr.A00;
        C24750yX.A0G(c17700kr, 1);
        BRW brw = new BRW();
        brw.A00 = c17700kr;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A01 = brw;
    }

    public final HighlightsFeedContent A00() {
        Object next;
        Iterator it = this.A00.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                Long l = ((HighlightsFeedContent) next).A0K;
                long jLongValue = l != null ? l.longValue() : Long.MIN_VALUE;
                do {
                    Object next2 = it.next();
                    Long l2 = ((HighlightsFeedContent) next2).A0K;
                    long jLongValue2 = l2 != null ? l2.longValue() : Long.MIN_VALUE;
                    if (jLongValue < jLongValue2) {
                        next = next2;
                        jLongValue = jLongValue2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        return (HighlightsFeedContent) next;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof BRW) && C24750yX.areEqual(this.A00, ((BRW) obj).A00));
    }

    public int hashCode() {
        return C18N.A06(this.A00);
    }
}
