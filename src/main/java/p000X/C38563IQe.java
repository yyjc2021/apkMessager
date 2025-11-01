package p000X;

import android.content.Context;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.IQe, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38563IQe extends C1H4 {
    public final C29X A00;
    public final CharSequence A01;
    public final Integer A02;
    public final Integer A03;
    public final Function0 A04;
    public final boolean A05;
    public final C29X A06;
    public final EnumC40033Iyx A07;
    public final EnumC40033Iyx A08;
    public final EnumC40033Iyx A09;
    public final EnumC40024Iyo A0A;
    public final EnumC40028Iys A0B;
    public final Integer A0C;
    public final Integer A0D;
    public final Integer A0E;

    public C38563IQe(C29X c29x, C29X c29x2, EnumC40033Iyx enumC40033Iyx, EnumC40033Iyx enumC40033Iyx2, EnumC40033Iyx enumC40033Iyx3, EnumC40024Iyo enumC40024Iyo, EnumC40028Iys enumC40028Iys, CharSequence charSequence, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Function0 function0, boolean z) {
        AbstractC22363AkO.A1U(charSequence, num, num2, num3);
        this.A01 = charSequence;
        this.A02 = num;
        this.A03 = num2;
        this.A0C = num3;
        this.A08 = enumC40033Iyx;
        this.A09 = enumC40033Iyx2;
        this.A0B = enumC40028Iys;
        this.A07 = enumC40033Iyx3;
        this.A05 = z;
        this.A0E = num4;
        this.A0D = num5;
        this.A04 = function0;
        this.A0A = enumC40024Iyo;
        this.A00 = c29x;
        this.A06 = c29x2;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        Integer num;
        Integer num2;
        C24750yX.A0G(c479229a, 0);
        C1BN.A0A();
        if (!C18N.A1X(C1CO.A08(), 36324604302022385L)) {
            CharSequence charSequence = this.A01;
            Integer num3 = this.A02;
            Integer num4 = this.A03;
            Integer num5 = this.A0C;
            EnumC40033Iyx enumC40033Iyx = this.A08;
            EnumC40033Iyx enumC40033Iyx2 = this.A09;
            EnumC40028Iys enumC40028Iys = this.A0B;
            EnumC40033Iyx enumC40033Iyx3 = this.A07;
            EnumC40024Iyo enumC40024Iyo = this.A0A;
            Integer num6 = this.A0E;
            Integer num7 = this.A0D;
            C18Q.A0W(num3, num4, num5);
            KKW kkw = new KKW();
            kkw.A05 = num3;
            kkw.A06 = num4;
            kkw.A07 = num5;
            kkw.A01 = enumC40033Iyx;
            kkw.A02 = enumC40033Iyx2;
            kkw.A04 = enumC40028Iys;
            kkw.A00 = enumC40033Iyx3;
            kkw.A03 = enumC40024Iyo;
            kkw.A09 = num6;
            kkw.A08 = num7;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            Function0 function0 = this.A04;
            boolean z = this.A05;
            C29X c29x = this.A06;
            if (c29x == null && (c29x = this.A00) == null) {
                c29x = null;
            }
            return new IR0(c29x, kkw, charSequence, charSequence, function0, z, false);
        }
        boolean zA00 = JGK.A00(AbstractC480329m.A00(c479229a));
        C45121yX c45121yXA00 = C2Y9.A00(InterfaceC44222Kt4.class);
        K5O k5o = new K5O();
        k5o.A00 = zA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C03R[] c03rArrA1b = AbstractC93754aD.A1b(c45121yXA00, k5o);
        Context contextA00 = AbstractC480329m.A00(c479229a);
        CharSequence charSequence2 = this.A01;
        int iIntValue = this.A03.intValue();
        if (iIntValue == 0) {
            num = C0RG.A00;
        } else if (iIntValue == 1) {
            num = C0RG.A01;
        } else if (iIntValue != 2) {
            if (iIntValue != 3) {
                if (iIntValue != 4) {
                    throw C18N.A16();
                }
                num = C0RG.A00;
            }
            num = C0RG.A01;
        } else {
            num = C0RG.A0C;
        }
        Function0 function02 = this.A04;
        boolean z2 = this.A05;
        int iIntValue2 = this.A02.intValue();
        if (iIntValue2 == 0) {
            num2 = C0RG.A00;
        } else {
            if (iIntValue2 != 1) {
                throw C18N.A16();
            }
            num2 = C0RG.A01;
        }
        C29X c29x2 = this.A00;
        C41192Jdg c41192Jdg = C41192Jdg.A00;
        C24750yX.A0C(c41192Jdg);
        AbstractC93764aE.A0j(1, charSequence2, num, num2);
        C24715BkG c24715BkG = new C24715BkG();
        c24715BkG.A02 = charSequence2;
        c24715BkG.A04 = num;
        c24715BkG.A03 = num2;
        c24715BkG.A06 = z2;
        c24715BkG.A05 = function02;
        c24715BkG.A01 = c41192Jdg;
        c24715BkG.A00 = c29x2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(C273318u.A01(contextA00, zA00 ? 66204 : 66205));
        C24750yX.A0G(migColorSchemeA0o, 1);
        C26209CYq c26209CYq = new C26209CYq();
        c26209CYq.A00 = migColorSchemeA0o;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C03R[] c03rArrA1b2 = AbstractC93754aD.A1b(C26209CYq.class, c26209CYq);
        C1GB c1gb = (C1GB) C43748KkW.A00(c24715BkG, 23).invoke();
        C24750yX.A0C(c1gb);
        return AbstractC22352AkD.A0V(AbstractC22352AkD.A0V(c1gb, c03rArrA1b2, null), null, c03rArrA1b);
    }
}
