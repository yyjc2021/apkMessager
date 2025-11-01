package p000X;

import com.facebook.graphservice.interfaces.Summary;
import com.facebook.litho.annotations.Comparable;

/* loaded from: classes8.dex */
public final class IX5 extends AbstractC64162vT {

    @Comparable(type = 13)
    public Summary A00;

    @Comparable(type = 13)
    public EnumC36982HgW A01;

    @Comparable(type = 13)
    public EnumC46569MFw A02;

    @Comparable(type = 13)
    public JW4 A03;

    @Comparable(type = 13)
    public C36945Hfv A04;

    @Comparable(type = 13)
    public Object A05;

    @Comparable(type = 13)
    public Object A06;

    @Comparable(type = 13)
    public Throwable A07;

    @Override // p000X.AbstractC64162vT
    public void A02(C52122Sr c52122Sr) {
        Object[] objArr = c52122Sr.A01;
        if (c52122Sr.A00 == 0) {
            Object obj = this.A05;
            EnumC46569MFw enumC46569MFw = (EnumC46569MFw) AbstractC36435HSq.A1I(objArr);
            Object obj2 = objArr[1];
            EnumC36982HgW enumC36982HgW = (EnumC36982HgW) objArr[2];
            Summary summary = (Summary) objArr[3];
            Throwable th = (Throwable) objArr[4];
            if (obj2 != null) {
                obj = obj2;
            }
            this.A02 = enumC46569MFw;
            this.A06 = obj2;
            this.A05 = obj;
            this.A01 = enumC36982HgW;
            this.A00 = summary;
            this.A07 = th;
        }
    }
}
