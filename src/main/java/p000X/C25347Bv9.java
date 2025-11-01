package p000X;

import android.content.Context;
import com.facebook.forker.Process;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* renamed from: X.Bv9, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25347Bv9 extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public L02 A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C118825ig A01;

    public C25347Bv9() {
        super("NTSwitchComponent");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1554445437) {
            C1GF c1gf = c89744Gn.A00;
            C4AQ c4aq = c1gf.A01;
            C41681s6 c41681s6 = c1gf.A00;
            boolean z = ((C27090Coh) obj).A01;
            Object[] objArr = c89744Gn.A03;
            AbstractC41993JtO abstractC41993JtO = (AbstractC41993JtO) objArr[0];
            AbstractC41993JtO abstractC41993JtO2 = (AbstractC41993JtO) objArr[1];
            C25347Bv9 c25347Bv9 = (C25347Bv9) c4aq;
            L02 l02 = c25347Bv9.A00;
            C118825ig c118825ig = c25347Bv9.A01;
            J2G j2gA0X = AbstractC22363AkO.A0X(l02, c118825ig);
            Boolean boolValueOf = Boolean.valueOf(z);
            j2gA0X.A00[1] = boolValueOf;
            if (c41681s6.A02 != null) {
                AbstractC22364AkP.A10(c41681s6, boolValueOf);
            }
            AbstractC36708Hbw abstractC36708Hbw = AbstractC42032JuC.A01(c118825ig).A01;
            abstractC36708Hbw.A06(c118825ig, new RunnableC28864Di1(abstractC36708Hbw, l02, c118825ig, z));
            if (z) {
                if (abstractC41993JtO != null) {
                    abstractC41993JtO.A06();
                    return null;
                }
            } else if (abstractC41993JtO2 != null) {
                abstractC41993JtO2.A06();
                return null;
            }
        } else if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C25553ByT c25553ByT = (C25553ByT) AbstractC165617oR.A0K(c41681s6);
        L02 l02 = this.A00;
        C118825ig c118825ig = this.A01;
        boolean z = c25553ByT.A01;
        L02 l022 = c25553ByT.A00;
        L02 l02B0l = l02.B0l(56);
        L02 l02B0l2 = l02.B0l(58);
        Context context = c118825ig.A00;
        EnumC41571rt enumC41571rt = EnumC41571rt.A06;
        C41611rx c41611rx = C41601rw.A02;
        int iAf3 = l02.Af3(c118825ig, 67, 73, c41611rx.A03(context, enumC41571rt));
        AbstractC41993JtO abstractC41993JtOA04 = l02B0l != null ? C36597Ha8.A04(l02B0l, c118825ig) : null;
        AbstractC41993JtO abstractC41993JtOA042 = l02B0l2 != null ? C36597Ha8.A04(l02B0l2, c118825ig) : null;
        boolean z2 = l02.getBoolean(57, false);
        if (l022.getBoolean(57, false) != z2) {
            J2G j2g = (J2G) AbstractC42032JuC.A07(l02, c118825ig);
            Boolean boolValueOf = Boolean.valueOf(z2);
            j2g.A00[1] = boolValueOf;
            if (c41681s6.A02 != null) {
                AbstractC165617oR.A1M(c41681s6, new Object[]{l02}, Process.WAIT_RESULT_STOPPED);
            }
            if (c41681s6.A02 != null) {
                AbstractC22364AkP.A10(c41681s6, boolValueOf);
            }
            z = z2;
        }
        BWT bwtA05 = C25442Bwg.A05(c41681s6);
        bwtA05.A00.A05 = z;
        bwtA05.A29(Integer.toString(l02.Aeo()));
        bwtA05.A00.A04 = c41681s6.A0G(C25347Bv9.class, "NTSwitchComponent", new Object[]{abstractC41993JtOA042, abstractC41993JtOA04}, -1554445437);
        bwtA05.A0L();
        bwtA05.A20(AnonymousClass277.LEFT, 1);
        bwtA05.A20(AnonymousClass277.RIGHT, 1);
        if (iAf3 != 0) {
            Context context2 = c41681s6.A0C;
            bwtA05.A00.A00 = AbstractC26577Cg2.A00(iAf3, c41611rx.A01(context2));
            context2.getResources();
            bwtA05.A00.A01 = AbstractC26577Cg2.A00(C0DG.A00(iAf3, 0.3f), c41611rx.A03(context2, EnumC41571rt.A0f));
        }
        bwtA05.A0D();
        return bwtA05.A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C25553ByT();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C25553ByT c25553ByT = (C25553ByT) abstractC64162vT;
        L02 l02 = this.A00;
        C118825ig c118825ig = this.A01;
        Boolean boolValueOf = Boolean.valueOf(l02.getBoolean(57, false));
        AbstractC22363AkO.A0X(l02, c118825ig).A00[1] = boolValueOf;
        c25553ByT.A01 = boolValueOf.booleanValue();
        c25553ByT.A00 = l02;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, this.A00};
    }
}
