package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.inject.FbInjector;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.MarketplaceThreadData;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.profile.logging.ContextualProfileLoggingData;
import com.google.common.collect.RegularImmutableMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;

/* renamed from: X.8V9 */
/* loaded from: classes5.dex */
public final class C8V9 extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public AbstractC10740Re A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C0X0 A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C0X0 A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC182638if A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C177408Us A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC187048r6 A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EnumC28011By A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ThreadKey A08;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ThreadSummary A09;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC30148EAi A0A;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public User A0B;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC78183kB A0C;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Capabilities A0D;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public CharSequence A0E;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A0F;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0G;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0H;
    public static final CallerContext A0I = CallerContext.A0B("ContextBannerComponentImplSpec");
    public static final List A0K = AbstractC16250gj.A1H(C1CQ.CAN_REQUEST, C1CQ.INCOMING_REQUEST, C1CQ.OUTGOING_REQUEST, C1CQ.ARE_FRIENDS);
    public static final C273418w A0J = C273518x.A00(66918);

    public C8V9() {
        super("ContextBannerComponentImpl");
    }

    public static final void A05(Context context, C0X0 c0x0, FbUserSession fbUserSession, ThreadKey threadKey, C8VI c8vi, User user) {
        c8vi.A03(context, c0x0, fbUserSession, threadKey, user, new ContextualProfileLoggingData(null, RegularImmutableMap.A03, AbstractC93724aA.A00(103), "button", true));
    }

    public static final void A06(FbUserSession fbUserSession, C26u c26u, C41681s6 c41681s6, MigColorScheme migColorScheme) {
        C114035Wo c114035WoA06 = C114025Wn.A06(c41681s6);
        c114035WoA06.A2Q(fbUserSession);
        c114035WoA06.A2L(c41681s6.A0P(2132020847));
        c114035WoA06.A2T(c41681s6.A0P(2132020847));
        c114035WoA06.A1s(AnonymousClass277.TOP, EnumC45451zD.A04.A00());
        c114035WoA06.A2R(migColorScheme);
        c114035WoA06.A1a(c41681s6.A06(C1GE.A03, C8V9.class, "ContextBannerComponentImpl", null, 1992347778));
        c26u.A2O(c114035WoA06);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A07(C41681s6 c41681s6, @Prop ThreadKey threadKey, @Prop User user, @Prop C0X0 c0x0, C8VC c8vc, @Prop boolean z, @Prop FbUserSession fbUserSession, View view) {
        String str;
        C18O.A1M(threadKey, 1, c8vc);
        C24750yX.A0G(fbUserSession, 6);
        AbstractC272018e.A05(67715);
        Context contextA00 = C41681s6.A00(c41681s6);
        C273418w c273418wA01 = C273318u.A01(contextA00, 65790);
        C273418w c273418wA00 = C273518x.A00(99585);
        C271918d c271918dA00 = C271918d.A00(82505);
        AbstractC272018e.A05(67335);
        C2BJ c2bjA00 = C2B3.A00(contextA00, fbUserSession, C2B8.A0O);
        if (!c2bjA00.A0G()) {
            if (user != null) {
            }
            if (c0x0 != null) {
                return;
            } else {
                return;
            }
        }
        C272118f.A01(66086);
        if (C18N.A1X(C1CO.A03(), 72343308148090705L)) {
            c2bjA00.A03();
        }
        if (user != null) {
            C24750yX.A0C(user.A17);
        }
        if (c0x0 != null || user == null) {
            return;
        }
        C182438iG c182438iG = (C182438iG) C1C7.A05(fbUserSession, 67789);
        Executor executorA1F = AbstractC93734aB.A1F(16421);
        if (c182438iG.A00 != null) {
            C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c182438iG.A01), "graph_thread_header_action");
            if (c62112rgA0A.isSampled() && (str = c182438iG.A00) != null) {
                c62112rgA0A.A7f("session_id", str);
                C62112rg.A07(c62112rgA0A, "action", 1);
                c62112rgA0A.Beo();
            }
        }
        C22583Ao2 c22583Ao2 = (C22583Ao2) c271918dA00.get();
        C2KL c2kl = C2KL.SINGLE_CLICK;
        C2KN c2kn = C2KN.A0W;
        C2KO c2ko = C2KO.A1H;
        EnumC81693qi enumC81693qi = EnumC81693qi.A1Q;
        C2KS c2ks = C2KS.A06;
        String str2 = user.A17;
        c22583Ao2.A03(enumC81693qi, c2kn, c2ko, c2ks, c2kl, AbstractC93734aB.A09(str2), z);
        if (C18N.A1X(C1CO.A08(), 36325123994310786L)) {
            ((C134926Uo) C272118f.A01(68487)).A01(c2kn.toString());
        }
        if (user.A0D()) {
            C1E6.A0E(new AOS(view, c0x0, fbUserSession, c273418wA00, c273418wA01, c41681s6, threadKey, user), c8vc.A03(fbUserSession, str2), executorA1F);
            return;
        } else {
            A05(contextA00, c0x0, fbUserSession, threadKey, (C8VI) C273418w.A0D(c273418wA01), user);
            return;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x000e  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AbstractC51872Rq A0P(C41681s6 c41681s6) {
        int i;
        InterfaceC182638if interfaceC182638if = this.A04;
        User user = this.A0B;
        if (user != null) {
            i = !user.A0C() ? 3 : 4;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add("main_context_item");
        if (interfaceC182638if != null) {
            for (int i2 = 0; interfaceC182638if.AnY().size() > i2 && i > i2; i2++) {
                arrayList.add(AbstractC10760Rg.A0V("secondary_context_item", i2));
            }
        }
        EnumC51922Rv enumC51922Rv = EnumC51922Rv.GLOBAL;
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        C51932Rw c51932RwA01 = AbstractC51872Rq.A01(enumC51922Rv, (String[]) Arrays.copyOf(strArr, strArr.length));
        c51932RwA01.A03(C2IU.A00);
        c51932RwA01.A01(0.0f);
        C51932Rw c51932RwA012 = AbstractC51872Rq.A01(enumC51922Rv, "name", "tile");
        c51932RwA012.A03(C2IU.A08);
        return new C123295rH(c51932RwA01, c51932RwA012);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        String str;
        String str2;
        MarketplaceThreadData marketplaceThreadData;
        String str3;
        String strLocaleSafe;
        InterfaceC15950gF c14530dk;
        switch (c89744Gn.A01) {
            case -1263183385:
                C8V9 c8v9 = (C8V9) c89744Gn.A00.A01;
                FbUserSession fbUserSession = c8v9.A03;
                ThreadKey threadKey = c8v9.A08;
                C24750yX.A0G(fbUserSession, 1);
                C24750yX.A0G(threadKey, 2);
                C182528iT c182528iT = (C182528iT) C1C7.A02(null, fbUserSession, 67224);
                C182538iU c182538iU = c182528iT.A01;
                if (c182538iU != null && c182538iU.A00 != 0) {
                    ThreadKey threadKey2 = c182538iU.A01;
                    if (threadKey2 != null) {
                        if (threadKey.equals(threadKey2)) {
                            ((UserFlowLogger) c182538iU.A03.A00.get()).flowEndSuccess(c182538iU.A00);
                            c182538iU.A00 = 0L;
                        }
                    }
                    C24750yX.A0O("activeThreadKey");
                    throw C0RU.createAndThrow();
                }
                C182548iV c182548iV = c182528iT.A00;
                if (c182548iV != null && C182548iV.A00(c182548iV)) {
                    ThreadKey threadKey3 = c182548iV.A00;
                    if (threadKey3 != null) {
                        if (threadKey.equals(threadKey3)) {
                            C273418w.A0C(c182548iV.A01).markerEnd(431691035, (short) 2);
                            return null;
                        }
                    }
                    C24750yX.A0O("activeThreadKey");
                    throw C0RU.createAndThrow();
                }
                return null;
            case -1131012487:
                C177408Us c177408Us = ((C8V9) c89744Gn.A00.A01).A05;
                if (c177408Us != null) {
                    C8Ug c8Ug = (C8Ug) AbstractC29061Hl.A06(c177408Us.A00, 67976);
                    boolean zA03 = C5T5.A03(c177408Us.A03);
                    ThreadKey threadKey4 = c177408Us.A02;
                    C62112rg c62112rgA00 = C1NF.A00((C1NF) ((InterfaceC12540aG) c8Ug.A00.A00.get()), C1OD.A02, "msg_null_thread_impression");
                    if (c62112rgA00.isSampled()) {
                        c62112rgA00.A5N("is_xac_thread", Boolean.valueOf(zA03));
                        c62112rgA00.A5N("is_group_thread", Boolean.valueOf(threadKey4.A1L()));
                        C177328Uh c177328Uh = new C177328Uh();
                        c177328Uh.A07("id", String.valueOf(threadKey4.A0w()));
                        c177328Uh.A07("key", threadKey4.A0z());
                        c177328Uh.A01(AbstractC77253iK.A00(threadKey4), "type");
                        c62112rgA00.A7h(c177328Uh, "thread");
                        c62112rgA00.Beo();
                        return null;
                    }
                }
                return null;
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            case -951491897:
                C8V9 c8v92 = (C8V9) c89744Gn.A00.A01;
                FbUserSession fbUserSession2 = c8v92.A03;
                ThreadKey threadKey5 = c8v92.A08;
                C24750yX.A0G(fbUserSession2, 1);
                C24750yX.A0G(threadKey5, 2);
                C62112rg c62112rgA002 = C1NF.A00((C1NF) AbstractC93754aD.A0K(), C1OD.A02, "ucd_msgr_on_thread_link_impression");
                if (c62112rgA002.isSampled()) {
                    c62112rgA002.A6X("consumer_id", Long.valueOf(threadKey5.A05));
                    c62112rgA002.Beo();
                    return null;
                }
                return null;
            case -907723685:
                C177408Us c177408Us2 = ((C8V9) c89744Gn.A00.A01).A05;
                if (c177408Us2 != null && c177408Us2.A06.A00(23)) {
                    ThreadSummary threadSummary = c177408Us2.A03;
                    if (threadSummary != null) {
                        if (((C180958fI) AbstractC272018e.A05(101073)).A03()) {
                            User user = c177408Us2.A05;
                            if (user != null && AbstractC34394GLv.A02(user)) {
                                return null;
                            }
                        } else if (threadSummary.Adv().equals(C2MO.A0A)) {
                            return null;
                        }
                    }
                    FbUserSession fbUserSession3 = c177408Us2.A00;
                    InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                    ThreadKey threadKey6 = c177408Us2.A02;
                    if (ThreadKey.A0o(threadKey6) && C18N.A1X(interfaceC90164IoA08, 36311105222544133L)) {
                        ((Fg1) C28231Dh.A01(C41681s6.A00(c177408Us2.A01), 99832)).A00(fbUserSession3, threadKey6);
                        return null;
                    }
                    User user2 = c177408Us2.A05;
                    boolean z = user2 != null && user2.A1k;
                    if (threadSummary != null && (marketplaceThreadData = threadSummary.A0l) != null && (str3 = marketplaceThreadData.A05) != null) {
                        Context context = c177408Us2.A01.A0C;
                        PackageManager packageManager = context.getApplicationContext().getPackageManager();
                        boolean z2 = false;
                        if (packageManager != null) {
                            Intent launchIntentForPackage = packageManager.getLaunchIntentForPackage("com.facebook.katana");
                            Intent launchIntentForPackage2 = packageManager.getLaunchIntentForPackage(AnonymousClass000.A00(28));
                            if (launchIntentForPackage != null || launchIntentForPackage2 != null) {
                                z2 = true;
                            }
                        }
                        String strA00 = AbstractC93724aA.A00(116);
                        if (z2) {
                            strLocaleSafe = StringFormatUtil.formatStrLocaleSafe(C33651cP.A0X, Uri.encode(str3), strA00);
                            c14530dk = new C15450fI(new C16070gR("android.intent.action.VIEW"), C0RG.A0N);
                        } else {
                            strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("https://www.facebook.com/marketplace/item/%s/?refCode=%s", Uri.encode(str3), strA00);
                            c14530dk = new C14530dk();
                        }
                        c14530dk.Bd4(context, AbstractC93734aB.A0H(strLocaleSafe));
                        return null;
                    }
                    if (!z) {
                        C182438iG c182438iG = (C182438iG) AbstractC29061Hl.A06(fbUserSession3, 67789);
                        if (c182438iG.A00 != null) {
                            C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c182438iG.A01), "graph_thread_header_action");
                            if (c62112rgA0A.isSampled() && (str2 = c182438iG.A00) != null) {
                                c62112rgA0A.A7f("session_id", str2);
                                C62112rg.A07(c62112rgA0A, "action", 2);
                                c62112rgA0A.Beo();
                            }
                        }
                        c177408Us2.A04.CgB(0);
                        return null;
                    }
                }
                return null;
            case -656345590:
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq = c1gf.A01;
                C41681s6 c41681s6 = c1gf.A00;
                C8V9 c8v93 = (C8V9) c4aq;
                FbUserSession fbUserSession4 = c8v93.A03;
                C0X0 c0x0 = c8v93.A02;
                C24750yX.A0G(c41681s6, 0);
                C18P.A1I(fbUserSession4, c0x0);
                AbstractC202299ii.A00(C41681s6.A00(c41681s6), c0x0, C9ZT.IN_THREAD_PROFILE_SECTION);
                return null;
            case 1840809157:
                User user3 = (User) c89744Gn.A03[0];
                if (user3 != null) {
                    AbstractC272018e.A05(68011);
                    String str4 = user3.A17;
                    if (str4 != null) {
                        AbstractC18180ln.A0g(str4);
                        return null;
                    }
                }
                return null;
            case 1992347778:
                C1GF c1gf2 = c89744Gn.A00;
                C4AQ c4aq2 = c1gf2.A01;
                C41681s6 c41681s62 = c1gf2.A00;
                C8V9 c8v94 = (C8V9) c4aq2;
                A07(c41681s62, c8v94.A08, c8v94.A0B, c8v94.A02, ((C8VB) AbstractC165617oR.A0K(c41681s62)).A00, false, c8v94.A03, ((C4b5) obj).A00);
                return null;
            case 2032563062:
                FbUserSession fbUserSession5 = ((C8V9) c89744Gn.A00.A01).A03;
                C24750yX.A0G(fbUserSession5, 1);
                C182438iG c182438iG2 = (C182438iG) C1C7.A02(null, fbUserSession5, 67789);
                if (c182438iG2.A00 != null) {
                    C62112rg c62112rgA003 = C1NF.A00((C1NF) ((InterfaceC12540aG) c182438iG2.A01.A00.get()), C1OD.A02, "graph_thread_header_load");
                    if (c62112rgA003.isSampled() && (str = c182438iG2.A00) != null) {
                        c62112rgA003.A7f("session_id", str);
                        c62112rgA003.Beo();
                        return null;
                    }
                }
                return null;
            case 2075248981:
                View view = ((C4b5) obj).A00;
                View.OnClickListener onClickListener = (View.OnClickListener) c89744Gn.A03[0];
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    return null;
                }
                return null;
            default:
                return null;
        }
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C0X0 c0x0 = this.A02;
        C0X0 c0x02 = this.A01;
        CharSequence charSequence = this.A0E;
        InterfaceC182638if interfaceC182638if = this.A04;
        InterfaceC78183kB interfaceC78183kB = this.A0C;
        ThreadKey threadKey = this.A08;
        ThreadSummary threadSummary = this.A09;
        User user = this.A0B;
        Capabilities capabilities = this.A0D;
        EnumC28011By enumC28011By = this.A07;
        InterfaceC187048r6 interfaceC187048r6 = this.A06;
        FbUserSession fbUserSession = this.A03;
        C177408Us c177408Us = this.A05;
        boolean z = this.A0G;
        boolean z2 = this.A0H;
        String str = this.A0F;
        InterfaceC30148EAi interfaceC30148EAi = this.A0A;
        AbstractC10740Re abstractC10740Re = this.A00;
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0G(c0x0, 1);
        C24750yX.A0G(c0x02, 2);
        C24750yX.A0G(charSequence, 3);
        C24750yX.A0G(interfaceC78183kB, 5);
        C24750yX.A0G(threadKey, 6);
        C24750yX.A0G(capabilities, 9);
        C24750yX.A0G(enumC28011By, 10);
        C24750yX.A0G(interfaceC187048r6, 11);
        C24750yX.A0G(fbUserSession, 12);
        C8V7 c8v7 = (C8V7) AbstractC272018e.A05(66597);
        C8VD c8vd = (C8VD) AbstractC272018e.A05(66598);
        C8VE c8ve = (C8VE) AbstractC272018e.A05(67944);
        AbstractC272018e.A05(68571);
        AbstractC272018e.A05(67698);
        C8VG c8vg = (C8VG) AbstractC272018e.A05(66599);
        C8VH c8vh = (C8VH) AbstractC272018e.A05(67715);
        Context context = c41681s6.A0C;
        C24750yX.A0C(context);
        C8VI c8vi = (C8VI) AbstractC272018e.A07(context, 65790);
        C8VC c8vc = (C8VC) AbstractC272018e.A05(99586);
        C8VJ c8vj = (C8VJ) C272118f.A01(66524);
        C1YA c1ya = (C1YA) C272118f.A01(67656);
        MigColorScheme migColorSchemeB0P = interfaceC187048r6.B0P();
        C24750yX.A0C(migColorSchemeB0P);
        AA2 aa2 = null;
        if (threadSummary != null) {
            AbstractC272018e.A05(68495);
            Context contextA00 = FbInjector.A00();
            C24750yX.A0C(contextA00);
            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
            FbUserSession fbUserSession2 = C19p.A07;
            if (!((C34331dm) C272118f.A01(67365)).A03(C1BN.A06(interfaceC90234Iy), 46) || C2TH.A04(threadSummary)) {
                ThreadKey threadKey2 = threadSummary.A0i;
                if ((ThreadKey.A0n(threadKey2) || ThreadKey.A0a(threadKey2)) && ((threadSummary.A29 || C2TH.A07(threadSummary)) && !((Boolean) c8vg.A00.A00.get()).booleanValue())) {
                    aa2 = (AA2) AbstractC272018e.A05(66986);
                }
            }
        }
        return AbstractC21078A2b.A00(abstractC10740Re, c0x0, c0x02, c1ya, fbUserSession, c8vh, c41681s6, c8vc, c8v7, c8vd, interfaceC182638if, c177408Us, aa2, interfaceC187048r6, c8ve, enumC28011By, threadKey, threadSummary, interfaceC30148EAi, c8vj, c8vi, migColorSchemeB0P, user, interfaceC78183kB, capabilities, charSequence, str, interfaceC187048r6.BOV(), z, z2);
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C8VB();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C8VB c8vb = (C8VB) abstractC64162vT;
        Object objA05 = AbstractC272018e.A05(99586);
        if (objA05 != null) {
            c8vb.A00 = (C8VC) objA05;
        }
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A0D, this.A01, this.A04, this.A03, this.A07, this.A02, this.A0A, C18N.A0g(), Boolean.valueOf(this.A0G), this.A05, this.A0B, Boolean.valueOf(this.A0H), this.A08, this.A09, this.A0C, this.A06, this.A0E, this.A0F};
    }
}
