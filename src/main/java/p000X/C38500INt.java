package p000X;

import com.facebook.common.callercontext.CallerContext;
import java.util.ArrayList;
import redex.C$StoreFenceHelper;

/* renamed from: X.INt */
/* loaded from: classes8.dex */
public final class C38500INt extends C1H4 {
    public int A00;
    public int A01;
    public CallerContext A02;
    public InterfaceC44623Kzh A03;
    public C40711JPe A04;
    public JW1 A05;
    public Integer A06;
    public Integer A07;
    public Integer A08;
    public Integer A09;
    public Iterable A0A;
    public boolean A0B;

    /* JADX WARN: Removed duplicated region for block: B:97:0x00cf  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        EnumC39940IxN enumC39940IxN;
        EnumC39791Iuy enumC39791Iuy;
        boolean z;
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        I19 i19 = new I19(c41681s6A0N);
        Integer num = C0RG.A00;
        i19.A0A = num;
        i19.A05 = new C37934I1e();
        EnumC39791Iuy enumC39791Iuy2 = EnumC39791Iuy.A04;
        i19.A02 = enumC39791Iuy2;
        EnumC39866IwB enumC39866IwB = EnumC39866IwB.A02;
        i19.A04 = enumC39866IwB;
        int iA0E = AbstractC36436HSr.A0E(this.A07, 0);
        if (iA0E == 0) {
            enumC39940IxN = EnumC39940IxN.A02;
        } else if (iA0E == 1) {
            enumC39940IxN = EnumC39940IxN.A03;
        } else if (iA0E == 2) {
            enumC39940IxN = EnumC39940IxN.A04;
        } else if (iA0E == 3) {
            enumC39940IxN = EnumC39940IxN.A05;
        } else {
            if (iA0E != 4) {
                throw C18N.A16();
            }
            enumC39940IxN = EnumC39940IxN.A06;
        }
        i19.A03 = enumC39940IxN;
        i19.A0B = this.A0B;
        Iterable<C40128J1s> iterable = this.A0A;
        C24750yX.A0G(iterable, 1);
        ArrayList arrayListA1R = AnonymousClass177.A1R(iterable);
        for (C40128J1s c40128J1s : iterable) {
            I1Y i1y = new I1Y(c41681s6A0N);
            i1y.A0s(c40128J1s.A00);
            ((I18) i1y).A03 = null;
            i1y.A0G = false;
            i1y.A0E = false;
            C40125J1o c40125J1o = new C40125J1o();
            c40125J1o.A00 = i1y;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA1R.add(c40125J1o);
        }
        i19.A07 = C18N.A0d(arrayListA1R);
        int i = this.A00;
        i19.A0P(C18O.A1S(i), "faceCount must be non-negative");
        i19.A09 = Integer.valueOf(i);
        int i2 = this.A01;
        i19.A0P(C18O.A1S(i2), "totalFaces must be non-negative");
        i19.A00 = i2;
        int iA0E2 = AbstractC36436HSr.A0E(this.A08, 0);
        if (iA0E2 != 0) {
            if (iA0E2 != 1) {
                throw C18N.A16();
            }
            num = C0RG.A01;
        }
        i19.A0A = num;
        JW1 jw1 = this.A05;
        if (jw1 != null) {
            i19.A05 = jw1.A00();
        }
        int iA0E3 = AbstractC36436HSr.A0E(this.A06, 0);
        if (iA0E3 == 0) {
            enumC39791Iuy = enumC39791Iuy2;
        } else {
            if (iA0E3 != 1) {
                throw C18N.A16();
            }
            enumC39791Iuy = EnumC39791Iuy.A05;
        }
        i19.A02 = enumC39791Iuy;
        if (enumC39791Iuy != enumC39791Iuy2) {
            z = enumC39791Iuy == EnumC39791Iuy.A05;
        }
        i19.A0P(z, AnonymousClass001.A0Z(enumC39791Iuy, "FDSFacepile only supports Level3 and Level4 FDSHierarchyLevel. Unsupported level: ", AnonymousClass001.A0k()));
        int iA0E4 = AbstractC36436HSr.A0E(this.A09, 0);
        if (iA0E4 != 0) {
            if (iA0E4 != 1) {
                throw C18N.A16();
            }
            enumC39866IwB = EnumC39866IwB.A03;
        }
        i19.A04 = enumC39866IwB;
        C40711JPe c40711JPe = this.A04;
        i19.A06 = c40711JPe != null ? AbstractC165607oQ.A0b(c40711JPe.A01) : null;
        i19.A08 = c40711JPe != null ? c40711JPe.A00 : null;
        i19.A01 = new C41673JlX(((K69) this.A03).A00);
        i19.A0c(null);
        return i19.A0T(this.A02);
    }
}
