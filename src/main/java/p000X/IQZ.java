package p000X;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IQZ extends C1H4 {
    public C29X A00;
    public EnumC39904Iwn A01;
    public String A02;
    public List A03;
    public List A04;
    public Function0 A05;
    public Function0 A06;
    public Function1 A07;
    public Function3 A08;
    public C08Q A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public static final long A0F = Double.doubleToRawLongBits(102.0d);
    public static final long A0E = AbstractC22356AkH.A06();

    /* JADX WARN: Removed duplicated region for block: B:100:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0244 A[LOOP:3: B:135:0x0244->B:157:?, LOOP_START, PHI: r7
      0x0244: PHI (r7v1 int) = (r7v0 int), (r7v2 int) binds: [B:107:0x0185, B:157:?] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00a5  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        boolean z;
        boolean z2;
        C24750yX.A0G(c479229a, 0);
        EnumC39904Iwn enumC39904Iwn = this.A01;
        String str = this.A02;
        int iA00 = AbstractC22359AkK.A00(c479229a, new C43761Kkj(this, 1), new Object[]{enumC39904Iwn, str});
        EnumC39748IuH enumC39748IuH = (EnumC39748IuH) C2J4.A00(c479229a, new C43367KeF(iA00, 1, this), AnonymousClass001.A1Z(iA00));
        List list = this.A04;
        List list2 = ((C40331JAa) list.get(iA00)).A05;
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.FLEX_END;
        C29X c29x = this.A00;
        boolean z3 = this.A0B;
        C29X c29xA00 = AbstractC120875mq.A00(c29x, z3 ? 1.0f : 0.5f);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        if (this.A0A) {
            C29Y c29y = C29X.A02;
            long j = A0F;
            C29X c29xA002 = C61682qx.A00(AbstractC36438HSt.A0i(null, 0, j), C0RG.A0u, 0, j);
            long jA0P = AbstractC36437HSs.A0P();
            int i = 0;
            long jA04 = AbstractC165617oR.A04();
            C41681s6 c41681s62 = c2h4A0V.A00;
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            z = this.A0C;
            if (!z) {
            }
            if (z) {
            }
            if (this.A0D) {
            }
            if (!list2.isEmpty()) {
            }
            C2H4 c2h4 = c2h4A0V;
            c2h4.A00(new BtZ(C2H5.A0U(c41681s62, c2h4A0V2), c29xA002, null, null, null, 1, jA04, jA0P, false, true));
            if (!z3) {
            }
            return C2H5.A0O(c41681s6, c2h4, c29xA00, enumC49622Gn);
        }
        C29Y c29y2 = C29X.A02;
        C29X c29xA0i = AbstractC36438HSt.A0i(null, 0, A0E);
        long jA0P2 = AbstractC36437HSs.A0P();
        long jA042 = AbstractC165617oR.A04();
        C41681s6 c41681s63 = c2h4A0V.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                break;
            }
            C40331JAa c40331JAa = (C40331JAa) obj;
            boolean zA1P = AnonymousClass001.A1P(i2, AnonymousClass001.A05(list));
            EnumC39904Iwn enumC39904Iwn2 = c40331JAa.A02;
            String str2 = c40331JAa.A04;
            if (enumC39904Iwn == enumC39904Iwn2) {
                z2 = true;
                if (!C24750yX.areEqual(str, c40331JAa.A03)) {
                    z2 = false;
                }
            }
            long jA043 = AbstractC42038JuL.A04(c2h4A0V3, EnumC40024Iyo.A0O);
            C22563Ani c22563Ani = new C22563Ani(i2, 29, this, c40331JAa);
            C22563Ani c22563Ani2 = new C22563Ani(i2, 30, this, c40331JAa);
            C18O.A1L(enumC39904Iwn2, 2, str2);
            IQ8 iq8 = new IQ8();
            iq8.A00 = i2;
            iq8.A02 = enumC39904Iwn2;
            iq8.A03 = str2;
            iq8.A01 = jA043;
            iq8.A07 = z2;
            iq8.A04 = c22563Ani;
            iq8.A05 = c22563Ani2;
            iq8.A06 = zA1P;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2h4A0V3.A00(iq8);
            i2 = i3;
        }
        c2h4A0V.A00(new BtZ(C2H5.A0U(c41681s63, c2h4A0V3), c29xA0i, null, null, null, 1, jA042, jA0P2, false, true));
        C29Y c29y3 = C29X.A02;
        long j2 = A0F;
        C29X c29xA0022 = C61682qx.A00(AbstractC36438HSt.A0i(null, 0, j2), C0RG.A0u, 0, j2);
        long jA0P3 = AbstractC36437HSs.A0P();
        int i4 = 0;
        long jA044 = AbstractC165617oR.A04();
        C41681s6 c41681s622 = c2h4A0V.A00;
        C2H4 c2h4A0V22 = AbstractC165627oS.A0V(c41681s622);
        z = this.A0C;
        int iA02 = !z ? 1 : AbstractC36437HSs.A02(this.A0D ? 1 : 0);
        if (z) {
            EnumC40032Iyw enumC40032Iyw = EnumC40032Iyw.A1b;
            String strA08 = AbstractC480029j.A08(c2h4A0V22, 2132026520);
            Function0 function0 = this.A05;
            EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A3v;
            EnumC40033Iyx enumC40033Iyx2 = EnumC40033Iyx.A2Q;
            AbstractC22360AkL.A1Q(c29y3, function0);
            C38485INe c38485INe = new C38485INe();
            c38485INe.A02 = enumC40032Iyw;
            c38485INe.A05 = strA08;
            c38485INe.A00 = 0;
            c38485INe.A04 = enumC40033Iyx;
            c38485INe.A03 = enumC40033Iyx2;
            c38485INe.A07 = true;
            c38485INe.A01 = c29y3;
            c38485INe.A06 = function0;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2h4A0V22.A00(c38485INe);
        }
        if (this.A0D) {
            EnumC40032Iyw enumC40032Iyw2 = EnumC40032Iyw.A1d;
            String strA082 = AbstractC480029j.A08(c2h4A0V22, 2132026526);
            Function0 function02 = this.A06;
            EnumC40033Iyx enumC40033Iyx3 = EnumC40033Iyx.A3v;
            EnumC40033Iyx enumC40033Iyx4 = EnumC40033Iyx.A2Q;
            AbstractC22360AkL.A1Q(c29y3, function02);
            C38485INe c38485INe2 = new C38485INe();
            c38485INe2.A02 = enumC40032Iyw2;
            c38485INe2.A05 = strA082;
            c38485INe2.A00 = 1;
            c38485INe2.A04 = enumC40033Iyx3;
            c38485INe2.A03 = enumC40033Iyx4;
            c38485INe2.A07 = true;
            c38485INe2.A01 = c29y3;
            c38485INe2.A06 = function02;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2h4A0V22.A00(c38485INe2);
        }
        if (!list2.isEmpty()) {
            do {
                long jA08 = AbstractC22358AkJ.A08();
                long jDoubleToRawLongBits = Double.doubleToRawLongBits(80.0d);
                C38470IMp c38470IMp = new C38470IMp();
                c38470IMp.A00 = i4 + iA02;
                c38470IMp.A01 = 4;
                c38470IMp.A02 = jA08;
                c38470IMp.A03 = jDoubleToRawLongBits;
                c38470IMp.A04 = jDoubleToRawLongBits;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c2h4A0V22.A00(c38470IMp);
                i4++;
            } while (i4 < 4);
        } else if (enumC39748IuH == null) {
            c2h4A0V22.A00(AbstractC22352AkD.A0P());
        } else {
            int iOrdinal = enumC39748IuH.ordinal();
            if (iOrdinal == 0) {
                int i5 = 0;
                for (Object obj2 : list2) {
                    int i6 = i5 + 1;
                    if (i5 >= 0) {
                        C40341JAk c40341JAk = (C40341JAk) obj2;
                        int i7 = i5 + iA02;
                        int size = list2.size() + iA02;
                        long jA045 = AbstractC42038JuL.A04(c2h4A0V22, EnumC40024Iyo.A0T);
                        List list3 = this.A03;
                        boolean zContains = list3 != null ? list3.contains(c40341JAk) : false;
                        Function1 function1 = this.A07;
                        long j3 = IQ3.A0A;
                        C22691Apr c22691Apr = new C22691Apr(i5, 26, this);
                        C18O.A1P(c40341JAk, 1, function1);
                        IQ3 iq3 = new IQ3();
                        iq3.A03 = c40341JAk;
                        iq3.A00 = i7;
                        iq3.A01 = size;
                        iq3.A06 = zContains;
                        iq3.A02 = jA045;
                        iq3.A05 = c22691Apr;
                        iq3.A04 = function1;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c2h4A0V22.A00(iq3);
                        i5 = i6;
                    }
                }
            } else if (iOrdinal == 1) {
                int i8 = 0;
                for (Object obj3 : list2) {
                    int i9 = i8 + 1;
                    if (i8 >= 0) {
                        C40341JAk c40341JAk2 = (C40341JAk) obj3;
                        long j4 = C38552IPt.A06;
                        int i10 = i8 + iA02;
                        int size2 = list2.size() + iA02;
                        List list4 = this.A03;
                        boolean zContains2 = list4 != null ? list4.contains(c40341JAk2) : false;
                        C22691Apr c22691Apr2 = new C22691Apr(i8, 27, this);
                        Function1 function12 = this.A07;
                        C18O.A1O(c40341JAk2, 1, function12);
                        C38552IPt c38552IPt = new C38552IPt();
                        c38552IPt.A02 = c40341JAk2;
                        c38552IPt.A00 = i10;
                        c38552IPt.A01 = size2;
                        c38552IPt.A05 = zContains2;
                        c38552IPt.A04 = c22691Apr2;
                        c38552IPt.A03 = function12;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c2h4A0V22.A00(c38552IPt);
                        i8 = i9;
                    }
                }
            }
        }
        C2H4 c2h42 = c2h4A0V;
        c2h42.A00(new BtZ(C2H5.A0U(c41681s622, c2h4A0V22), c29xA0022, null, null, null, 1, jA044, jA0P3, false, true));
        if (!z3) {
            c2h42 = c2h4A0V;
            c2h42.A00(C2H5.A0Q(c41681s622, AbstractC22360AkL.A0W(AbstractC22361AkM.A0L(AbstractC22363AkO.A0Q(null, C0RG.A00, 100.0f, 0), 1), C43922KnW.A00, 2)));
        }
        return C2H5.A0O(c41681s6, c2h42, c29xA00, enumC49622Gn);
        AbstractC16250gj.A1L();
        throw C0RU.createAndThrow();
    }
}
