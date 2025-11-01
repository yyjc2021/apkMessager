package p000X;

import android.content.Context;
import android.text.Layout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.presence.api.model.Note;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import java.util.Iterator;

/* renamed from: X.2iF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C57722iF extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C44791xx A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC90114Ij A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C56512ft A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public AbstractC127115ys A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C2QP A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A06;

    public C57722iF() {
        super("MontageInboxCloseConnectionComponent");
    }

    public static C89744Gn A05(C41681s6 c41681s6) {
        return c41681s6.A06(C1GE.A03, C57722iF.class, "MontageInboxCloseConnectionComponent", null, 71235917);
    }

    public static C89744Gn A06(C41681s6 c41681s6) {
        return c41681s6.A06(C1GE.A03, C57722iF.class, "MontageInboxCloseConnectionComponent", null, -1336101728);
    }

    public static final String A07(String str) {
        Object obj = null;
        if (str == null) {
            return null;
        }
        Iterator it = new C03L("\\s+").A04(str, 0).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((String) next).length() > 0) {
                obj = next;
                break;
            }
        }
        return (String) obj;
    }

    public static final void A08(FbUserSession fbUserSession, C56512ft c56512ft, AbstractC127115ys abstractC127115ys, C2QP c2qp, Integer num) {
        String str;
        Integer num2 = num;
        if (c56512ft == null) {
            C18960nH.A0F("MontageInboxCloseConnectionComponent", "item is null when trying to logInboxTrayPogEvent. Adding log anyway so we can identify if this case ever happens");
            C2QP.A07(fbUserSession, null, abstractC127115ys, c2qp, num2, -1, false);
            return;
        }
        User user = c56512ft.A03;
        Long lA0h = (user == null || (str = user.A17) == null) ? null : AbstractC18180ln.A0h(str, 10);
        MontageBucketPreview montageBucketPreview = c56512ft.A01;
        C125025uX c125025uX = montageBucketPreview != null ? new C125025uX(montageBucketPreview) : null;
        Note note = c56512ft.A02;
        C123755sA c123755sA = note != null ? new C123755sA(note.A05) : null;
        if (abstractC127115ys != null && (abstractC127115ys instanceof AnonymousClass348) && num2 == C0RG.A00) {
            num2 = C0RG.A02;
        }
        C2QP.A05(fbUserSession, null, null, null, c123755sA, abstractC127115ys, c125025uX, c2qp, num2, Integer.valueOf(c56512ft.AxD().A02), lA0h, false, false, false, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0396  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x03db  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x03dc A[PHI: r9 r13
      0x03dc: PHI (r9v2 float) = (r9v1 float), (r9v9 float) binds: [B:128:0x03db, B:65:0x015f] A[DONT_GENERATE, DONT_INLINE]
      0x03dc: PHI (r13v5 X.26T) = (r13v1 X.26T), (r13v21 X.26T) binds: [B:128:0x03db, B:65:0x015f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:171:0x047e  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x049a  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x04a0  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x04a9 A[PHI: r17
      0x04a9: PHI (r17v1 boolean) = (r17v0 boolean), (r17v4 boolean) binds: [B:183:0x04a5, B:24:0x00a2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0161 A[PHI: r1 r9 r11 r13 r24 r25 r26 r27 r28
      0x0161: PHI (r1v22 X.2GD) = (r1v17 X.2GD), (r1v29 X.2GD) binds: [B:127:0x03d4, B:65:0x015f] A[DONT_GENERATE, DONT_INLINE]
      0x0161: PHI (r9v8 float) = (r9v1 float), (r9v9 float) binds: [B:127:0x03d4, B:65:0x015f] A[DONT_GENERATE, DONT_INLINE]
      0x0161: PHI (r11v23 float) = (r11v1 float), (r11v35 float) binds: [B:127:0x03d4, B:65:0x015f] A[DONT_GENERATE, DONT_INLINE]
      0x0161: PHI (r13v19 X.26T) = (r13v3 X.26T), (r13v21 X.26T) binds: [B:127:0x03d4, B:65:0x015f] A[DONT_GENERATE, DONT_INLINE]
      0x0161: PHI (r24v2 X.1s6) = (r24v0 X.1s6), (r24v3 X.1s6) binds: [B:127:0x03d4, B:65:0x015f] A[DONT_GENERATE, DONT_INLINE]
      0x0161: PHI (r25v2 X.1GE) = (r25v0 X.1GE), (r25v3 X.1GE) binds: [B:127:0x03d4, B:65:0x015f] A[DONT_GENERATE, DONT_INLINE]
      0x0161: PHI (r26v4 java.lang.Class<X.2iF>) = (r26v0 java.lang.Class<X.2iF>), (r26v5 java.lang.Class<X.2iF>) binds: [B:127:0x03d4, B:65:0x015f] A[DONT_GENERATE, DONT_INLINE]
      0x0161: PHI (r27v2 java.lang.String) = (r27v0 java.lang.String), (r27v3 java.lang.String) binds: [B:127:0x03d4, B:65:0x015f] A[DONT_GENERATE, DONT_INLINE]
      0x0161: PHI (r28v2 java.lang.Object[]) = (r28v0 java.lang.Object[]), (r28v3 java.lang.Object[]) binds: [B:127:0x03d4, B:65:0x015f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x004e  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        boolean z;
        boolean z2;
        int iAxI;
        boolean z3;
        String strA02;
        String str;
        String str2;
        float f;
        C26T c26t;
        C2GD c2gd;
        float f2;
        C1GE c1ge;
        Class<C57722iF> cls;
        String str3;
        C41681s6 c41681s62;
        Object[] objArr;
        String str4;
        C26u c26uA01;
        C26u c26uA012;
        C53402Zq c53402ZqA05;
        Context context;
        int i;
        boolean z4;
        int iBBA;
        float f3;
        String str5;
        AnonymousClass260 anonymousClass260A0I = c41681s6.A05;
        if (anonymousClass260A0I == null) {
            anonymousClass260A0I = c41681s6.A0I();
        }
        C41F c41f = (C41F) anonymousClass260A0I.A00();
        MigColorScheme migColorScheme = this.A06;
        FbUserSession fbUserSession = this.A00;
        C56512ft c56512ft = this.A03;
        AbstractC127115ys abstractC127115ys = this.A04;
        boolean z5 = c41f.A01;
        C24750yX.A0G(migColorScheme, 1);
        C24750yX.A0G(fbUserSession, 2);
        C24750yX.A0G(c56512ft, 3);
        C36251hR c36251hR = (C36251hR) C272118f.A01(98436);
        MontageBucketPreview montageBucketPreview = c56512ft.A01;
        if (montageBucketPreview != null) {
            z = c36251hR.A00();
        }
        C35791gc c35791gc = (C35791gc) AbstractC272018e.A05(68418);
        boolean zA04 = C35791gc.A04(fbUserSession);
        if (!zA04 || c56512ft.A02 == null || (!((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72340576554456605L) && (!(((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72340576557471287L) && z) && (((int) ((MobileConfigUnsafeContext) C1CO.A03()).AxI(72622051534242752L)) <= 0 || z)))) {
            z2 = false;
            if (!zA04) {
                iAxI = 0;
            }
            C2QS c2qs = (C2QS) AbstractC272018e.A05(68042);
            C31991Xn c31991Xn = (C31991Xn) C272118f.A01(68262);
            User user = c56512ft.A03;
            if (montageBucketPreview == null) {
                z3 = c56512ft.A02 == null;
            }
            C26T c26t2 = null;
            c89744GnA06 = null;
            C89744Gn c89744GnA06 = null;
            if (z3 || montageBucketPreview == null) {
                strA02 = null;
            } else {
                Context context2 = c41681s6.A0C;
                C24750yX.A0C(context2);
                strA02 = c2qs.A01(context2, fbUserSession, montageBucketPreview);
            }
            Name name = user.A0a;
            str = name.firstName;
            if ((str == null && str.length() != 0) || z3) {
                boolean zA02 = c31991Xn.A02();
                int iAxI2 = (int) ((MobileConfigUnsafeContext) C31991Xn.A01(c31991Xn)).AxI(72621484595806864L);
                if (!z3 || zA02) {
                    if (zA04) {
                        String str6 = name.firstName;
                        if (str6 != null && !AbstractC18130li.A0Q(str6)) {
                            strA02 = name.firstName;
                        } else if (!z3 || strA02 == null || AbstractC18130li.A0Q(strA02)) {
                            strA02 = name.A00();
                        }
                    } else if (zA02 && iAxI2 > 0 && (str5 = name.firstName) != null && name.lastName != null) {
                        if (iAxI2 == 1) {
                            String strA022 = name.A02();
                            if (strA022 != null && !AbstractC18130li.A0Q(strA022)) {
                                strA02 = name.A02();
                            }
                        } else if (iAxI2 == 2) {
                            String strA07 = A07(str5);
                            String strA072 = A07(name.lastName);
                            if (strA07 != null && !AbstractC18130li.A0Q(strA07) && strA072 != null && !AbstractC18130li.A0Q(strA072)) {
                                strA02 = AbstractC10760Rg.A0b(strA07, strA072, ' ');
                            }
                        } else if (iAxI2 == 3) {
                            String strA073 = A07(str5);
                            String strA074 = A07(name.lastName);
                            if (strA073 == null || AbstractC18130li.A0Q(strA073) || strA074 == null || AbstractC18130li.A0Q(strA074)) {
                                String strA01 = name.A01();
                                if (strA01 != null && !AbstractC18130li.A0Q(strA01)) {
                                    strA02 = name.A01();
                                }
                            } else {
                                String strSubstring = strA074.substring(0, 1);
                                C24750yX.A0C(strSubstring);
                                strA02 = AbstractC10760Rg.A0c(strA073, strSubstring, ' ', '.');
                            }
                        }
                    }
                }
            }
            Note note = c56512ft.A02;
            str2 = "";
            if (zA04 || note == null) {
                f = 100.0f;
                if (z) {
                    c26t = null;
                    c26uA01 = null;
                } else {
                    C26u c26uA013 = C26D.A01(c41681s6, null, 0);
                    c2gd = C2GD.ABSOLUTE;
                    c26uA013.A25(c2gd);
                    f2 = 50.0f;
                    c26uA013.A0b(50.0f);
                    c26uA013.A0q(100.0f);
                    c1ge = C1GE.A03;
                    cls = C57722iF.class;
                    str3 = "MontageInboxCloseConnectionComponent";
                    c41681s62 = c41681s6;
                    objArr = null;
                    c26uA013.A1a(c41681s62.A06(c1ge, cls, "MontageInboxCloseConnectionComponent", null, -164054742));
                    c26uA013.A1i(A06(c41681s6));
                    c26uA013.A1g(A05(c41681s6));
                    if (note != null && (str4 = note.A0M) != null) {
                        str2 = str4;
                    }
                    c26uA013.A2L(str2);
                    c26t = c26uA013.A00;
                    c26uA01 = C26D.A01(c41681s6, null, 0);
                    c26uA01.A25(c2gd);
                    c26uA01.A22(AnonymousClass277.BOTTOM, 0);
                    c26uA01.A0b(f2);
                    c26uA01.A0q(f);
                    c26uA01.A1a(c41681s62.A06(c1ge, cls, str3, objArr, -164054742));
                    c26uA01.A1i(A06(c41681s6));
                    c26uA01.A1g(A05(c41681s6));
                    c26uA01.A2L(c41681s6.A0Q(2132020110, strA02));
                }
            } else if (z || iAxI == 0) {
                f3 = 50.0f;
                f = 100.0f;
                C26u c26uA014 = C26D.A01(c41681s6, null, 0);
                c2gd = C2GD.ABSOLUTE;
                c26uA014.A25(c2gd);
                c26uA014.A0b(f3);
                c26uA014.A0q(100.0f);
                c1ge = C1GE.A03;
                cls = C57722iF.class;
                str3 = "MontageInboxCloseConnectionComponent";
                c41681s62 = c41681s6;
                objArr = null;
                c26uA014.A1a(c41681s62.A06(c1ge, cls, "MontageInboxCloseConnectionComponent", null, 1940903615));
                c26uA014.A1i(!c36251hR.A00() ? A06(c41681s6) : null);
                c26uA014.A1g(!c36251hR.A00() ? A05(c41681s6) : null);
                String str7 = note.A0M;
                c26uA014.A2L(str7 != null ? str7 : "");
                c26t = c26uA014.A00;
                f2 = 50.0f;
                if (z) {
                    c26uA01 = null;
                } else {
                    c26uA01 = C26D.A01(c41681s6, null, 0);
                    c26uA01.A25(c2gd);
                    c26uA01.A22(AnonymousClass277.BOTTOM, 0);
                    c26uA01.A0b(f2);
                    c26uA01.A0q(f);
                    c26uA01.A1a(c41681s62.A06(c1ge, cls, str3, objArr, -164054742));
                    c26uA01.A1i(A06(c41681s6));
                    c26uA01.A1g(A05(c41681s6));
                    c26uA01.A2L(c41681s6.A0Q(2132020110, strA02));
                }
            } else {
                if (iAxI == 1) {
                    f3 = 60.0f;
                } else if (iAxI == 2) {
                    f3 = 70.0f;
                } else if (iAxI == 3 || (iAxI == 4 && note.A03 <= 0)) {
                    f3 = 100.0f;
                }
                f = 100.0f;
                C26u c26uA0142 = C26D.A01(c41681s6, null, 0);
                c2gd = C2GD.ABSOLUTE;
                c26uA0142.A25(c2gd);
                c26uA0142.A0b(f3);
                c26uA0142.A0q(100.0f);
                c1ge = C1GE.A03;
                cls = C57722iF.class;
                str3 = "MontageInboxCloseConnectionComponent";
                c41681s62 = c41681s6;
                objArr = null;
                c26uA0142.A1a(c41681s62.A06(c1ge, cls, "MontageInboxCloseConnectionComponent", null, 1940903615));
                c26uA0142.A1i(!c36251hR.A00() ? A06(c41681s6) : null);
                c26uA0142.A1g(!c36251hR.A00() ? A05(c41681s6) : null);
                String str72 = note.A0M;
                c26uA0142.A2L(str72 != null ? str72 : "");
                c26t = c26uA0142.A00;
                f2 = 50.0f;
                if (z) {
                }
            }
            P1N p1nA00 = (zA04 || note == null) ? null : ((C81343q8) C1C7.A01(null, null, fbUserSession, 82481)).A00(note);
            AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
            anonymousClass273A01.A0Z(0.0f);
            C28u c28u = C28u.CENTER;
            anonymousClass273A01.A2Q(c28u);
            anonymousClass273A01.A2R(C28u.FLEX_END);
            anonymousClass273A01.A2F(false);
            if (z2) {
                c26uA012 = null;
            } else {
                c26uA012 = C26D.A01(c41681s6, null, 0);
                c26uA012.A0b(f);
                Context context3 = c41681s6.A0C;
                C24750yX.A0C(context3);
                c26uA012.A0p(AbstractC480629q.A00(context3, fbUserSession, c35791gc));
                c26uA012.A25(C2GD.ABSOLUTE);
                c26uA012.A2P(c26t);
                c26uA012.A2O(c26uA01);
            }
            anonymousClass273A01.A2O(c26uA012);
            C26u c26uA015 = C26D.A01(c41681s6, null, 0);
            c26uA015.A0Z(0.0f);
            c26uA015.A2R(c28u);
            c26uA015.A2Q(c28u);
            c26uA015.A2F(false);
            if (z2) {
                c26t = null;
            }
            c26uA015.A2P(c26t);
            if (z2) {
                c26uA01 = null;
            }
            c26uA015.A2O(c26uA01);
            UserKey userKey = new UserKey(EnumC27841Bf.FACEBOOK, user.A17);
            c53402ZqA05 = C53382Zo.A05(c41681s6);
            c53402ZqA05.A2P(fbUserSession);
            c53402ZqA05.A2S(userKey);
            context = c41681s6.A0C;
            C24750yX.A0C(context);
            c53402ZqA05.A2Q(AbstractC480629q.A03(context, fbUserSession, c35791gc));
            c53402ZqA05.A1o(c28u);
            AnonymousClass277 anonymousClass277 = AnonymousClass277.TOP;
            c53402ZqA05.A1s(anonymousClass277, AbstractC480629q.A01(context, fbUserSession, c35791gc));
            c53402ZqA05.A2R(migColorScheme);
            if (montageBucketPreview != null && c36251hR.A00()) {
                AbstractC272018e.A05(68042);
                z4 = C0RG.A0C == C2QS.A00(montageBucketPreview);
                if (montageBucketPreview.A0D || !montageBucketPreview.A00()) {
                    iBBA = !z4 ? migColorScheme.BBA() : migColorScheme.BB9();
                    c53402ZqA05.A01.A00 = iBBA;
                    c53402ZqA05.A2Q(AbstractC480629q.A04(context, fbUserSession, c35791gc));
                } else {
                    if (z4) {
                        iBBA = 0;
                    }
                    c53402ZqA05.A01.A00 = iBBA;
                    c53402ZqA05.A2Q(AbstractC480629q.A04(context, fbUserSession, c35791gc));
                }
            }
            C26u c26uA016 = C26D.A01(c41681s6, null, 0);
            c26uA016.A2P(c53402ZqA05.A2N());
            c26uA016.A2P(new C81543qS(fbUserSession, p1nA00, abstractC127115ys, migColorScheme, note, null, null, null));
            c26uA015.A2P(c26uA016.A00);
            if (strA02 != null) {
                C2HE c2heA05 = C2H9.A05(c41681s6, 0);
                c2heA05.A2o(C29T.A02);
                c2heA05.A2l(C29W.A02);
                c2heA05.A2O(Layout.Alignment.ALIGN_CENTER);
                c2heA05.A2n(C29V.A09);
                c2heA05.A2p(migColorScheme);
                c2heA05.A0Z(0.0f);
                if (zA04) {
                    c2heA05.A2g(1);
                    c2heA05.A2q(strA02);
                    c2heA05.A01.A0A = ((AbstractC88894Cm) c2heA05).A02.A01(AbstractC81563qU.A00(C0RG.A00));
                    i = 4;
                } else {
                    c2heA05.A2g(1);
                    c2heA05.A2q(name.firstName);
                    i = 2;
                }
                C26u c26uA017 = C26D.A01(c41681s6, null, 0);
                c26uA017.A2R(c28u);
                c26uA017.A1o(C28u.STRETCH);
                c26uA017.A2S(EnumC49622Gn.CENTER);
                c26uA017.A2O(c2heA05);
                c26uA017.A1s(anonymousClass277, i);
                if (zA04 && iAxI == 3) {
                    c89744GnA06 = c41681s6.A06(C1GE.A03, C57722iF.class, "MontageInboxCloseConnectionComponent", null, 1512330173);
                }
                c26uA017.A1a(c89744GnA06);
                c26t2 = c26uA017.A00;
                C24750yX.A0C(c26t2);
            }
            c26uA015.A2P(c26t2);
            c26uA015.A0p(AbstractC480629q.A00(context, fbUserSession, c35791gc));
            anonymousClass273A01.A2P(c26uA015.A00);
            C1GE c1ge2 = C1GE.A03;
            anonymousClass273A01.A1a(c41681s6.A06(c1ge2, C57722iF.class, "MontageInboxCloseConnectionComponent", null, -1351902487));
            anonymousClass273A01.A1g(A05(c41681s6));
            anonymousClass273A01.A1l(c41681s6.A06(c1ge2, C57722iF.class, "MontageInboxCloseConnectionComponent", null, 1803022739));
            anonymousClass273A01.A1f(c41681s6.A06(c1ge2, C57722iF.class, "MontageInboxCloseConnectionComponent", null, -1932591986));
            anonymousClass273A01.A1i(A06(c41681s6));
            anonymousClass273A01.A0k(z5 ? 0.9f : 1.0f);
            anonymousClass273A01.A2C("press");
            anonymousClass273A01.A1n(EnumC51922Rv.GLOBAL);
            return anonymousClass273A01.A00;
        }
        z2 = true;
        if (c56512ft.A02 != null) {
            iAxI = (int) ((MobileConfigUnsafeContext) C1CO.A03()).AxI(72622051534242752L);
        }
        C2QS c2qs2 = (C2QS) AbstractC272018e.A05(68042);
        C31991Xn c31991Xn2 = (C31991Xn) C272118f.A01(68262);
        User user2 = c56512ft.A03;
        if (montageBucketPreview == null) {
        }
        C26T c26t22 = null;
        c89744GnA06 = null;
        C89744Gn c89744GnA062 = null;
        if (z3) {
            strA02 = null;
        }
        Name name2 = user2.A0a;
        str = name2.firstName;
        strA02 = str == null ? null : null;
        Note note2 = c56512ft.A02;
        str2 = "";
        if (zA04) {
            f = 100.0f;
            if (z) {
            }
        }
        if (zA04) {
        }
        AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A012.A0Z(0.0f);
        C28u c28u2 = C28u.CENTER;
        anonymousClass273A012.A2Q(c28u2);
        anonymousClass273A012.A2R(C28u.FLEX_END);
        anonymousClass273A012.A2F(false);
        if (z2) {
        }
        anonymousClass273A012.A2O(c26uA012);
        C26u c26uA0152 = C26D.A01(c41681s6, null, 0);
        c26uA0152.A0Z(0.0f);
        c26uA0152.A2R(c28u2);
        c26uA0152.A2Q(c28u2);
        c26uA0152.A2F(false);
        if (z2) {
        }
        c26uA0152.A2P(c26t);
        if (z2) {
        }
        c26uA0152.A2O(c26uA01);
        UserKey userKey2 = new UserKey(EnumC27841Bf.FACEBOOK, user2.A17);
        c53402ZqA05 = C53382Zo.A05(c41681s6);
        c53402ZqA05.A2P(fbUserSession);
        c53402ZqA05.A2S(userKey2);
        context = c41681s6.A0C;
        C24750yX.A0C(context);
        c53402ZqA05.A2Q(AbstractC480629q.A03(context, fbUserSession, c35791gc));
        c53402ZqA05.A1o(c28u2);
        AnonymousClass277 anonymousClass2772 = AnonymousClass277.TOP;
        c53402ZqA05.A1s(anonymousClass2772, AbstractC480629q.A01(context, fbUserSession, c35791gc));
        c53402ZqA05.A2R(migColorScheme);
        if (montageBucketPreview != null) {
            AbstractC272018e.A05(68042);
            if (C0RG.A0C == C2QS.A00(montageBucketPreview)) {
            }
            if (montageBucketPreview.A0D) {
                if (!z4) {
                }
                c53402ZqA05.A01.A00 = iBBA;
                c53402ZqA05.A2Q(AbstractC480629q.A04(context, fbUserSession, c35791gc));
            }
        }
        C26u c26uA0162 = C26D.A01(c41681s6, null, 0);
        c26uA0162.A2P(c53402ZqA05.A2N());
        c26uA0162.A2P(new C81543qS(fbUserSession, p1nA00, abstractC127115ys, migColorScheme, note2, null, null, null));
        c26uA0152.A2P(c26uA0162.A00);
        if (strA02 != null) {
        }
        c26uA0152.A2P(c26t22);
        c26uA0152.A0p(AbstractC480629q.A00(context, fbUserSession, c35791gc));
        anonymousClass273A012.A2P(c26uA0152.A00);
        C1GE c1ge22 = C1GE.A03;
        anonymousClass273A012.A1a(c41681s6.A06(c1ge22, C57722iF.class, "MontageInboxCloseConnectionComponent", null, -1351902487));
        anonymousClass273A012.A1g(A05(c41681s6));
        anonymousClass273A012.A1l(c41681s6.A06(c1ge22, C57722iF.class, "MontageInboxCloseConnectionComponent", null, 1803022739));
        anonymousClass273A012.A1f(c41681s6.A06(c1ge22, C57722iF.class, "MontageInboxCloseConnectionComponent", null, -1932591986));
        anonymousClass273A012.A1i(A06(c41681s6));
        anonymousClass273A012.A0k(z5 ? 0.9f : 1.0f);
        anonymousClass273A012.A2C("press");
        anonymousClass273A012.A1n(EnumC51922Rv.GLOBAL);
        return anonymousClass273A012.A00;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A06, this.A00, this.A01, this.A03, this.A05, this.A04};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
