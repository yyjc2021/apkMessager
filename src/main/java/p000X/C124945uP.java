package p000X;

import android.view.MotionEvent;
import android.view.View;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.contacts.ranking.logging.RankingLoggingItem;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.presence.api.model.Note;
import com.facebook.user.model.User;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* renamed from: X.5uP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C124945uP extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C44791xx A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC881948z A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C78453ki A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC90114Ij A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public AbstractC127115ys A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C2QP A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A07;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A08;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A09;

    public C124945uP() {
        super("FriendsInboxUnitMontageActiveNowItemComponent");
    }

    public static C89744Gn A05(C41681s6 c41681s6) {
        return c41681s6.A06(C1GE.A03, C124945uP.class, "FriendsInboxUnitMontageActiveNowItemComponent", null, 71235917);
    }

    public static C89744Gn A06(C41681s6 c41681s6) {
        return c41681s6.A06(C1GE.A03, C124945uP.class, "FriendsInboxUnitMontageActiveNowItemComponent", null, -1336101728);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:48:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final AnonymousClass271 A07(C41681s6 c41681s6, @Prop C78453ki c78453ki, @Prop MigColorScheme migColorScheme, @Prop FbUserSession fbUserSession, @Prop C2QP c2qp, @Prop(optional = true) AbstractC127115ys abstractC127115ys, @Prop(optional = true) boolean z, @Prop(optional = true) boolean z2, boolean z3) {
        boolean z4;
        String str;
        C1GE c1ge;
        Class<C124945uP> cls;
        String str2;
        int i;
        float f;
        C26T c26t;
        C26T c26t2;
        C26u c26uA01;
        String str3;
        String strA0k;
        float f2;
        String strA01;
        int iA04 = AbstractC93754aD.A04(c78453ki, migColorScheme, 1);
        C24750yX.A0G(fbUserSession, 3);
        C24750yX.A0G(c2qp, 4);
        C36251hR c36251hR = (C36251hR) C272118f.A01(98436);
        MontageBucketPreview montageBucketPreview = c78453ki.A06;
        if (montageBucketPreview != null) {
            z4 = c36251hR.A00();
        }
        C35791gc c35791gc = (C35791gc) AbstractC272018e.A05(68418);
        Note noteA03 = c78453ki.A03();
        boolean z5 = noteA03 != null && C35791gc.A04(fbUserSession) && (C18N.A1X(C1CO.A03(), 72340576554456605L) || ((C18N.A1X(C1CO.A03(), 72340576557471287L) && z4) || (C18N.A08(C1CO.A03(), 72622051534242752L) > 0 && !z4)));
        int iA08 = (noteA03 == null || !C35791gc.A04(fbUserSession)) ? 0 : C18N.A08(C1CO.A03(), 72622051534242752L);
        C2QS c2qs = (C2QS) AbstractC272018e.A05(68042);
        C31991Xn c31991Xn = (C31991Xn) C272118f.A01(68262);
        if (noteA03 == null && montageBucketPreview != null && c36251hR.A00()) {
            str = 0;
            c1ge = C1GE.A03;
            cls = C124945uP.class;
            str2 = "FriendsInboxUnitMontageActiveNowItemComponent";
            i = -164054742;
        } else {
            str = 0;
            c1ge = C1GE.A03;
            cls = C124945uP.class;
            str2 = "FriendsInboxUnitMontageActiveNowItemComponent";
            i = 1192570782;
        }
        Class<C124945uP> cls2 = cls;
        String str4 = str2;
        Object[] objArr = str;
        C89744Gn c89744GnA06 = c41681s6.A06(c1ge, cls2, str4, objArr, i);
        if (noteA03 == null || !C35791gc.A04(fbUserSession)) {
            f = 100.0f;
            c26t = str;
        } else if (z4 || iA08 == 0) {
            f2 = 50.0f;
            f = 100.0f;
            C26u c26uA012 = C26D.A01(c41681s6, str, 0);
            c26uA012.A0R();
            c26uA012.A0b(f2);
            c26uA012.A0q(100.0f);
            strA01 = noteA03.A01(C18N.A0F(c41681s6.A0C));
            if (strA01 == null) {
                strA01 = c41681s6.A0P(2132029191);
            }
            c26uA012.A2L(strA01);
            c26uA012.A1g(A05(c41681s6));
            c26uA012.A1i(A06(c41681s6));
            c26uA012.A1a(c89744GnA06);
            c26t = c26uA012.A00;
        } else {
            if (iA08 == 1) {
                f2 = 60.0f;
            } else if (iA08 != iA04) {
                if (iA08 != 3) {
                    if (iA08 == 4) {
                        long j = noteA03.A03;
                        if (Long.valueOf(j) == null) {
                            throw AnonymousClass001.A0O();
                        }
                        if (j > 0) {
                        }
                    }
                    f2 = 50.0f;
                }
                f2 = 100.0f;
            } else {
                f2 = 70.0f;
            }
            f = 100.0f;
            C26u c26uA0122 = C26D.A01(c41681s6, str, 0);
            c26uA0122.A0R();
            c26uA0122.A0b(f2);
            c26uA0122.A0q(100.0f);
            strA01 = noteA03.A01(C18N.A0F(c41681s6.A0C));
            if (strA01 == null) {
            }
            c26uA0122.A2L(strA01);
            c26uA0122.A1g(A05(c41681s6));
            c26uA0122.A1i(A06(c41681s6));
            c26uA0122.A1a(c89744GnA06);
            c26t = c26uA0122.A00;
        }
        if (z4) {
            C26u c26uA013 = C26D.A01(c41681s6, str, 0);
            c26uA013.A0R();
            c26uA013.A22(AnonymousClass277.BOTTOM, 0);
            c26uA013.A0q(f);
            c26uA013.A1g(A05(c41681s6));
            c26uA013.A1i(A06(c41681s6));
            c26uA013.A1a(c41681s6.A06(c1ge, cls2, str4, objArr, -164054742));
            C24750yX.A0G(c2qs, 3);
            C24750yX.A0G(c31991Xn, 4);
            User userA04 = c78453ki.A04();
            strA0k = "";
            if (userA04 != null) {
                strA0k = AbstractC10760Rg.A0k(C124985uT.A00.A01(fbUserSession, c41681s6, c78453ki, c2qs, userA04, C18N.A08(C31991Xn.A01(c31991Xn), 72621484595806864L), c31991Xn.A02()), c78453ki.A09 ? c41681s6.A0P(2132017899) : "", (montageBucketPreview == null || C0RG.A0C != C2QS.A00(montageBucketPreview)) ? "" : c41681s6.A0P(2132017912));
            }
            c26uA013.A2L(strA0k);
            c26uA013.A0b(c26t == null ? 100.0f : 50.0f);
            c26t2 = c26uA013.A00;
        } else {
            c26t2 = str;
        }
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, str);
        anonymousClass273A01.A0L();
        anonymousClass273A01.A2Q(C28u.FLEX_START);
        anonymousClass273A01.A2F(false);
        if (z5) {
            c26uA01 = C26D.A01(c41681s6, str, 0);
            c26uA01.A0b(f);
            c26uA01.A0p(AbstractC480629q.A00(C41681s6.A00(c41681s6), fbUserSession, c35791gc));
            c26uA01.A0R();
            c26uA01.A2P(c26t);
            c26uA01.A2P(c26t2);
        } else {
            c26uA01 = str;
        }
        anonymousClass273A01.A2O(c26uA01);
        C26u c26uA014 = C26D.A01(c41681s6, str, 0);
        c26uA014.A0L();
        C28u c28u = C28u.CENTER;
        c26uA014.A2R(c28u);
        c26uA014.A2Q(c28u);
        c26uA014.A2F(false);
        if (z5) {
            c26t = str;
        }
        c26uA014.A2P(c26t);
        if (z5) {
            c26t2 = str;
        }
        c26uA014.A2P(c26t2);
        EnumC51172Oe enumC51172OeBJY = c78453ki.A08.BJY();
        C24750yX.A0C(enumC51172OeBJY);
        EnumC53342Zk enumC53342Zk = enumC51172OeBJY.equals(EnumC51172Oe.A0a) ? EnumC53342Zk.A0H : enumC51172OeBJY.equals(EnumC51172Oe.A0T) ? EnumC53342Zk.A0G : EnumC53342Zk.A03;
        C18O.A1P(c35791gc, 6, c36251hR);
        C24750yX.A0G(c31991Xn, 9);
        C124995uU c124995uU = new C124995uU();
        c124995uU.A01 = c41681s6;
        c124995uU.A00 = fbUserSession;
        c124995uU.A03 = c78453ki;
        c124995uU.A08 = migColorScheme;
        c124995uU.A07 = enumC53342Zk;
        c124995uU.A09 = c35791gc;
        c124995uU.A02 = c36251hR;
        c124995uU.A05 = abstractC127115ys;
        c124995uU.A04 = c31991Xn;
        c124995uU.A06 = c2qp;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c26uA014.A2P(c124995uU);
        C89744Gn c89744GnA0E = str;
        if (iA08 == 3) {
            c89744GnA0E = c41681s6.A0E(cls, str2, -587100185);
        }
        C24750yX.A0G(c2qs, 6);
        C125005uV c125005uV = new C125005uV();
        c125005uV.A01 = c41681s6;
        c125005uV.A00 = fbUserSession;
        c125005uV.A03 = c78453ki;
        c125005uV.A07 = migColorScheme;
        c125005uV.A08 = c35791gc;
        c125005uV.A04 = c2qs;
        c125005uV.A05 = c31991Xn;
        c125005uV.A06 = c2qp;
        c125005uV.A0A = z;
        c125005uV.A09 = z2;
        c125005uV.A02 = c89744GnA0E;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c26uA014.A2P(c125005uV);
        c26uA014.A0p(AbstractC480629q.A00(C41681s6.A00(c41681s6), fbUserSession, c35791gc));
        anonymousClass273A01.A2P(c26uA014.A00);
        anonymousClass273A01.A2R(C28u.FLEX_END);
        anonymousClass273A01.A1a(c41681s6.A0B(cls, str2));
        anonymousClass273A01.A1g(A05(c41681s6));
        anonymousClass273A01.A1l(c41681s6.A0C(cls, str2));
        anonymousClass273A01.A1f(c41681s6.A09(cls, str2));
        anonymousClass273A01.A1i(A06(c41681s6));
        User userA042 = c78453ki.A04();
        if (userA042 == null || (str3 = userA042.A0a.firstName) == null || str3.length() == 0) {
            str3 = "";
        }
        anonymousClass273A01.A2L(c41681s6.A0Q(2132026981, str3));
        anonymousClass273A01.A0k(z3 ? 0.9f : 1.0f);
        anonymousClass273A01.A2C("press");
        anonymousClass273A01.A0S();
        return anonymousClass273A01.A00;
    }

    public static final void A08(final FbUserSession fbUserSession, final C78453ki c78453ki, final AbstractC127115ys abstractC127115ys, final C2QP c2qp, Integer num) {
        String str;
        final Integer num2 = num;
        User userA04 = c78453ki.A04();
        final Long lA0g = (userA04 == null || (str = userA04.A17) == null) ? null : AbstractC18180ln.A0g(str);
        MontageBucketPreview montageBucketPreview = c78453ki.A06;
        final C125025uX c125025uX = montageBucketPreview != null ? new C125025uX(montageBucketPreview) : null;
        Note noteA03 = c78453ki.A03();
        final C123755sA c123755sA = noteA03 != null ? new C123755sA(noteA03.A05) : null;
        if (abstractC127115ys != null && (abstractC127115ys instanceof AnonymousClass348) && num == C0RG.A00) {
            num2 = C0RG.A02;
        }
        ((Executor) C272118f.A01(16436)).execute(new Runnable() { // from class: X.5uY
            public static final String __redex_internal_original_name = "FriendsInboxUnitMontageActiveNowItemComponentSpec$logInboxTrayPogEvent$1";

            @Override // java.lang.Runnable
            public final void run() {
                C2QP c2qp2 = c2qp;
                FbUserSession fbUserSession2 = fbUserSession;
                Integer num3 = num2;
                C78453ki c78453ki2 = c78453ki;
                Integer numValueOf = Integer.valueOf(c78453ki2.AxD().A02);
                Long l = lA0g;
                C125025uX c125025uX2 = c125025uX;
                C123755sA c123755sA2 = c123755sA;
                C2QP.A05(fbUserSession2, null, c78453ki2.A02, null, c123755sA2, abstractC127115ys, c125025uX2, c2qp2, num3, numValueOf, l, false, true, c78453ki2.A09, c78453ki2.A0A);
            }
        });
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x008d, code lost:
    
        if (r7 != null) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x008f, code lost:
    
        if (r8 != null) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0222  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A0l(C89744Gn c89744Gn, Object obj) throws NumberFormatException {
        String str;
        FbUserSession fbUserSession;
        C78453ki c78453ki;
        C2QP c2qp;
        AbstractC127115ys abstractC127115ys;
        Integer num;
        String str2;
        boolean zBnm;
        Object[] objArr;
        boolean z;
        String str3;
        switch (c89744Gn.A01) {
            case -1933296085:
                C27632Cyy c27632Cyy = (C27632Cyy) obj;
                C41681s6 c41681s6 = c89744Gn.A00.A00;
                C0U5 c0u5 = c27632Cyy.A01;
                View view = c27632Cyy.A00;
                AccessibilityNodeInfoCompat accessibilityNodeInfoCompat = c27632Cyy.A02;
                C24750yX.A0G(c41681s6, 0);
                C24750yX.A0G(c0u5, 1);
                C24750yX.A0G(view, 2);
                C24750yX.A0G(accessibilityNodeInfoCompat, 3);
                c0u5.A0Z(view, accessibilityNodeInfoCompat);
                C0QJ c0qj = C0QJ.A08;
                accessibilityNodeInfoCompat.A0A(new C0QJ(16, c41681s6.A0P(2132017901)));
                return null;
            case -1932591986:
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq = c1gf.A01;
                C41681s6 c41681s62 = c1gf.A00;
                C124945uP c124945uP = (C124945uP) c4aq;
                AnonymousClass260 anonymousClass260A0I = c41681s62.A05;
                if (anonymousClass260A0I == null) {
                    anonymousClass260A0I = c41681s62.A0I();
                }
                C124975uS c124975uS = (C124975uS) anonymousClass260A0I.A00();
                FbUserSession fbUserSession2 = c124945uP.A00;
                C78453ki c78453ki2 = c124945uP.A03;
                C44791xx c44791xx = c124945uP.A01;
                C81393qD c81393qD = c124975uS.A00;
                C24750yX.A0G(fbUserSession2, 1);
                C24750yX.A0G(c78453ki2, 2);
                C24750yX.A0G(c44791xx, 3);
                C24750yX.A0G(c81393qD, 4);
                c44791xx.A02(fbUserSession2, c78453ki2);
                MontageBucketPreview montageBucketPreview = c78453ki2.A06;
                if (montageBucketPreview != null) {
                    String str4 = montageBucketPreview.A06.f3830id;
                    C24750yX.A0C(str4);
                    long j = Long.parseLong(str4);
                    RankingLoggingItem rankingLoggingItem = c78453ki2.A02;
                    c81393qD.A06(fbUserSession2, rankingLoggingItem != null ? rankingLoggingItem.A03 : null, j);
                    return null;
                }
                User userA04 = c78453ki2.A04();
                if (userA04 != null) {
                    String str5 = userA04.A17;
                    C24750yX.A0C(str5);
                    long j2 = Long.parseLong(str5);
                    RankingLoggingItem rankingLoggingItem2 = c78453ki2.A02;
                    String str6 = rankingLoggingItem2 != null ? rankingLoggingItem2.A03 : null;
                    if (((MobileConfigUnsafeContext) C104234uA.A00(C81393qD.A01(c81393qD))).Ac4(72341444131625884L)) {
                        C273418w.A0G(c81393qD.A01);
                        C1BN.A0A();
                        C81393qD.A02(fbUserSession2, c81393qD, "inbox", "an", str6, C18N.A08(C1CO.A08(), 36597038374325885L), 1, 3, j2);
                        return null;
                    }
                }
                return null;
            case -1351902487:
                C124945uP c124945uP2 = (C124945uP) c89744Gn.A00.A01;
                C78453ki c78453ki3 = c124945uP2.A03;
                C2QP c2qp2 = c124945uP2.A06;
                InterfaceC881948z interfaceC881948z = c124945uP2.A02;
                AbstractC127115ys abstractC127115ys2 = c124945uP2.A05;
                FbUserSession fbUserSession3 = c124945uP2.A00;
                C24750yX.A0G(c78453ki3, 1);
                C24750yX.A0G(c2qp2, 2);
                C24750yX.A0G(fbUserSession3, 5);
                if (interfaceC881948z != null) {
                    interfaceC881948z.Bnl(c78453ki3);
                }
                Note noteA03 = c78453ki3.A03();
                c2qp2.A01 = (noteA03 == null || noteA03.A0C == null) ? false : true;
                User userA042 = c78453ki3.A04();
                if (userA042 != null && (str = userA042.A17) != null) {
                    AbstractC18180ln.A0g(str);
                }
                A08(fbUserSession3, c78453ki3, abstractC127115ys2, c2qp2, C0RG.A0Y);
                return null;
            case -1336101728:
                C41681s6 c41681s63 = c89744Gn.A00.A00;
                MotionEvent motionEvent = ((C112665Pu) obj).A00;
                zBnm = false;
                C24750yX.A0G(c41681s63, 0);
                C24750yX.A0G(motionEvent, 1);
                int action = motionEvent.getAction();
                if (action != 0) {
                    if ((action == 1 || action == 3) && c41681s63.A02 != null) {
                        objArr = new Object[1];
                        z = false;
                        objArr[0] = z;
                        c41681s63.A0S(new C52122Sr(objArr, 0), "updateState:FriendsInboxUnitMontageActiveNowItemComponent.updatePressedState");
                    }
                } else if (c41681s63.A02 != null) {
                    objArr = new Object[1];
                    z = true;
                    objArr[0] = z;
                    c41681s63.A0S(new C52122Sr(objArr, 0), "updateState:FriendsInboxUnitMontageActiveNowItemComponent.updatePressedState");
                }
                return Boolean.valueOf(zBnm);
            case -1048037474:
                C82753sd.A02(c89744Gn.A00.A00, (C92444Ty) obj);
                return null;
            case -587100185:
                C124945uP c124945uP3 = (C124945uP) c89744Gn.A00.A01;
                fbUserSession = c124945uP3.A00;
                c78453ki = c124945uP3.A03;
                c2qp = c124945uP3.A06;
                InterfaceC881948z interfaceC881948z2 = c124945uP3.A02;
                abstractC127115ys = c124945uP3.A05;
                C24750yX.A0G(fbUserSession, 1);
                C24750yX.A0G(c78453ki, 2);
                C24750yX.A0G(c2qp, 3);
                if (interfaceC881948z2 != null) {
                    interfaceC881948z2.Bnl(c78453ki);
                }
                Note noteA032 = c78453ki.A03();
                c2qp.A01 = (noteA032 == null || noteA032.A0C == null) ? false : true;
                User userA043 = c78453ki.A04();
                if (userA043 != null && (str2 = userA043.A17) != null) {
                    AbstractC18180ln.A0g(str2);
                }
                num = C0RG.A0Y;
                A08(fbUserSession, c78453ki, abstractC127115ys, c2qp, num);
                return null;
            case -164054742:
                C1GF c1gf2 = c89744Gn.A00;
                C4AQ c4aq2 = c1gf2.A01;
                C41681s6 c41681s64 = c1gf2.A00;
                C124945uP c124945uP4 = (C124945uP) c4aq2;
                AnonymousClass260 anonymousClass260A0I2 = c41681s64.A05;
                if (anonymousClass260A0I2 == null) {
                    anonymousClass260A0I2 = c41681s64.A0I();
                }
                C124975uS c124975uS2 = (C124975uS) anonymousClass260A0I2.A00();
                C78453ki c78453ki4 = c124945uP4.A03;
                C2QP c2qp3 = c124945uP4.A06;
                InterfaceC90114Ij interfaceC90114Ij = c124945uP4.A04;
                FbUserSession fbUserSession4 = c124945uP4.A00;
                AbstractC127115ys abstractC127115ys3 = c124945uP4.A05;
                C81393qD c81393qD2 = c124975uS2.A00;
                C18P.A1I(c78453ki4, c2qp3);
                C18O.A1P(fbUserSession4, 4, c81393qD2);
                C30337EIt c30337EIt = (C30337EIt) C272118f.A01(101140);
                C30337EIt.A00(c30337EIt).markerStart(13248089);
                MontageBucketPreview montageBucketPreview2 = c78453ki4.A06;
                if (montageBucketPreview2 != null) {
                    if (montageBucketPreview2.A0C) {
                        User userA044 = c78453ki4.A04();
                        if (userA044 != null && interfaceC90114Ij != null) {
                            String str7 = userA044.A17;
                            C24750yX.A0C(str7);
                            interfaceC90114Ij.C96(c78453ki4, C0RG.A0C, str7);
                        }
                        A08(fbUserSession4, c78453ki4, abstractC127115ys3, c2qp3, C0RG.A0Y);
                        return null;
                    }
                    if (interfaceC90114Ij != null) {
                        User userA045 = c78453ki4.A04();
                        if (userA045 != null) {
                            if (((MobileConfigUnsafeContext) ((C36251hR) C272118f.A01(98436)).A00).Ac4(36322959329742382L)) {
                                String str8 = userA045.A17;
                                C24750yX.A0C(str8);
                                interfaceC90114Ij.C96(c78453ki4, C0RG.A00, str8);
                            } else {
                                interfaceC90114Ij.CFk(c78453ki4, montageBucketPreview2.A03.A00);
                            }
                        }
                        A08(fbUserSession4, c78453ki4, abstractC127115ys3, c2qp3, C0RG.A0C);
                        String str9 = montageBucketPreview2.A06.f3830id;
                        C24750yX.A0C(str9);
                        long j3 = Long.parseLong(str9);
                        RankingLoggingItem rankingLoggingItem3 = c78453ki4.A02;
                        c81393qD2.A05(fbUserSession4, rankingLoggingItem3 != null ? rankingLoggingItem3.A03 : null, j3);
                        return null;
                    }
                }
                A08(fbUserSession4, c78453ki4, abstractC127115ys3, c2qp3, C0RG.A0Y);
                c30337EIt.A01();
                return null;
            case 71235917:
                C4AQ c4aq3 = c89744Gn.A00.A01;
                View view2 = ((C208549vb) obj).A00;
                C124945uP c124945uP5 = (C124945uP) c4aq3;
                C78453ki c78453ki5 = c124945uP5.A03;
                InterfaceC881948z interfaceC881948z3 = c124945uP5.A02;
                C24750yX.A0G(c78453ki5, 1);
                C24750yX.A0G(view2, 3);
                zBnm = interfaceC881948z3 != null ? interfaceC881948z3.Bnm(view2, c78453ki5, null) : false;
                return Boolean.valueOf(zBnm);
            case 1192570782:
                C124945uP c124945uP6 = (C124945uP) c89744Gn.A00.A01;
                C78453ki c78453ki6 = c124945uP6.A03;
                C2QP c2qp4 = c124945uP6.A06;
                FbUserSession fbUserSession5 = c124945uP6.A00;
                InterfaceC881948z interfaceC881948z4 = c124945uP6.A02;
                InterfaceC90114Ij interfaceC90114Ij2 = c124945uP6.A04;
                AbstractC127115ys abstractC127115ys4 = c124945uP6.A05;
                C24750yX.A0G(c78453ki6, 1);
                C24750yX.A0G(c2qp4, 2);
                C24750yX.A0G(fbUserSession5, 3);
                C36251hR c36251hR = (C36251hR) C272118f.A01(98436);
                Note noteA033 = c78453ki6.A03();
                Integer num2 = noteA033 != null ? C0RG.A01 : (interfaceC90114Ij2 == null || c78453ki6.A06 == null) ? C0RG.A0Y : C0RG.A0C;
                c2qp4.A01 = (noteA033 == null || noteA033.A0C == null) ? false : true;
                User userA046 = c78453ki6.A04();
                if (userA046 != null && (str3 = userA046.A17) != null) {
                    AbstractC18180ln.A0g(str3);
                }
                A08(fbUserSession5, c78453ki6, abstractC127115ys4, c2qp4, num2);
                if (interfaceC90114Ij2 != null) {
                    if (interfaceC881948z4 != null) {
                        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) c36251hR.A00;
                        if (mobileConfigUnsafeContext.Ac4(36322959329742382L)) {
                            if (noteA033 != null) {
                                if (userA046 != null && !mobileConfigUnsafeContext.Ac4(36322959330070065L)) {
                                    String str10 = userA046.A17;
                                    C24750yX.A0C(str10);
                                    interfaceC90114Ij2.C96(c78453ki6, C0RG.A01, str10);
                                    return null;
                                }
                                interfaceC881948z4.C76(c78453ki6);
                                return null;
                            }
                            interfaceC881948z4.Bnl(c78453ki6);
                            return null;
                        }
                    }
                    return null;
                }
                break;
            case 1803022739:
                C124945uP c124945uP7 = (C124945uP) c89744Gn.A00.A01;
                fbUserSession = c124945uP7.A00;
                c78453ki = c124945uP7.A03;
                C44791xx c44791xx2 = c124945uP7.A01;
                c2qp = c124945uP7.A06;
                abstractC127115ys = c124945uP7.A05;
                C24750yX.A0G(fbUserSession, 1);
                C24750yX.A0G(c78453ki, 2);
                C24750yX.A0G(c44791xx2, 3);
                C24750yX.A0G(c2qp, 4);
                c44791xx2.A01(fbUserSession, c78453ki);
                num = C0RG.A00;
                A08(fbUserSession, c78453ki, abstractC127115ys, c2qp, num);
                return null;
            default:
                return null;
        }
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        AnonymousClass260 anonymousClass260A0I = c41681s6.A05;
        if (anonymousClass260A0I == null) {
            anonymousClass260A0I = c41681s6.A0I();
        }
        return A07(c41681s6, this.A03, this.A07, this.A00, this.A06, this.A05, this.A09, this.A08, ((C124975uS) anonymousClass260A0I.A00()).A01);
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C124975uS();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C124975uS c124975uS = (C124975uS) abstractC64162vT;
        Object objA05 = AbstractC272018e.A05(81982);
        if (objA05 != null) {
            c124975uS.A00 = (C81393qD) objA05;
        }
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A01, this.A06, this.A05, this.A03, this.A02, this.A07, this.A04, Boolean.valueOf(this.A08), Boolean.valueOf(this.A09)};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
