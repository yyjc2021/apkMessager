package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* renamed from: X.2Pu */
/* loaded from: classes2.dex */
public final class C2Pu extends AbstractC874845h {

    @Comparable(type = 10)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C1GB A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Boolean A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Boolean A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Boolean A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Integer A04;

    public C2Pu() {
        super("SingleComponentSection");
    }

    public static C51502Pv A00(C44101wk c44101wk) {
        return new C51502Pv(c44101wk, new C2Pu());
    }

    /* JADX WARN: Removed duplicated region for block: B:142:0x00af  */
    @Override // p000X.AbstractC90174Ip
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0W(C45181ye c45181ye, AbstractC874845h abstractC874845h, AbstractC874845h abstractC874845h2, C44101wk c44101wk) {
        C2Q9 c2q9A00;
        C2Pu c2Pu = (C2Pu) abstractC874845h;
        C2Pu c2Pu2 = (C2Pu) abstractC874845h2;
        C1GB c1gb = c2Pu == null ? null : c2Pu.A00;
        C1GB c1gb2 = c2Pu2 == null ? null : c2Pu2.A00;
        Boolean bool = c2Pu == null ? null : c2Pu.A03;
        Boolean bool2 = c2Pu2 == null ? null : c2Pu2.A03;
        Integer num = c2Pu == null ? null : c2Pu.A04;
        Integer num2 = c2Pu2 == null ? null : c2Pu2.A04;
        Boolean bool3 = c2Pu == null ? null : c2Pu.A01;
        Boolean bool4 = c2Pu2 == null ? null : c2Pu2.A01;
        Boolean bool5 = c2Pu2 != null ? c2Pu2.A02 : null;
        if (c1gb != null) {
            if (c1gb2 == null) {
                c2q9A00 = C2Q9.A00(C2Q6.A02.A00(), null, null, 3, 0);
            }
            c45181ye.A01(c2q9A00);
        } else if (c1gb2 == null) {
            return;
        }
        boolean zBooleanValue = bool2 != null ? bool2.booleanValue() : false;
        int iIntValue = num2 != null ? num2.intValue() : 1;
        boolean zBooleanValue2 = bool4 != null ? bool4.booleanValue() : false;
        if (c1gb == null) {
            C2Q5 c2q5 = new C2Q5();
            c2q5.A00 = c1gb2;
            c2q5.A02(zBooleanValue);
            c2q5.A00(iIntValue);
            c2q5.A01(Boolean.valueOf(zBooleanValue2), "is_full_span");
            C2Q6 c2q6 = new C2Q6(c2q5);
            C45111yW c45111yW = c44101wk.A07;
            c2q9A00 = C2Q9.A00(new C2Q8(c45111yW == null ? null : AbstractC45101yV.A00(c45111yW), c2q6), null, null, 1, 0);
        } else {
            boolean zBooleanValue3 = bool != null ? bool.booleanValue() : false;
            int iIntValue2 = num != null ? num.intValue() : 1;
            boolean zBooleanValue4 = bool3 != null ? bool3.booleanValue() : false;
            boolean zBooleanValue5 = bool5 != null ? bool5.booleanValue() : false;
            if (zBooleanValue3 == zBooleanValue && iIntValue2 == iIntValue && zBooleanValue4 == zBooleanValue2) {
                if (!AnonymousClass050.shouldCompareRootCommonPropsInSingleComponentSection) {
                    boolean z = zBooleanValue5;
                    if (C82753sd.A05(c1gb, c1gb2, z)) {
                        return;
                    }
                }
            }
            C2Q5 c2q52 = new C2Q5();
            c2q52.A00 = c1gb2;
            c2q52.A02(zBooleanValue);
            c2q52.A00(iIntValue);
            c2q52.A01(Boolean.valueOf(zBooleanValue2), "is_full_span");
            C2Q6 c2q62 = new C2Q6(c2q52);
            C45111yW c45111yW2 = c44101wk.A07;
            c2q9A00 = C2Q9.A00(new C2Q8(c45111yW2 == null ? null : AbstractC45101yV.A00(c45111yW2), c2q62), null, null, 2, 0);
        }
        c45181ye.A01(c2q9A00);
    }

    @Override // p000X.AbstractC90174Ip
    public boolean A0g() {
        return true;
    }

    @Override // p000X.AbstractC874845h
    public /* bridge */ /* synthetic */ AbstractC874845h A0k(boolean z) {
        C2Pu c2Pu = (C2Pu) super.A0k(z);
        C1GB c1gb = c2Pu.A00;
        c2Pu.A00 = c1gb != null ? c1gb.makeShallowCopy() : null;
        return c2Pu;
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x001c, code lost:
    
        if (p000X.C82753sd.A05(r1, r0, r6) == false) goto L56;
     */
    @Override // p000X.AbstractC874845h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                C2Pu c2Pu = (C2Pu) abstractC874845h;
                C1GB c1gb = this.A00;
                C1GB c1gb2 = c2Pu.A00;
                if (c1gb == null) {
                    if (c1gb2 != null) {
                        return false;
                    }
                }
                Boolean bool = this.A01;
                Boolean bool2 = c2Pu.A01;
                if (bool != null) {
                    if (!bool.equals(bool2)) {
                        return false;
                    }
                } else if (bool2 != null) {
                    return false;
                }
                Boolean bool3 = this.A02;
                Boolean bool4 = c2Pu.A02;
                if (bool3 != null) {
                    if (!bool3.equals(bool4)) {
                        return false;
                    }
                } else if (bool4 != null) {
                    return false;
                }
                Integer num = this.A04;
                Integer num2 = c2Pu.A04;
                if (num != null) {
                    if (!num.equals(num2)) {
                        return false;
                    }
                } else if (num2 != null) {
                    return false;
                }
                Boolean bool5 = this.A03;
                Boolean bool6 = c2Pu.A03;
                if (bool5 != null) {
                    if (!bool5.equals(bool6)) {
                        return false;
                    }
                } else if (bool6 != null) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }
}
