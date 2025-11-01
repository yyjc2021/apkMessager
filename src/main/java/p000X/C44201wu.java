package p000X;

import android.view.View;

/* renamed from: X.1wu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C44201wu {
    public int A00;
    public int A01;
    public AbstractC44221ww A02;
    public boolean A03;
    public boolean A04;

    public C44201wu() {
        A00();
    }

    public void A00() {
        this.A01 = -1;
        this.A00 = Integer.MIN_VALUE;
        this.A03 = false;
        this.A04 = false;
    }

    public void A01(View view, int i) {
        int iA0B;
        boolean z = this.A03;
        AbstractC44221ww abstractC44221ww = this.A02;
        if (z) {
            int iA08 = abstractC44221ww.A08(view);
            AbstractC44221ww abstractC44221ww2 = this.A02;
            iA0B = iA08 + (Integer.MIN_VALUE == abstractC44221ww2.A00 ? 0 : abstractC44221ww2.A07() - abstractC44221ww2.A00);
        } else {
            iA0B = abstractC44221ww.A0B(view);
        }
        this.A00 = iA0B;
        this.A01 = i;
    }

    public void A02(View view, int i) {
        int iA07;
        int iMin;
        AbstractC44221ww abstractC44221ww = this.A02;
        if (Integer.MIN_VALUE == abstractC44221ww.A00 || (iA07 = abstractC44221ww.A07() - abstractC44221ww.A00) >= 0) {
            A01(view, i);
            return;
        }
        this.A01 = i;
        boolean z = this.A03;
        AbstractC44221ww abstractC44221ww2 = this.A02;
        if (z) {
            int iA03 = (abstractC44221ww2.A03() - iA07) - this.A02.A08(view);
            this.A00 = this.A02.A03() - iA03;
            if (iA03 <= 0) {
                return;
            }
            int iA09 = this.A00 - this.A02.A09(view);
            int iA06 = this.A02.A06();
            int iMin2 = iA09 - (iA06 + Math.min(this.A02.A0B(view) - iA06, 0));
            if (iMin2 >= 0) {
                return;
            } else {
                iMin = this.A00 + Math.min(iA03, -iMin2);
            }
        } else {
            int iA0B = abstractC44221ww2.A0B(view);
            int iA062 = iA0B - this.A02.A06();
            this.A00 = iA0B;
            if (iA062 <= 0) {
                return;
            }
            int iA032 = (this.A02.A03() - Math.min(0, (this.A02.A03() - iA07) - this.A02.A08(view))) - (iA0B + this.A02.A09(view));
            if (iA032 >= 0) {
                return;
            } else {
                iMin = this.A00 - Math.min(iA062, -iA032);
            }
        }
        this.A00 = iMin;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AnchorInfo{mPosition=");
        sbA0k.append(this.A01);
        sbA0k.append(", mCoordinate=");
        sbA0k.append(this.A00);
        sbA0k.append(", mLayoutFromEnd=");
        sbA0k.append(this.A03);
        sbA0k.append(", mValid=");
        sbA0k.append(this.A04);
        return AnonymousClass001.A0f(sbA0k);
    }
}
