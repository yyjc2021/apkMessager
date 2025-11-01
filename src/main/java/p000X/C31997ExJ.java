package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import java.util.Collection;

/* renamed from: X.ExJ, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31997ExJ extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C45761zk A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C31738Erd A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC36401HRb A04;

    public C31997ExJ() {
        super("RestrictedListComponent");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == -153665466) {
            C4AQ c4aq = c89744Gn.A00.A01;
            View view = ((C4b5) obj).A00;
            C31738Erd c31738Erd = ((C31997ExJ) c4aq).A02;
            C18P.A1I(c31738Erd, view);
            c31738Erd.A00.onClick(view);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v4, types: [X.26u] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C1GB c1gbA2N;
        C31881Euy c31881Euy;
        ?? r5;
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A03;
        C31738Erd c31738Erd = this.A02;
        InterfaceC36401HRb interfaceC36401HRb = this.A04;
        C45761zk c45761zk = this.A01;
        C24750yX.A0G(c41681s6, 0);
        AbstractC22363AkO.A1U(fbUserSession, migColorScheme, c31738Erd, interfaceC36401HRb);
        C24750yX.A0G(c45761zk, 5);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        C31872Eup c31872EupA05 = C32019Exf.A05(c41681s6);
        C32019Exf c32019Exf = c31872EupA05.A01;
        c32019Exf.A00 = fbUserSession;
        BitSet bitSet = c31872EupA05.A02;
        bitSet.set(1);
        c32019Exf.A03 = migColorScheme;
        bitSet.set(0);
        c32019Exf.A05 = c31738Erd.A06;
        bitSet.set(3);
        c32019Exf.A04 = interfaceC36401HRb;
        bitSet.set(2);
        c32019Exf.A01 = c45761zk;
        c32019Exf.A02 = c31738Erd.A01;
        c26uA01.A2O(c31872EupA05);
        if (c31738Erd.A08) {
            C26u c26uA012 = C26D.A01(c41681s6, null, 0);
            AbstractC22353AkE.A1G(c26uA012, migColorScheme);
            c26uA012.A2V();
            c26uA012.A0K();
            c1gbA2N = ECL.A07(fbUserSession, c41681s6, migColorScheme);
            r5 = c26uA012;
        } else {
            if (!c31738Erd.A07.isEmpty()) {
                C2HE c2heA05 = C2H9.A05(c41681s6, 0);
                AbstractC22353AkE.A1G(c2heA05, migColorScheme);
                c2heA05.A2s(true);
                c2heA05.A2p(migColorScheme);
                AnonymousClass277 anonymousClass277 = AnonymousClass277.LEFT;
                EnumC45451zD enumC45451zD = EnumC45451zD.A03;
                c2heA05.A21(anonymousClass277, enumC45451zD.sizeRes);
                c2heA05.A21(AnonymousClass277.RIGHT, enumC45451zD.sizeRes);
                c2heA05.A2Z();
                c2heA05.A2V();
                c2heA05.A2q(c31738Erd.A02);
                c26uA01.A2O(c2heA05);
                C31881Euy c31881EuyA05 = C32014Exa.A05(c41681s6);
                c31881EuyA05.A2R(fbUserSession);
                AbstractC22353AkE.A1G(c31881EuyA05, migColorScheme);
                c31881EuyA05.A0K();
                c31881EuyA05.A2S(ImmutableList.copyOf((Collection) c31738Erd.A07));
                c31881Euy = c31881EuyA05;
                c26uA01.A2O(c31881Euy);
                return c26uA01.A00;
            }
            C26u c26uA013 = C26D.A01(c41681s6, null, 0);
            AbstractC22353AkE.A1G(c26uA013, migColorScheme);
            c26uA013.A2V();
            c26uA013.A0K();
            AnonymousClass277 anonymousClass2772 = AnonymousClass277.LEFT;
            EnumC45451zD enumC45451zD2 = EnumC45451zD.A03;
            c26uA013.A1t(anonymousClass2772, AbstractC165607oQ.A02(enumC45451zD2) * 3.0f);
            c26uA013.A1t(AnonymousClass277.RIGHT, AbstractC165607oQ.A02(enumC45451zD2) * 3.0f);
            C2HE c2heA052 = C2H9.A05(c41681s6, 0);
            AbstractC22353AkE.A1G(c2heA052, migColorScheme);
            c2heA052.A2p(migColorScheme);
            c2heA052.A2Q();
            c2heA052.A2Y();
            c2heA052.A2V();
            c2heA052.A2q(c31738Erd.A05);
            AbstractC165607oQ.A1L(c26uA013, c2heA052);
            C2HE c2heA0n = AbstractC165607oQ.A0n(c41681s6, migColorScheme, 0);
            AbstractC22358AkJ.A1P(c2heA0n, c31738Erd.A03);
            AbstractC22353AkE.A1G(c2heA0n, migColorScheme);
            c2heA0n.A2Q();
            c2heA0n.A1P(EnumC45451zD.A05.sizeRes);
            AbstractC165607oQ.A1L(c26uA013, c2heA0n);
            C2HE c2heA0n2 = AbstractC165607oQ.A0n(c41681s6, migColorScheme, 0);
            c2heA0n2.A2q(c31738Erd.A04);
            c2heA0n2.A2n(C29V.A07);
            c2heA0n2.A2b();
            c2heA0n2.A1A(C01882._name_removed__res_0x7f190015);
            c2heA0n2.A2g(2);
            c2heA0n2.A2Q();
            c2heA0n2.A2S();
            AbstractC93744aC.A1D(c2heA0n2, enumC45451zD2);
            c2heA0n2.A1a(c41681s6.A0E(C31997ExJ.class, "RestrictedListComponent", -153665466));
            c1gbA2N = c2heA0n2.A2N();
            r5 = c26uA013;
        }
        r5.A2P(c1gbA2N);
        c31881Euy = r5;
        c26uA01.A2O(c31881Euy);
        return c26uA01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A03, this.A00, this.A01, this.A04, this.A02};
    }
}
