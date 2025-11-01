package p000X;

import android.content.Context;
import androidx.lifecycle.ViewModel;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ay7 */
/* loaded from: classes6.dex */
public final class C23155Ay7 extends ViewModel {
    public FbUserSession A00;
    public C273418w A01;
    public D0X A02;
    public InterfaceC30065E7c A03;
    public C477828k A04;
    public C4KS A05;
    public InterfaceC88664Bi A06;
    public C21D A07;
    public C42261tN A08;
    public DNG A09;
    public Integer A0A;
    public C0K4 A0B;
    public C0WC A0C;
    public C0WC A0D;
    public C0WC A0E;
    public C0WF A0F;
    public C0WF A0G;
    public C0WF A0H;

    public static final List A00(C23155Ay7 c23155Ay7) {
        EnumC25917CJp enumC25917CJp;
        ImmutableList immutableListA02 = c23155Ay7.A04.A02();
        Integer num = c23155Ay7.A0A;
        List listA0p = AbstractC12100Xa.A0p(immutableListA02, Math.min(num != null ? num.intValue() : Integer.MAX_VALUE, immutableListA02.size()));
        ArrayList arrayListA1R = AnonymousClass177.A1R(listA0p);
        int i = 0;
        for (Object obj : listA0p) {
            int i2 = i + 1;
            if (i < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            C122265pH c122265pH = (C122265pH) obj;
            String str = c122265pH.A03;
            String str2 = c122265pH.A06;
            String str3 = c122265pH.A05;
            int iIntValue = c122265pH.A02.intValue();
            if (iIntValue == 0) {
                enumC25917CJp = EnumC25917CJp.A04;
            } else if (iIntValue == 1) {
                enumC25917CJp = EnumC25917CJp.A02;
            } else {
                if (iIntValue != 2) {
                    throw C18N.A16();
                }
                enumC25917CJp = EnumC25917CJp.A03;
            }
            arrayListA1R.add(new C23931BRi(enumC25917CJp, str, str2, str3, TSj.A00(c122265pH.A07), i));
            i = i2;
        }
        return arrayListA1R;
    }

    public static final List A01(C23155Ay7 c23155Ay7) {
        C21D c21d = c23155Ay7.A07;
        ImmutableList immutableListA01 = c21d.A01(AbstractC22359AkK.A04(c21d.A01));
        ArrayList arrayListA1R = AnonymousClass177.A1R(immutableListA01);
        Iterator<E> it = immutableListA01.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            C22614AoY c22614AoY = (C22614AoY) next;
            String str = c22614AoY.A03;
            String str2 = c22614AoY.A06;
            String str3 = c22614AoY.A05;
            int iA03 = AbstractC22359AkK.A03(c22614AoY.A01);
            EnumC25918CJq enumC25918CJq = iA03 != 5 ? iA03 != 4 ? EnumC25918CJq.A05 : EnumC25918CJq.A03 : EnumC25918CJq.A02;
            InterfaceC60216UDy interfaceC60216UDyA00 = TSj.A00(c22614AoY.A07);
            C18P.A1I(str, str2);
            C24750yX.A0G(interfaceC60216UDyA00, 6);
            BQG bqg = new BQG();
            bqg.A02 = str;
            bqg.A04 = str2;
            bqg.A03 = str3;
            bqg.A01 = enumC25918CJq;
            bqg.A00 = i;
            bqg.A05 = interfaceC60216UDyA00;
            bqg.A06 = false;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA1R.add(bqg);
            i = i2;
        }
        return arrayListA1R;
    }

