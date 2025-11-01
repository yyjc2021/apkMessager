package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.view.WindowManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;
import com.facebook.messaging.business.plugins.threadcreation.banner.ThreadCreationBanner;
import com.facebook.messaging.integrity.frx.model.AdditionalAction;
import com.facebook.messaging.integrity.frx.model.CustomButton;
import com.facebook.messaging.integrity.frx.model.FRXEvidencePrompt;
import com.facebook.messaging.integrity.frx.model.FRXReportConfirmationPrompt;
import com.facebook.messaging.integrity.frx.model.FeedbackSubmissionResult;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.orca.R;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Future;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class EWn extends C45I {

    /* renamed from: $t */
    public final int f1710$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public EWn(FbUserSession fbUserSession, C32986Fgj c32986Fgj, C4LW c4lw, int i) {
        this.f1710$t = i;
        this.A02 = c32986Fgj;
        if (8 - i != 0) {
            this.A00 = c4lw;
            this.A01 = fbUserSession;
        } else {
            this.A01 = fbUserSession;
            this.A00 = c4lw;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1048:0x0b8f  */
    /* JADX WARN: Removed duplicated region for block: B:1049:0x0b91  */
    /* JADX WARN: Removed duplicated region for block: B:1057:0x0bca  */
    /* JADX WARN: Removed duplicated region for block: B:1180:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:629:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:678:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:681:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:684:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:689:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:692:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:706:0x02cf A[PHI: r22
      0x02cf: PHI (r22v4 java.lang.String) = (r22v3 java.lang.String), (r22v16 java.lang.String) binds: [B:704:0x02cb, B:674:0x01ee] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:709:0x02d5 A[PHI: r21 r22
      0x02d5: PHI (r21v5 android.net.Uri) = (r21v4 android.net.Uri), (r21v15 android.net.Uri) binds: [B:707:0x02d1, B:677:0x0200] A[DONT_GENERATE, DONT_INLINE]
      0x02d5: PHI (r22v5 java.lang.String) = (r22v4 java.lang.String), (r22v15 java.lang.String) binds: [B:707:0x02d1, B:677:0x0200] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:712:0x02db A[PHI: r20 r21 r22
      0x02db: PHI (r20v4 java.lang.String) = (r20v3 java.lang.String), (r20v12 java.lang.String) binds: [B:710:0x02d7, B:680:0x0210] A[DONT_GENERATE, DONT_INLINE]
      0x02db: PHI (r21v6 android.net.Uri) = (r21v5 android.net.Uri), (r21v14 android.net.Uri) binds: [B:710:0x02d7, B:680:0x0210] A[DONT_GENERATE, DONT_INLINE]
      0x02db: PHI (r22v6 java.lang.String) = (r22v5 java.lang.String), (r22v14 java.lang.String) binds: [B:710:0x02d7, B:680:0x0210] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:715:0x02e1 A[PHI: r19 r20 r21 r22
      0x02e1: PHI (r19v5 java.lang.String) = (r19v4 java.lang.String), (r19v11 java.lang.String) binds: [B:713:0x02dd, B:683:0x022b] A[DONT_GENERATE, DONT_INLINE]
      0x02e1: PHI (r20v5 java.lang.String) = (r20v4 java.lang.String), (r20v11 java.lang.String) binds: [B:713:0x02dd, B:683:0x022b] A[DONT_GENERATE, DONT_INLINE]
      0x02e1: PHI (r21v7 android.net.Uri) = (r21v6 android.net.Uri), (r21v13 android.net.Uri) binds: [B:713:0x02dd, B:683:0x022b] A[DONT_GENERATE, DONT_INLINE]
      0x02e1: PHI (r22v7 java.lang.String) = (r22v6 java.lang.String), (r22v13 java.lang.String) binds: [B:713:0x02dd, B:683:0x022b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:718:0x02e7 A[PHI: r5 r19 r20 r21 r22
      0x02e7: PHI (r5v26 java.lang.String) = (r5v25 java.lang.String), (r5v30 java.lang.String) binds: [B:716:0x02e3, B:688:0x0242] A[DONT_GENERATE, DONT_INLINE]
      0x02e7: PHI (r19v6 java.lang.String) = (r19v5 java.lang.String), (r19v10 java.lang.String) binds: [B:716:0x02e3, B:688:0x0242] A[DONT_GENERATE, DONT_INLINE]
      0x02e7: PHI (r20v6 java.lang.String) = (r20v5 java.lang.String), (r20v10 java.lang.String) binds: [B:716:0x02e3, B:688:0x0242] A[DONT_GENERATE, DONT_INLINE]
      0x02e7: PHI (r21v8 android.net.Uri) = (r21v7 android.net.Uri), (r21v12 android.net.Uri) binds: [B:716:0x02e3, B:688:0x0242] A[DONT_GENERATE, DONT_INLINE]
      0x02e7: PHI (r22v8 java.lang.String) = (r22v7 java.lang.String), (r22v12 java.lang.String) binds: [B:716:0x02e3, B:688:0x0242] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:726:0x0328 A[PHI: r5 r18 r19 r20 r21 r22
      0x0328: PHI (r5v27 java.lang.String) = (r5v26 java.lang.String), (r5v29 java.lang.String), (r5v29 java.lang.String) binds: [B:719:0x02e9, B:691:0x0257, B:693:0x0265] A[DONT_GENERATE, DONT_INLINE]
      0x0328: PHI (r18v5 java.lang.String) = (r18v4 java.lang.String), (r18v7 java.lang.String), (r18v7 java.lang.String) binds: [B:719:0x02e9, B:691:0x0257, B:693:0x0265] A[DONT_GENERATE, DONT_INLINE]
      0x0328: PHI (r19v7 java.lang.String) = (r19v6 java.lang.String), (r19v9 java.lang.String), (r19v9 java.lang.String) binds: [B:719:0x02e9, B:691:0x0257, B:693:0x0265] A[DONT_GENERATE, DONT_INLINE]
      0x0328: PHI (r20v7 java.lang.String) = (r20v6 java.lang.String), (r20v9 java.lang.String), (r20v9 java.lang.String) binds: [B:719:0x02e9, B:691:0x0257, B:693:0x0265] A[DONT_GENERATE, DONT_INLINE]
      0x0328: PHI (r21v9 android.net.Uri) = (r21v8 android.net.Uri), (r21v11 android.net.Uri), (r21v11 android.net.Uri) binds: [B:719:0x02e9, B:691:0x0257, B:693:0x0265] A[DONT_GENERATE, DONT_INLINE]
      0x0328: PHI (r22v9 java.lang.String) = (r22v8 java.lang.String), (r22v11 java.lang.String), (r22v11 java.lang.String) binds: [B:719:0x02e9, B:691:0x0257, B:693:0x0265] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:734:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:756:0x03c6  */
    /* JADX WARN: Removed duplicated region for block: B:761:0x03db  */
    /* JADX WARN: Removed duplicated region for block: B:764:0x03f7  */
    /* JADX WARN: Removed duplicated region for block: B:792:0x0484  */
    /* JADX WARN: Removed duplicated region for block: B:795:0x0494  */
    /* JADX WARN: Type inference failed for: r2v2, types: [X.G8i] */
    /* JADX WARN: Type inference failed for: r4v23, types: [com.google.common.collect.ImmutableList] */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v28, types: [com.google.common.collect.ImmutableList] */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v32, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v34, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v11, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v7, types: [com.google.common.collect.ImmutableList] */
    /* JADX WARN: Type inference failed for: r7v8 */
    @Override // p000X.C45I
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void A02(Object obj) throws Resources.NotFoundException {
        Object obj2;
        Enum enumA0h;
        String strA00;
        String str;
        String strA0m;
        FRXEvidencePrompt fRXEvidencePromptA02;
        FeedbackSubmissionResult feedbackSubmissionResult;
        Object next;
        String strA0k;
        String strA0k2;
        String strA0v;
        HT4 ht4A0J;
        HT4 ht4;
        String str2;
        HT4 ht42;
        TreeJNI treeJNIA0L;
        Object obj3;
        String strA0l;
        String strA0o;
        String strA0Z;
        Uri uriA01;
        String strA0t;
        String strA11;
        String strA0r;
        String strA0t2;
        String strA0j;
        HT4 ht4A0J2;
        ?? M410of;
        HT4 ht4A0J3;
        ?? M410of2;
        ImmutableList immutableListM410of;
        ?? M410of3;
        Uri uriA012;
        String strA0m2;
        HT4 ht4A0N;
        String strA0o2;
        Uri uriA013;
        HT4 ht4A0N2;
        HT4 ht4A0J4;
        HT4 ht4A0Q;
        String strA0n;
        Uri uriA014;
        String strA0m3;
        HT4 ht4A0N3;
        String strA0o3;
        Uri uriA015;
        HT4 ht4A0N4;
        HT4 ht4A0Q2;
        String strA0n2;
        Uri uriA016;
        HT4 ht4A0J5;
        HT4 ht4A0J6;
        HT4 ht4A0J7;
        HT4 ht4A0J8;
        TreeJNI treeJNIA0L2;
        String strA0t3;
        HT4 ht4A0J9;
        HT4 ht4A0J10;
        String strA0N;
        C36171hI c36171hI;
        C476327u c476327u;
        C4G2 c4g2;
        TreeJNI treeJNIA0V;
        switch (this.f1710$t) {
            case 0:
                C1OF c1ofA0e = ECF.A0e(((G37) this.A00).A01);
                ThreadKey threadKey = (ThreadKey) this.A02;
                Intent intentA03 = AbstractC76803hP.A03();
                intentA03.setAction("com.facebook.orca.ACTION_BLUR_IMAGES_TAB_DATA_UPDATED");
                intentA03.putExtra("server_thread_key", threadKey);
                C1OF.A02(intentA03, c1ofA0e);
                return;
            case 1:
                return;
            case 2:
                HT4 ht43 = (HT4) obj;
                if (ht43 == null || ht43.A0L(1120429741, C30854Ed5.class, -439196479) == null || (treeJNIA0L = ht43.A0L(1120429741, C30854Ed5.class, -439196479)) == null || !treeJNIA0L.getBooleanValue(-82842882)) {
                    return;
                }
                ThreadCreationBanner threadCreationBanner = (ThreadCreationBanner) this.A02;
                Context context = threadCreationBanner.A00;
                String strA0u = ECH.A0u(context, 2132034130);
                User user = (User) this.A00;
                ((LC1) this.A01).A01(new C6YA(null, null, null, AbstractC47232Mef.A00(new ViewOnClickListenerC34508Gag(user, threadCreationBanner, 12), C18N.A0t(context, 2132034128)), null, null, null, null, C18O.A0f(context, user.A0a.displayName, 2132034129), strA0u, null, null, 0, false));
                return;
            case 3:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                if (abstractC1519679d != null && (obj2 = abstractC1519679d.A03) != null) {
                    ImmutableList.Builder builder = ImmutableList.builder();
                    C31637Eq0 c31637Eq0 = (C31637Eq0) obj2;
                    if (c31637Eq0.A0w() != null && c31637Eq0.A0w().A0L(-1989066690, C30857Ed8.class, 2078851000) != null) {
                        C4GG it = ImmutableList.copyOf(AbstractC53412Zr.A01(ECW.A00(this, 6), AbstractC165607oQ.A0x(C18N.A0J(c31637Eq0.A0w(), C30857Ed8.class, -1989066690, 2078851000), C30856Ed7.class, 541559544, -1577569455))).iterator();
                        while (it.hasNext()) {
                            CallToAction callToActionA00 = AbstractC121895oX.A00((C121885oW) it.next());
                            if (callToActionA00 != null) {
                                builder.add((Object) callToActionA00);
                            }
                        }
                    }
                    String strA0t4 = "";
                    String strA0k3 = (c31637Eq0.A0w() == null || c31637Eq0.A0w().A0L(-880131551, C30855Ed6.class, -1734896710) == null) ? "" : C18N.A0J(c31637Eq0.A0w(), C30855Ed6.class, -880131551, -1734896710).A0k();
                    if (c31637Eq0.A0w() != null) {
                        c31637Eq0.A0w().getBooleanValue(2057852070);
                    }
                    if (c31637Eq0.A0w() != null) {
                        C30858Ed9 c30858Ed9A0w = c31637Eq0.A0w();
                        EnumC198309Yl enumC198309Yl = EnumC198309Yl.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
                        enumA0h = c30858Ed9A0w.A0h(enumC198309Yl, -1695123733) != null ? c31637Eq0.A0w().A0h(enumC198309Yl, -1695123733) : EnumC198309Yl.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
                    }
                    if (c31637Eq0.A0w() != null) {
                        c31637Eq0.A0w().A0M(-1526263371, C31670EqX.class, 1084458792);
                        if (((C31670EqX) AbstractC165607oQ.A0H(c31637Eq0.A0w(), C31670EqX.class, -1526263371, 1084458792)).A0w() != null) {
                            C183288jr c183288jrA00 = AbstractC33461Fq0.A00(((C31670EqX) AbstractC165607oQ.A0H(c31637Eq0.A0w(), C31670EqX.class, -1526263371, 1084458792)).A0w());
                            Context context2 = (Context) this.A02;
                            C24750yX.A0G(context2, 0);
                            strA00 = c183288jrA00 == null ? EMO.A00(context2, C0RG.A00, false) : EMO.A00(context2, c183288jrA00.A00, c183288jrA00.A01);
                        } else {
                            strA00 = "";
                        }
                    }
                    if (c31637Eq0.A0w() != null && c31637Eq0.A0w().A0t(715682469) != null) {
                        strA0t4 = c31637Eq0.A0w().A0t(715682469);
                    }
                    C33710FuK c33710FuK = (C33710FuK) this.A01;
                    ImmutableList immutableListBuild = builder.build();
                    AbstractC93764aE.A13(strA0k3, strA00, strA0t4);
                    C18O.A1N(enumA0h, 4, immutableListBuild);
                    ?? r2 = c33710FuK.A00.A05;
                    C32697FYd c32697FYd = new C32697FYd();
                    c32697FYd.A01 = strA0k3;
                    c32697FYd.A02 = strA00;
                    c32697FYd.A03 = strA0t4;
                    c32697FYd.A00 = immutableListBuild;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    r2.A00(c32697FYd, null);
                    return;
                }
                C18N.A0I(((GJ0) this.A00).A02).DBI("ThreadSettingsPageInfoLoader", "Messenger Platform thread setting return error");
                return;
            case 4:
                AbstractC1519679d abstractC1519679d2 = (AbstractC1519679d) obj;
                if (abstractC1519679d2 != null && (obj3 = abstractC1519679d2.A03) != null) {
                    HT4 ht44 = (HT4) obj3;
                    if (ht44.A0U(C30835Ecm.class, 1662461553) != null) {
                        G05 g05 = (G05) ((GJ0) this.A00).A03.get();
                        HT4 ht4A0P = ECF.A0P(ht44, C30835Ecm.class, 1662461553);
                        if (ht4A0P != null) {
                            Boolean bool = false;
                            HT4 ht45 = bool.equals(ht4A0P.getBooleanVariable("include_infos")) ? null : (HT4) ht4A0P.A0K(-1554384986, C30824Ecb.class, 1782006037);
                            AnonymousClass154 anonymousClass154 = new AnonymousClass154();
                            if (ht45 == null || !ht45.hasFieldValue(1932333101)) {
                                strA0l = null;
                            } else {
                                long timeValue = ht45.getTimeValue(1932333101);
                                strA0l = (new Date().getTime() / 1000) - timeValue < 63072000 ? null : AbstractC93744aC.A0l(g05.A00.getResources(), AbstractC22357AkI.A12(((C56862gg) C273418w.A0D(g05.A01)).A01(), timeValue * 1000), 2132034400);
                            }
                            TreeJNI treeJNIA0L3 = ht4A0P.A0L(1270658872, C30830Ech.class, 1699461475);
                            if (treeJNIA0L3 == null) {
                                strA0o = null;
                            } else if (treeJNIA0L3.getDoubleValue(111972721) < 4.0d || treeJNIA0L3.getIntValue(256458258) < 10) {
                                strA0o = null;
                            } else {
                                StringBuilder sbA0k = AnonymousClass001.A0k();
                                sbA0k.append(treeJNIA0L3.getDoubleValue(111972721));
                                sbA0k.append('/');
                                sbA0k.append(treeJNIA0L3.getIntValue(109250890));
                                sbA0k.append(" (");
                                sbA0k.append(treeJNIA0L3.getIntValue(256458258));
                                strA0o = C18P.A0o(sbA0k);
                            }
                            if (ht45 == null || (ht4A0J10 = C18N.A0J(ht45, C30823Eca.class, -894778289, -979278796)) == null) {
                                strA0Z = null;
                                if (ht45 == null) {
                                    uriA01 = null;
                                    if (ht45 != null) {
                                        ht4A0J9 = C18N.A0J(ht45, C30816EcT.class, -1147692044, 1183162628);
                                        if (ht4A0J9 == null) {
                                            strA0t = ht4A0J9.A0t(21980740);
                                        } else {
                                            strA0t = null;
                                            if (ht45 == null) {
                                                strA11 = null;
                                                if (ht45 != null) {
                                                    treeJNIA0L2 = ht45.A0L(-1225351224, C30821EcY.class, 414476026);
                                                    if (treeJNIA0L2 != null) {
                                                        int iA01 = AbstractC22354AkF.A01(treeJNIA0L2);
                                                        strA0r = iA01 < 100 ? null : AbstractC22360AkL.A0r(g05.A00.getResources(), iA01, R.plurals._name_removed__res_0x7f120112);
                                                    } else {
                                                        strA0r = null;
                                                        if (ht45 == null) {
                                                            strA0t2 = null;
                                                            if (ht45 != null) {
                                                                ht4A0J6 = C18N.A0J(ht45, C30820EcX.class, 2003997606, 657658670);
                                                                if (ht4A0J6 != null || (ht4A0J7 = C18N.A0J(ht4A0J6, C30819EcW.class, -1147692044, 1489110161)) == null) {
                                                                    strA0j = null;
                                                                } else {
                                                                    List listA1H = AbstractC16250gj.A1H(ht4A0J7.A0t(1791059701), ht4A0J7.A0t(1791059702), ht4A0J7.A0t(3053931), ht4A0J7.A0t(109757585), ht4A0J7.A0t(957831062), ht4A0J7.A0t(-2053263135));
                                                                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                                                                    for (Object obj4 : listA1H) {
                                                                        String str3 = (String) obj4;
                                                                        if (str3 != null && str3.length() != 0) {
                                                                            arrayListA0t.add(obj4);
                                                                        }
                                                                    }
                                                                    strA0j = C18O.A0j(" ", arrayListA0t, null);
                                                                }
                                                            }
                                                        }
                                                    }
                                                    ht4A0J8 = C18N.A0J(ht45, C30818EcV.class, -1697892844, 659367457);
                                                    if (ht4A0J8 != null) {
                                                        strA0t2 = ht4A0J8.A0t(-221485122);
                                                    }
                                                    ht4A0J6 = C18N.A0J(ht45, C30820EcX.class, 2003997606, 657658670);
                                                    if (ht4A0J6 != null) {
                                                        strA0j = null;
                                                    }
                                                }
                                            }
                                        }
                                        strA0t3 = ht45.A0t(-1607507324);
                                        if (strA0t3 == null) {
                                            strA11 = AbstractC22359AkK.A11(g05.A00.getResources(), strA0t3, 2132034451);
                                        }
                                        treeJNIA0L2 = ht45.A0L(-1225351224, C30821EcY.class, 414476026);
                                        if (treeJNIA0L2 != null) {
                                        }
                                        ht4A0J8 = C18N.A0J(ht45, C30818EcV.class, -1697892844, 659367457);
                                        if (ht4A0J8 != null) {
                                        }
                                        ht4A0J6 = C18N.A0J(ht45, C30820EcX.class, 2003997606, 657658670);
                                        if (ht4A0J6 != null) {
                                        }
                                    }
                                }
                                String strA0t5 = (ht45 != null || (ht4A0J5 = C18N.A0J(ht45, C30820EcX.class, 2003997606, 657658670)) == null) ? null : ht4A0J5.A0t(96619420);
                                ht4A0J2 = C18N.A0J(ht4A0P, C30834Ecl.class, -1127287935, 527575514);
                                if (ht4A0J2 == null) {
                                    ImmutableList immutableListA0q = AbstractC22354AkF.A0q(ht4A0J2, C30833Eck.class, 507627523);
                                    ArrayList arrayListA1S = AnonymousClass177.A1S(immutableListA0q);
                                    Iterator it2 = immutableListA0q.iterator();
                                    while (it2.hasNext()) {
                                        HT4 ht4A0V = AbstractC93734aB.A0V(it2);
                                        HT4 ht4A0N5 = AbstractC22353AkE.A0N(ht4A0V, C30832Ecj.class, -387046114);
                                        if (ht4A0N5 == null || (strA0m3 = ht4A0N5.A0m()) == null || (ht4A0N3 = AbstractC22353AkE.A0N(ht4A0V, C30832Ecj.class, -387046114)) == null || (strA0o3 = ht4A0N3.A0o()) == null || (uriA015 = C0C4.A01(anonymousClass154, strA0o3)) == null || (ht4A0N4 = AbstractC22353AkE.A0N(ht4A0V, C30832Ecj.class, -387046114)) == null || (ht4A0Q2 = ECF.A0Q(ht4A0N4, C30831Eci.class, 1048968645)) == null || (strA0n2 = ht4A0Q2.A0n()) == null || (uriA016 = C0C4.A01(anonymousClass154, strA0n2)) == null) {
                                            return;
                                        }
                                        C32684FWa c32684FWa = new C32684FWa();
                                        c32684FWa.A02 = strA0m3;
                                        c32684FWa.A01 = uriA015;
                                        c32684FWa.A00 = uriA016;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        arrayListA1S.add(c32684FWa);
                                    }
                                    M410of = AnonymousClass001.A0t();
                                    Iterator it3 = arrayListA1S.iterator();
                                    while (it3.hasNext()) {
                                        ECI.A1V(M410of, it3);
                                    }
                                } else {
                                    M410of = ImmutableList.m410of();
                                }
                                ImmutableList immutableListA02 = C1C4.A02(AbstractC93734aB.A0x(), (Iterable) M410of);
                                ht4A0J3 = C18N.A0J(ht4A0P, C30829Ecg.class, -2081656194, -1267093193);
                                if (ht4A0J3 == null) {
                                    ImmutableList immutableListA0q2 = AbstractC22354AkF.A0q(ht4A0J3, C30828Ecf.class, -2076823649);
                                    ArrayList arrayListA1S2 = AnonymousClass177.A1S(immutableListA0q2);
                                    Iterator it4 = immutableListA0q2.iterator();
                                    while (it4.hasNext()) {
                                        HT4 ht4A0V2 = AbstractC93734aB.A0V(it4);
                                        HT4 ht4A0N6 = AbstractC22353AkE.A0N(ht4A0V2, C30827Ece.class, -1745111831);
                                        if (ht4A0N6 == null || (strA0m2 = ht4A0N6.A0m()) == null || (ht4A0N = AbstractC22353AkE.A0N(ht4A0V2, C30827Ece.class, -1745111831)) == null || (strA0o2 = ht4A0N.A0o()) == null || (uriA013 = C0C4.A01(anonymousClass154, strA0o2)) == null || (ht4A0N2 = AbstractC22353AkE.A0N(ht4A0V2, C30827Ece.class, -1745111831)) == null || (ht4A0J4 = C18N.A0J(ht4A0N2, C30826Ecd.class, -1033593542, -245605671)) == null || (ht4A0Q = ECF.A0Q(ht4A0J4, C30825Ecc.class, 1760010079)) == null || (strA0n = ht4A0Q.A0n()) == null || (uriA014 = C0C4.A01(anonymousClass154, strA0n)) == null) {
                                            return;
                                        }
                                        C32685FWb c32685FWb = new C32685FWb();
                                        c32685FWb.A02 = strA0m2;
                                        c32685FWb.A01 = uriA013;
                                        c32685FWb.A00 = uriA014;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        arrayListA1S2.add(c32685FWb);
                                    }
                                    M410of2 = AnonymousClass001.A0t();
                                    Iterator it5 = arrayListA1S2.iterator();
                                    while (it5.hasNext()) {
                                        ECI.A1V(M410of2, it5);
                                    }
                                } else {
                                    M410of2 = ImmutableList.m410of();
                                }
                                ImmutableList immutableListA022 = C1C4.A02(AbstractC93734aB.A0x(), (Iterable) M410of2);
                                if (ht45 == null) {
                                    immutableListM410of = ht45.A0e(EnumC32501FMt.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1309135832);
                                    C24750yX.A0C(immutableListM410of);
                                    HT4 ht4A0J11 = C18N.A0J(ht45, C30818EcV.class, -1697892844, 659367457);
                                    if (ht4A0J11 != null) {
                                        ImmutableList immutableListA0x = AbstractC165607oQ.A0x(ht4A0J11, C30817EcU.class, 872773068, -1713488903);
                                        ArrayList arrayListA1S3 = AnonymousClass177.A1S(immutableListA0x);
                                        Iterator it6 = immutableListA0x.iterator();
                                        while (it6.hasNext()) {
                                            String strA0t6 = AbstractC93734aB.A0V(it6).A0t(715085080);
                                            if (strA0t6 == null || (uriA012 = C0C4.A01(anonymousClass154, strA0t6)) == null) {
                                                return;
                                            }
                                            FSR fsr = new FSR();
                                            fsr.A00 = uriA012;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            arrayListA1S3.add(fsr);
                                        }
                                        M410of3 = AnonymousClass001.A0t();
                                        Iterator it7 = arrayListA1S3.iterator();
                                        while (it7.hasNext()) {
                                            ECI.A1V(M410of3, it7);
                                        }
                                    }
                                    ImmutableList immutableListA023 = C1C4.A02(AbstractC93734aB.A0x(), (Iterable) M410of3);
                                    C24750yX.A0F(immutableListA02);
                                    C24750yX.A0F(immutableListA022);
                                    C24750yX.A0F(immutableListM410of);
                                    C24750yX.A0F(immutableListA023);
                                    AbstractC165617oR.A1V(immutableListA02, 10, immutableListA022);
                                    C24750yX.A0G(immutableListA023, 14);
                                    C32825Fcs c32825Fcs = new C32825Fcs();
                                    c32825Fcs.A0D = strA0l;
                                    c32825Fcs.A0C = strA0o;
                                    c32825Fcs.A0B = strA11;
                                    c32825Fcs.A08 = strA0t;
                                    c32825Fcs.A09 = strA0Z;
                                    c32825Fcs.A00 = uriA01;
                                    c32825Fcs.A0A = strA0r;
                                    c32825Fcs.A05 = strA0j;
                                    c32825Fcs.A06 = strA0t5;
                                    c32825Fcs.A03 = immutableListA02;
                                    c32825Fcs.A04 = immutableListA022;
                                    c32825Fcs.A02 = immutableListM410of;
                                    c32825Fcs.A07 = strA0t2;
                                    c32825Fcs.A01 = immutableListA023;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    ((C33710FuK) this.A01).A00.A05.A00(c32825Fcs, null);
                                    return;
                                }
                                immutableListM410of = ImmutableList.m410of();
                                M410of3 = ImmutableList.m410of();
                                ImmutableList immutableListA0232 = C1C4.A02(AbstractC93734aB.A0x(), (Iterable) M410of3);
                                C24750yX.A0F(immutableListA02);
                                C24750yX.A0F(immutableListA022);
                                C24750yX.A0F(immutableListM410of);
                                C24750yX.A0F(immutableListA0232);
                                AbstractC165617oR.A1V(immutableListA02, 10, immutableListA022);
                                C24750yX.A0G(immutableListA0232, 14);
                                C32825Fcs c32825Fcs2 = new C32825Fcs();
                                c32825Fcs2.A0D = strA0l;
                                c32825Fcs2.A0C = strA0o;
                                c32825Fcs2.A0B = strA11;
                                c32825Fcs2.A08 = strA0t;
                                c32825Fcs2.A09 = strA0Z;
                                c32825Fcs2.A00 = uriA01;
                                c32825Fcs2.A0A = strA0r;
                                c32825Fcs2.A05 = strA0j;
                                c32825Fcs2.A06 = strA0t5;
                                c32825Fcs2.A03 = immutableListA02;
                                c32825Fcs2.A04 = immutableListA022;
                                c32825Fcs2.A02 = immutableListM410of;
                                c32825Fcs2.A07 = strA0t2;
                                c32825Fcs2.A01 = immutableListA0232;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                ((C33710FuK) this.A01).A00.A05.A00(c32825Fcs2, null);
                                return;
                            }
                            HT4 ht4A0J12 = C18N.A0J(ht45, C30822EcZ.class, -235258472, -1913942147);
                            if (ht4A0J12 == null || (strA0N = AbstractC10760Rg.A0N(ht4A0J12.A0k(), ' ')) == null) {
                                strA0N = "";
                            }
                            strA0Z = AbstractC10760Rg.A0Z(ht4A0J10.A0k(), strA0N);
                            String str4 = (String) AbstractC12100Xa.A0V(AbstractC93764aE.A0R(ht45, -700304584));
                            if (str4 != null) {
                                uriA01 = C0C4.A01(anonymousClass154, str4);
                            }
                            ht4A0J9 = C18N.A0J(ht45, C30816EcT.class, -1147692044, 1183162628);
                            if (ht4A0J9 == null) {
                            }
                            strA0t3 = ht45.A0t(-1607507324);
                            if (strA0t3 == null) {
                            }
                            treeJNIA0L2 = ht45.A0L(-1225351224, C30821EcY.class, 414476026);
                            if (treeJNIA0L2 != null) {
                            }
                            ht4A0J8 = C18N.A0J(ht45, C30818EcV.class, -1697892844, 659367457);
                            if (ht4A0J8 != null) {
                            }
                            ht4A0J6 = C18N.A0J(ht45, C30820EcX.class, 2003997606, 657658670);
                            if (ht4A0J6 != null) {
                            }
                            if (ht45 != null) {
                            }
                            ht4A0J2 = C18N.A0J(ht4A0P, C30834Ecl.class, -1127287935, 527575514);
                            if (ht4A0J2 == null) {
                            }
                            ImmutableList immutableListA024 = C1C4.A02(AbstractC93734aB.A0x(), (Iterable) M410of);
                            ht4A0J3 = C18N.A0J(ht4A0P, C30829Ecg.class, -2081656194, -1267093193);
                            if (ht4A0J3 == null) {
                            }
                            ImmutableList immutableListA0222 = C1C4.A02(AbstractC93734aB.A0x(), (Iterable) M410of2);
                            if (ht45 == null) {
                            }
                            M410of3 = ImmutableList.m410of();
                            ImmutableList immutableListA02322 = C1C4.A02(AbstractC93734aB.A0x(), (Iterable) M410of3);
                            C24750yX.A0F(immutableListA024);
                            C24750yX.A0F(immutableListA0222);
                            C24750yX.A0F(immutableListM410of);
                            C24750yX.A0F(immutableListA02322);
                            AbstractC165617oR.A1V(immutableListA024, 10, immutableListA0222);
                            C24750yX.A0G(immutableListA02322, 14);
                            C32825Fcs c32825Fcs22 = new C32825Fcs();
                            c32825Fcs22.A0D = strA0l;
                            c32825Fcs22.A0C = strA0o;
                            c32825Fcs22.A0B = strA11;
                            c32825Fcs22.A08 = strA0t;
                            c32825Fcs22.A09 = strA0Z;
                            c32825Fcs22.A00 = uriA01;
                            c32825Fcs22.A0A = strA0r;
                            c32825Fcs22.A05 = strA0j;
                            c32825Fcs22.A06 = strA0t5;
                            c32825Fcs22.A03 = immutableListA024;
                            c32825Fcs22.A04 = immutableListA0222;
                            c32825Fcs22.A02 = immutableListM410of;
                            c32825Fcs22.A07 = strA0t2;
                            c32825Fcs22.A01 = immutableListA02322;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            ((C33710FuK) this.A01).A00.A05.A00(c32825Fcs22, null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                C18N.A0I(((GJ0) this.A00).A02).DBI("ThreadSettingsPageInfoLoader", "Messenger Platform thread setting return error");
                return;
            case 5:
                C36171hI c36171hI2 = (C36171hI) obj;
                C24750yX.A0G(c36171hI2, 0);
                ImmutableList immutableList = c36171hI2.A00;
                if (immutableList.isEmpty()) {
                    return;
                }
                FWf fWf = (FWf) this.A02;
                FbUserSession fbUserSession = (FbUserSession) this.A00;
                C273418w.A0G((C273418w) this.A01);
                ((C81053pb) AbstractC93744aC.A0f(fWf.A01, 65657)).A01(fbUserSession, EnumC476227t.A04, ((MontageBucketPreview) immutableList.get(0)).A03.A00);
                return;
            case 6:
                C34820Gfu.A01(this.A01);
                C4GG it8 = ((ImmutableCollection) this.A02).iterator();
                while (it8.hasNext()) {
                    ((EWI) this.A00).A0X.add(C18N.A0a(AnonymousClass001.A0h(it8)));
                }
                EWI.A07((EWI) this.A00);
                return;
            case 7:
                AbstractC1519679d abstractC1519679d3 = (AbstractC1519679d) obj;
                HT4 ht4A0J13 = (abstractC1519679d3 == null || (ht4 = (HT4) abstractC1519679d3.A03) == null) ? null : C18N.A0J(ht4, C58462jc.class, 1646153374, 520133772);
                if (ht4A0J13 == null) {
                    str = "no response from server upon feedback submission";
                } else {
                    HT4 ht4A0J14 = C18N.A0J(ht4A0J13, C58462jc.class, 947624312, -880149292);
                    if (ht4A0J14 == null || (strA0m = ht4A0J14.A0m()) == null) {
                        str = "no rapid reporting prompt from server upon feedback submission";
                    } else {
                        HT4 ht4A0J15 = C18N.A0J(ht4A0J13, C58462jc.class, 844338350, 14789492);
                        if (ht4A0J15 == null) {
                            str = "no confirmation, title or subtitle from server upon feedback submission";
                        } else {
                            HT4 ht4A0N7 = ECF.A0N(ht4A0J15, C58462jc.class, 1737163246);
                            HT4 ht4A0J16 = C18N.A0J(ht4A0J15, C58462jc.class, -2060497896, -1707867497);
                            HT4 ht4A0J17 = C18N.A0J(ht4A0J15, C58462jc.class, -627848285, 1680589666);
                            HT4 ht4A0J18 = C18N.A0J(ht4A0J15, C58462jc.class, 1006491572, -1557605681);
                            ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                            C4GG c4ggA0l = ECI.A0l(ht4A0J15, C58462jc.class, 373310922, -686348469);
                            while (c4ggA0l.hasNext()) {
                                HT4 ht4A0V3 = AbstractC93734aB.A0V(c4ggA0l);
                                AbstractC93754aD.A1J(ht4A0V3);
                                FLF flfA01 = AbstractC34387GLg.A01((SXZ) ht4A0V3.A0h(SXZ.A0N, -501377101));
                                if (flfA01 != FLF.A0M) {
                                    String strA0i = ECJ.A0i(ht4A0V3, C58462jc.class, 1172697626);
                                    String strA0q = AbstractC22361AkM.A0q(ht4A0V3, C58462jc.class, -2060497896, -1345172701);
                                    String strA0q2 = AbstractC22361AkM.A0q(ht4A0V3, C58462jc.class, 1232361316, -1323033347);
                                    String strA0q3 = AbstractC22361AkM.A0q(ht4A0V3, C58462jc.class, -294884468, -1697601926);
                                    if (strA0i == null || strA0q2 == null) {
                                        C18960nH.A0G("FRXModelTransformer", "title and completedTitle from submit feedback response cannot be null");
                                    } else {
                                        GL8 gl8 = new GL8();
                                        gl8.A05 = strA0i;
                                        gl8.A04 = strA0q;
                                        gl8.A03 = strA0q2;
                                        gl8.A02 = strA0q3;
                                        gl8.A09 = !ht4A0V3.getBooleanValue(-287239388);
                                        gl8.A01(flfA01);
                                        gl8.A00(AbstractC34387GLg.A00(flfA01));
                                        gl8.A06 = ht4A0V3.A0o();
                                        builderA0x.add((Object) new AdditionalAction(gl8));
                                    }
                                }
                            }
                            ImmutableList.Builder builderA0x2 = AbstractC93734aB.A0x();
                            C4GG c4ggA0l2 = ECI.A0l(ht4A0J14, C58462jc.class, 1538702279, -1779080935);
                            FRXReportConfirmationPrompt fRXReportConfirmationPrompt = null;
                            while (true) {
                                if (!c4ggA0l2.hasNext()) {
                                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                                    C4GG c4ggA0l3 = ECI.A0l(ht4A0J15, C58462jc.class, 241352577, -24224468);
                                    while (c4ggA0l3.hasNext()) {
                                        HT4 ht4A0V4 = AbstractC93734aB.A0V(c4ggA0l3);
                                        HT4 ht4A0J19 = C18N.A0J(ht4A0V4, C58462jc.class, 102727412, -121214713);
                                        String strA0n3 = ht4A0V4.A0n();
                                        if (ht4A0J19 != null && strA0n3 != null) {
                                            String strA0k4 = ht4A0J19.A0k();
                                            if (strA0k4 == null) {
                                                strA0k4 = "";
                                            }
                                            CustomButton customButton = new CustomButton();
                                            C2N6.A07(strA0k4, "label");
                                            customButton.A00 = strA0k4;
                                            customButton.A01 = strA0n3;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            arrayListA0t2.add(customButton);
                                        }
                                    }
                                    ImmutableList.m410of();
                                    ImmutableList.m410of();
                                    C2N6.A07(strA0m, "promptTokenId");
                                    String strA0k5 = ht4A0N7 != null ? ht4A0N7.A0k() : null;
                                    String strA0k6 = ht4A0J16 != null ? ht4A0J16.A0k() : null;
                                    String strA0k7 = ht4A0J18 != null ? ht4A0J18.A0k() : null;
                                    String strA0k8 = ht4A0J17 != null ? ht4A0J17.A0k() : null;
                                    HT4 ht4A0J20 = C18N.A0J(ht4A0J13, C58462jc.class, -737265588, -1239538055);
                                    if (ht4A0J20 == null) {
                                        fRXEvidencePromptA02 = null;
                                    } else {
                                        String strA0i2 = ECJ.A0i(ht4A0J20, C58462jc.class, -1537210919);
                                        HT4 ht4A0J21 = C18N.A0J(ht4A0J20, C58462jc.class, -42298471, -1954765734);
                                        String strA0k9 = ht4A0J21 != null ? ht4A0J21.A0k() : null;
                                        String strA0v2 = ht4A0J20.A0v(GraphQLStringDefUtil.A00(), "GraphQLFRXEvidenceType", 1822820386);
                                        ImmutableList immutableListA0d = ht4A0J20.A0d(GraphQLStringDefUtil.A00(), "GraphQLFRXPersonSelectrEvidenceSourceType", 1330992883);
                                        if (immutableListA0d == null) {
                                            immutableListA0d = ImmutableList.m410of();
                                        }
                                        C24750yX.A0F(immutableListA0d);
                                        fRXEvidencePromptA02 = AbstractC34387GLg.A02(immutableListA0d, strA0i2, strA0k9, strA0v2);
                                    }
                                    ImmutableList immutableListBuild2 = builderA0x.build();
                                    C2N6.A07(immutableListBuild2, "additionalActions");
                                    ImmutableList immutableListBuild3 = builderA0x2.build();
                                    ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) arrayListA0t2);
                                    C2N6.A07(immutableListCopyOf, "customButtons");
                                    feedbackSubmissionResult = new FeedbackSubmissionResult(fRXEvidencePromptA02, fRXReportConfirmationPrompt, immutableListBuild2, immutableListCopyOf, immutableListBuild3, strA0k8, strA0m, null, strA0k6, strA0k7, strA0k5);
                                    GRW grw = (GRW) this.A01;
                                    if (grw != null) {
                                        synchronized (grw) {
                                            if (GRW.A02(grw)) {
                                                GRW.A00(grw, C0RG.A0N);
                                            }
                                        }
                                    }
                                    ((C4LW) this.A00).onSuccess(feedbackSubmissionResult);
                                    return;
                                }
                                C58462jc c58462jcA0S = ECF.A0S(c4ggA0l2);
                                String typeName = c58462jcA0S.getTypeName();
                                String str5 = typeName != null ? typeName : "";
                                Iterator it9 = FLR.A00.iterator();
                                while (true) {
                                    if (it9.hasNext()) {
                                        next = it9.next();
                                        String str6 = ((FLR) next).type;
                                        if (str6 == null || !str6.equalsIgnoreCase(str5)) {
                                        }
                                    } else {
                                        next = null;
                                    }
                                }
                                FLR flr = (FLR) next;
                                if (flr != null) {
                                    int iOrdinal = flr.ordinal();
                                    HT4 ht4A0N8 = ECF.A0N(c58462jcA0S, C58462jc.class, 1130504660);
                                    if (iOrdinal == 1) {
                                        if (ht4A0N8 == null || (strA0k = ht4A0N8.A0k()) == null) {
                                            strA0k = "";
                                        }
                                        HT4 ht4A0J22 = C18N.A0J(c58462jcA0S, C58462jc.class, -2060497896, 685001037);
                                        if (ht4A0J22 == null || (strA0k2 = ht4A0J22.A0k()) == null) {
                                            strA0k2 = "";
                                        }
                                        C4GG c4ggA0e = C18N.A0e(c58462jcA0S.A1K(241352577, 1417342053));
                                        String strA0k10 = "";
                                        String strA0k11 = strA0k10;
                                        while (c4ggA0e.hasNext()) {
                                            HT4 ht4A0V5 = AbstractC93734aB.A0V(c4ggA0e);
                                            if (ht4A0V5 != null && (strA0v = ht4A0V5.A0v(GraphQLStringDefUtil.A00(), AbstractC93724aA.A00(24), -1759391705)) != null && (ht4A0J = C18N.A0J(ht4A0V5, C58462jc.class, 102727412, 528303020)) != null) {
                                                int iHashCode = strA0v.hashCode();
                                                if (iHashCode != 403216866) {
                                                    if (iHashCode == 1968996692 && strA0v.equals("SECONDARY") && (strA0k11 = ht4A0J.A0k()) == null) {
                                                        strA0k11 = "";
                                                    }
                                                } else if (strA0v.equals("PRIMARY") && (strA0k10 = ht4A0J.A0k()) == null) {
                                                    strA0k10 = "";
                                                }
                                            }
                                        }
                                        fRXReportConfirmationPrompt = new FRXReportConfirmationPrompt();
                                        fRXReportConfirmationPrompt.A00 = strA0k2;
                                        fRXReportConfirmationPrompt.A01 = strA0k10;
                                        fRXReportConfirmationPrompt.A02 = strA0k11;
                                        ECF.A1Y(strA0k);
                                        fRXReportConfirmationPrompt.A03 = strA0k;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    } else {
                                        ECJ.A1B(builderA0x2, ht4A0N8 != null ? ht4A0N8.A0k() : null, AbstractC22361AkM.A0q(c58462jcA0S, C58462jc.class, -2060497896, 685001037));
                                    }
                                }
                            }
                        }
                    }
                }
                C18960nH.A0G("FeedbackReportMutator", str);
                A03(ECF.A1I("Invalid feedback tags response from server"));
                return;
            case 8:
                AbstractC1519679d abstractC1519679d4 = (AbstractC1519679d) obj;
                HT4 ht4A0J23 = (abstractC1519679d4 == null || (ht42 = (HT4) abstractC1519679d4.A03) == null) ? null : C18N.A0J(ht42, C58462jc.class, 986609423, 1364633177);
                if (ht4A0J23 == null) {
                    str2 = "no response from server upon report submission";
                } else {
                    C58462jc c58462jcA0K = C18N.A0K(ht4A0J23, 844338350, 920257795);
                    if (c58462jcA0K != null) {
                        HT4 ht4A0J24 = C18N.A0J(ht4A0J23, C58462jc.class, 947624312, -1536068807);
                        HT4 ht4A0N9 = ECF.A0N(c58462jcA0K, C58462jc.class, -366856391);
                        HT4 ht4A0J25 = C18N.A0J(c58462jcA0K, C58462jc.class, -2060497896, 41606411);
                        HT4 ht4A0J26 = C18N.A0J(c58462jcA0K, C58462jc.class, 1006491572, 489699868);
                        HT4 ht4A0J27 = C18N.A0J(c58462jcA0K, C58462jc.class, -627848285, -822897854);
                        ImmutableList.Builder builderA0x3 = AbstractC93734aB.A0x();
                        C4GG c4ggA0e2 = C18N.A0e(c58462jcA0K.A1K(373310922, 390409158));
                        while (c4ggA0e2.hasNext()) {
                            HT4 ht4A0V6 = AbstractC93734aB.A0V(c4ggA0e2);
                            AbstractC22357AkI.A1P(ht4A0V6);
                            FLF flfA012 = AbstractC34387GLg.A01((SXZ) ht4A0V6.A0h(SXZ.A0N, -501377101));
                            if (flfA012 != FLF.A0M) {
                                String strA0i3 = ECJ.A0i(ht4A0V6, C58462jc.class, 466871807);
                                String strA0q4 = AbstractC22361AkM.A0q(ht4A0V6, C58462jc.class, -2060497896, 1481536557);
                                String strA0q5 = AbstractC22361AkM.A0q(ht4A0V6, C58462jc.class, 1232361316, 1663855257);
                                String strA0q6 = AbstractC22361AkM.A0q(ht4A0V6, C58462jc.class, -294884468, -630599095);
                                if (strA0i3 == null || strA0q5 == null) {
                                    C18960nH.A0G("FRXModelTransformer", "title and completedTitle from submit report response cannot be null");
                                } else {
                                    GL8 gl82 = new GL8();
                                    gl82.A05 = strA0i3;
                                    gl82.A04 = strA0q4;
                                    gl82.A03 = strA0q5;
                                    gl82.A09 = !ht4A0V6.getBooleanValue(-287239388);
                                    gl82.A02 = strA0q6;
                                    gl82.A01(flfA012);
                                    gl82.A00(AbstractC34387GLg.A00(flfA012));
                                    builderA0x3.add((Object) new AdditionalAction(gl82));
                                }
                            }
                        }
                        ImmutableList.Builder builderA0x4 = AbstractC93734aB.A0x();
                        if (ht4A0J24 != null && ht4A0J24.A0m() != null) {
                            C4GG c4ggA0l4 = ECI.A0l(ht4A0J24, C58462jc.class, 1538702279, -1957930923);
                            while (c4ggA0l4.hasNext()) {
                                HT4 ht4A0V7 = AbstractC93734aB.A0V(c4ggA0l4);
                                String typeName2 = ht4A0V7.getTypeName();
                                if (typeName2 == null) {
                                    typeName2 = "";
                                }
                                Iterator it10 = FLR.A00.iterator();
                                while (true) {
                                    if (it10.hasNext()) {
                                        Object next2 = it10.next();
                                        String str7 = ((FLR) next2).type;
                                        if (str7 != null && str7.equalsIgnoreCase(typeName2)) {
                                            if (next2 != null) {
                                                ECJ.A1B(builderA0x4, ECJ.A0i(ht4A0V7, C58462jc.class, -195816877), AbstractC22361AkM.A0q(ht4A0V7, C58462jc.class, -2060497896, -2140043424));
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        ImmutableList.m410of();
                        ImmutableList immutableListM410of2 = ImmutableList.m410of();
                        String strA0k12 = ht4A0N9 != null ? ht4A0N9.A0k() : null;
                        String strA0k13 = ht4A0J25 != null ? ht4A0J25.A0k() : null;
                        String strA0k14 = ht4A0J26 != null ? ht4A0J26.A0k() : null;
                        String strA0k15 = ht4A0J27 != null ? ht4A0J27.A0k() : null;
                        ImmutableList immutableListBuild4 = builderA0x3.build();
                        C2N6.A07(immutableListBuild4, "additionalActions");
                        feedbackSubmissionResult = new FeedbackSubmissionResult(null, null, immutableListBuild4, immutableListM410of2, builderA0x4.build(), strA0k15, "", c58462jcA0K.A0t(840659559), strA0k13, strA0k14, strA0k12);
                        ((C4LW) this.A00).onSuccess(feedbackSubmissionResult);
                        return;
                    }
                    str2 = "no confirmation or title from server upon feedback submission";
                }
                C18960nH.A0G("FeedbackReportMutator", str2);
                A03(ECF.A1I("Submit report has invalid server response."));
                return;
            case 9:
                C99824lL c99824lL = (C99824lL) obj;
                if (c99824lL != null) {
                    C32986Fgj c32986Fgj = (C32986Fgj) this.A02;
                    C4LW c4lw = (C4LW) this.A00;
                    FbUserSession fbUserSession2 = (FbUserSession) this.A01;
                    C5LB c5lbA0d = ECH.A0d(c32986Fgj.A06);
                    EnumC32437FKe enumC32437FKe = EnumC32437FKe.A04;
                    C273418w.A0G(c32986Fgj.A03);
                    c5lbA0d.A04(new EWn(fbUserSession2, c32986Fgj, c4lw, 8), AbstractC22359AkK.A0t(fbUserSession2, c99824lL), enumC32437FKe);
                    return;
                }
                return;
            case 10:
                c36171hI = (C36171hI) obj;
                if (c36171hI != null) {
                    GmO gmO = (GmO) this.A02;
                    C34657GdA c34657GdA = (C34657GdA) C273418w.A0D(gmO.A05);
                    FbUserSession fbUserSession3 = (FbUserSession) this.A00;
                    c476327u = (C476327u) this.A01;
                    c34657GdA.A00(fbUserSession3, c476327u, c36171hI.A00);
                    C4G2 c4g22 = gmO.A01;
                    if (c4g22 != null) {
                        c4g22.CHR(c476327u, c36171hI);
                    }
                    c4g2 = gmO.A01;
                    if (c4g2 == null) {
                        c4g2.CCl(c476327u, c36171hI);
                        return;
                    }
                    return;
                }
                return;
            case 11:
                c36171hI = (C36171hI) obj;
                if (c36171hI == null) {
                    return;
                }
                GmN gmN = (GmN) this.A02;
                C34657GdA c34657GdA2 = (C34657GdA) C273418w.A0D(gmN.A02);
                FbUserSession fbUserSession4 = (FbUserSession) this.A00;
                c476327u = (C476327u) this.A01;
                c34657GdA2.A00(fbUserSession4, c476327u, c36171hI.A00);
                C4G2 c4g23 = gmN.A00;
                if (c4g23 != null) {
                    c4g23.CHR(c476327u, c36171hI);
                }
                c4g2 = gmN.A00;
                if (c4g2 == null) {
                }
                break;
            default:
                C48c c48cA0A = C273418w.A0A(((C32764FbA) this.A02).A01);
                C28051Cd c28051Cd = (C28051Cd) this.A00;
                HT4 ht46 = (HT4) ECG.A0u((Future) this.A01);
                boolean zA1V = false;
                if (ht46 != null && (treeJNIA0V = ht46.A0V(C31431EmW.class, -567374174)) != null) {
                    zA1V = AbstractC165627oS.A1V(treeJNIA0V.getBooleanValue(1158995789) ? 1 : 0);
                }
                C18N.A1I(c48cA0A, c28051Cd, zA1V);
                return;
        }
    }

    @Override // p000X.C45I
    public void A03(Throwable th) {
        switch (this.f1710$t) {
            case 1:
                Object obj = this.A00;
                try {
                    C23061AwO c23061AwOA04 = ECH.A0U().A04((Context) this.A02);
                    c23061AwOA04.A0M(2132021214);
                    c23061AwOA04.A05(2132021213);
                    GUS.A02(c23061AwOA04, obj, 10, 2132021212);
                    c23061AwOA04.A03();
                    return;
                } catch (WindowManager.BadTokenException unused) {
                    return;
                }
            case 2:
            case 3:
            case 4:
            case 5:
            default:
                return;
            case 6:
                C34820Gfu.A01(this.A01);
                return;
            case 7:
                C24750yX.A0G(th, 0);
                GRW grw = (GRW) this.A01;
                if (grw != null) {
                    grw.A03();
                    break;
                }
                break;
            case 8:
            case 9:
                C24750yX.A0G(th, 0);
                break;
        }
        ((C4LW) this.A00).onFailure(th);
    }

    public EWn(int i, Object obj, Object obj2, Object obj3) {
        this.f1710$t = i;
        this.A00 = obj3;
        this.A01 = obj2;
        this.A02 = obj;
    }
}
