package p000X;

import java.util.HashMap;
import java.util.Map;

/* renamed from: X.23j */
/* loaded from: classes2.dex */
public final class C466223j {
    public static final C466223j A04;
    public boolean A00;
    public final C0AF A01;
    public final C466223j A02;
    public final Map A03;

    static {
        C466223j c466223j = new C466223j(null);
        c466223j.A00 = true;
        A04 = c466223j;
    }

    public C466223j(C466223j c466223j) {
        this.A02 = c466223j;
        this.A01 = new C0AF(10);
        this.A03 = new HashMap();
    }

    public static final C2H3 A00(C466223j c466223j, int i) {
        C29G c29g = (C29G) AbstractC07690Bw.A00(c466223j.A01, i);
        if (c29g != null) {
            return c466223j.A03(c29g);
        }
        C466223j c466223j2 = c466223j.A02;
        if (c466223j2 != null) {
            return A00(c466223j2, i);
        }
        return null;
    }

    public static final C29G A01(C466223j c466223j, int i) {
        C29G c29g = (C29G) AbstractC07690Bw.A00(c466223j.A01, i);
        if (c29g != null) {
            return c29g;
        }
        C466223j c466223j2 = c466223j.A02;
        if (c466223j2 != null) {
            return A01(c466223j2, i);
        }
        return null;
    }

    public static final boolean A02(C466223j c466223j, int i) {
        C466223j c466223j2;
        return (c466223j.A01.A01(i) >= 0) || ((c466223j2 = c466223j.A02) != null && A02(c466223j2, i));
    }

    public final C2H3 A03(C29G c29g) {
        C2H3 c2h3 = (C2H3) this.A03.get(c29g);
        if (c2h3 != null) {
            return c2h3;
        }
        C466223j c466223j = this.A02;
        if (c466223j != null) {
            return c466223j.A03(c29g);
        }
        return null;
    }

    public final void A04(C1GB c1gb) {
        int i = c1gb.mId;
        if (this.A00) {
            throw AnonymousClass001.A0P("Cannot delete from a frozen cache");
        }
        C0AF c0af = this.A01;
        C29G c29g = (C29G) AbstractC07690Bw.A00(c0af, i);
        if (c29g != null) {
            this.A03.remove(c29g);
            c0af.A07(i);
            C466223j c466223j = this.A02;
            if (c466223j != null) {
                c466223j.A05(c29g);
            }
        }
    }

    public final void A05(C29G c29g) {
        this.A03.remove(c29g);
        C466223j c466223j = this.A02;
        if (c466223j != null) {
            c466223j.A05(c29g);
        }
    }

    public C466223j() {
        this(null);
    }
}
