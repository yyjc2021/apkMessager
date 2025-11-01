package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.8lA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C183988lA extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC187048r6 A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C177528Vl A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC21989Adm A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C183978l9 A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C181488gO A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Capabilities A06;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A07;

    public C183988lA() {
        super("ReactionsPileComponent");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == -69083285) {
            C183988lA c183988lA = (C183988lA) c89744Gn.A00.A01;
            C181488gO c181488gO = c183988lA.A05;
            InterfaceC21989Adm interfaceC21989Adm = c183988lA.A03;
            Capabilities capabilities = c183988lA.A06;
            C18Q.A0W(c181488gO, interfaceC21989Adm, capabilities);
            interfaceC21989Adm.CO2(c181488gO, capabilities);
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) throws Resources.NotFoundException {
        InterfaceC22243AiN interfaceC22243AiN;
        Context context;
        String strA0s;
        FbUserSession fbUserSession = this.A00;
        InterfaceC187048r6 interfaceC187048r6 = this.A01;
        C177528Vl c177528Vl = this.A02;
        C181488gO c181488gO = this.A05;
        InterfaceC21989Adm interfaceC21989Adm = this.A03;
        boolean z = this.A07;
        final String strA0O = c41681s6.A0O();
        final FbUserSession fbUserSession2 = this.A00;
        final InterfaceC187048r6 interfaceC187048r62 = this.A01;
        final C183978l9 c183978l9 = this.A04;
        Object obj = new Object(fbUserSession2, interfaceC187048r62, c183978l9, strA0O) { // from class: X.8lF
            public final FbUserSession A00;
            public final InterfaceC187048r6 A01;
            public final C183978l9 A02;
            public final String A03;

            {
                this.A03 = strA0O;
                this.A00 = fbUserSession2;
                this.A01 = interfaceC187048r62;
                this.A02 = c183978l9;
            }

            /* JADX WARN: Code restructure failed: missing block: B:13:0x0020, code lost:
            
                if (r1.equals(r0) == false) goto L14;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public boolean equals(Object obj2) {
                if (this != obj2) {
                    if (obj2 != null && (obj2 instanceof C184038lF)) {
                        C184038lF c184038lF = (C184038lF) obj2;
                        if (C24750yX.areEqual(this.A03, c184038lF.A03)) {
                            FbUserSession fbUserSession3 = this.A00;
                            FbUserSession fbUserSession4 = c184038lF.A00;
                            if (fbUserSession3 == null) {
                                if (fbUserSession4 != null) {
                                    return false;
                                }
                            }
                            InterfaceC187048r6 interfaceC187048r63 = this.A01;
                            InterfaceC187048r6 interfaceC187048r64 = c184038lF.A01;
                            if (interfaceC187048r63 != null) {
                                if (!interfaceC187048r63.equals(interfaceC187048r64)) {
                                    return false;
                                }
                            } else if (interfaceC187048r64 != null) {
                                return false;
                            }
                            C183978l9 c183978l92 = this.A02;
                            C183978l9 c183978l93 = c184038lF.A02;
                            if (c183978l92 != null) {
                                if (!c183978l92.equals(c183978l93)) {
                                    return false;
                                }
                            } else if (c183978l93 != null) {
                                return false;
                            }
                        }
                    }
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return Arrays.hashCode(new Object[]{this.A03, this.A00, this.A01, this.A02, getClass()});
            }
        };
        Drawable drawableAWd = (Drawable) c41681s6.A0N(obj, strA0O, 0);
        if (drawableAWd == null) {
            FbUserSession fbUserSession3 = this.A00;
            C183978l9 c183978l92 = this.A04;
            C24750yX.A0G(fbUserSession3, 1);
            C24750yX.A0G(c183978l92, 3);
            C165827om c165827om = C165827om.A00;
            Context context2 = c41681s6.A0C;
            C24750yX.A0C(context2);
            drawableAWd = c165827om.AWd(context2, c183978l92, false);
            c41681s6.A0U(obj, drawableAWd, strA0O, 0);
        }
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(interfaceC187048r6, 2);
        C24750yX.A0G(c177528Vl, 3);
        C24750yX.A0G(c181488gO, 4);
        C24750yX.A0G(interfaceC21989Adm, 5);
        AbstractC272018e.A05(65848);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A1Q(drawableAWd);
        anonymousClass273A01.A1a(c41681s6.A06(C1GE.A03, C183988lA.class, "ReactionsPileComponent", null, -69083285));
        if (C101734oz.A00(fbUserSession)) {
            interfaceC22243AiN = c177528Vl.A01;
            int iBms = interfaceC22243AiN.Bms();
            int iBmt = interfaceC22243AiN.Bmt();
            context = c41681s6.A0C;
            if (iBms == 1) {
                Resources resources = context.getResources();
                Integer numValueOf = Integer.valueOf(iBmt);
                Set setB8h = interfaceC22243AiN.B8h();
                StringBuilder sbA0k = AnonymousClass001.A0k();
                Iterator it = setB8h.iterator();
                while (it.hasNext()) {
                    AbstractC49542Gf.A08(AnonymousClass001.A0h(it), sbA0k, true);
                }
                strA0s = resources.getQuantityString(R.plurals._name_removed__res_0x7f12007c, iBmt, numValueOf, C24750yX.A03(sbA0k));
            } else {
                Integer numValueOf2 = Integer.valueOf(iBmt);
                Set setB8h2 = interfaceC22243AiN.B8h();
                StringBuilder sbA0k2 = AnonymousClass001.A0k();
                Iterator it2 = setB8h2.iterator();
                while (it2.hasNext()) {
                    AbstractC49542Gf.A08(AnonymousClass001.A0h(it2), sbA0k2, true);
                }
                strA0s = AbstractC165617oR.A0s(context, numValueOf2, C24750yX.A03(sbA0k2), 2132025846);
            }
        } else {
            context = c41681s6.A0C;
            Resources resources2 = context.getResources();
            interfaceC22243AiN = c177528Vl.A01;
            int iBmt2 = interfaceC22243AiN.Bmt();
            Integer numValueOf3 = Integer.valueOf(iBmt2);
            Resources resources3 = context.getResources();
            C24750yX.A0C(resources3);
            strA0s = resources2.getQuantityString(R.plurals._name_removed__res_0x7f12007b, iBmt2, C0RB.A00(resources3, numValueOf3, Integer.valueOf(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE), true, true, false));
        }
        C24750yX.A0C(strA0s);
        anonymousClass273A01.A2L(strA0s);
        anonymousClass273A01.A28("android.widget.Button");
        C28u c28u = C28u.CENTER;
        anonymousClass273A01.A2R(c28u);
        C184058lH c184058lH = new C184058lH(c41681s6, new C184048lG());
        C184048lG c184048lG = c184058lH.A01;
        c184048lG.A00 = fbUserSession;
        BitSet bitSet = c184058lH.A02;
        bitSet.set(0);
        c184048lG.A02 = c177528Vl;
        bitSet.set(2);
        c184048lG.A01 = interfaceC187048r6;
        bitSet.set(4);
        c184048lG.A04 = c181488gO;
        bitSet.set(1);
        c184048lG.A03 = interfaceC21989Adm;
        bitSet.set(3);
        c184058lH.A21(AnonymousClass277.VERTICAL, C01882._name_removed__res_0x7f190008);
        AbstractC88894Cm.A05(bitSet, c184058lH.A03, 5);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            c184058lH.A0D();
        }
        anonymousClass273A01.A2P(c184048lG);
        if (!interfaceC22243AiN.BRK()) {
            C2HE c2heA05 = C2H9.A05(c41681s6, 0);
            c2heA05.A21(AnonymousClass277.START, 2132344911);
            c2heA05.A21(AnonymousClass277.BOTTOM, C01882._name_removed__res_0x7f19002f);
            c2heA05.A2Q();
            c2heA05.A1o(c28u);
            C24750yX.A0C(context);
            c2heA05.A2q(C0RB.A00(C18N.A0F(context), Integer.valueOf(interfaceC22243AiN.Bmt()), Integer.valueOf(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE), true, true, false));
            c2heA05.A2n(z ? C29V.A09 : C29V.A0B);
            InterfaceC187048r6.A00(interfaceC187048r6, c2heA05);
            c2heA05.A2o(C29T.A05);
            anonymousClass273A01.A2P(c2heA05.A2N());
        }
        anonymousClass273A01.A2R(c28u);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.START;
        c177528Vl.BRK();
        anonymousClass273A01.A21(anonymousClass277, C01882._name_removed__res_0x7f190058);
        anonymousClass273A01.A21(AnonymousClass277.END, C01882._name_removed__res_0x7f190058);
        return anonymousClass273A01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A04, this.A00, Boolean.valueOf(this.A07), this.A05, this.A03, this.A02, this.A01, this.A06};
    }
}
