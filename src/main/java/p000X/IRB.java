package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.common.callercontext.CallerContext;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class IRB extends C1H4 {
    public final Drawable A00;
    public final CallerContext A01;
    public final EnumC41571rt A02;
    public final I1L A03;
    public final C4ZN A04;
    public final boolean A05;
    public final InterfaceC44240KtM A06;
    public final EnumC39734Iu3 A07;
    public final InterfaceC44241KtN A08;
    public final String A09;
    public final String A0A;
    public final Function1 A0B;

    public IRB(Drawable drawable, CallerContext callerContext, EnumC41571rt enumC41571rt, I1L i1l, InterfaceC44240KtM interfaceC44240KtM, EnumC39734Iu3 enumC39734Iu3, InterfaceC44241KtN interfaceC44241KtN, C4ZN c4zn, String str, String str2, Function1 function1, boolean z) {
        AbstractC22363AkO.A1U(str, callerContext, interfaceC44240KtM, enumC39734Iu3);
        AbstractC165617oR.A1U(str2, 5, enumC41571rt);
        this.A0A = str;
        this.A01 = callerContext;
        this.A06 = interfaceC44240KtM;
        this.A07 = enumC39734Iu3;
        this.A09 = str2;
        this.A0B = function1;
        this.A08 = interfaceC44241KtN;
        this.A02 = enumC41571rt;
        this.A00 = drawable;
        this.A05 = z;
        this.A03 = i1l;
        this.A04 = c4zn;
    }

    public static C29X A05(IRB irb, I18 i18, J33 j33) {
        i18.A08 = j33;
        EnumC41571rt enumC41571rt = irb.A02;
        C24750yX.A0G(enumC41571rt, 0);
        i18.A06 = new C41673JlX(enumC41571rt);
        i18.A03 = irb.A00;
        i18.A0G = false;
        i18.A0E = irb.A05;
        i18.A0A = irb.A04;
        CallerContext callerContext = irb.A01;
        C24750yX.A0G(callerContext, 0);
        i18.A05 = callerContext;
        I1L i1l = irb.A03;
        if (i1l != null) {
            return i1l.A01;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:171:0x010e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final I1Z A06(C41681s6 c41681s6) {
        EnumC39909Iws enumC39909Iws;
        EnumC39932IxF enumC39932IxF;
        EnumC39932IxF enumC39932IxF2;
        InterfaceC44240KtM interfaceC44240KtM = this.A06;
        boolean z = interfaceC44240KtM instanceof K7I;
        I1Z i1z = new I1Z(c41681s6);
        i1z.A0s(this.A0A);
        if (z) {
            int iOrdinal = this.A07.ordinal();
            if (iOrdinal == 0) {
                enumC39932IxF2 = EnumC39932IxF.A03;
            } else {
                if (iOrdinal != 1) {
                    throw C18N.A16();
                }
                enumC39932IxF2 = EnumC39932IxF.A02;
            }
            i1z.A07 = enumC39932IxF2;
            i1z.A0D = this.A09;
            Function1 function1 = this.A0B;
            i1z.A0C = function1 == null ? null : AbstractC165607oQ.A0b(function1);
            InterfaceC44241KtN interfaceC44241KtN = this.A08;
            i1z.A0c(A05(this, i1z, interfaceC44241KtN != null ? interfaceC44241KtN.AAm(c41681s6) : null));
            long j = ((K7I) interfaceC44240KtM).A00;
            int i = 48;
            if (j != AbstractC22357AkI.A07()) {
                i = 90;
                if (j != Double.doubleToRawLongBits(90.0d)) {
                    i = 112;
                    if (j != Double.doubleToRawLongBits(112.0d)) {
                        i = 24;
                    }
                }
            }
            if (Integer.valueOf(i) == null) {
                ((AbstractC42040JuP) i1z).A00 = true;
            }
            ((I18) i1z).A01 = i;
            ((I18) i1z).A02 = i;
            return i1z;
        }
        if (interfaceC44240KtM == EnumC40083Izx.A03) {
            enumC39909Iws = EnumC39909Iws.A03;
        } else if (interfaceC44240KtM == EnumC40083Izx.A05) {
            enumC39909Iws = EnumC39909Iws.A05;
        } else if (interfaceC44240KtM == EnumC40083Izx.A06) {
            enumC39909Iws = EnumC39909Iws.A06;
        } else if (interfaceC44240KtM == EnumC40083Izx.A07) {
            enumC39909Iws = EnumC39909Iws.A07;
        } else if (interfaceC44240KtM == EnumC40083Izx.A08) {
            enumC39909Iws = EnumC39909Iws.A08;
        } else if (interfaceC44240KtM == EnumC40083Izx.A09) {
            enumC39909Iws = EnumC39909Iws.A09;
        } else if (interfaceC44240KtM == EnumC40083Izx.A0A) {
            enumC39909Iws = EnumC39909Iws.A0A;
        } else if (interfaceC44240KtM == EnumC40083Izx.A0B) {
            enumC39909Iws = EnumC39909Iws.A0B;
        } else if (interfaceC44240KtM == EnumC40083Izx.A0C) {
            enumC39909Iws = EnumC39909Iws.A0C;
        } else if (interfaceC44240KtM == EnumC40083Izx.A0D) {
            enumC39909Iws = EnumC39909Iws.A0D;
        } else if (interfaceC44240KtM == EnumC40083Izx.A0E) {
            enumC39909Iws = EnumC39909Iws.A0E;
        } else if (interfaceC44240KtM == EnumC40083Izx.A02) {
            enumC39909Iws = EnumC39909Iws.A02;
        } else if (interfaceC44240KtM == EnumC40083Izx.A04) {
            enumC39909Iws = EnumC39909Iws.A04;
        }
        i1z.A0q(enumC39909Iws);
        int iOrdinal2 = this.A07.ordinal();
        if (iOrdinal2 == 0) {
            enumC39932IxF = EnumC39932IxF.A03;
        } else {
            if (iOrdinal2 != 1) {
                throw C18N.A16();
            }
            enumC39932IxF = EnumC39932IxF.A02;
        }
        i1z.A07 = enumC39932IxF;
        i1z.A0D = this.A09;
        Function1 function12 = this.A0B;
        i1z.A0C = function12 == null ? null : AbstractC165607oQ.A0b(function12);
        InterfaceC44241KtN interfaceC44241KtN2 = this.A08;
        i1z.A0c(A05(this, i1z, interfaceC44241KtN2 != null ? interfaceC44241KtN2.AAm(c41681s6) : null));
        return i1z;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41797Jnk c41797JnkA0d = AbstractC36438HSt.A0d(c479229a);
        C03G c03gA0x = AbstractC22352AkD.A0x();
        return AbstractC36439HSu.A0S(new RunnableC43080KXc(c41797JnkA0d, this, c479229a, c03gA0x), "FDSProfilePhotoKComponent", c03gA0x);
    }
}