    public static final void A02(C23931BRi c23931BRi, EnumC25917CJp enumC25917CJp, C23155Ay7 c23155Ay7) {
        C0WC c0wc = c23155Ay7.A0C;
        BTN btn = (BTN) c0wc.getValue();
        List<C23931BRi> list = (List) BTN.A00(c0wc);
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        for (C23931BRi c23931BRi2 : list) {
            String str = c23931BRi2.A05;
            String str2 = c23931BRi.A05;
            if (C24750yX.areEqual(str, str2)) {
                String str3 = c23931BRi.A03;
                String str4 = c23931BRi.A04;
                InterfaceC60216UDy interfaceC60216UDy = (InterfaceC60216UDy) c23931BRi.A02;
                int i = c23931BRi.A00;
                C24750yX.A0G(str3, 0);
                AbstractC93764aE.A0k(1, str2, enumC25917CJp, interfaceC60216UDy);
                c23931BRi2 = new C23931BRi(enumC25917CJp, str3, str2, str4, interfaceC60216UDy, i);
            }
            arrayListA1R.add(c23931BRi2);
        }
        InterfaceC60216UDy interfaceC60216UDyA00 = TSj.A00(arrayListA1R);
        boolean z = btn.A01;
        C24750yX.A0G(interfaceC60216UDyA00, 1);
        AbstractC22356AkH.A1U(c0wc, new BTN(interfaceC60216UDyA00, 5, z));
    }

    public static final void A03(C23155Ay7 c23155Ay7, EnumC25918CJq enumC25918CJq, BQG bqg) {
        C1CQ c1cq;
        C21D c21d = c23155Ay7.A07;
        C22614AoY c22614AoYA00 = c21d.A00(bqg.A04);
        if (c22614AoYA00 != null) {
            int iOrdinal = enumC25918CJq.ordinal();
            if (iOrdinal == 2) {
                c1cq = C1CQ.CAN_REQUEST;
            } else {
                if (iOrdinal != 1) {
                    if (iOrdinal == 3) {
                        c21d.A07(c22614AoYA00, true);
                        return;
                    }
                    return;
                }
                c1cq = C1CQ.OUTGOING_REQUEST;
            }
            c21d.A06(c22614AoYA00, C22614AoY.A00(c22614AoYA00, c1cq, null, 959));
        }
    }

