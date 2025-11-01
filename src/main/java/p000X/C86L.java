package p000X;

import android.content.Context;
import android.graphics.Typeface;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$dimen.C01882;
import java.util.List;

/* renamed from: X.86L, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C86L implements InterfaceC165467o1 {
    public final InterfaceC21901AcL A00;
    public final C7p1 A01;
    public final InterfaceC22179Ah8 A02;
    public final InterfaceC22135AgL A03;
    public final boolean A04;

    public C86L(InterfaceC44631Kzp interfaceC44631Kzp, InterfaceC22179Ah8 interfaceC22179Ah8, InterfaceC22135AgL interfaceC22135AgL, boolean z) {
        C24750yX.A0G(interfaceC22179Ah8, 1);
        C24750yX.A0G(interfaceC22135AgL, 2);
        this.A02 = interfaceC22179Ah8;
        this.A03 = interfaceC22135AgL;
        this.A04 = z;
        this.A00 = EnumC149266xR.A0J;
        this.A01 = new C7p1(new C166477qK(interfaceC22135AgL), interfaceC44631Kzp);
    }

    @Override // p000X.InterfaceC165467o1
    public C1GB ANG(C1GB c1gb, C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        C1H4 c1h4;
        C24750yX.A0G(c44101wk, 0);
        C24750yX.A0G(c6ba, 1);
        C24750yX.A0G(c1gb, 2);
        C24750yX.A0G(interfaceC21908AcS, 3);
        C24750yX.A0G(list, 5);
        if (this.A01.BZY(interfaceC21908AcS, i)) {
            InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
            InterfaceC22135AgL interfaceC22135AgL = this.A03;
            InterfaceC22233AiB interfaceC22233AiBB7Q = interfaceC22135AgL.B7Q(interfaceC21908AcS);
            if (interfaceC22233AiBB7Q != null) {
                Context context = c44101wk.A0C;
                C24750yX.A0C(context);
                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(context, 65552);
                FbUserSession fbUserSession = C19p.A07;
                FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
                InterfaceC22233AiB interfaceC22233AiBBEb = interfaceC22233AiBB7Q.Adm() ? interfaceC22135AgL.BEb(fbUserSessionA06, interfaceC21908AcS, interfaceC22233AiBB7Q.Av2()) : null;
                C28u c28u = (!((AbstractC187088rA) interfaceC164647mX).A0F || this.A04) ? C28u.FLEX_START : C28u.FLEX_END;
                CharSequence charSequenceBEd = interfaceC22233AiBB7Q.BEd(interfaceC21908AcS);
                EnumC78663l7 enumC78663l7Avx = interfaceC22233AiBB7Q.Avx();
                InterfaceC22179Ah8 interfaceC22179Ah8 = this.A02;
                int iBEe = interfaceC22179Ah8.BEe(context);
                int iBEc = interfaceC22233AiBB7Q.BEc(context, interfaceC22179Ah8, interfaceC164647mX);
                if (interfaceC22233AiBBEb == null) {
                    c1h4 = null;
                } else {
                    final CharSequence charSequenceBEd2 = interfaceC22233AiBBEb.BEd(interfaceC21908AcS);
                    final int iBEc2 = interfaceC22233AiBBEb.BEc(context, interfaceC22179Ah8, interfaceC164647mX);
                    c1h4 = new C1H4(charSequenceBEd2, iBEc2) { // from class: X.9Mn
                        public final int A00;
                        public final CharSequence A01;

                        {
                            C24750yX.A0G(charSequenceBEd2, 1);
                            this.A01 = charSequenceBEd2;
                            this.A00 = iBEc2;
                        }

                        @Override // p000X.C1H4
                        public C1GB render(C479229a c479229a) {
                            C24750yX.A0G(c479229a, 0);
                            CharSequence charSequence = this.A01;
                            int i2 = this.A00;
                            long jA05 = AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f190030);
                            Typeface typeface = Typeface.DEFAULT;
                            long jA04 = AbstractC165617oR.A04();
                            C2IM c2imA0h = AbstractC165607oQ.A0h(c479229a.A06, charSequence, 0);
                            c2imA0h.A2z(null);
                            c2imA0h.A2o(i2);
                            AbstractC165637oT.A1D(c479229a, c2imA0h, 0, jA05);
                            AbstractC165647oU.A0r(typeface, c479229a, c2imA0h, jA04);
                            AbstractC165627oS.A1L(c2imA0h, null, 0);
                            c2imA0h.A2V();
                            c2imA0h.A37(false);
                            c2imA0h.A2m(0);
                            c2imA0h.A2l(1);
                            c2imA0h.A33(null);
                            AbstractC165637oT.A1E(c479229a, c2imA0h, jA04);
                            c2imA0h.A39(false);
                            c2imA0h.A35(false);
                            c2imA0h.A38(false);
                            c2imA0h.A36(false);
                            c2imA0h.A1m(null);
                            return AbstractC165607oQ.A0i(null, c2imA0h);
                        }
                    };
                }
                return new C86M(fbUserSessionA06, c1gb, c1h4, enumC78663l7Avx, c28u, charSequenceBEd, Integer.valueOf(iBEe), new C187988su(interfaceC22233AiBB7Q, 6), iBEc);
            }
        }
        return c1gb;
    }

    @Override // p000X.InterfaceC163077jr
    public /* bridge */ /* synthetic */ Object AoT() {
        return this.A00;
    }
}
