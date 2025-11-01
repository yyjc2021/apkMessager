package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.privacy.zone.policy.ZonePolicy;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.7x0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C170077x0 extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.DIMEN_SIZE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 10)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C1GB A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C6BA A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EnumC51172Oe A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Capabilities A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C6ER A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC164647mX A08;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C170097x2 A09;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public List A0A;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0B;

    public C170077x0() {
        super("SenderTileComponent");
        this.A0B = true;
    }

    @Override // p000X.AbstractC63432tz
    public AbstractC51872Rq A0P(C41681s6 c41681s6) {
        C51932Rw c51932RwA00 = AbstractC51872Rq.A00(EnumC51922Rv.LOCAL, "sender_tile");
        c51932RwA00.A03(C2IU.A00);
        c51932RwA00.A02(0.0f);
        return c51932RwA00;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
        } else if (i == 1499561651) {
            C1GF c1gf = c89744Gn.A00;
            C4AQ c4aq = c1gf.A01;
            C41681s6 c41681s6 = c1gf.A00;
            View view = ((C4b5) obj).A00;
            C170077x0 c170077x0 = (C170077x0) c4aq;
            InterfaceC164647mX interfaceC164647mX = c170077x0.A08;
            MigColorScheme migColorScheme = c170077x0.A04;
            String strA0O = c41681s6.A0O();
            FbUserSession fbUserSession = c170077x0.A01;
            InterfaceC164647mX interfaceC164647mX2 = c170077x0.A08;
            Capabilities capabilities = c170077x0.A06;
            List list = c170077x0.A0A;
            C201549hN c201549hN = new C201549hN();
            c201549hN.A03 = strA0O;
            c201549hN.A00 = fbUserSession;
            c201549hN.A02 = interfaceC164647mX2;
            c201549hN.A01 = capabilities;
            c201549hN.A04 = list;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            ImmutableList immutableListA01 = (ImmutableList) c41681s6.A0N(c201549hN, strA0O, 1);
            if (immutableListA01 == null) {
                InterfaceC164647mX interfaceC164647mX3 = c170077x0.A08;
                Capabilities capabilities2 = c170077x0.A06;
                List list2 = c170077x0.A0A;
                AbstractC93764aE.A0j(1, interfaceC164647mX3, capabilities2, list2);
                ImmutableList.Builder builder = ImmutableList.builder();
                for (Object obj2 : list2) {
                    if (((InterfaceC22188AhH) obj2).D8Z(capabilities2, interfaceC164647mX3)) {
                        builder.add(obj2);
                    }
                }
                immutableListA01 = C1C4.A01(builder);
                c41681s6.A0U(c201549hN, immutableListA01, strA0O, 1);
            }
            AbstractC165637oT.A11(1, interfaceC164647mX, migColorScheme, view);
            InterfaceC22188AhH interfaceC22188AhH = (InterfaceC22188AhH) AbstractC12100Xa.A0Z(immutableListA01);
            if (interfaceC22188AhH != null) {
                interfaceC22188AhH.Bux(AbstractC93734aB.A0B(view), view, interfaceC164647mX);
                return null;
            }
            EOX eoxA01 = ((GQ3) AbstractC272018e.A05(68400)).A01(view, migColorScheme);
            Iterator<E> it = immutableListA01.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i3 = i2 + 1;
                if (i2 < 0) {
                    AbstractC16250gj.A1L();
                    throw C0RU.createAndThrow();
                }
                eoxA01.A04.add(0, i2, i2, ((InterfaceC22188AhH) next).Az1(C41681s6.A00(c41681s6), interfaceC164647mX));
                i2 = i3;
            }
            A8O a8o = new A8O();
            a8o.A02 = immutableListA01;
            a8o.A01 = interfaceC164647mX;
            a8o.A00 = view;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            eoxA01.A01 = a8o;
            eoxA01.A01();
            return null;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0084  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        boolean z;
        boolean z2;
        C53322Zi c53322ZiA2N;
        int iIntValue;
        FbUserSession fbUserSession = this.A01;
        C1GB c1gb = this.A02;
        InterfaceC164647mX interfaceC164647mX = this.A08;
        MigColorScheme migColorScheme = this.A04;
        C6ER c6er = this.A07;
        int i = this.A00;
        boolean z3 = this.A0B;
        final String strA0O = c41681s6.A0O();
        final FbUserSession fbUserSession2 = this.A01;
        final C170097x2 c170097x2 = this.A09;
        final EnumC51172Oe enumC51172Oe = this.A05;
        final C6BA c6ba = this.A03;
        Object obj = new Object(fbUserSession2, c6ba, enumC51172Oe, c170097x2, strA0O) { // from class: X.7xs
            public final FbUserSession A00;
            public final C6BA A01;
            public final EnumC51172Oe A02;
            public final C170097x2 A03;
            public final String A04;

            {
                this.A04 = strA0O;
                this.A00 = fbUserSession2;
                this.A03 = c170097x2;
                this.A02 = enumC51172Oe;
                this.A01 = c6ba;
            }

            /* JADX WARN: Code restructure failed: missing block: B:13:0x0020, code lost:
            
                if (r1.equals(r0) == false) goto L14;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public boolean equals(Object obj2) {
                if (this != obj2) {
                    if (obj2 != null && (obj2 instanceof C170607xs)) {
                        C170607xs c170607xs = (C170607xs) obj2;
                        if (C24750yX.areEqual(this.A04, c170607xs.A04)) {
                            FbUserSession fbUserSession3 = this.A00;
                            FbUserSession fbUserSession4 = c170607xs.A00;
                            if (fbUserSession3 == null) {
                                if (fbUserSession4 != null) {
                                    return false;
                                }
                            }
                            C170097x2 c170097x22 = this.A03;
                            C170097x2 c170097x23 = c170607xs.A03;
                            if (c170097x22 != null) {
                                if (!c170097x22.equals(c170097x23)) {
                                    return false;
                                }
                            } else if (c170097x23 != null) {
                                return false;
                            }
                            EnumC51172Oe enumC51172Oe2 = this.A02;
                            EnumC51172Oe enumC51172Oe3 = c170607xs.A02;
                            if (enumC51172Oe2 != null) {
                                if (!enumC51172Oe2.equals(enumC51172Oe3)) {
                                    return false;
                                }
                            } else if (enumC51172Oe3 != null) {
                                return false;
                            }
                            C6BA c6ba2 = this.A01;
                            C6BA c6ba3 = c170607xs.A01;
                            if (c6ba2 != null) {
                                if (!c6ba2.equals(c6ba3)) {
                                    return false;
                                }
                            } else if (c6ba3 != null) {
                                return false;
                            }
                        }
                    }
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return Arrays.hashCode(new Object[]{this.A04, this.A00, this.A03, this.A02, this.A01, getClass()});
            }
        };
        InterfaceC78183kB interfaceC78183kB = (InterfaceC78183kB) c41681s6.A0N(obj, strA0O, 0);
        if (interfaceC78183kB == null) {
            C170097x2 c170097x22 = this.A09;
            EnumC51172Oe enumC51172Oe2 = this.A05;
            C6BA c6ba2 = this.A03;
            C24750yX.A0G(c170097x22, 1);
            C24750yX.A0G(enumC51172Oe2, 2);
            C24750yX.A0G(c6ba2, 3);
            interfaceC78183kB = (InterfaceC78183kB) C6E1.A00(AbstractC130916Dv.A00(new C187578s3(0, c6ba2, enumC51172Oe2, c170097x22), ZonePolicy.A0F), C0RG.A0H);
            c41681s6.A0U(obj, interfaceC78183kB, strA0O, 0);
        }
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(c1gb, 2);
        C24750yX.A0G(interfaceC164647mX, 3);
        C24750yX.A0G(migColorScheme, 4);
        C24750yX.A0G(c6er, 5);
        C24750yX.A0G(interfaceC78183kB, 9);
        if (c6er != C6ER.A03) {
            z = c6er == C6ER.A05;
        }
        if (interfaceC164647mX instanceof C113955Wf) {
            C113955Wf c113955Wf = (C113955Wf) interfaceC164647mX;
            C24750yX.A0G(c113955Wf, 0);
            Integer num = c113955Wf.A09;
            z2 = num != null && ((iIntValue = num.intValue()) == 1 || iIntValue == 17);
        }
        if (z) {
            C53332Zj c53332ZjA05 = C53322Zi.A05(c41681s6);
            c53332ZjA05.A2P(fbUserSession);
            c53332ZjA05.A1o(C28u.FLEX_END);
            c53332ZjA05.A28("android.widget.ImageView");
            c53332ZjA05.A0Z(0.0f);
            c53332ZjA05.A1a(c41681s6.A06(C1GE.A03, C170077x0.class, "SenderTileComponent", null, 1499561651));
            c53332ZjA05.A17(2132032889);
            c53332ZjA05.A2Q(AbstractC53282Ze.A04);
            c53332ZjA05.A2S(interfaceC78183kB);
            c53332ZjA05.A2R(migColorScheme);
            c53332ZjA05.A2C(z3 ? "sender_tile" : "");
            c53332ZjA05.A1n(EnumC51922Rv.LOCAL);
            if (z2) {
                c53332ZjA05.A0R();
                c53332ZjA05.A12(0.0f);
                c53332ZjA05.A1v(AnonymousClass277.LEFT, 0.0f);
                c53332ZjA05.A1v(AnonymousClass277.START, 0.0f);
            }
            c53332ZjA05.A1s(AnonymousClass277.END, EnumC45451zD.A04.A00());
            c53332ZjA05.A1y(AnonymousClass277.BOTTOM, i);
            c53322ZiA2N = c53332ZjA05.A2N();
        } else {
            c53322ZiA2N = null;
        }
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A1t(AnonymousClass277.START, z ? 0.0f : 28.0f + EnumC45451zD.A04.A00());
        anonymousClass273A01.A2P(c53322ZiA2N);
        anonymousClass273A01.A2P(c1gb);
        anonymousClass273A01.A0Y(1.0f);
        return anonymousClass273A01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A06, this.A04, this.A01, null, this.A08, this.A09, this.A07, Integer.valueOf(this.A00), this.A02, Boolean.valueOf(this.A0B), this.A05, this.A0A, this.A03};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        C170077x0 c170077x0 = (C170077x0) super.makeShallowCopy();
        c170077x0.A02 = AbstractC93754aD.A0R(c170077x0.A02);
        return c170077x0;
    }
}
