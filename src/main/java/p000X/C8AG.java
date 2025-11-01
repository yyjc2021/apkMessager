package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import java.util.Arrays;
import java.util.BitSet;
import kotlin.jvm.functions.Function1;

/* renamed from: X.8AG, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8AG extends AbstractC63432tz {
    public static final C6BA A0J = C6BA.A01;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ThreadKey A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C6BA A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC22258Aie A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public GBm A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C137926d9 A08;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC875945w A09;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C207499t2 A0A;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC22136AgM A0B;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC21908AcS A0C;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A0D;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Function1 A0E;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0F;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0G;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0H;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0I;

    public C8AG() {
        super("AudioMessageWaveformsPlayerWrapperComponent");
        this.A04 = A0J;
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        C45111yW c45111yWA00 = AbstractC45101yV.A00(c45111yW);
        c45111yWA00.A03(C53582a8.class, new C53582a8(195771409088126L));
        return c45111yWA00;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == 2003752247) {
            C2KK c2kk = (C2KK) obj;
            C4AQ c4aq = c89744Gn.A00.A01;
            int i2 = c2kk.A04;
            int i3 = c2kk.A05;
            C8AG c8ag = (C8AG) c4aq;
            String str = c8ag.A0D;
            Function1 function1 = c8ag.A0E;
            if (i2 > 0 && i3 > 0 && function1 != null) {
                function1.invoke(str);
            }
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A02;
        InterfaceC21908AcS interfaceC21908AcS = this.A0C;
        boolean z = this.A0H;
        boolean z2 = this.A0I;
        C137926d9 c137926d9 = this.A08;
        GBm gBm = this.A07;
        InterfaceC875945w interfaceC875945w = this.A09;
        MigColorScheme migColorScheme = this.A05;
        boolean z3 = this.A0F;
        ThreadKey threadKey = this.A03;
        InterfaceC22258Aie interfaceC22258Aie = this.A06;
        boolean z4 = this.A0G;
        int i = this.A00;
        int i2 = this.A01;
        InterfaceC22136AgM interfaceC22136AgM = this.A0B;
        C6BA c6ba = this.A04;
        C207499t2 c207499t2 = this.A0A;
        final String strA0O = c41681s6.A0O();
        Object obj = new Object(strA0O) { // from class: X.8AI
            public final String A00;

            {
                this.A00 = strA0O;
            }

            public boolean equals(Object obj2) {
                return this == obj2 || (obj2 != null && (obj2 instanceof C8AI) && C24750yX.areEqual(this.A00, ((C8AI) obj2).A00));
            }

            public int hashCode() {
                return Arrays.hashCode(new Object[]{this.A00, getClass()});
            }
        };
        C57162hE c57162hE = (C57162hE) c41681s6.A0N(obj, strA0O, 0);
        if (c57162hE == null) {
            c57162hE = new C57162hE();
            c41681s6.A0U(obj, c57162hE, strA0O, 0);
        }
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(interfaceC21908AcS, 2);
        C24750yX.A0G(c137926d9, 5);
        C24750yX.A0G(gBm, 6);
        C24750yX.A0G(interfaceC875945w, 7);
        C24750yX.A0G(migColorScheme, 8);
        C24750yX.A0G(threadKey, 10);
        C24750yX.A0G(c6ba, 16);
        C8AK c8ak = new C8AK(c41681s6, new C8AJ());
        C8AJ c8aj = c8ak.A01;
        c8aj.A02 = fbUserSession;
        BitSet bitSet = c8ak.A02;
        bitSet.set(3);
        c8ak.A1G(C01882._name_removed__res_0x7f190057);
        c8aj.A00 = i;
        c8aj.A01 = i2;
        c8aj.A0G = z4;
        c8ak.A1m(c57162hE);
        c8aj.A0C = interfaceC22136AgM;
        c8aj.A0D = interfaceC21908AcS;
        bitSet.set(6);
        c8aj.A0H = z;
        bitSet.set(5);
        c8aj.A0I = z2;
        bitSet.set(9);
        c8aj.A07 = interfaceC22258Aie;
        c8aj.A09 = c137926d9;
        bitSet.set(0);
        c8aj.A08 = gBm;
        bitSet.set(7);
        c8aj.A05 = c6ba;
        c8aj.A0A = interfaceC875945w;
        bitSet.set(2);
        c8aj.A06 = migColorScheme;
        bitSet.set(1);
        c8aj.A0F = z3;
        bitSet.set(4);
        c8aj.A04 = threadKey;
        bitSet.set(8);
        c8ak.A1k(c41681s6.A06(C1GE.A03, C8AG.class, "AudioMessageWaveformsPlayerWrapperComponent", null, 2003752247));
        c8aj.A0B = c207499t2;
        C8AL c8al = (C8AL) ((AbstractC187088rA) ((C131016Ek) interfaceC21908AcS).A00).B09(C6RK.A00);
        if (c8al == null) {
            C8AJ c8ajA2N = c8ak.A2N();
            C24750yX.A0F(c8ajA2N);
            return c8ajA2N;
        }
        C29Y c29y = C29X.A02;
        C2GD c2gd = C2GD.ABSOLUTE;
        Integer num = C0RG.A0Y;
        C29X c29xA01 = C61692qy.A01(null, num, c2gd, 1);
        C28u c28u = C28u.FLEX_END;
        Integer num2 = C0RG.A00;
        C29X c29xA00 = C61672qw.A00(C61692qy.A01(c29xA01, num2, c28u, 1), num2, 30.0f, 0);
        long jA04 = AbstractC165617oR.A04();
        C29X c29xA0J = AbstractC165637oT.A0J(C61682qx.A00(C61682qx.A00(c29xA00, num, 1, jA04), C0RG.A0j, 1, jA04), 70.0d, 0);
        C21076A1m c21076A1m = new C21076A1m(c8al);
        C206619r1 c206619r1 = new C206619r1(c21076A1m);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c8aj.A0E = c206619r1;
        c8ak.A0K();
        c26uA01.A2P(c8ak.A2N());
        return AbstractC165607oQ.A0X(c26uA01, new C196659Ok(fbUserSession, c29xA0J, c21076A1m));
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A06, this.A08, Integer.valueOf(this.A00), this.A05, this.A09, this.A02, Integer.valueOf(this.A01), Boolean.valueOf(this.A0F), Boolean.valueOf(this.A0G), Boolean.valueOf(this.A0H), this.A0B, this.A0D, this.A0E, this.A0A, this.A0C, this.A07, this.A03, this.A04, Boolean.valueOf(this.A0I)};
    }
}
