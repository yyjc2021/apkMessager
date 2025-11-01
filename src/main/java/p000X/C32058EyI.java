package p000X;

import android.content.Context;
import android.graphics.RectF;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$dimen.C01882;
import java.util.BitSet;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import redex.C$StoreFenceHelper;

/* renamed from: X.EyI */
/* loaded from: classes7.dex */
public final class C32058EyI extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EJK A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EH0 A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC36408HRi A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C33194FlV A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EKN A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C33195FlW A06;
    public static final AtomicBoolean A07 = new AtomicBoolean();
    public static final AtomicLong A0B = new AtomicLong();
    public static final AtomicInteger A08 = new AtomicInteger();
    public static final AtomicLong A0A = new AtomicLong();
    public static final AtomicInteger A09 = new AtomicInteger();

    public C32058EyI() {
        super("StoryViewerReactionStickerContainerComponent");
    }

    public static C31824Etz A05(C41681s6 c41681s6) {
        C32058EyI c32058EyI = new C32058EyI();
        C31824Etz c31824Etz = new C31824Etz(c32058EyI, c41681s6, 0, 0);
        c31824Etz.A03 = new String[]{"bucket", "bucketEvents", "delegate", "fbUserSession", "loggingDelegate", "storyCard", "storyCardOverlay"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(7);
        c31824Etz.A02 = bitSetA1D;
        c31824Etz.A01 = c32058EyI;
        c31824Etz.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c31824Etz;
    }

    public static void A06(C41681s6 c41681s6, int i) {
        if (c41681s6.A02 != null) {
            c41681s6.A0T(AbstractC22360AkL.A0S(Integer.valueOf(i)), "updateState:StoryViewerReactionStickerContainerComponent.updateAffordanceAnimationState");
        }
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == 829436257) {
            A0A.set(C18P.A0P().now());
            A07.set(false);
            A08.set(0);
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C58462jc c58462jcA0K;
        HT4 ht4A0J;
        C58462jc c58462jcAcP;
        C32067EyR c32067EyR = (C32067EyR) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A00;
        InterfaceC36408HRi interfaceC36408HRi = this.A03;
        EJK ejk = this.A01;
        EKN ekn = this.A05;
        C33194FlV c33194FlV = this.A04;
        C33195FlW c33195FlW = this.A06;
        EH0 eh0 = this.A02;
        int i = c32067EyR.A00;
        boolean zA1W = AbstractC93744aC.A1W(fbUserSession);
        AbstractC22363AkO.A0u(2, interfaceC36408HRi, ekn, c33194FlV, c33195FlW);
        C24750yX.A0G(eh0, 7);
        Context contextA00 = C41681s6.A00(c41681s6);
        C271918d c271918dA0J = AbstractC22352AkD.A0J(contextA00, 101161);
        C273418w c273418wA01 = C273318u.A01(contextA00, 101162);
        C273418w c273418wA0d = AbstractC93734aB.A0d();
        C273418w c273418wA012 = C273318u.A01(contextA00, 99060);
        C273418w c273418wA00 = C27791Ba.A00(contextA00, 131261);
        C273418w c273418wA002 = C273518x.A00(101149);
        C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession, 99359);
        C273418w c273418wA022 = AbstractC29061Hl.A02(fbUserSession, 101145);
        EIG eig = (EIG) interfaceC36408HRi;
        C58462jc c58462jcA00 = AbstractC33166Fl3.A00((EJN) eig.A06.get());
        if (ejk != null) {
            c58462jcA0K = C18N.A0K(ejk, 61559079, 2074280461);
            if (c58462jcA0K != null) {
                ht4A0J = C18N.A0J(c58462jcA0K, C58462jc.class, 1445967214, 150936519);
            }
            if (c58462jcA00 != null || c58462jcA0K == null || c58462jcAcP == null || ht4A0J == null) {
                return null;
            }
            if (eig.A01.A0G != null) {
                c41681s6.A06(C1GE.A03, C32058EyI.class, "StoryViewerReactionStickerContainerComponent", null, 829436257);
            }
            HashMap mapA0w = AnonymousClass001.A0w();
            C4GG c4ggA0l = ECI.A0l(ht4A0J, C58462jc.class, 1616278368, -1101511134);
            while (c4ggA0l.hasNext()) {
                HT4 ht4A0V = AbstractC93734aB.A0V(c4ggA0l);
                mapA0w.put(ht4A0V.A0u(GraphQLStringDefUtil.A00(), "GraphQLInspirationsAnimationAssetType"), ht4A0V.A0L(93121264, C58462jc.class, 1919293208));
            }
            EKY eky = (EKY) c271918dA0J.get();
            EIM eimAyG = interfaceC36408HRi.AyG();
            if (eimAyG == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            int i2 = eimAyG.A02;
            EIM eimAyG2 = interfaceC36408HRi.AyG();
            if (eimAyG2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            EKZ ekzA03 = eky.A03(fbUserSession, c58462jcAcP, new IFC(i2, eimAyG2.A01, zA1W ? 1 : 0), null, contextA00.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19002f) * 2);
            C32043Ey3 c32043Ey3 = new C32043Ey3();
            C31823Ety c31823Ety = new C31823Ety(c32043Ey3, c41681s6, zA1W ? 1 : 0, zA1W ? 1 : 0);
            c31823Ety.A03 = new String[]{"affordanceAnimationState", "affordanceAsset", "fbUserSession", "listener", "onTouchListener"};
            BitSet bitSetA1D = AbstractC93734aB.A1D(5);
            c31823Ety.A02 = bitSetA1D;
            c31823Ety.A01 = c32043Ey3;
            c31823Ety.A00 = c41681s6;
            bitSetA1D.clear();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c32043Ey3.A02 = fbUserSession;
            bitSetA1D.set(2);
            c31823Ety.A2F(zA1W);
            c31823Ety.A0R();
            RectF rectF = ekzA03.A01;
            c31823Ety.A1J((int) rectF.width());
            c31823Ety.A19((int) rectF.height());
            c31823Ety.A0j((float) ekzA03.A00);
            c31823Ety.A22(AnonymousClass277.TOP, (int) rectF.top);
            c31823Ety.A22(AnonymousClass277.START, (int) rectF.left);
            Object obj = mapA0w.get("AFFORDANCE");
            if (obj == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            C32043Ey3 c32043Ey32 = c31823Ety.A01;
            c32043Ey32.A03 = (C58462jc) obj;
            BitSet bitSet = c31823Ety.A02;
            bitSet.set(1);
            c32043Ey32.A00 = i;
            bitSet.set(zA1W ? 1 : 0);
            c32043Ey32.A04 = new C33819FwG(c41681s6);
            bitSet.set(3);
            c31823Ety.A2A("sticker_affordance");
            c32043Ey32.A01 = new ViewOnTouchListenerC34514Gam(fbUserSession, c58462jcA0K, c273418wA022, c273418wA0d, c273418wA01, c273418wA012, c273418wA002, c273418wA02, c273418wA00, c41681s6, eh0, interfaceC36408HRi, c33194FlV, ekn, mapA0w);
            bitSet.set(4);
            AbstractC88894Cm.A05(bitSet, c31823Ety.A03, 5);
            c31823Ety.A0D();
            return c31823Ety.A01;
        }
        c58462jcA0K = null;
        ht4A0J = null;
        c58462jcAcP = ejk == null ? null : ejk.AcP();
        if (c58462jcA00 != null) {
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C32067EyR();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        ((C32067EyR) abstractC64162vT).A00 = 0;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A06, this.A05, this.A00, this.A04, this.A03, this.A01};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
