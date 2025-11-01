package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.Arrays;
import kotlin.jvm.functions.Function1;

/* renamed from: X.2JG */
/* loaded from: classes2.dex */
public final class C2JG {
    public final int A00;
    public final C1GB A01;
    public final C4BP A02;
    public final C2JH A03;
    public final Object A04;
    public final boolean A05;
    public final C20T A06;
    public final String A07;
    public final boolean A08;
    public final boolean A09;

    public C2JG(C1GB c1gb, C4BP c4bp, C20T c20t, Object obj, String str, int i, boolean z, boolean z2, boolean z3) {
        this.A06 = c20t;
        this.A02 = c4bp;
        this.A00 = i;
        this.A07 = str;
        this.A05 = z;
        this.A01 = c1gb;
        this.A09 = z2;
        this.A08 = z3;
        this.A04 = obj;
        C2JH c2jh = new C2JH(c20t.A00, str, i);
        c2jh.A00 = new C2r6(this, 22);
        this.A03 = c2jh;
    }

    /* JADX WARN: Code restructure failed: missing block: B:92:0x008b, code lost:
    
        if (r0 == null) goto L75;
     */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00() {
        C2IG c2ig;
        if (this.A09) {
            C2JH c2jh = this.A03;
            C24750yX.A0G(c2jh, 0);
            C20U c20u = C81873r0.A04;
            Object objA00 = c20u.A00();
            if (objA00 == null) {
                objA00 = new C81873r0();
                c20u.A01(objA00);
            }
            C81873r0 c81873r0 = (C81873r0) objA00;
            int i = c81873r0.A00;
            if (i != Integer.MIN_VALUE) {
                boolean z = i != c2jh.A02;
                if (AnonymousClass050.defaultInstance.A08 == C0RG.A01) {
                    if (z) {
                        throw AnonymousClass001.A0P(AbstractC10760Rg.A0C(c2jh.A02, i, "State can only be read in the same tree where it was created. State tree: ", ", Current tree: "));
                    }
                } else if (z) {
                    AbstractC82113rT.A00(C1HA.A02, "StateReadTracking:ReadFromDifferentTree", new C22403Al3(0, c81873r0, c2jh), c2jh.A02);
                }
                C2JQ c2jq = c81873r0.A01;
                if (c2jq != null) {
                    c2jq.A0C(c2jh);
                }
                C20T c20t = this.A06;
                int i2 = c2jh.A02;
                int i3 = c20t.A00;
                if (i2 != i3) {
                    throw AnonymousClass001.A0L(AbstractC10760Rg.A0g("State tree (id=", ") does not match StateProvider tree (id=", ')', i2, i3));
                }
                C20H c20h = (C20H) c20t.A02.A00();
                if (c20h == null) {
                    boolean zA01 = AbstractC42311tU.A01();
                    C4BC c4bc = c20t.A01;
                    C20H c20hBLf = zA01 ? c4bc.BLf() : c4bc.AfE();
                    if (c20hBLf != null) {
                        c2ig = (C2IG) (this.A05 ? c20hBLf.A03 : c20hBLf.A04).A07.get(c2jh.A03);
                    }
                } else {
                    c2ig = (C2IG) (this.A05 ? c20h.A03 : c20h.A04).A07.get(c2jh.A03);
                    if (c2ig == null) {
                        throw AnonymousClass001.A0O();
                    }
                }
                AbstractC64162vT abstractC64162vT = c2ig.A01;
                if (abstractC64162vT instanceof C2JD) {
                    return ((C2JF) ((C2JD) abstractC64162vT).A00.get(c2jh.A01)).A00;
                }
                throw C18N.A0k();
            }
        }
        return this.A04;
    }

    public final void A01() {
        A03(Boolean.TRUE);
    }

    public final void A02() {
        A03(Boolean.FALSE);
    }

    public final void A03(Object obj) {
        String simpleName;
        C4BP c4bp = this.A02;
        C2JH c2jh = this.A03;
        boolean z = this.A05;
        if (c4bp.ADg(c2jh, obj, z)) {
            return;
        }
        C5UD c5ud = new C5UD(this, obj);
        C1GB c1gb = this.A01;
        if (c1gb == null || (simpleName = c1gb.getSimpleName()) == null) {
            simpleName = "hook";
        }
        c4bp.DIA(c5ud, c2jh, simpleName, z);
    }

    @NeverInline
    public final void A04(Object obj) {
        String simpleName;
        C4BP c4bp = this.A02;
        C2JH c2jh = this.A03;
        boolean z = this.A05;
        if (c4bp.ADg(c2jh, obj, z)) {
            return;
        }
        C5UD c5ud = new C5UD(this, obj);
        C1GB c1gb = this.A01;
        if (c1gb == null || (simpleName = c1gb.getSimpleName()) == null) {
            simpleName = "hook";
        }
        c4bp.DIB(c5ud, c2jh, simpleName, z);
    }

    @NeverInline
    public final void A05(Function1 function1) {
        String simpleName;
        C24750yX.A0G(function1, 0);
        C4BP c4bp = this.A02;
        C2JH c2jh = this.A03;
        boolean z = this.A05;
        if (c4bp.ADh(c2jh, function1, z)) {
            return;
        }
        C1289665t c1289665t = new C1289665t(this, function1);
        C1GB c1gb = this.A01;
        if (c1gb == null || (simpleName = c1gb.getSimpleName()) == null) {
            simpleName = "hook";
        }
        c4bp.DIA(c1289665t, c2jh, simpleName, z);
    }

    @NeverInline
    public final void A06(Function1 function1) {
        String simpleName;
        C4BP c4bp = this.A02;
        C2JH c2jh = this.A03;
        boolean z = this.A05;
        if (c4bp.ADh(c2jh, function1, z)) {
            return;
        }
        C1289665t c1289665t = new C1289665t(this, function1);
        C1GB c1gb = this.A01;
        if (c1gb == null || (simpleName = c1gb.getSimpleName()) == null) {
            simpleName = "hook";
        }
        c4bp.DIB(c1289665t, c2jh, simpleName, z);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2JG) {
                C2JG c2jg = (C2JG) obj;
                if (C24750yX.areEqual(this.A07, c2jg.A07) && this.A00 == c2jg.A00) {
                    if (this.A08) {
                        if (this.A03.A02 == c2jg.A03.A02) {
                        }
                    } else if (C24750yX.areEqual(this.A04, c2jg.A04)) {
                        return true;
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A07, Integer.valueOf(this.A00), this.A08 ? Integer.valueOf(this.A03.A02) : this.A04});
    }
}
