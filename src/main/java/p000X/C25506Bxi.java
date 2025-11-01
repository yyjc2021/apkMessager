package p000X;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.Layout;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.List;
import java.util.Locale;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bxi */
/* loaded from: classes6.dex */
public final class C25506Bxi extends AbstractC63432tz {
    public static final String[] A06 = {"gaming_profile", "gaming_user_locale"};

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public BOE A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C27516CwY A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A03;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public List A04;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A05;

    public C25506Bxi() {
        super("CoplayEditPermissionsComponent");
    }

    public static C89744Gn A05(C41681s6 c41681s6, String str) {
        return c41681s6.A0G(C25506Bxi.class, "CoplayEditPermissionsComponent", new Object[]{str}, 291627371);
    }

    /* JADX WARN: Removed duplicated region for block: B:135:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0179  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final AnonymousClass271 A06(FbUserSession fbUserSession, C41681s6 c41681s6, BOE boe, MigColorScheme migColorScheme, boolean z, boolean z2) {
        C23863BOq c23863BOqA0w;
        BOD bodA0w;
        C23863BOq c23863BOqA0w2;
        BOC bocA0x;
        BOD bodA0w2;
        C23863BOq c23863BOqA0w3;
        BOC bocA0x2;
        BOD bodA0w3;
        C23863BOq c23863BOqA0w4;
        BOC bocA0x3;
        HT4 ht4A0w;
        int i;
        C23863BOq c23863BOqA0w5;
        BOC bocA0x4;
        C23523BBo c23523BBoA0w;
        String strA0t;
        C23863BOq c23863BOqA0w6;
        HT4 ht4A0x;
        int i2;
        boolean z3;
        C23863BOq c23863BOqA0w7;
        C23863BOq c23863BOqA0w8;
        C23522BBn c23522BBnA0w;
        C23863BOq c23863BOqA0w9;
        C23522BBn c23522BBnA0w2;
        BOD bodA0w4;
        C23863BOq c23863BOqA0w10;
        String strA0t2 = null;
        BOD bodA0w5 = boe.A0w();
        if (bodA0w5 != null && bodA0w5.A0w() != null) {
            BOD bodA0w6 = boe.A0w();
            if (z2) {
                if (bodA0w6 != null && (c23863BOqA0w9 = bodA0w6.A0w()) != null && (c23522BBnA0w2 = c23863BOqA0w9.A0w()) != null && c23522BBnA0w2.A0t(715085080) != null && (bodA0w4 = boe.A0w()) != null && (c23863BOqA0w10 = bodA0w4.A0w()) != null && (ht4A0w = c23863BOqA0w10.A0w()) != null) {
                    i = 1331805594;
                    if (ht4A0w.A0t(i) != null) {
                        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
                        anonymousClass273A01.A2U();
                        anonymousClass273A01.A0x(8.0f);
                        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
                        c26uA01.A0J();
                        AnonymousClass277 anonymousClass277 = AnonymousClass277.RIGHT;
                        c26uA01.A1t(anonymousClass277, 16.0f);
                        C2HE c2heA0n = AbstractC165607oQ.A0n(c41681s6, migColorScheme, 0);
                        c2heA0n.A2q(z2 ? c41681s6.A0P(2132021024) : c41681s6.A0P(2132021023));
                        c2heA0n.A2U();
                        c2heA0n.A2c();
                        c26uA01.A2O(c2heA0n);
                        AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
                        anonymousClass273A012.A2U();
                        C57392hg c57392hgA05 = C56852gf.A05(c41681s6);
                        c57392hgA05.A1t(anonymousClass277, 8.0f);
                        c57392hgA05.A2R(migColorScheme);
                        c57392hgA05.A2Q(AbstractC53282Ze.A06);
                        BOD bodA0w7 = boe.A0w();
                        if (z2) {
                            if (bodA0w7 != null && (c23863BOqA0w8 = bodA0w7.A0w()) != null && (c23522BBnA0w = c23863BOqA0w8.A0w()) != null) {
                                strA0t = c23522BBnA0w.A0t(715085080);
                                if (strA0t != null) {
                                    Uri uriA04 = null;
                                    try {
                                        uriA04 = C0C4.A04(strA0t);
                                    } catch (SecurityException | UnsupportedOperationException unused) {
                                    }
                                    c57392hgA05.A2P(uriA04);
                                    anonymousClass273A012.A2O(c57392hgA05);
                                    C2HE c2heA0n2 = AbstractC165607oQ.A0n(c41681s6, migColorScheme, 0);
                                    BOD bodA0w8 = boe.A0w();
                                    if (z2) {
                                        if (bodA0w8 != null && (c23863BOqA0w7 = bodA0w8.A0w()) != null && (ht4A0x = c23863BOqA0w7.A0w()) != null) {
                                            i2 = 1331805594;
                                            strA0t2 = ht4A0x.A0t(i2);
                                        }
                                    } else if (bodA0w8 != null && (c23863BOqA0w6 = bodA0w8.A0w()) != null && (ht4A0x = c23863BOqA0w6.A0x()) != null) {
                                        i2 = -160985414;
                                        strA0t2 = ht4A0x.A0t(i2);
                                    }
                                    c2heA0n2.A2q(strA0t2);
                                    c2heA0n2.A2U();
                                    c2heA0n2.A2c();
                                    anonymousClass273A012.A2O(c2heA0n2);
                                    AbstractC165607oQ.A1K(c26uA01, anonymousClass273A012);
                                    AbstractC22352AkD.A1H(c26uA01, anonymousClass273A01);
                                    C24059BZg c24059BZgA05 = C25400Bw0.A05(c41681s6);
                                    c24059BZgA05.A2P(fbUserSession);
                                    boolean z4 = true;
                                    if (z2) {
                                        z3 = z;
                                    }
                                    C25400Bw0 c25400Bw0 = c24059BZgA05.A01;
                                    c25400Bw0.A08 = z3;
                                    if (!z2 ? z : !z) {
                                        z4 = false;
                                    }
                                    c25400Bw0.A03 = Boolean.valueOf(z4);
                                    c25400Bw0.A05 = false;
                                    c24059BZgA05.A01.A01 = c41681s6.A0G(C25506Bxi.class, "CoplayEditPermissionsComponent", AbstractC93744aC.A1a(z2), -1370976166);
                                    c24059BZgA05.A2Q(migColorScheme);
                                    return AbstractC22352AkD.A0S(c24059BZgA05.A2N(), anonymousClass273A01);
                                }
                            }
                        } else if (bodA0w7 != null && (c23863BOqA0w5 = bodA0w7.A0w()) != null && (bocA0x4 = c23863BOqA0w5.A0x()) != null && (c23523BBoA0w = bocA0x4.A0w()) != null) {
                            strA0t = c23523BBoA0w.A0t(-402824823);
                            if (strA0t != null) {
                            }
                        }
                        throw AnonymousClass001.A0O();
                    }
                }
            } else if (bodA0w6 != null && (c23863BOqA0w = bodA0w6.A0w()) != null && c23863BOqA0w.A0x() != null && (bodA0w = boe.A0w()) != null && (c23863BOqA0w2 = bodA0w.A0w()) != null && (bocA0x = c23863BOqA0w2.A0x()) != null && bocA0x.A0t(-160985414) != null && (bodA0w2 = boe.A0w()) != null && (c23863BOqA0w3 = bodA0w2.A0w()) != null && (bocA0x2 = c23863BOqA0w3.A0x()) != null && bocA0x2.A0w() != null && (bodA0w3 = boe.A0w()) != null && (c23863BOqA0w4 = bodA0w3.A0w()) != null && (bocA0x3 = c23863BOqA0w4.A0x()) != null && (ht4A0w = bocA0x3.A0w()) != null) {
                i = -402824823;
                if (ht4A0w.A0t(i) != null) {
                }
            }
        }
        return null;
    }

    public static final AnonymousClass271 A07(C45761zk c45761zk, C41681s6 c41681s6, MigColorScheme migColorScheme, C06I c06i, String str, String str2) {
        if (str2 == null) {
            return null;
        }
        AnonymousClass273 anonymousClass273A00 = AbstractC474926y.A00(c41681s6);
        anonymousClass273A00.A11(8.0f);
        anonymousClass273A00.A2U();
        anonymousClass273A00.A1a(c41681s6.A0G(C25506Bxi.class, "CoplayEditPermissionsComponent", new Object[]{str2, c06i}, 1742205535));
        C2HE c2heA0h = AbstractC22359AkK.A0h(c41681s6, migColorScheme, str, 0);
        c2heA0h.A2U();
        c2heA0h.A2c();
        anonymousClass273A00.A2O(c2heA0h);
        C2GG c2ggA05 = C2GF.A05(c41681s6);
        AbstractC165617oR.A16(c2ggA05, EnumC34131dQ.A1u, c45761zk);
        AbstractC22354AkF.A1D(c2ggA05, migColorScheme);
        c2ggA05.A0p(16.0f);
        c2ggA05.A0a(16.0f);
        c2ggA05.A2U(ImageView.ScaleType.FIT_XY);
        anonymousClass273A00.A2O(c2ggA05);
        return anonymousClass273A00.A00;
    }

    public static final String A08(C41681s6 c41681s6, String str) {
        int i;
        switch (str.hashCode()) {
            case -595646709:
                if (!str.equals("ONLY_ME")) {
                    return null;
                }
                i = 2132021031;
                break;
            case -291702466:
                if (!str.equals("FRIENDS_AND_MUTUAL_GAME_PLAYERS")) {
                    return null;
                }
                i = 2132021022;
                break;
            case 117888373:
                if (!str.equals("FRIENDS")) {
                    return null;
                }
                i = 2132021021;
                break;
            case 1064604011:
                if (!str.equals("EVERYONE")) {
                    return null;
                }
                i = 2132021034;
                break;
            default:
                return null;
        }
        return c41681s6.A0P(i);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x003b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[LOOP:0: B:39:0x001c->B:63:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String A09(BOE boe, String str) {
        C23863BOq c23863BOqA0w;
        String str2;
        BOD bodA0w = boe.A0w();
        if (bodA0w != null && (c23863BOqA0w = bodA0w.A0w()) != null) {
            C4GG c4ggA0h = AbstractC93754aD.A0h(c23863BOqA0w, C23519BBk.class, -23873421, 1219945546);
            C24750yX.A0C(c4ggA0h);
            while (c4ggA0h.hasNext()) {
                HT4 ht4A0V = AbstractC93734aB.A0V(c4ggA0h);
                String strA0t = ht4A0V.A0t(106079);
                switch (str.hashCode()) {
                    case -595646709:
                        str2 = str.equals("ONLY_ME") ? ConstantsKt.CAMERA_ID_FRONT : null;
                        if (!C24750yX.areEqual(strA0t, str2)) {
                            return ht4A0V.A0r();
                        }
                    case -291702466:
                        if (str.equals("FRIENDS_AND_MUTUAL_GAME_PLAYERS")) {
                            str2 = "3";
                        }
                        if (!C24750yX.areEqual(strA0t, str2)) {
                        }
                        break;
                    case 117888373:
                        if (str.equals("FRIENDS")) {
                            str2 = ConstantsKt.CAMERA_ID_BACK;
                        }
                        if (!C24750yX.areEqual(strA0t, str2)) {
                        }
                        break;
                    case 1064604011:
                        if (str.equals("EVERYONE")) {
                            str2 = "2";
                        }
                        if (!C24750yX.areEqual(strA0t, str2)) {
                        }
                        break;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01f3  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        boolean z;
        switch (c89744Gn.A01) {
            case -1370976166:
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq = c1gf.A01;
                C41681s6 c41681s6 = c1gf.A00;
                boolean z2 = ((C27090Coh) obj).A01;
                boolean zA1b = AbstractC165617oR.A1b(c89744Gn.A03, 0);
                C25506Bxi c25506Bxi = (C25506Bxi) c4aq;
                C25565Byf c25565Byf = (C25565Byf) AbstractC165617oR.A0K(c41681s6);
                BOE boe = c25506Bxi.A01;
                C27516CwY c27516CwY = c25506Bxi.A02;
                List list = c25565Byf.A01;
                String str = c25565Byf.A00;
                AbstractC22363AkO.A0u(3, boe, c27516CwY, list, str);
                boolean z3 = true;
                if (zA1b) {
                    z = z2;
                }
                if (c41681s6.A02 != null) {
                    c41681s6.A0S(AbstractC22361AkM.A0H(0, z), "updateState:CoplayEditPermissionsComponent.updateProfileSelectedRadioOption");
                }
                ArrayList arrayListA0v = AnonymousClass001.A0v(list);
                if (zA1b && z2) {
                    AbstractC22359AkK.A1T("gaming_user_picture", arrayListA0v);
                } else {
                    AbstractC22359AkK.A1S("gaming_user_picture", arrayListA0v);
                    if (!zA1b || !z2) {
                        z3 = false;
                    }
                }
                c27516CwY.A00(boe, str, arrayListA0v, z3);
                return null;
            case -1171339725:
                C1GF c1gf2 = c89744Gn.A00;
                C4AQ c4aq2 = c1gf2.A01;
                C41681s6 c41681s62 = c1gf2.A00;
                boolean z4 = ((C27090Coh) obj).A01;
                Object obj2 = c89744Gn.A03[0];
                C25506Bxi c25506Bxi2 = (C25506Bxi) c4aq2;
                C25565Byf c25565Byf2 = (C25565Byf) AbstractC165617oR.A0K(c41681s62);
                BOE boe2 = c25506Bxi2.A01;
                C27516CwY c27516CwY2 = c25506Bxi2.A02;
                boolean z5 = c25565Byf2.A02;
                String str2 = c25565Byf2.A00;
                List list2 = c25565Byf2.A01;
                AbstractC93764aE.A0k(2, obj2, boe2, c27516CwY2);
                AbstractC22360AkL.A1P(str2, list2);
                if (c41681s62.A02 != null) {
                    c41681s62.A0S(AbstractC22352AkD.A0U(new Object[]{obj2, Boolean.valueOf(z4)}, 1), "updateState:CoplayEditPermissionsComponent.updateToggleState");
                }
                ArrayList arrayListA0v2 = AnonymousClass001.A0v(list2);
                if (z4) {
                    AbstractC22359AkK.A1T(obj2, arrayListA0v2);
                } else {
                    AbstractC22359AkK.A1S(obj2, arrayListA0v2);
                }
                c27516CwY2.A00(boe2, str2, arrayListA0v2, z5);
                return null;
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            case -265380950:
                C1GF c1gf3 = c89744Gn.A00;
                C4AQ c4aq3 = c1gf3.A01;
                C41681s6 c41681s63 = c1gf3.A00;
                MigColorScheme migColorScheme = (MigColorScheme) c89744Gn.A03[0];
                C25506Bxi c25506Bxi3 = (C25506Bxi) c4aq3;
                String str3 = ((C25565Byf) AbstractC165617oR.A0K(c41681s63)).A00;
                FbUserSession fbUserSession = c25506Bxi3.A00;
                BOE boe3 = c25506Bxi3.A01;
                C24750yX.A0G(fbUserSession, 2);
                Context contextA00 = C41681s6.A00(c41681s63);
                Activity activityA00 = C0A0.A00(contextA00);
                if (activityA00 != null && boe3 != null && boe3.A0l() != null) {
                    C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(AbstractC41929Jru.A01(contextA00));
                    JYR jyrA00 = AbstractC41811Jo4.A00(c41681s6A0L);
                    jyrA00.A01 = activityA00;
                    AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6A0L, null);
                    anonymousClass273A01.A1t(AnonymousClass277.ALL, 8.0f);
                    anonymousClass273A01.A0G();
                    anonymousClass273A01.A2V();
                    C2HE c2heA0n = AbstractC165607oQ.A0n(c41681s6A0L, migColorScheme, 0);
                    c2heA0n.A2q(boe3.A0l());
                    c2heA0n.A2T();
                    c2heA0n.A2Y();
                    c2heA0n.A2O(Layout.Alignment.ALIGN_NORMAL);
                    AbstractC22355AkG.A1O(anonymousClass273A01, c2heA0n);
                    jyrA00.A0F = anonymousClass273A01.A00;
                    C25362BvO c25362BvO = new C25362BvO();
                    BXI bxi = new BXI(c25362BvO, c41681s6A0L, 0, 0);
                    bxi.A03 = new String[]{"appFragment", "fbUserSession", "initialOption", "onUpdatePrivacyEveryone", "onUpdatePrivacyFriends", "onUpdatePrivacyFriendsAndOthers", "onUpdatePrivacyOnlyMe"};
                    BitSet bitSetA1D = AbstractC93734aB.A1D(7);
                    bxi.A02 = bitSetA1D;
                    bxi.A01 = c25362BvO;
                    bxi.A00 = c41681s6A0L;
                    bitSetA1D.clear();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c25362BvO.A00 = fbUserSession;
                    bitSetA1D.set(1);
                    c25362BvO.A05 = boe3;
                    bitSetA1D.set(0);
                    c25362BvO.A06 = str3;
                    bitSetA1D.set(2);
                    bxi.A01.A01 = A05(c41681s63, "EVERYONE");
                    bxi.A02.set(3);
                    bxi.A01.A03 = A05(c41681s63, "FRIENDS_AND_MUTUAL_GAME_PLAYERS");
                    bxi.A02.set(5);
                    bxi.A01.A02 = A05(c41681s63, "FRIENDS");
                    bxi.A02.set(4);
                    bxi.A01.A04 = A05(c41681s63, "ONLY_ME");
                    BitSet bitSet = bxi.A02;
                    bitSet.set(6);
                    AbstractC88894Cm.A05(bitSet, bxi.A03, 7);
                    bxi.A0D();
                    jyrA00.A0E = bxi.A01;
                    jyrA00.A06 = DIQ.A00;
                    jyrA00.A01(CallerContext.A0B("CoplayEditPermissionsComponent")).A02();
                    return null;
                }
                return null;
            case 291627371:
                C1GF c1gf4 = c89744Gn.A00;
                C4AQ c4aq4 = c1gf4.A01;
                C41681s6 c41681s64 = c1gf4.A00;
                String str4 = (String) c89744Gn.A03[0];
                C25506Bxi c25506Bxi4 = (C25506Bxi) c4aq4;
                C25565Byf c25565Byf3 = (C25565Byf) AbstractC165617oR.A0K(c41681s64);
                BOE boe4 = c25506Bxi4.A01;
                C27516CwY c27516CwY3 = c25506Bxi4.A02;
                boolean z6 = c25565Byf3.A02;
                List list3 = c25565Byf3.A01;
                C18Q.A0W(str4, boe4, c27516CwY3);
                C24750yX.A0G(list3, 5);
                if (c41681s64.A02 != null) {
                    c41681s64.A0S(AbstractC22360AkL.A0R(str4), "updateState:CoplayEditPermissionsComponent.updateAppVisibilityState");
                }
                c27516CwY3.A00(boe4, str4, list3, z6);
                return null;
            case 1742205535:
                C41681s6 c41681s65 = c89744Gn.A00.A00;
                Object[] objArr = c89744Gn.A03;
                String str5 = (String) objArr[0];
                C06I c06i = (C06I) objArr[1];
                C24750yX.A0G(c41681s65, 0);
                C24750yX.A0H(str5, 1, c06i);
                Uri uriA04 = null;
                try {
                    uriA04 = C0C4.A04(str5);
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
                c06i.A02().A0B(c41681s65.A0C, AbstractC27654CzP.A00(uriA04));
                return null;
            default:
                return null;
        }
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        BOD bodA0w;
        C23863BOq c23863BOqA0w;
        AnonymousClass271 anonymousClass271;
        C23863BOq c23863BOqA0w2;
        C1GB c1gbA2N;
        C23863BOq c23863BOqA0w3;
        C25565Byf c25565Byf = (C25565Byf) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A00;
        BOE boe = this.A01;
        boolean z = c25565Byf.A02;
        List list = c25565Byf.A01;
        String str = c25565Byf.A00;
        C24750yX.A0G(fbUserSession, 1);
        AbstractC165637oT.A1O(list, str);
        if (boe == null || (bodA0w = boe.A0w()) == null || (c23863BOqA0w = bodA0w.A0w()) == null) {
            return null;
        }
        C24750yX.A0C(c23863BOqA0w.A0Z(109264468));
        MigColorScheme migColorSchemeA0d = AbstractC22360AkL.A0d(c41681s6, 66204);
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        C06I c06iA0q = AbstractC22359AkK.A0q();
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A0P();
        c26uA01.A11(24.0f);
        C2HE c2heA0n = AbstractC165607oQ.A0n(c41681s6, migColorSchemeA0d, 0);
        AbstractC165607oQ.A1P(c41681s6, c2heA0n, 2132021026);
        c2heA0n.A2T();
        c2heA0n.A2Y();
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        c2heA0n.A2O(alignment);
        AbstractC165607oQ.A1L(c26uA01, c2heA0n);
        c26uA01.A2P(A06(fbUserSession, c41681s6, boe, migColorSchemeA0d, z, true));
        c26uA01.A2P(A06(fbUserSession, c41681s6, boe, migColorSchemeA0d, z, false));
        C2HE c2heA05 = C2H9.A05(c41681s6, 0);
        c2heA05.A0x(16.0f);
        c2heA05.A2p(migColorSchemeA0d);
        c2heA05.A2q(AbstractC165617oR.A0u(c41681s6, boe.A0l(), 2132021025));
        c2heA05.A2V();
        c2heA05.A2c();
        c2heA05.A2O(alignment);
        AbstractC165607oQ.A1L(c26uA01, c2heA05);
        BOD bodA0w2 = boe.A0w();
        for (Object obj : (bodA0w2 == null || (c23863BOqA0w3 = bodA0w2.A0w()) == null) ? C17700kr.A00 : AbstractC93764aE.A0R(c23863BOqA0w3, 109264468)) {
            C24750yX.A0F(obj);
            AnonymousClass271 anonymousClass2712 = null;
            BOD bodA0w3 = boe.A0w();
            if (bodA0w3 != null && (c23863BOqA0w2 = bodA0w3.A0w()) != null) {
                C4GG c4ggA0h = AbstractC93754aD.A0h(c23863BOqA0w2, C23520BBl.class, -2135556312, 120614978);
                C24750yX.A0C(c4ggA0h);
                String strA0r = "";
                while (c4ggA0h.hasNext()) {
                    HT4 ht4A0V = AbstractC93734aB.A0V(c4ggA0h);
                    if (C24750yX.areEqual(ht4A0V.A0t(106079), obj)) {
                        strA0r = ht4A0V.A0r();
                    }
                }
                C4GG c4ggA0h2 = AbstractC93754aD.A0h(c23863BOqA0w2, C23521BBm.class, -53210483, 653501892);
                C24750yX.A0C(c4ggA0h2);
                String strA0r2 = "";
                while (c4ggA0h2.hasNext()) {
                    HT4 ht4A0V2 = AbstractC93734aB.A0V(c4ggA0h2);
                    if (C24750yX.areEqual(ht4A0V2.A0t(106079), obj)) {
                        strA0r2 = ht4A0V2.A0r();
                    }
                }
                if (strA0r != null && strA0r2 != null && !strA0r.equals("") && !strA0r2.equals("")) {
                    AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
                    anonymousClass273A01.A2U();
                    anonymousClass273A01.A0x(16.0f);
                    C26u c26uA012 = C26D.A01(c41681s6, null, 0);
                    c26uA012.A1t(AnonymousClass277.RIGHT, 16.0f);
                    c26uA012.A0W(1.0f);
                    c26uA012.A0Z(1.0f);
                    C2HE c2heA0n2 = AbstractC165607oQ.A0n(c41681s6, migColorSchemeA0d, 0);
                    Locale locale = Locale.getDefault();
                    C24750yX.A0C(locale);
                    String upperCase = strA0r.toUpperCase(locale);
                    C24750yX.A0C(upperCase);
                    c2heA0n2.A2q(upperCase);
                    c2heA0n2.A2U();
                    c2heA0n2.A2c();
                    c26uA012.A2O(c2heA0n2);
                    C2HE c2heA0h = AbstractC22359AkK.A0h(c41681s6, migColorSchemeA0d, strA0r2, 0);
                    c2heA0h.A2V();
                    c2heA0h.A2c();
                    c26uA012.A2O(c2heA0h);
                    anonymousClass273A01.A2O(c26uA012);
                    AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
                    anonymousClass273A012.A0L();
                    if (AbstractC16250gj.A1H(Arrays.copyOf(A06, 2)).contains(obj)) {
                        C2HE c2heA0n3 = AbstractC165607oQ.A0n(c41681s6, migColorSchemeA0d, 0);
                        AbstractC165607oQ.A1P(c41681s6, c2heA0n3, 2132021035);
                        c2heA0n3.A2V();
                        c2heA0n3.A2c();
                        c1gbA2N = c2heA0n3.A2N();
                    } else {
                        C23982BWe c23982BWeA05 = C25381Bvh.A05(c41681s6);
                        c23982BWeA05.A01.A02 = list.contains(obj);
                        c23982BWeA05.A01.A01 = c41681s6.A0G(C25506Bxi.class, "CoplayEditPermissionsComponent", new Object[]{obj}, -1171339725);
                        c23982BWeA05.A0D();
                        c1gbA2N = c23982BWeA05.A01;
                    }
                    C24750yX.A0C(c1gbA2N);
                    anonymousClass273A012.A2P(c1gbA2N);
                    anonymousClass273A01.A2O(anonymousClass273A012);
                    anonymousClass2712 = anonymousClass273A01.A00;
                }
            }
            c26uA01.A2P(anonymousClass2712);
        }
        C2HE c2heA052 = C2H9.A05(c41681s6, 0);
        c2heA052.A0y(16.0f);
        c2heA052.A2p(migColorSchemeA0d);
        AbstractC165607oQ.A1P(c41681s6, c2heA052, 2132021038);
        c2heA052.A2T();
        c2heA052.A2Y();
        c2heA052.A2O(alignment);
        AbstractC165607oQ.A1L(c26uA01, c2heA052);
        C2HE c2heA053 = C2H9.A05(c41681s6, 0);
        c2heA053.A11(4.0f);
        c2heA053.A2p(migColorSchemeA0d);
        AbstractC165607oQ.A1P(c41681s6, c2heA053, 2132021037);
        c2heA053.A2V();
        c2heA053.A2c();
        c2heA053.A2O(alignment);
        AbstractC165607oQ.A1L(c26uA01, c2heA053);
        String strA08 = A08(c41681s6, str);
        if (strA08 == null) {
            anonymousClass271 = null;
        } else {
            AnonymousClass273 anonymousClass273A013 = AbstractC474926y.A01(c41681s6, null);
            anonymousClass273A013.A2U();
            anonymousClass273A013.A11(16.0f);
            anonymousClass273A013.A1a(c41681s6.A0G(C25506Bxi.class, "CoplayEditPermissionsComponent", new Object[]{migColorSchemeA0d}, -265380950));
            C2HE c2heA0h2 = AbstractC22359AkK.A0h(c41681s6, migColorSchemeA0d, strA08, 0);
            c2heA0h2.A2U();
            c2heA0h2.A2c();
            anonymousClass273A013.A2O(c2heA0h2);
            C2GG c2ggA05 = C2GF.A05(c41681s6);
            AbstractC165617oR.A16(c2ggA05, EnumC34131dQ.A1u, c45761zkA0O);
            AbstractC22354AkF.A1D(c2ggA05, migColorSchemeA0d);
            c2ggA05.A0p(16.0f);
            c2ggA05.A0a(16.0f);
            c2ggA05.A2U(ImageView.ScaleType.FIT_XY);
            anonymousClass273A013.A2O(c2ggA05);
            anonymousClass271 = anonymousClass273A013.A00;
        }
        c26uA01.A2P(anonymousClass271);
        C2HE c2heA0n4 = AbstractC165607oQ.A0n(c41681s6, migColorSchemeA0d, 0);
        AbstractC165607oQ.A1P(c41681s6, c2heA0n4, 2132021029);
        c2heA0n4.A2T();
        c2heA0n4.A2Y();
        c2heA0n4.A2O(alignment);
        AbstractC165607oQ.A1L(c26uA01, c2heA0n4);
        c26uA01.A2P(A07(c45761zkA0O, c41681s6, migColorSchemeA0d, c06iA0q, c41681s6.A0P(2132021027), boe.A0t(120242229)));
        return AbstractC165607oQ.A0X(c26uA01, A07(c45761zkA0O, c41681s6, migColorSchemeA0d, c06iA0q, c41681s6.A0P(2132021028), boe.A0t(1503728696)));
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C25565Byf();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C25565Byf c25565Byf = (C25565Byf) abstractC64162vT;
        boolean z = this.A05;
        List list = this.A04;
        String str = this.A03;
        Boolean boolValueOf = Boolean.valueOf(z);
        ArrayList arrayListA0v = AnonymousClass001.A0v(list);
        c25565Byf.A02 = boolValueOf.booleanValue();
        c25565Byf.A01 = arrayListA0v;
        c25565Byf.A00 = str;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, this.A02, this.A00, Boolean.valueOf(this.A05), this.A03, this.A04};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
