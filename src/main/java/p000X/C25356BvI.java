package p000X;

import android.content.Context;
import com.facebook.forker.Process;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* renamed from: X.BvI, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25356BvI extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public L02 A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C118825ig A01;

    public C25356BvI() {
        super("NTCheckboxInputComponent");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == -952092468) {
            C1GF c1gf = c89744Gn.A00;
            C4AQ c4aq = c1gf.A01;
            C41681s6 c41681s6 = c1gf.A00;
            boolean z = ((C27090Coh) obj).A01;
            Object[] objArr = c89744Gn.A03;
            AbstractC41993JtO abstractC41993JtO = (AbstractC41993JtO) objArr[0];
            AbstractC41993JtO abstractC41993JtO2 = (AbstractC41993JtO) objArr[1];
            C25356BvI c25356BvI = (C25356BvI) c4aq;
            L02 l02 = c25356BvI.A00;
            C118825ig c118825ig = c25356BvI.A01;
            C24750yX.A0G(c41681s6, 0);
            C24750yX.A0H(l02, 1, c118825ig);
            AbstractC22363AkO.A0X(l02, c118825ig).A00[1] = z ? l02.BGC(65, "on") : "";
            if (z) {
                if (abstractC41993JtO != null) {
                    abstractC41993JtO.A06();
                }
            } else if (abstractC41993JtO2 != null) {
                abstractC41993JtO2.A06();
            }
            if (c41681s6.A02 != null) {
                c41681s6.A0T(AbstractC22361AkM.A0H(0, z), "updateState:NTCheckboxInputComponent.updateChecked");
            }
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C25552ByS c25552ByS = (C25552ByS) AbstractC165617oR.A0K(c41681s6);
        L02 l02 = this.A00;
        C118825ig c118825ig = this.A01;
        boolean z = c25552ByS.A00;
        boolean z2 = c25552ByS.A01;
        C24750yX.A0H(l02, 1, c118825ig);
        AbstractC41993JtO abstractC41993JtOA05 = C36597Ha8.A05(l02, c118825ig, 55);
        AbstractC41993JtO abstractC41993JtOA052 = C36597Ha8.A05(l02, c118825ig, 59);
        Context context = c118825ig.A00;
        EnumC41571rt enumC41571rt = EnumC41571rt.A01;
        C41611rx c41611rx = C41601rw.A02;
        int iAf3 = l02.Af3(c118825ig, 72, 76, c41611rx.A03(context, enumC41571rt));
        int iAf32 = l02.Af3(c118825ig, 73, 77, c41611rx.A03(context, EnumC41571rt.A1x));
        boolean z3 = l02.getBoolean(57, false);
        boolean z4 = l02.getBoolean(56, false);
        if (z2 != z4) {
            J2G j2g = (J2G) AbstractC42032JuC.A07(l02, c118825ig);
            if (j2g != null) {
                j2g.A00[1] = Boolean.valueOf(z4);
            }
            if (c41681s6.A02 != null) {
                AbstractC22364AkP.A10(c41681s6, Boolean.valueOf(z4));
            }
            if (c41681s6.A02 != null) {
                AbstractC165617oR.A1M(c41681s6, AbstractC93744aC.A1a(z4), Process.WAIT_RESULT_STOPPED);
            }
            z = z4;
        }
        AbstractC165637oT.A12(context);
        BWl bWlA05 = C25460Bwy.A05(c41681s6);
        bWlA05.A00.A04 = Boolean.valueOf(z);
        C89744Gn c89744GnA0G = !z3 ? c41681s6.A0G(C25356BvI.class, "NTCheckboxInputComponent", new Object[]{abstractC41993JtOA05, abstractC41993JtOA052}, -952092468) : null;
        C25460Bwy c25460Bwy = bWlA05.A00;
        c25460Bwy.A03 = c89744GnA0G;
        c25460Bwy.A00 = iAf3;
        c25460Bwy.A01 = iAf32;
        AbstractC88894Cm.A01(bWlA05.A02, bWlA05.A03);
        bWlA05.A0D();
        C25460Bwy c25460Bwy2 = bWlA05.A00;
        C24750yX.A0C(c25460Bwy2);
        return c25460Bwy2;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C25552ByS();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C25552ByS c25552ByS = (C25552ByS) abstractC64162vT;
        L02 l02 = this.A00;
        C118825ig c118825ig = this.A01;
        AbstractC22360AkL.A1O(l02, c118825ig);
        boolean z = l02.getBoolean(56, false);
        AbstractC22363AkO.A0X(l02, c118825ig).A00[1] = z ? l02.BGC(65, "on") : "";
        c25552ByS.A00 = z;
        c25552ByS.A01 = z;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, this.A00};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
