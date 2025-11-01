package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.BitSet;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bxa */
/* loaded from: classes6.dex */
public final class C25498Bxa extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;
    public C52052Sj A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC44251wz A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC120715ma A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public E8T A05;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public List A06;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A07;
    public static final EnumC120715ma A09 = EnumC120715ma.A03;
    public static final EnumC44251wz A08 = EnumC44251wz.A04;

    public C25498Bxa() {
        super("MigSegmentedControl");
        this.A07 = true;
        this.A00 = -1;
        this.A04 = A09;
        this.A02 = A08;
    }

    public static BZY A05(C41681s6 c41681s6) {
        C25498Bxa c25498Bxa = new C25498Bxa();
        BZY bzy = new BZY(c25498Bxa, c41681s6, 0, 0);
        bzy.A03 = new String[]{"colorScheme", "tabs"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        bzy.A02 = bitSetA1D;
        bzy.A01 = c25498Bxa;
        bzy.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return bzy;
    }

    @NeverInline
    public static void A06(C41681s6 c41681s6, C57162hE c57162hE, int i) {
        C52052Sj eventTrigger = C1GB.getEventTrigger(c41681s6, -902554443, c57162hE);
        if (eventTrigger != null) {
            C27036Cnm c27036Cnm = new C27036Cnm();
            c27036Cnm.A00 = i;
            AbstractC165617oR.A1N(eventTrigger, c27036Cnm);
        }
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0M(C41681s6 c41681s6, int i, int i2) {
        String str;
        InterfaceC44603KzN interfaceC44603KzNACS;
        C25539ByF c25539ByF = (C25539ByF) AbstractC165617oR.A0K(c41681s6);
        List list = this.A06;
        MigColorScheme migColorScheme = this.A03;
        int i3 = this.A00;
        EnumC120715ma enumC120715ma = this.A04;
        boolean z = this.A07;
        EnumC44251wz enumC44251wz = this.A02;
        C57162hE c57162hE = c25539ByF.A00;
        C24750yX.A0G(list, 3);
        C24750yX.A0G(migColorScheme, 4);
        C24750yX.A0G(enumC120715ma, 6);
        C24750yX.A0G(enumC44251wz, 8);
        int size = list.size();
        if (size <= 0) {
            throw AnonymousClass001.A0P(AbstractC93724aA.A00(800));
        }
        C120755me c120755me = new C120755me(c41681s6, migColorScheme, false, false);
        if (i3 == -1) {
            i3 = 0;
        }
        FbUserSession fbUserSessionA09 = AbstractC93764aE.A09(c41681s6);
        ImmutableList.Builder builder = ImmutableList.builder();
        int size2 = list.size();
        for (int i4 = 0; i4 < size2; i4++) {
            builder.add((Object) ((EAM) list.get(i4)).Cq5(fbUserSessionA09, c120755me, AnonymousClass001.A1P(i4, i3)));
        }
        ImmutableList immutableListA01 = C1C4.A01(builder);
        Integer numA00 = AbstractC120805mj.A00(c41681s6, enumC120715ma, c120755me, immutableListA01, i);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        C25370BvW c25370BvW = new C25370BvW();
        BZG bzg = new BZG(c25370BvW, c41681s6, 0, 0);
        bzg.A03 = new String[]{"colorScheme", "initialSelectedTab", "initialTabComponents", "recyclerConfiguration", "recyclerInset", "tabRenderer", "tabSpacing", "tabs"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(8);
        bzg.A02 = bitSetA1D;
        bzg.A01 = c25370BvW;
        bzg.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c25370BvW.A07 = c120755me;
        bitSetA1D.set(5);
        c25370BvW.A0A = list;
        bitSetA1D.set(7);
        c25370BvW.A09 = immutableListA01;
        bitSetA1D.set(2);
        switch (numA00.intValue()) {
            case 0:
                str = "EVEN_WIDTH";
                break;
            case 1:
                str = "SCROLLABLE";
                break;
            default:
                str = "CENTERED";
                break;
        }
        String strA0V = AbstractC10760Rg.A0V(str, size);
        C25370BvW c25370BvW2 = bzg.A01;
        c25370BvW2.A08 = strA0V;
        c25370BvW2.A00 = i3;
        bzg.A02.set(1);
        bzg.A01.A03 = c41681s6.A0E(C25498Bxa.class, "MigSegmentedControl", 1560631762);
        int iIntValue = numA00.intValue();
        if (iIntValue != 0) {
            C2SW c2sw = new C2SW();
            c2sw.A01 = 0;
            if (iIntValue != 1) {
                C2SX c2sx = new C2SX();
                C44261x0 c44261x0A00 = AbstractC1287864x.A00();
                c44261x0A00.A04 = enumC44251wz;
                c44261x0A00.A08 = true;
                c2sx.A00 = c44261x0A00.A00();
                c2sw.A07 = c2sx.A00();
            } else {
                c2sw.A02 = Integer.MIN_VALUE;
            }
            interfaceC44603KzNACS = c2sw.ACS();
        } else {
            C59F c59f = new C59F();
            c59f.A01 = size;
            c59f.A02 = 1;
            interfaceC44603KzNACS = c59f.ACS();
        }
        bzg.A01.A05 = interfaceC44603KzNACS;
        bzg.A02.set(3);
        float fA00 = AbstractC120815mk.A00(numA00, size);
        C25370BvW c25370BvW3 = bzg.A01;
        C41731sB c41731sB = ((AbstractC88894Cm) bzg).A02;
        c25370BvW3.A02 = c41731sB.A01(fA00);
        bzg.A02.set(6);
        float f = AbstractC120815mk.A00;
        bzg.A01.A01 = c41731sB.A01(f);
        BitSet bitSet = bzg.A02;
        bitSet.set(4);
        C25370BvW c25370BvW4 = bzg.A01;
        c25370BvW4.A06 = migColorScheme;
        bitSet.set(0);
        bzg.A1m(c57162hE);
        c25370BvW4.A01 = c41731sB.A01(f);
        bzg.A02.set(4);
        bzg.A2M(z);
        c26uA01.A2P(bzg.A2N());
        c26uA01.A0a(48.0f);
        c26uA01.A2V();
        return c26uA01.A00;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == 1560631762) {
            C4AQ c4aq = c89744Gn.A00.A01;
            int i2 = ((C27036Cnm) obj).A00;
            E8T e8t = ((C25498Bxa) c4aq).A05;
            if (e8t != null) {
                e8t.CZ9(i2);
            }
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C25539ByF();
    }

    @Override // p000X.AbstractC63432tz
    public Object A0o(C52052Sj c52052Sj, Object obj, Object[] objArr) {
        if (c52052Sj.A02 == -902554443) {
            C41681s6 c41681s6 = c52052Sj.A00;
            int i = ((C27036Cnm) obj).A00;
            C52052Sj eventTrigger = C1GB.getEventTrigger(c41681s6, -1676137196, ((C25539ByF) AbstractC165617oR.A0K(c41681s6)).A00);
            if (eventTrigger != null) {
                C27036Cnm c27036Cnm = new C27036Cnm();
                c27036Cnm.A00 = i;
                AbstractC22352AkD.A1J(eventTrigger, c27036Cnm);
            }
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public void A0q(C41681s6 c41681s6, C44501xT c44501xT) {
        C52052Sj c52052Sj = this.A01;
        if (c52052Sj != null) {
            AbstractC22355AkG.A1I(c41681s6, c52052Sj, this, c44501xT);
        }
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        ((C25539ByF) abstractC64162vT).A00 = AbstractC22352AkD.A0Q();
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public boolean canMeasure() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A03, Boolean.valueOf(this.A07), Integer.valueOf(this.A00), this.A05, this.A06, this.A04, this.A02};
    }
}
