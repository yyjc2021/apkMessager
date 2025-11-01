package p000X;

import java.util.ArrayList;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TGU {
    public static final TGU A01;
    public static final TGU A02;
    public static final TGU A03;
    public int A00;

    static {
        TGU tgu = new TGU();
        tgu.A00 = 0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A02 = tgu;
        TGU tgu2 = new TGU();
        tgu2.A00 = 1;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A03 = tgu2;
        TGU tgu3 = new TGU();
        tgu3.A00 = 2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A01 = tgu3;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof TGU) && this.A00 == ((TGU) obj).A00);
    }

    public int hashCode() {
        return this.A00;
    }

    public String toString() {
        int i = this.A00;
        if (i == 0) {
            return "TextDecoration.None";
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        if ((A03.A00 & i) != 0) {
            arrayListA0t.add("Underline");
        }
        if ((i & A01.A00) != 0) {
            arrayListA0t.add("LineThrough");
        }
        int size = arrayListA0t.size();
        StringBuilder sbA0k = AnonymousClass001.A0k();
        if (size == 1) {
            sbA0k.append("TextDecoration.");
            sbA0k.append((String) arrayListA0t.get(0));
        } else {
            sbA0k.append("TextDecoration[");
            sbA0k.append(AbstractC57432SnB.A00(", ", arrayListA0t));
            sbA0k.append(']');
        }
        return sbA0k.toString();
    }
}
