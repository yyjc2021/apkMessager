package p000X;

import android.view.View;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.google.common.collect.ImmutableList;

/* renamed from: X.ISz, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38633ISz extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C40334JAd A00;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableList A01;

    public C38633ISz() {
        super("FB4ACustomPivotLinksImplComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0M(C41681s6 c41681s6, int i, int i2) {
        C38702IVr c38702IVr = (C38702IVr) AbstractC165617oR.A0K(c41681s6);
        C40334JAd c40334JAd = this.A00;
        ImmutableList immutableList = this.A01;
        C37541Hsa c37541Hsa = c38702IVr.A00;
        C18O.A1P(c40334JAd, 3, c37541Hsa);
        C2Sd c2SdA05 = C2SV.A05(c41681s6);
        AbstractC22352AkD.A1I(c41681s6);
        IXM ixm = new IXM();
        ixm.A01 = c40334JAd;
        if (immutableList != null) {
            if (ixm.A02.isEmpty()) {
                ixm.A02 = immutableList;
            } else {
                ixm.A02.addAll(immutableList);
            }
        }
        ixm.A00 = View.MeasureSpec.getSize(i);
        c2SdA05.A2W(ixm);
        C2SW c2sw = new C2SW();
        c2sw.A01 = 0;
        c2sw.A08 = false;
        c2sw.A02 = Integer.MIN_VALUE;
        c2SdA05.A2Y(c2sw.ACS());
        c2SdA05.A2Q(c37541Hsa);
        c2SdA05.A0a(36.0f);
        return c2SdA05.A2N();
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C38702IVr();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C24750yX.A0G(c41681s6, 0);
        float fA02 = AbstractC41930Jrv.A02(EnumC40031Iyv.A0v, c41681s6);
        float fA022 = AbstractC41930Jrv.A02(EnumC40031Iyv.A0A, c41681s6);
        C37541Hsa c37541Hsa = new C37541Hsa();
        c37541Hsa.A01 = fA02;
        c37541Hsa.A00 = fA022;
        ((C38702IVr) abstractC64162vT).A00 = c37541Hsa;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public boolean canMeasure() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, null, this.A01, null};
    }
}
