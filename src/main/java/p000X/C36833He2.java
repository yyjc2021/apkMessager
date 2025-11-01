package p000X;

import android.view.View;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.He2 */
/* loaded from: classes8.dex */
public final class C36833He2 extends C0VN implements InterfaceC11400Ue {
    public boolean A00;
    public final View A01;
    public final /* synthetic */ C36809Hdd A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C36833He2(View view, C36809Hdd c36809Hdd) {
        super(1);
        this.A02 = c36809Hdd;
        this.A01 = view;
    }

    private final void A00(C0A1 c0a1, List list) {
        int iMax;
        C36809Hdd c36809Hdd = this.A02;
        int iIntValue = c36809Hdd.A01.intValue();
        boolean z = true;
        if (iIntValue != 0 && iIntValue != 1) {
            z = false;
        }
        if (!z || (iMax = AbstractC36435HSq.A0o(c0a1, 8).A00) < 0) {
            iMax = 0;
        }
        C08290Eo c08290Eo = c0a1.A00;
        C0PO c0poA0C = c08290Eo.A0C(7);
        C24750yX.A0C(c0poA0C);
        int i = c0poA0C.A00;
        C24750yX.A0C(c08290Eo.A0C(144));
        int i2 = (!c36809Hdd.A03 || c36809Hdd.A04) ? 0 : c0poA0C.A03;
        boolean z2 = c36809Hdd.A02;
        if (z2) {
            if (c36809Hdd.A04) {
                iMax -= i;
                if (iMax < 0) {
                    iMax = 0;
                }
            } else {
                iMax = Math.max(iMax, i);
            }
        }
        if (C36809Hdd.A00()) {
            View view = this.A01;
            if (view.getPaddingBottom() != iMax || view.getPaddingTop() != i2 || view.getPaddingLeft() != 0 || view.getPaddingRight() != 0) {
                view.setPadding(0, i2, 0, iMax);
            }
        } else {
            View view2 = c36809Hdd.A00;
            if (view2 != null) {
                if (!z2 || c36809Hdd.A04) {
                    i = 0;
                }
                if (view2.getPaddingTop() != i2 || view2.getPaddingBottom() != i || view2.getPaddingLeft() != 0 || view2.getPaddingRight() != 0) {
                    view2.setPadding(0, i2, 0, i);
                }
                int i3 = c36809Hdd.A04 ? c0poA0C.A03 : 0;
                int i4 = iMax - i;
                View view3 = this.A01;
                if (view3.getPaddingBottom() != i4 || view3.getPaddingTop() != i3 || view3.getPaddingLeft() != 0 || view3.getPaddingRight() != 0) {
                    view3.setPadding(0, i3, 0, i4);
                }
            }
        }
        Iterator itA00 = C36838He7.A00(c36809Hdd.A06);
        while (itA00.hasNext()) {
            ((InterfaceC44565Kyl) itA00.next()).CMu(c0a1, list);
        }
    }

    @Override // p000X.C0VN
    public C0A1 A01(C0A1 c0a1, List list) {
        C24750yX.A0I(c0a1, list);
        A00(c0a1, list);
        return c0a1;
    }

    @Override // p000X.C0VN
    public void A02(C0VM c0vm, C0VV c0vv) {
        C24750yX.A0G(c0vm, 1);
        Iterator itA00 = C36838He7.A00(this.A02.A06);
        while (itA00.hasNext()) {
            ((InterfaceC44565Kyl) itA00.next()).CVm(c0vm, c0vv);
        }
    }

    @Override // p000X.C0VN
    public void A03(C0VV c0vv) {
        Iterator itA00 = C36838He7.A00(this.A02.A06);
        while (itA00.hasNext()) {
            ((InterfaceC44565Kyl) itA00.next()).C2r(c0vv);
        }
        this.A00 = false;
    }

    @Override // p000X.C0VN
    public void A04(C0VV c0vv) {
        this.A00 = true;
        Iterator itA00 = C36838He7.A00(this.A02.A06);
        while (itA00.hasNext()) {
            ((InterfaceC44565Kyl) itA00.next()).CLg(c0vv);
        }
    }

    @Override // p000X.InterfaceC11400Ue
    public C0A1 BpV(View view, C0A1 c0a1) {
        C24750yX.A0I(view, c0a1);
        C36809Hdd c36809Hdd = this.A02;
        c36809Hdd.A05.BpV(view, c0a1);
        if (!this.A00) {
            if (!C36809Hdd.A00()) {
                C0AH.A05(view, c0a1);
            }
            A00(c0a1, null);
        }
        if (c36809Hdd.A04 && C36809Hdd.A00()) {
            return C0AH.A05(view, c0a1);
        }
        C0A1 c0a12 = C0A1.A01;
        C24750yX.A0D(c0a12);
        return c0a12;
    }
}
