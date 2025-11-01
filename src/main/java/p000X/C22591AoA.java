package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.MotionEvent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.StringLocaleUtil;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.messaging.montage.model.MontageUser;
import com.facebook.messaging.montage.model.montagemetadata.MontageMetadata;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$style.C01942;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import java.util.BitSet;
import java.util.HashMap;
import kotlin.enums.EnumEntries;

/* renamed from: X.AoA, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22591AoA extends AbstractC63432tz {
    public static final int[] A0A = {0, 2130706432};

    @Comparable(type = 1)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public double A00;

    @Comparable(type = 1)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public double A01;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A02;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C44811xz A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EGI A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EAE A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A08;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public HashMap A09;

    public C22591AoA() {
        super("MontageItemComponent");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a7  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        boolean z;
        MontageUser montageUser;
        Object[] objArr;
        boolean zValueOf;
        switch (c89744Gn.A01) {
            case -1932591986:
                C22591AoA c22591AoA = (C22591AoA) c89744Gn.A00.A01;
                FbUserSession fbUserSession = c22591AoA.A04;
                EGI egi = c22591AoA.A06;
                C44811xz c44811xz = c22591AoA.A05;
                C18P.A1I(fbUserSession, egi);
                if (c44811xz != null) {
                    c44811xz.A03(fbUserSession, egi.A00);
                    return null;
                }
                return null;
            case -1351902487:
                C22591AoA c22591AoA2 = (C22591AoA) c89744Gn.A00.A01;
                EGI egi2 = c22591AoA2.A06;
                EAE eae = c22591AoA2.A07;
                HashMap map = c22591AoA2.A09;
                C18P.A1J(egi2, map);
                MontageBucketPreview montageBucketPreview = egi2.A02;
                if (montageBucketPreview != null && eae != null) {
                    eae.CFj(egi2.A00, egi2.A05, map, montageBucketPreview.A03.A00);
                    return null;
                }
                return null;
            case -1336101728:
                C41681s6 c41681s6 = c89744Gn.A00.A00;
                MotionEvent motionEvent = ((C112665Pu) obj).A00;
                z = false;
                int iA0Q = C24750yX.A0Q(0, c41681s6, motionEvent);
                int action = motionEvent.getAction();
                if (action != 0) {
                    if (action == iA0Q || action == 3) {
                        if (c41681s6.A02 != null) {
                            objArr = new Object[iA0Q];
                            zValueOf = false;
                            objArr[0] = zValueOf;
                            c41681s6.A0S(AbstractC22352AkD.A0U(objArr, 0), "updateState:MontageItemComponent.updatePressedState");
                            break;
                        }
                    }
                } else if (motionEvent.getAction() != 8) {
                    if (c41681s6.A02 != null) {
                        objArr = new Object[iA0Q];
                        zValueOf = Boolean.valueOf((boolean) iA0Q);
                        objArr[0] = zValueOf;
                        c41681s6.A0S(AbstractC22352AkD.A0U(objArr, 0), "updateState:MontageItemComponent.updatePressedState");
                    }
                }
                break;
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            case 71235917:
                C22591AoA c22591AoA3 = (C22591AoA) c89744Gn.A00.A01;
                EGI egi3 = c22591AoA3.A06;
                EAE eae2 = c22591AoA3.A07;
                z = true;
                C24750yX.A0G(egi3, 1);
                MontageBucketPreview montageBucketPreview2 = egi3.A02;
                if (montageBucketPreview2 != null && !montageBucketPreview2.A0D && (montageUser = montageBucketPreview2.A04.A08) != null && eae2 != null) {
                    UserKey userKey = montageUser.A01;
                    C24750yX.A0C(userKey);
                    eae2.CIn(userKey, montageBucketPreview2.A03.A00);
                    break;
                } else {
                    z = false;
                    break;
                }
                break;
            case 726133552:
                C22591AoA c22591AoA4 = (C22591AoA) c89744Gn.A00.A01;
                EGI egi4 = c22591AoA4.A06;
                EAE eae3 = c22591AoA4.A07;
                C24750yX.A0G(egi4, 1);
                if (eae3 != null) {
                    eae3.Bwp(egi4.A05);
                    return null;
                }
                return null;
            case 1803022739:
                C22591AoA c22591AoA5 = (C22591AoA) c89744Gn.A00.A01;
                FbUserSession fbUserSession2 = c22591AoA5.A04;
                EGI egi5 = c22591AoA5.A06;
                C44811xz c44811xz2 = c22591AoA5.A05;
                C18P.A1I(fbUserSession2, egi5);
                if (c44811xz2 != null) {
                    c44811xz2.A02(fbUserSession2, egi5.A00);
                    return null;
                }
                return null;
            default:
                return null;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0366 A[PHI: r5
      0x0366: PHI (r5v38 int) = (r5v35 int), (r5v39 int) binds: [B:68:0x02ec, B:66:0x02e7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x039e A[PHI: r5
      0x039e: PHI (r5v62 java.lang.String) = (r5v55 java.lang.String), (r5v76 java.lang.String) binds: [B:80:0x0380, B:46:0x0231] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x044c  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) throws Resources.NotFoundException {
        C1GB c1gbA2N;
        C26T c26t;
        C22593AoC c22593AoCA2N;
        C2H9 c2h9A2N;
        C26T c26t2;
        int i;
        String strA01;
        int i2;
        MontageMetadata montageMetadata;
        Float f;
        String strA0b;
        AnonymousClass260 anonymousClass260A0I = c41681s6.A05;
        if (anonymousClass260A0I == null) {
            anonymousClass260A0I = c41681s6.A0I();
        }
        C22596AoF c22596AoF = (C22596AoF) anonymousClass260A0I.A00();
        EGI egi = this.A06;
        double d = this.A01;
        double d2 = this.A00;
        int i3 = this.A03;
        int i4 = this.A02;
        MigColorScheme migColorScheme = this.A08;
        FbUserSession fbUserSession = this.A04;
        boolean z = c22596AoF.A00;
        C24750yX.A0G(egi, 1);
        C24750yX.A0G(migColorScheme, 6);
        C24750yX.A0G(fbUserSession, 7);
        C2QS c2qs = (C2QS) AbstractC272018e.A05(68042);
        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) C272118f.A01(65663);
        C64M c64m = (C64M) AbstractC272018e.A05(69455);
        C272118f.A01(68043);
        C272118f.A01(68015);
        C1C7.A02(null, fbUserSession, ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72341693240057332L) ? 100792 : 98407);
        boolean zAc7 = fbSharedPreferences.Ac7(AbstractC28031Ca.A0E, false);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        MontageBucketPreview montageBucketPreview = egi.A02;
        if (montageBucketPreview == null) {
            c1gbA2N = null;
        } else {
            MontageCard montageCard = montageBucketPreview.A04;
            if (egi.A06) {
                if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(egi.A05 == C0RG.A00 ? 72341895103192971L : 72341895103127434L)) {
                    c1gbA2N = AbstractC33054FjB.A00(fbUserSession, c41681s6, egi, c64m);
                } else {
                    float dimensionPixelSize = c41681s6.A0C.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19001b);
                    C127185yz c127185yz = new C127185yz();
                    c127185yz.A00(dimensionPixelSize);
                    boolean zAc4 = ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72341895103586190L);
                    C127175yy c127175yy = new C127175yy(c41681s6, new C127165yx());
                    C127165yx c127165yx = c127175yy.A01;
                    c127165yx.A00 = fbUserSession;
                    BitSet bitSet = c127175yy.A02;
                    bitSet.set(0);
                    c127165yx.A02 = montageCard;
                    bitSet.set(1);
                    c127165yx.A03 = !zAc4;
                    c127175yy.A0p((float) d);
                    c127175yy.A0a((float) d2);
                    c127165yx.A01 = c127185yz;
                    c127175yy.A25(C2GD.ABSOLUTE);
                    c127175yy.A1o(C28u.CENTER);
                    c1gbA2N = c127175yy.A2N();
                }
            }
        }
        c26uA01.A2P(c1gbA2N);
        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
        c26uA012.A15(migColorScheme.Abf());
        C2GD c2gd = C2GD.ABSOLUTE;
        c26uA012.A25(c2gd);
        C28u c28u = C28u.CENTER;
        c26uA012.A1o(c28u);
        c26uA012.A0U(z ? 0.2f : 0.0f);
        float f2 = (float) d;
        c26uA012.A0p(f2);
        float f3 = (float) d2;
        c26uA012.A0a(f3);
        c26uA012.A2C("press");
        c26uA012.A1n(EnumC51922Rv.LOCAL);
        C22594AoD c22594AoDA05 = C22593AoC.A05(c41681s6);
        c22594AoDA05.A2Y(c26uA012.A00);
        c22594AoDA05.A2Q(1.0f);
        c22594AoDA05.A00.A00 = migColorScheme.Abf();
        c22594AoDA05.A2V(C01882._name_removed__res_0x7f19001b);
        c22594AoDA05.A2W(15);
        c22594AoDA05.A2S(migColorScheme.BHB());
        c26uA01.A2P(c22594AoDA05.A2N());
        EnumEntries enumEntries = EnumC22669ApV.A01;
        C26T c26t3 = null;
        if (montageBucketPreview != null && montageBucketPreview.A0D) {
            C272118f.A01(98439);
            if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72340842840856577L) ? montageBucketPreview.A0A : montageBucketPreview.A00()) {
                C24002BXb c24002BXbA05 = P1h.A05(c41681s6);
                c24002BXbA05.A01.A01 = true;
                c24002BXbA05.A02.set(0);
                c24002BXbA05.A01.A00 = (int) AbstractC165607oQ.A09(c41681s6).getDimension(C01882._name_removed__res_0x7f19001a);
                BitSet bitSet2 = c24002BXbA05.A02;
                bitSet2.set(1);
                AbstractC88894Cm.A00(bitSet2, c24002BXbA05.A03);
                c24002BXbA05.A0D();
                P1h p1h = c24002BXbA05.A01;
                C24750yX.A0C(p1h);
                C26u c26uA013 = C26D.A01(c41681s6, null, 0);
                c26uA013.A0R();
                c26uA013.A2R(c28u);
                c26uA013.A2Q(c28u);
                c26uA013.A2P(p1h);
                c26uA013.A1K(C01882._name_removed__res_0x7f19001a);
                c26uA013.A1A(C01882._name_removed__res_0x7f19001a);
                float f4 = i3 + i4;
                c26uA013.A1v(AnonymousClass277.START, f4);
                c26uA013.A13(f4);
                c26t3 = c26uA013.A00;
            }
            c26uA01.A2P(c26t3);
            if (montageBucketPreview != null) {
            }
            c26uA01.A2P(c26t);
            if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72341895103782800L)) {
            }
            c26uA01.A2P(c22593AoCA2N);
            C2H9 c2h9A2N2 = null;
            if (montageBucketPreview != null) {
            }
            c26uA01.A2P(c2h9A2N2);
            if (zAc7) {
            }
            c26uA01.A2P(c2h9A2N);
            if (montageBucketPreview != null) {
                c26t2 = null;
            }
            c26uA01.A2P(c26t2);
            Context context = c41681s6.A0C;
            Resources resources = context.getResources();
            if (montageBucketPreview == null) {
            }
            String string = resources.getString(i, strA01, Integer.valueOf(montageBucketPreview == null ? montageBucketPreview.A02 : 0));
            C24750yX.A0C(string);
            c26uA01.A2L(string);
            c26uA01.A28("android.widget.Button");
            c26uA01.A2S(EnumC49622Gn.CENTER);
            C1GE c1ge = C1GE.A03;
            c26uA01.A1i(c41681s6.A06(c1ge, C22591AoA.class, "MontageItemComponent", null, -1336101728));
            c26uA01.A1a(c41681s6.A06(c1ge, C22591AoA.class, "MontageItemComponent", null, -1351902487));
            c26uA01.A1g(c41681s6.A06(c1ge, C22591AoA.class, "MontageItemComponent", null, 71235917));
            c26uA01.A1l(c41681s6.A06(c1ge, C22591AoA.class, "MontageItemComponent", null, 1803022739));
            c26uA01.A1f(c41681s6.A06(c1ge, C22591AoA.class, "MontageItemComponent", null, -1932591986));
            c26uA01.A1t(AnonymousClass277.ALL, i3);
            float f5 = i3 * 2;
            c26uA01.A0p(f2 + f5);
            c26uA01.A0a(f3 + f5);
            return c26uA01.A00;
        }
        c26uA01.A2P(c26t3);
        if (montageBucketPreview != null) {
            c26t = null;
        } else {
            boolean z2 = C0RG.A0C == C2QS.A00(montageBucketPreview);
            UserKey userKey = montageBucketPreview.A06;
            C53292Zf c53292Zf = AbstractC53282Ze.A09;
            C24750yX.A0D(c53292Zf);
            C64792wc c64792wc = new C64792wc(fbUserSession, null, c53292Zf, EnumC53302Zg.CIRCULAR, egi.A08 ? EnumC53342Zk.A03 : EnumC53342Zk.A0G, EnumC53342Zk.A0G, EnumC53392Zp.A04, migColorScheme, userKey, null, z2 ? migColorScheme.BBA() : migColorScheme.BB9());
            C26u c26uA014 = C26D.A01(c41681s6, null, 0);
            c26uA014.A25(c2gd);
            c26uA014.A2R(c28u);
            c26uA014.A2Q(c28u);
            c26uA014.A2P(c64792wc);
            float f6 = i3 + i4;
            c26uA014.A1v(AnonymousClass277.START, f6);
            c26uA014.A1v(AnonymousClass277.TOP, f6);
            c26t = c26uA014.A00;
        }
        c26uA01.A2P(c26t);
        if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72341895103782800L)) {
            c22593AoCA2N = null;
        } else {
            C26u c26uA015 = C26D.A01(c41681s6, null, 0);
            c26uA015.A2S(EnumC49622Gn.FLEX_END);
            c26uA015.A25(c2gd);
            c26uA015.A0q(100.0f);
            c26uA015.A0b(100.0f);
            C190758yW c190758yWA05 = C190768yX.A05(c41681s6);
            c190758yWA05.A2P(A0A);
            c190758yWA05.A0a(60.0f);
            c26uA015.A2P(c190758yWA05.A2N());
            C26T c26t4 = c26uA015.A00;
            C22594AoD c22594AoDA052 = C22593AoC.A05(c41681s6);
            C272118f.A01(98439);
            if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72340842841053188L)) {
                c22594AoDA052.A1o(c28u);
            }
            c22594AoDA052.A2Y(c26t4);
            c22594AoDA052.A2V(C01882._name_removed__res_0x7f19001b);
            c22594AoDA052.A2W(15);
            c22594AoDA052.A2S(migColorScheme.BHB());
            c22593AoCA2N = c22594AoDA052.A2N();
        }
        c26uA01.A2P(c22593AoCA2N);
        C2H9 c2h9A2N22 = null;
        if (montageBucketPreview != null) {
            Context context2 = c41681s6.A0C;
            C24750yX.A0C(context2);
            if (montageBucketPreview.A0D) {
                CharSequence text = context2.getText(2132027609);
                C24750yX.A0C(text);
                strA0b = text.toString();
            } else {
                C29931Lm c29931Lm = new C29931Lm(fbUserSession, 65744);
                strA0b = montageBucketPreview.A08;
                if (strA0b == null) {
                    User userA00 = ((C48332Ba) c29931Lm.get()).A00(montageBucketPreview.A06);
                    if (userA00 != null) {
                        Name name = userA00.A0a;
                        strA0b = AbstractC10760Rg.A0b(name.firstName, name.lastName, ' ');
                    }
                } else {
                    String string2 = strA0b.toString();
                    C2HE c2heA05 = C2H9.A05(c41681s6, C01942._name_removed__res_0x7f1f0261);
                    c2heA05.A2p(migColorScheme);
                    c2heA05.A2n(C29V.A0G);
                    c2heA05.A2o(C29T.A03);
                    c2heA05.A25(c2gd);
                    c2heA05.A2q(string2);
                    c2heA05.A2m(EnumC49722Gy.A02);
                    c2heA05.A0e((f2 - (i3 * 2)) - (i4 * 2));
                    c2heA05.A2g(3);
                    c2heA05.A0a(0.5f * f3);
                    float f7 = i3 + i4;
                    c2heA05.A1v(AnonymousClass277.START, f7);
                    c2heA05.A1v(AnonymousClass277.BOTTOM, f7);
                    c2h9A2N22 = c2heA05.A2N();
                }
            }
            if (strA0b != null) {
            }
        }
        c26uA01.A2P(c2h9A2N22);
        if (zAc7) {
            c2h9A2N = null;
        } else if (montageBucketPreview == null || (montageMetadata = montageBucketPreview.A04.A0A) == null || (f = montageMetadata.A0C) == null) {
            c2h9A2N = null;
        } else {
            String strA0U = AbstractC10760Rg.A0U("Bucket Score ", f.floatValue());
            C2HE c2heA0n = AbstractC165607oQ.A0n(c41681s6, migColorScheme, C01942._name_removed__res_0x7f1f0261);
            c2heA0n.A2T();
            c2heA0n.A2b();
            c2heA0n.A25(C2GD.RELATIVE);
            c2heA0n.A2q(strA0U);
            c2heA0n.A2m(EnumC49722Gy.A03);
            float f8 = i3 + i4;
            c2heA0n.A1v(AnonymousClass277.START, f8);
            c2heA0n.A12(f8);
            c2h9A2N = c2heA0n.A2N();
        }
        c26uA01.A2P(c2h9A2N);
        if (montageBucketPreview != null || (i2 = montageBucketPreview.A02) == 0) {
            c26t2 = null;
        } else {
            C125105uf c125105uf = new C125105uf(8, StringLocaleUtil.A00("%d", Integer.valueOf(i2)), 10, migColorScheme.BOc(), migColorScheme.Abd());
            C26u c26uA016 = C26D.A01(c41681s6, null, 0);
            c26uA016.A25(c2gd);
            c26uA016.A2R(c28u);
            c26uA016.A2Q(c28u);
            int i5 = C01882._name_removed__res_0x7f19000e;
            if (i2 > 9) {
                i5 = C01882._name_removed__res_0x7f190040;
            }
            c26uA016.A1K(i5);
            c26uA016.A1A(C01882._name_removed__res_0x7f19000e);
            float f9 = i3 + i4;
            c26uA016.A1v(AnonymousClass277.END, f9);
            c26uA016.A1v(AnonymousClass277.TOP, f9);
            c26uA016.A1R(c125105uf);
            c26t2 = c26uA016.A00;
        }
        c26uA01.A2P(c26t2);
        Context context3 = c41681s6.A0C;
        Resources resources2 = context3.getResources();
        if (montageBucketPreview == null) {
            i = 2132027347;
            if (!montageBucketPreview.A0B) {
                i = 2132027285;
                strA01 = montageBucketPreview == null ? null : c2qs.A01(context3, fbUserSession, montageBucketPreview);
            }
        }
        String string3 = resources2.getString(i, strA01, Integer.valueOf(montageBucketPreview == null ? montageBucketPreview.A02 : 0));
        C24750yX.A0C(string3);
        c26uA01.A2L(string3);
        c26uA01.A28("android.widget.Button");
        c26uA01.A2S(EnumC49622Gn.CENTER);
        C1GE c1ge2 = C1GE.A03;
        c26uA01.A1i(c41681s6.A06(c1ge2, C22591AoA.class, "MontageItemComponent", null, -1336101728));
        c26uA01.A1a(c41681s6.A06(c1ge2, C22591AoA.class, "MontageItemComponent", null, -1351902487));
        c26uA01.A1g(c41681s6.A06(c1ge2, C22591AoA.class, "MontageItemComponent", null, 71235917));
        c26uA01.A1l(c41681s6.A06(c1ge2, C22591AoA.class, "MontageItemComponent", null, 1803022739));
        c26uA01.A1f(c41681s6.A06(c1ge2, C22591AoA.class, "MontageItemComponent", null, -1932591986));
        c26uA01.A1t(AnonymousClass277.ALL, i3);
        float f52 = i3 * 2;
        c26uA01.A0p(f2 + f52);
        c26uA01.A0a(f3 + f52);
        return c26uA01.A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C22596AoF();
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A04, false, this.A09, this.A05, Integer.valueOf(this.A02), this.A07, this.A08, this.A06, Double.valueOf(this.A00), Integer.valueOf(this.A03), Double.valueOf(this.A01)};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
