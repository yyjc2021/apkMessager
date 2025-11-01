package p000X;

import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public interface HRQ {
    public static final C34817Gfr A00;
    public static final GGT A01 = GGT.A00;

    static {
        ImmutableList.m410of();
        ImmutableList immutableListM410of = ImmutableList.m410of();
        C2N6.A07(immutableListM410of, "sections");
        C34817Gfr c34817Gfr = new C34817Gfr();
        c34817Gfr.A01 = null;
        C2N6.A07(immutableListM410of, "sections");
        c34817Gfr.A00 = immutableListM410of;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A00 = c34817Gfr;
    }
}
