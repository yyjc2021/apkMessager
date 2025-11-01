package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.messaging.model.messages.ReactionMetaData;

/* renamed from: X.8lI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C184068lI extends AbstractC64162vT {

    @Comparable(type = 13)
    public ReactionMetaData A00;

    @Comparable(type = 13)
    public C184088lK A01;

    @Comparable(type = 13)
    public C184078lJ A02;

    @Override // p000X.AbstractC64162vT
    public void A02(C52122Sr c52122Sr) {
        Object obj;
        C1287464t c1287464t;
        Object[] objArr = c52122Sr.A01;
        int i = c52122Sr.A00;
        if (i != Integer.MIN_VALUE) {
            if (i == 0) {
                c1287464t = new C1287464t();
                c1287464t.A00 = this.A00;
                c1287464t.A00 = objArr[0];
            } else {
                if (i != 1) {
                    return;
                }
                c1287464t = new C1287464t();
                c1287464t.A00 = this.A00;
                C184028lE c184028lE = (C184028lE) objArr[0];
                synchronized (C203279kV.class) {
                    c1287464t.A00 = null;
                    if (c184028lE != null) {
                        c184028lE.A00.CF6();
                    }
                }
            }
            obj = c1287464t.A00;
        } else {
            obj = objArr[0];
        }
        this.A00 = (ReactionMetaData) obj;
    }
}
