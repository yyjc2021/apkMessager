package p000X;

import android.text.Layout;
import android.text.TextUtils;
import androidx.compose.p002ui.unit.Constraints;
import java.util.ArrayList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TMJ {
    public final float A00;
    public final float A01;
    public final int A02;
    public final C58744Tbv A03;
    public final List A04;
    public final List A05;
    public final boolean A06;
    public final int A07;

    public TMJ(C58744Tbv c58744Tbv, int i, int i2, long j) {
        boolean z;
        this.A03 = c58744Tbv;
        this.A07 = i;
        if (Constraints.A03(j) != 0 || Constraints.A02(j) != 0) {
            throw AnonymousClass001.A0L("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.");
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        List list = c58744Tbv.A01;
        int size = list.size();
        int i3 = 0;
        int i4 = 0;
        float f = 0.0f;
        while (i3 < size) {
            Sl7 sl7 = (Sl7) list.get(i3);
            UA9 ua9 = sl7.A02;
            int iA01 = Constraints.A01(j);
            boolean zA05 = Constraints.A05(j);
            int iA00 = Constraints.A00(j);
            if (zA05 && (iA00 = iA00 - AbstractC56225RyY.A04(f)) < 0) {
                iA00 = 0;
            }
            long jA05 = TVn.A05(0, iA01, 0, iA00);
            int i5 = this.A07 - i4;
            C24750yX.A0K(ua9, "null cannot be cast to non-null type androidx.compose.ui.text.platform.AndroidParagraphIntrinsics");
            C58743Tbu c58743Tbu = new C58743Tbu((C58745Tbw) ua9, i5, i2, jA05);
            float fArN = f + c58743Tbu.ArN();
            TSM tsm = c58743Tbu.A01;
            int i6 = i4 + tsm.A04;
            int i7 = sl7.A01;
            int i8 = sl7.A00;
            C57323SlM c57323SlM = new C57323SlM();
            c57323SlM.A06 = c58743Tbu;
            c57323SlM.A04 = i7;
            c57323SlM.A02 = i8;
            c57323SlM.A05 = i4;
            c57323SlM.A03 = i6;
            c57323SlM.A01 = f;
            c57323SlM.A00 = fArN;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0t.add(c57323SlM);
            if (!tsm.A0C) {
                if (i6 == this.A07) {
                    List list2 = this.A03.A01;
                    C24750yX.A0G(list2, 0);
                    if (i3 != AnonymousClass001.A05(list2)) {
                    }
                }
                i3++;
                i4 = i6;
                f = fArN;
            }
            i4 = i6;
            f = fArN;
            z = true;
            break;
        }
        z = false;
        this.A00 = f;
        this.A02 = i4;
        this.A06 = z;
        this.A04 = arrayListA0t;
        this.A01 = Constraints.A01(j);
        ArrayList arrayListA0m = AbstractC56224RyX.A0m(arrayListA0t);
        int size2 = arrayListA0t.size();
        for (int i9 = 0; i9 < size2; i9++) {
            C57323SlM c57323SlM2 = (C57323SlM) arrayListA0t.get(i9);
            List list3 = ((C58743Tbu) c57323SlM2.A06).A04;
            ArrayList arrayListA0r = C18O.A0r(list3);
            int size3 = list3.size();
            for (int i10 = 0; i10 < size3; i10++) {
                TNO tno = (TNO) list3.get(i10);
                arrayListA0r.add(tno != null ? tno.A02(AbstractC56225RyY.A0O(0.0f, c57323SlM2.A01)) : null);
            }
            AbstractC11850Vz.A05(arrayListA0r, arrayListA0m);
        }
        if (arrayListA0m.size() < this.A03.A02.size()) {
            int size4 = this.A03.A02.size() - arrayListA0m.size();
            ArrayList arrayListA0u = AnonymousClass001.A0u(size4);
            for (int i11 = 0; i11 < size4; i11++) {
                arrayListA0u.add(null);
            }
            arrayListA0m = AbstractC12100Xa.A0e(arrayListA0u, arrayListA0m);
        }
        this.A05 = arrayListA0m;
    }

    public static final void A00(TMJ tmj, int i) {
        if (i < 0 || i >= tmj.A02) {
            throw AnonymousClass001.A0L(AbstractC10760Rg.A0g("lineIndex(", ") is out of bounds [0, ", ')', i, tmj.A02));
        }
    }

    public final int A01(int i) {
        A00(this, i);
        List list = this.A04;
        C57323SlM c57323SlM = (C57323SlM) list.get(AbstractC57419Smx.A00(list, i));
        InterfaceC60095U7p interfaceC60095U7p = c57323SlM.A06;
        int i2 = i - c57323SlM.A05;
        TSM tsm = ((C58743Tbu) interfaceC60095U7p).A01;
        Layout layout = tsm.A08;
        C37047Hhg c37047Hhg = AbstractC41547JjP.A01;
        return ((layout.getEllipsisCount(i2) <= 0 || tsm.A0A != TextUtils.TruncateAt.END) ? layout.getLineEnd(i2) : AbstractC56225RyY.A0H(layout)) + c57323SlM.A04;
    }
}
