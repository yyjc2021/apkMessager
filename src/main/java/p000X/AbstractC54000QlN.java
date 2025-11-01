package p000X;

import androidx.media3.common.util.Util;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.QlN */
/* loaded from: classes10.dex */
public abstract class AbstractC54000QlN {
    public final long A00;
    public final long A01;
    public final long A02;
    public final C132756Mc A03;
    public final C53607QRo A04;
    public final List A05;
    public final List A06;
    public final List A07;
    public final List A08;

    public AbstractC54000QlN(C132756Mc c132756Mc, AbstractC52556PpP abstractC52556PpP, List list, List list2, List list3, List list4, long j) {
        C53607QRo c53607QRo;
        AbstractC116205dI.A05(AbstractC165607oQ.A1b(list));
        this.A02 = j;
        this.A05 = list;
        this.A03 = c132756Mc;
        this.A07 = list2 == null ? Collections.emptyList() : Collections.unmodifiableList(list2);
        this.A06 = list3;
        this.A08 = list4;
        if (abstractC52556PpP instanceof PMB) {
            PMB pmb = (PMB) abstractC52556PpP;
            C52773Pt9 c52773Pt9 = pmb.A01;
            if (c52773Pt9 != null) {
                C132756Mc c132756Mc2 = this.A03;
                c53607QRo = new C53607QRo(c52773Pt9.A00(c132756Mc2.A0Y, c132756Mc2.A05, 0L, 0L), 0L, -1L);
            } else {
                c53607QRo = ((AbstractC52556PpP) pmb).A02;
            }
        } else {
            c53607QRo = abstractC52556PpP.A02;
        }
        this.A04 = c53607QRo;
        this.A01 = Util.A0D(abstractC52556PpP.A00, abstractC52556PpP.A01);
        this.A00 = abstractC52556PpP instanceof PMD ? ((PMD) abstractC52556PpP).A03 : 0L;
    }

    public static C132756Mc A00(List list, int i) {
        return ((AbstractC54000QlN) list.get(i)).A03;
    }

    public static InterfaceC56096Rvl A01(List list) {
        return ((AbstractC54000QlN) list.get(0)).A03();
    }

    public static AbstractC54000QlN A02(C132756Mc c132756Mc, AbstractC52556PpP abstractC52556PpP, String str, List list, List list2, List list3, List list4, long j) {
        if (abstractC52556PpP instanceof PME) {
            return new PM8(c132756Mc, (PME) abstractC52556PpP, str, null, null, list, list2, list3, list4, j, -1L);
        }
        if (!(abstractC52556PpP instanceof PMD)) {
            throw AnonymousClass001.A0L("segmentBase must be of type SingleSegmentBase or MultiSegmentBase");
        }
        PMD pmd = (PMD) abstractC52556PpP;
        PM9 pm9 = new PM9(c132756Mc, pmd, list, list2, list3, list4, j);
        pm9.A00 = pmd;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return pm9;
    }

    public InterfaceC56096Rvl A03() {
        return this instanceof PM8 ? ((PM8) this).A04 : (PM9) this;
    }

    public C53607QRo A04() {
        if (this instanceof PM8) {
            return ((PM8) this).A02;
        }
        return null;
    }

    public String A05() {
        if (this instanceof PM8) {
            return ((PM8) this).A05;
        }
        PM9 pm9 = (PM9) this;
        if (pm9 instanceof PM6) {
            return ((PM6) pm9).A00;
        }
        return null;
    }

    public String A06() {
        if (this instanceof PM8) {
            return ((PM8) this).A06;
        }
        return null;
    }

    public String A07() {
        if (this instanceof PM8) {
            return ((PM8) this).A07;
        }
        return null;
    }

    public String A08() {
        return ((C52825Pu4) C18N.A0p(this.A05)).A03;
    }

    public List A09(long j) {
        if (!(this instanceof PM8)) {
            PMD pmd = ((PM9) this).A00;
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            long j2 = j;
            for (C52873Put c52873Put : pmd.A07) {
                long j3 = c52873Put.A04;
                if (j2 != j3 && j3 > j) {
                    AbstractC36437HSs.A1X(Long.valueOf(j2), Long.valueOf(j3), arrayListA0t);
                }
                j2 = j3 + (c52873Put.A03 * c52873Put.A02);
            }
            if (!arrayListA0t.isEmpty()) {
                return arrayListA0t;
            }
        }
        return null;
    }

    public boolean A0A() {
        if (this instanceof PM8) {
            return false;
        }
        PMD pmd = ((PM9) this).A00;
        return (pmd instanceof PMB) && ((PMB) pmd).A00 != null;
    }
}
