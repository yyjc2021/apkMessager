package p000X;

import android.content.Context;
import redex.C$StoreFenceHelper;

/* renamed from: X.I0w */
/* loaded from: classes8.dex */
public abstract class AbstractC37926I0w extends AbstractC37931I1b {
    public C37911I0e A00;
    public C26736Cij A01;
    public JXI A02;
    public AbstractC88894Cm A03;
    public AbstractC88894Cm A04;
    public C41681s6 A05;
    public C89744Gn A06;
    public C89744Gn A07;
    public CharSequence A08;
    public String A09;
    public boolean A0A;
    public boolean A0B;

    @Override // p000X.AbstractC37931I1b
    public AbstractC88894Cm A0S(C40334JAd c40334JAd) {
        C24750yX.A0G(c40334JAd, 0);
        return A0r();
    }

    @Override // p000X.AbstractC37931I1b
    public /* bridge */ /* synthetic */ void A0k(CharSequence charSequence) {
        this.A08 = charSequence;
    }

    public /* bridge */ /* synthetic */ AbstractC37926I0w A0q(C1GB c1gb) {
        if (c1gb != null) {
            this.A04 = AbstractC165607oQ.A0e(c1gb, this.A05);
        }
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:130:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AbstractC88894Cm A0r() {
        Integer num;
        AbstractC88894Cm abstractC88894Cm;
        C62O c62oA0R;
        boolean z;
        AbstractC88894Cm abstractC88894Cm2 = this.A04;
        J8Y j8y = null;
        if (abstractC88894Cm2 != null) {
            abstractC88894Cm2.A2L(this.A08);
            abstractC88894Cm2.A2H(true);
            String str = this.A09;
            if (str != null) {
                abstractC88894Cm2.A28(str);
            }
            abstractC88894Cm2.A2J(this.A0B);
            JXI jxi = this.A02;
            if (jxi != null && AbstractC40393JCk.A00(jxi.A08)) {
                C41681s6 c41681s6 = this.A05;
                C24750yX.A0G(c41681s6, 0);
                AbstractC88894Cm abstractC88894Cm3 = this.A04;
                if (abstractC88894Cm3 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                float f = jxi.A02;
                Integer num2 = JXI.A09;
                C24750yX.A0G(num2, 0);
                AbstractC49322Fi.A00(abstractC88894Cm3, AbstractC40395JCm.A00(C41966Jsb.A02(c41681s6), c41681s6, C29X.A02, num2, f));
                this.A04 = abstractC88894Cm3;
            }
            AbstractC88894Cm abstractC88894Cm4 = this.A04;
            if (abstractC88894Cm4 != null) {
                if (this.A0A) {
                    C89744Gn c89744Gn = this.A06;
                    if (c89744Gn != null) {
                        C49332Fj c49332FjA0b = AbstractC165607oQ.A0b(new C29972E3n(23, AbstractC165607oQ.A0P(), c89744Gn, this.A01));
                        AbstractC88894Cm abstractC88894Cm5 = this.A04;
                        if (abstractC88894Cm5 != null) {
                            abstractC88894Cm5.A1a(c49332FjA0b);
                        }
                        abstractC88894Cm4 = this.A04;
                        C41681s6 c41681s62 = this.A05;
                        C37911I0e c37911I0e = this.A00;
                        AbstractC88894Cm abstractC88894Cm6 = this.A03;
                        if (abstractC88894Cm4 != null) {
                        }
                    }
                } else {
                    C41681s6 c41681s622 = this.A05;
                    C37911I0e c37911I0e2 = this.A00;
                    AbstractC88894Cm abstractC88894Cm62 = this.A03;
                    if (abstractC88894Cm4 != null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    if (c37911I0e2 != null && abstractC88894Cm62 != null) {
                        if (abstractC88894Cm4 == abstractC88894Cm62) {
                            c62oA0R = null;
                            z = true;
                        } else {
                            c62oA0R = c37911I0e2.A0R();
                            abstractC88894Cm62.A1R(c62oA0R);
                            z = false;
                        }
                        j8y = new J8Y();
                        j8y.A01 = c62oA0R;
                        j8y.A00 = c37911I0e2;
                        j8y.A02 = z;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    }
                    JXI jxi2 = this.A02;
                    C89744Gn c89744Gn2 = this.A07;
                    C24750yX.A0G(c41681s622, 1);
                    C42482K9g c42482K9g = new C42482K9g();
                    c42482K9g.A04 = c41681s622;
                    c42482K9g.A02 = j8y;
                    c42482K9g.A03 = jxi2;
                    c42482K9g.A05 = c89744Gn2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    JXI jxi3 = this.A02;
                    if (jxi3 != null && (abstractC88894Cm = this.A04) != null) {
                        abstractC88894Cm.A0k(jxi3.A00(c41681s622));
                    }
                    C37130Hj1 c37130Hj1 = null;
                    C89744Gn c89744Gn3 = new C89744Gn(new C1GF(null, c42482K9g), C1GE.A02, null, 0);
                    abstractC88894Cm4 = this.A04;
                    if (abstractC88894Cm4 != null) {
                        abstractC88894Cm4.A1i(c89744Gn3);
                    }
                    if (jxi3 != null && 1 - jxi3.A08.intValue() == 0) {
                        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s622, null);
                        anonymousClass273A01.A2O(this.A04);
                        if (1 - jxi3.A08.intValue() == 0 && (num = jxi3.A07) != null) {
                            int iIntValue = num.intValue();
                            if (iIntValue == 1) {
                                Context contextA00 = C41681s6.A00(c41681s622);
                                int[] iArr = {C0CS.A00(contextA00, jxi3.A03), C0CS.A00(contextA00, jxi3.A04), C0CS.A00(contextA00, jxi3.A01), C0CS.A00(contextA00, jxi3.A00)};
                                EnumC41571rt enumC41571rt = jxi3.A05;
                                C41611rx c41611rx = C41601rw.A02;
                                if (enumC41571rt == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                c37130Hj1 = new C37130Hj1(iArr, c41611rx.A03(contextA00, enumC41571rt));
                            } else if (iIntValue == 0) {
                                Context context = c41681s622.A0C;
                                EnumC41571rt enumC41571rt2 = jxi3.A05;
                                C41611rx c41611rx2 = C41601rw.A02;
                                if (enumC41571rt2 == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                c37130Hj1 = new C37130Hj1(new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE}, c41611rx2.A03(context, enumC41571rt2));
                            }
                        }
                        anonymousClass273A01.A1R(c37130Hj1);
                        anonymousClass273A01.A2F(true);
                        this.A04 = anonymousClass273A01;
                        return anonymousClass273A01;
                    }
                }
                return abstractC88894Cm4;
            }
        }
        return null;
    }

    public void A0s(C37911I0e c37911I0e) {
        this.A00 = c37911I0e;
        this.A03 = this.A04;
    }
}
