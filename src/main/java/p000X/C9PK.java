package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.platformmetadata.types.persona.MessagePlatformPersona;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.typingattribution.TypingAttributionData;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$style.C01942;
import com.facebook.user.model.UserKey;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ExecutorService;

/* renamed from: X.9PK */
/* loaded from: classes5.dex */
public final class C9PK extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC187048r6 A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C181708gt A02;

    public C9PK() {
        super("TypingItemComponent");
    }

    @Override // p000X.AbstractC63432tz
    public AbstractC51872Rq A0P(C41681s6 c41681s6) {
        C181708gt c181708gt = this.A02;
        C24750yX.A0I(c41681s6, c181708gt);
        List list = c181708gt.A02;
        int iMin = Math.min(list.size(), 3);
        String[] strArr = new String[iMin];
        for (int i = 0; i < iMin; i++) {
            ParticipantInfo participantInfo = ((C201399h5) list.get(i)).A00;
            strArr[i] = participantInfo == null ? null : AbstractC10760Rg.A0Z("TypingTile", participantInfo.A0G.f3830id);
        }
        float dimension = AbstractC165607oQ.A09(c41681s6).getDimension(C01882._name_removed__res_0x7f190015) * 1.8f;
        EnumC51922Rv enumC51922Rv = EnumC51922Rv.GLOBAL;
        C51932Rw c51932RwA01 = AbstractC51872Rq.A01(enumC51922Rv, (String[]) Arrays.copyOf(strArr, iMin));
        c51932RwA01.A03(C2IU.A08);
        c51932RwA01.A01(dimension);
        C51932Rw c51932RwA012 = AbstractC51872Rq.A01(enumC51922Rv, (String[]) Arrays.copyOf(strArr, iMin));
        c51932RwA012.A03(C2IU.A00);
        c51932RwA012.A02(0.0f);
        C51932Rw c51932RwA013 = AbstractC51872Rq.A01(enumC51922Rv, (String[]) Arrays.copyOf(strArr, iMin));
        AnonymousClass488 anonymousClass488 = C2IU.A07;
        c51932RwA013.A03(anonymousClass488);
        C51932Rw c51932RwA00 = AbstractC51872Rq.A00(enumC51922Rv, "TypingDots");
        c51932RwA00.A03(anonymousClass488);
        return new C123295rH(c51932RwA01, c51932RwA012, c51932RwA013, c51932RwA00);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:146:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x01bb  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) throws Resources.NotFoundException {
        int i;
        int i2;
        int i3;
        String str;
        C26u c26u;
        int iAs4;
        Message message;
        ThreadKey threadKey;
        long jA0w;
        String strValueOf;
        AbstractC62122ri abstractC62122riA3q;
        String str2;
        C9QQ c9qq = (C9QQ) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A00;
        C181708gt c181708gt = this.A02;
        InterfaceC187048r6 interfaceC187048r6 = this.A01;
        boolean z = c9qq.A01;
        Uri uri = c9qq.A00;
        C18P.A1I(fbUserSession, c181708gt);
        C24750yX.A0G(interfaceC187048r6, 3);
        C271918d c271918dA00 = C271918d.A00(67502);
        C0NH c0nhA0O = C18P.A0O();
        C272118f.A01(67268);
        C51282Os c51282Os = (C51282Os) C1C7.A02(null, fbUserSession, 16785);
        IT4 it4 = new IT4();
        C9IV c9iv = new C9IV(it4, c41681s6, 0, 0);
        c9iv.A01 = it4;
        c9iv.A00 = c41681s6;
        Integer num = C0RG.A01;
        c9iv.A01.A00 = new PorterDuffColorFilter(interfaceC187048r6.B2I(num), PorterDuff.Mode.SRC_ATOP);
        Context context = c41681s6.A0C;
        Resources resources = context.getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(C01882._name_removed__res_0x7f19000a);
        TypingAttributionData typingAttributionDataA00 = c181708gt.A00();
        C1GB c1gbA2N = null;
        if (!((typingAttributionDataA00 == null || (((str2 = typingAttributionDataA00.A02) == null || str2.length() == 0) && typingAttributionDataA00.A03 == null)) ? false : true) || z) {
            i = C01882._name_removed__res_0x7f19002c;
            i2 = C01882._name_removed__res_0x7f19002c;
            i3 = 2132344837;
        } else {
            TypingAttributionData typingAttributionDataA002 = c181708gt.A00();
            if (typingAttributionDataA002 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            String str3 = typingAttributionDataA002.A02;
            if (str3 == null || str3.length() == 0) {
                str3 = typingAttributionDataA002.A03;
            }
            if (uri == null) {
                InterfaceC22275Aiv interfaceC22275AivA00 = AbstractC203339kc.A00(str3);
                if (interfaceC22275AivA00 == null || (iAs4 = interfaceC22275AivA00.As4()) == -1) {
                    c26u = null;
                } else {
                    C26u c26uA01 = C26D.A01(c41681s6, null, 0);
                    c26uA01.A1R(iAs4 == 0 ? null : c26uA01.A01.A0C.getDrawable(iAs4));
                    c26u = c26uA01;
                }
                message = c181708gt.A00;
                if (message != null && (threadKey = message.A0V) != null) {
                    C206219qK c206219qK = (C206219qK) c271918dA00.get();
                    C06A c06a = new C06A(0);
                    c06a.put("attribution_type", str3);
                    if (ThreadKey.A0q(threadKey)) {
                        jA0w = threadKey.A0w();
                    } else {
                        long j = threadKey.A05;
                        long j2 = threadKey.A02;
                        jA0w = Math.min(j, j2);
                        long jMax = Math.max(j, j2);
                        if (jA0w != jMax) {
                            StringBuilder sbA0k = AnonymousClass001.A0k();
                            sbA0k.append(jA0w);
                            sbA0k.append(':');
                            sbA0k.append(jMax);
                            strValueOf = sbA0k.toString();
                        }
                        c06a.put("thread_id", strValueOf);
                        C35291fi c35291fi = (C35291fi) C273418w.A0D(c206219qK.A00);
                        if (C9AY.A00 == null) {
                            synchronized (C9AY.class) {
                                if (C9AY.A00 == null) {
                                    C9AY.A00 = new C9AY(c35291fi);
                                }
                            }
                        }
                        abstractC62122riA3q = C9AY.A00.A00.A3q("messenger_attributed_typing_received");
                        if (abstractC62122riA3q.A0C()) {
                            abstractC62122riA3q.A09("pigeon_reserved_keyword_module", "messenger_attributed_typing_logger");
                            abstractC62122riA3q.A0B(c06a);
                            abstractC62122riA3q.A03();
                        }
                    }
                    strValueOf = String.valueOf(jA0w);
                    c06a.put("thread_id", strValueOf);
                    C35291fi c35291fi2 = (C35291fi) C273418w.A0D(c206219qK.A00);
                    if (C9AY.A00 == null) {
                    }
                    abstractC62122riA3q = C9AY.A00.A00.A3q("messenger_attributed_typing_received");
                    if (abstractC62122riA3q.A0C()) {
                    }
                }
                if (c26u == null) {
                    c26u.A1K(C01882._name_removed__res_0x7f190009);
                    c26u.A1A(C01882._name_removed__res_0x7f190009);
                    c26u.A1z(AnonymousClass277.RIGHT, C01882._name_removed__res_0x7f190004);
                    c26u.A1z(AnonymousClass277.END, C01882._name_removed__res_0x7f190004);
                    c1gbA2N = c26u.A2N();
                    i = C01882._name_removed__res_0x7f190004;
                    i2 = C01882._name_removed__res_0x7f19001b;
                    i3 = C01882._name_removed__res_0x7f190004;
                }
            } else {
                TypingAttributionData typingAttributionDataA003 = c181708gt.A00();
                if (typingAttributionDataA003 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                if (typingAttributionDataA003.A01 != -1) {
                    C53E c53eA06 = C53C.A06(c41681s6);
                    C53G c53gA0E = AbstractC165607oQ.A0E();
                    ((HTF) c53gA0E).A05 = C53V.A05;
                    AbstractC165617oR.A18(c53eA06, c53gA0E);
                    c53eA06.A2T(CallerContext.A0B("TypingItemComponentSpec"));
                    c53eA06.A2S(C53Y.A01(C2F8.A01(uri).A04()));
                    c26u = c53eA06;
                }
                message = c181708gt.A00;
                if (message != null) {
                    C206219qK c206219qK2 = (C206219qK) c271918dA00.get();
                    C06A c06a2 = new C06A(0);
                    c06a2.put("attribution_type", str3);
                    if (ThreadKey.A0q(threadKey)) {
                    }
                    strValueOf = String.valueOf(jA0w);
                    c06a2.put("thread_id", strValueOf);
                    C35291fi c35291fi22 = (C35291fi) C273418w.A0D(c206219qK2.A00);
                    if (C9AY.A00 == null) {
                    }
                    abstractC62122riA3q = C9AY.A00.A00.A3q("messenger_attributed_typing_received");
                    if (abstractC62122riA3q.A0C()) {
                    }
                }
                if (c26u == null) {
                }
            }
        }
        int dimension = ((int) resources.getDimension(C01882._name_removed__res_0x7f190004)) - 1;
        boolean z2 = c181708gt.A03;
        int i4 = R.attr._name_removed__res_0x7f0409dd;
        if (z2) {
            i4 = R.attr._name_removed__res_0x7f0409dc;
        }
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.FLEX_START;
        anonymousClass273A01.A2S(enumC49622Gn);
        anonymousClass273A01.A2R(C28u.FLEX_END);
        AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A012.A1L(C01882._name_removed__res_0x7f19001b);
        List list = c181708gt.A02;
        int size = list.size() > 3 ? 2 : list.size() - 1;
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        shapeDrawable.getPaint().setColor(interfaceC187048r6.BJE());
        int i5 = 0;
        while (i5 < list.size() && i5 < 3) {
            ParticipantInfo participantInfo = ((C201399h5) list.get(i5)).A00;
            if (participantInfo == null) {
                c0nhA0O.DBI("TypingItemComponent", "Participant info passed to TypingItemComponent was null");
                i5++;
            } else {
                C53482Zy c53482ZyA05 = C53462Zw.A05(c41681s6, C01942._name_removed__res_0x7f1f021a);
                Message message2 = c181708gt.A00;
                ThreadKey threadKey2 = message2 != null ? message2.A0V : null;
                UserKey userKey = participantInfo.A0G;
                MessagePlatformPersona messagePlatformPersona = ((C201399h5) list.get(i5)).A01;
                if (messagePlatformPersona == null || (str = messagePlatformPersona.A02) == null) {
                    str = null;
                }
                c53482ZyA05.A2P(C51282Os.A00(threadKey2, c51282Os, userKey, str, null));
                c53482ZyA05.A1A(C01882._name_removed__res_0x7f190020);
                c53482ZyA05.A1K(C01882._name_removed__res_0x7f190020);
                c53482ZyA05.A1Q(shapeDrawable);
                C53462Zw c53462Zw = c53482ZyA05.A01;
                c53462Zw.A03 = 2132344911;
                c53482ZyA05.A2C(AbstractC10760Rg.A0Z("TypingTile", userKey.f3830id));
                c53482ZyA05.A2L(AbstractC165617oR.A0u(c41681s6, participantInfo.A0A.A00, 2132030946));
                c53482ZyA05.A0S();
                c53462Zw.A0D = EnumC53562a6.TWO_LETTER;
                c53462Zw.A08 = C2I4.A02.A00(context);
                c53462Zw.A02 = interfaceC187048r6.BJE();
                c53462Zw.A06 = interfaceC187048r6.B0P().BCT();
                c53462Zw.A04 = interfaceC187048r6.Af5().A01;
                if (i5 != size) {
                    c53482ZyA05.A1z(AnonymousClass277.START, C01882._name_removed__res_0x7f190098);
                }
                anonymousClass273A012.A2O(c53482ZyA05);
                i5++;
            }
        }
        AnonymousClass271 anonymousClass271 = anonymousClass273A012.A00;
        anonymousClass271.A05 = true;
        anonymousClass273A01.A2P(anonymousClass271);
        AnonymousClass273 anonymousClass273A013 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A013.A2S(enumC49622Gn);
        anonymousClass273A013.A2U();
        anonymousClass273A013.A1y(AnonymousClass277.TOP, anonymousClass273A013.A02.A04(i4));
        AnonymousClass277 anonymousClass277 = AnonymousClass277.END;
        anonymousClass273A013.A1z(anonymousClass277, C01882._name_removed__res_0x7f190091);
        anonymousClass273A013.A21(AnonymousClass277.START, i);
        anonymousClass273A013.A21(anonymousClass277, i2);
        anonymousClass273A013.A1O(i3);
        C179548cE c179548cE = new C179548cE(c41681s6, new C179538cD());
        c179548cE.A2P(interfaceC187048r6.AcU(EnumC84603wV.A02, num));
        C1289965x c1289965x = new C1289965x();
        c1289965x.A00(dimensionPixelOffset);
        if (z2) {
            dimensionPixelOffset = resources.getDimensionPixelOffset(2132344832);
        }
        c1289965x.A03(dimensionPixelOffset);
        c179548cE.A2Q(new C1290065y(c1289965x));
        c179548cE.A0R();
        c179548cE.A1v(AnonymousClass277.ALL, 0.0f);
        anonymousClass273A013.A2O(c179548cE);
        anonymousClass273A013.A2P(c1gbA2N);
        anonymousClass273A013.A2O(c9iv);
        anonymousClass273A013.A2C("TypingDots");
        anonymousClass273A01.A2O(anonymousClass273A013);
        anonymousClass273A01.A0S();
        anonymousClass273A01.A20(AnonymousClass277.BOTTOM, dimension);
        return anonymousClass273A01.A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C9QQ();
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00b8  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        Boolean bool;
        String str;
        C9QQ c9qq = (C9QQ) abstractC64162vT;
        FbUserSession fbUserSession = this.A00;
        C181708gt c181708gt = this.A02;
        C24750yX.A0G(c41681s6, 0);
        C18O.A1M(fbUserSession, 3, c181708gt);
        C271918d c271918dA00 = C271918d.A00(67127);
        TypingAttributionData typingAttributionDataA00 = c181708gt.A00();
        if (typingAttributionDataA00 == null || (((str = typingAttributionDataA00.A02) == null || str.length() == 0) && typingAttributionDataA00.A03 == null)) {
            bool = false;
        } else {
            TypingAttributionData typingAttributionDataA002 = c181708gt.A00();
            if (typingAttributionDataA002 == null) {
                throw AnonymousClass001.A0O();
            }
            long j = typingAttributionDataA002.A01;
            if (j != -1) {
                bool = true;
                synchronized ("TypingItemComponentSpec") {
                    C207359sm c207359sm = (C207359sm) c271918dA00.get();
                    C206189qF c206189qF = new C206189qF(c41681s6);
                    GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                    graphQlQueryParamSetA0U.A06("page_id", String.valueOf(j));
                    graphQlQueryParamSetA0U.A05("page_profile_image_size", Integer.valueOf(AbstractC165627oS.A05(c207359sm.A00)));
                    C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C9FD.class, null, "PageIconQuery", null, "fbandroid", null, 164050102, 0, 206185455L, 206185455L, false, true));
                    c84793wtA0F.A0C(604800L);
                    c84793wtA0F.A0B(604800L);
                    C1E6.A0E(new C191138zB(c206189qF, 1), C1O9.A02(fbUserSession).A03(c84793wtA0F), (ExecutorService) C273418w.A0D(c207359sm.A02));
                }
            }
        }
        c9qq.A01 = bool.booleanValue();
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A02, this.A01};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
