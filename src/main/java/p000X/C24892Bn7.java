package p000X;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.Bn7, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24892Bn7 extends C1H4 {
    public float A00;
    public List A01;

    private final C29X A05(InterfaceC881248q interfaceC881248q, int i) {
        C29Y c29y = C29X.A02;
        return AbstractC22355AkG.A0L(new C123305rI(interfaceC881248q.AgU(), EnumC51922Rv.GLOBAL, AbstractC10760Rg.A0V("mood_note_profile_gradient_animation_", i)));
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        List list = this.A01;
        C066307b c066307bA1J = AbstractC16250gj.A1J(list);
        ArrayList arrayListA1R = AnonymousClass177.A1R(c066307bA1J);
        Iterator it = c066307bA1J.iterator();
        while (it.hasNext()) {
            C51932Rw c51932RwA02 = AbstractC51872Rq.A02(AbstractC10760Rg.A0V("mood_note_profile_gradient_animation_", AbstractC22352AkD.A03(it)));
            AbstractC22352AkD.A1L(c51932RwA02);
            c51932RwA02.A01(0.0f);
            AbstractC165607oQ.A1R(c51932RwA02, 500);
            arrayListA1R.add(c51932RwA02);
        }
        AbstractC51872Rq[] abstractC51872RqArr = (AbstractC51872Rq[]) arrayListA1R.toArray(new AbstractC51872Rq[0]);
        C2S1.A00(c479229a, new C123295rH((AbstractC51872Rq[]) Arrays.copyOf(abstractC51872RqArr, abstractC51872RqArr.length)));
        float f = this.A00;
        float f2 = 0.13f * f;
        float f3 = f - f2;
        int size = list.size();
        if (size == 1) {
            return new C24919BnY(A05(c479229a, 0), f, AbstractC93754aD.A06(list, 0));
        }
        if (size == 2) {
            C41681s6 c41681s6 = c479229a.A06;
            C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
            int iA06 = AbstractC93754aD.A06(list, 0);
            C29Y c29y = C29X.A02;
            long jA03 = C2H6.A03(AbstractC22352AkD.A04(f2), -1);
            c2h4A0V.A00(new C24919BnY(C61682qx.A00(null, C0RG.A0E, 0, jA03).A00(A05(c2h4A0V, 0)), f, iA06));
            return AbstractC165617oR.A0H(new C24919BnY(C61682qx.A00(C61682qx.A00(null, C0RG.A0A, 0, C2H6.A03(AbstractC22352AkD.A04(f3), -1)), C0RG.A0F, 0, jA03).A00(A05(c2h4A0V, 1)), f, AbstractC93754aD.A06(list, 1)), c41681s6, c2h4A0V);
        }
        if (size != 3) {
            return AbstractC22352AkD.A0P();
        }
        C41681s6 c41681s62 = c479229a.A06;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        c2h4A0V2.A00(new C24919BnY(A05(c2h4A0V2, 0), f, AbstractC93754aD.A06(list, 0)));
        C29Y c29y2 = C29X.A02;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A0A, 0, C2H6.A03(AbstractC22352AkD.A04(f3), -1));
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        int iA062 = AbstractC93754aD.A06(list, 1);
        long jA04 = AbstractC22352AkD.A04((-f3) / 2.0f);
        C29X c29xA002 = C61682qx.A00(null, C0RG.A0F, 0, jA04);
        C41681s6 c41681s64 = c2h4A0V3.A00;
        String strA0V = AbstractC10760Rg.A0V("mood_note_profile_gradient_animation_", 1);
        EnumC51922Rv enumC51922Rv = EnumC51922Rv.GLOBAL;
        c2h4A0V3.A00(new C24919BnY(AbstractC165627oS.A0X(c41681s64, c29xA002, enumC51922Rv, strA0V), f, iA062));
        AbstractC165627oS.A1H(new C24919BnY(AbstractC165627oS.A0X(c41681s64, C61682qx.A00(null, C0RG.A0E, 0, jA04), enumC51922Rv, AbstractC10760Rg.A0V("mood_note_profile_gradient_animation_", 2)), f, AbstractC93754aD.A06(list, 2)), c41681s63, c2h4A0V3, c2h4A0V2, c29xA00);
        return C2H5.A01(c41681s62, c2h4A0V2);
    }
}