    public static final void A04(C23155Ay7 c23155Ay7, EnumC25918CJq enumC25918CJq, BQG bqg) {
        C0WC c0wc = c23155Ay7.A0E;
        BTN btn = (BTN) c0wc.getValue();
        List<BQG> list = (List) BTN.A00(c0wc);
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        for (BQG bqg2 : list) {
            if (C24750yX.areEqual(bqg2.A04, bqg.A04)) {
                String str = bqg2.A02;
                String str2 = bqg2.A04;
                String str3 = bqg2.A03;
                int i = bqg2.A00;
                InterfaceC60216UDy interfaceC60216UDy = bqg2.A05;
                C24750yX.A0G(str, 0);
                C18P.A1J(str2, enumC25918CJq);
                C24750yX.A0G(interfaceC60216UDy, 5);
                bqg2 = new BQG();
                bqg2.A02 = str;
                bqg2.A04 = str2;
                bqg2.A03 = str3;
                bqg2.A01 = enumC25918CJq;
                bqg2.A00 = i;
                bqg2.A05 = interfaceC60216UDy;
                bqg2.A06 = false;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
            arrayListA1R.add(bqg2);
        }
        InterfaceC60216UDy interfaceC60216UDyA00 = TSj.A00(arrayListA1R);
        boolean z = btn.A01;
        C24750yX.A0G(interfaceC60216UDyA00, 1);
        AbstractC22356AkH.A1U(c0wc, new BTN(interfaceC60216UDyA00, 6, z));
    }

    public static final void A05(C23155Ay7 c23155Ay7, boolean z) {
        C0WC c0wc = c23155Ay7.A0C;
        InterfaceC60216UDy interfaceC60216UDy = (InterfaceC60216UDy) BTN.A00(c0wc);
        C24750yX.A0G(interfaceC60216UDy, 1);
        AbstractC22356AkH.A1U(c0wc, new BTN(interfaceC60216UDy, 5, z));
    }

    public static final void A06(C23155Ay7 c23155Ay7, boolean z) {
        C0WC c0wc = c23155Ay7.A0E;
        InterfaceC60216UDy interfaceC60216UDy = (InterfaceC60216UDy) BTN.A00(c0wc);
        C24750yX.A0G(interfaceC60216UDy, 1);
        AbstractC22356AkH.A1U(c0wc, new BTN(interfaceC60216UDy, 6, z));
    }

    private final void A07(BQG bqg) {
        C0WC c0wc = this.A0E;
        BTN btn = (BTN) c0wc.getValue();
        List<BQG> list = (List) BTN.A00(c0wc);
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        for (BQG bqg2 : list) {
            if (C24750yX.areEqual(bqg2.A04, bqg.A04)) {
                String str = bqg2.A02;
                String str2 = bqg2.A04;
                String str3 = bqg2.A03;
                EnumC25918CJq enumC25918CJq = bqg2.A01;
                int i = bqg2.A00;
                InterfaceC60216UDy interfaceC60216UDy = bqg2.A05;
                AbstractC22360AkL.A0x(0, 1, str, str2, enumC25918CJq);
                C24750yX.A0G(interfaceC60216UDy, 5);
                bqg2 = new BQG();
                bqg2.A02 = str;
                bqg2.A04 = str2;
                bqg2.A03 = str3;
                bqg2.A01 = enumC25918CJq;
                bqg2.A00 = i;
                bqg2.A05 = interfaceC60216UDy;
                bqg2.A06 = true;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
            arrayListA1R.add(bqg2);
        }
        InterfaceC60216UDy interfaceC60216UDyA00 = TSj.A00(arrayListA1R);
        boolean z = btn.A01;
        C24750yX.A0G(interfaceC60216UDyA00, 1);
        AbstractC22356AkH.A1U(c0wc, new BTN(interfaceC60216UDyA00, 6, z));
    }

    public final void A08(Context context, C0X0 c0x0, EnumC131656Hr enumC131656Hr, String str) {
        C24750yX.A0G(str, 2);
        D0X.A00(context, c0x0, this.A07).A02(enumC131656Hr, this.A00, str);
    }

    public final void A09(Context context, C0X0 c0x0, BQG bqg) {
        EnumC25918CJq enumC25918CJq = bqg.A01;
        A04(this, EnumC25918CJq.A04, bqg);
        D0X.A00(context, c0x0, this.A07).A07(this.A00, bqg.A04, "PYMK_MESSENGER_FRIEND_REQUESTS_LEFT_NAV", new C29678DwX(23, this, bqg), C22496Ama.A00(enumC25918CJq, this, bqg, 26));
    }

    public final void A0A(Context context, C0X0 c0x0, BQG bqg, String str, Function0 function0) {
        EnumC25918CJq enumC25918CJq = bqg.A01;
        C273418w.A0G(this.A01);
        if (C18N.A1X(C1CO.A05(this.A00), 72341143484111440L)) {
            A07(bqg);
        } else {
            A04(this, EnumC25918CJq.A03, bqg);
        }
        D0X.A00(context, c0x0, this.A07).A08(bqg.A04, "PYMK_MESSENGER_FRIEND_REQUESTS_LEFT_NAV", str, C22496Ama.A00(bqg, this, function0, 20), C22496Ama.A00(enumC25918CJq, this, bqg, 21));
    }

    public final void A0B(Context context, C0X0 c0x0, String str) {
        C24750yX.A0G(str, 2);
        D0X.A00(context, c0x0, this.A07).A05(this.A00, str);
    }

    public final void A0C(Context context, BQG bqg, Function0 function0) {
        EnumC25918CJq enumC25918CJq = bqg.A01;
        C273418w.A0G(this.A01);
        if (C18N.A1X(C1CO.A05(this.A00), 72341143484176977L)) {
            A07(bqg);
        } else {
            A04(this, EnumC25918CJq.A02, bqg);
        }
        this.A04.A05(context, bqg.A04, "PYMK_MESSENGER_FRIEND_REQUESTS_LEFT_NAV", C22496Ama.A00(bqg, this, function0, 22), C22496Ama.A00(enumC25918CJq, this, bqg, 23));
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        C477828k c477828k = this.A04;
        C07260Aa.A00(c477828k.A09).remove(this.A09);
        this.A07.A09(this.A05);
        C42261tN c42261tN = this.A08;
        if (c42261tN != null) {
            c42261tN.A03(this.A00, (C4FL) this.A0B.getValue());
        }
    }
}
