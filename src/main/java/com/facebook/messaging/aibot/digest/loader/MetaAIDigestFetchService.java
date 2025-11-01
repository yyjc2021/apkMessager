package com.facebook.messaging.aibot.digest.loader;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.messaging.aibot.digest.model.MetaAiDigestAction;
import com.facebook.messaging.aibot.digest.model.MetaAiDigestBackgroundMedia;
import com.facebook.messaging.aibot.digest.model.MetaAiDigestContentRow;
import com.facebook.messaging.aibot.digest.model.MetaAiDigestFacepileItem;
import com.facebook.messaging.aibot.digest.model.MetaAiDigestItem;
import com.facebook.messaging.aibot.digest.model.MetaAiDigestMedia;
import com.facebook.messaging.aibot.digest.model.MetaAiDigestSuggestedAction;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import p000X.AbstractC1519679d;
import p000X.AbstractC165607oQ;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22364AkP;
import p000X.AbstractC42681u7;
import p000X.AbstractC63382tr;
import p000X.AbstractC93734aB;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.AnonymousClass177;
import p000X.B90;
import p000X.B91;
import p000X.B92;
import p000X.B93;
import p000X.B94;
import p000X.B95;
import p000X.B96;
import p000X.B97;
import p000X.B98;
import p000X.B99;
import p000X.B9A;
import p000X.B9B;
import p000X.B9C;
import p000X.B9D;
import p000X.B9E;
import p000X.BUw;
import p000X.BUx;
import p000X.BUy;
import p000X.BUz;
import p000X.BV0;
import p000X.BV1;
import p000X.C0AK;
import p000X.C0AW;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0RG;
import p000X.C17700kr;
import p000X.C18N;
import p000X.C18O;
import p000X.C22460Am0;
import p000X.C22561Ang;
import p000X.C22571Anq;
import p000X.C23453B8w;
import p000X.C23454B8x;
import p000X.C23455B8y;
import p000X.C23456B8z;
import p000X.C23962BSz;
import p000X.C24750yX;
import p000X.C29009Dkz;
import p000X.C84783ws;
import p000X.C84793wt;
import p000X.C84803wu;
import p000X.C99824lL;
import p000X.CL4;
import p000X.CMJ;
import p000X.CMK;
import p000X.CML;
import p000X.CMY;
import p000X.ECE;
import p000X.HT4;
import p000X.InterfaceC09350Kg;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class MetaAIDigestFetchService {
    /* JADX WARN: Removed duplicated region for block: B:90:0x00e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(Context context, FbUserSession fbUserSession, CL4 cl4, InterfaceC09350Kg interfaceC09350Kg) throws Throwable {
        C29009Dkz c29009DkzA01;
        String strA0e;
        HT4 ht4;
        HT4 ht4A0J;
        TreeJNI treeJNIA0L;
        Object next;
        if (C29009Dkz.A03(40, interfaceC09350Kg)) {
            c29009DkzA01 = (C29009Dkz) interfaceC09350Kg;
            int i = c29009DkzA01.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29009DkzA01.A00 = i - Integer.MIN_VALUE;
            } else {
                c29009DkzA01 = C29009Dkz.A01(this, interfaceC09350Kg, 40);
            }
        }
        Object objA00 = c29009DkzA01.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c29009DkzA01.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            graphQlQueryParamSetA0U.A05("frequency_days", Integer.valueOf(cl4.frequency));
            C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(B9B.class, "MetaAiDigestOptInFrequencyMutation", null, null, "fbandroid", 1462313391, 0, 3382674323L, 3382674323L, false, true));
            AbstractC63382tr abstractC63382trA14 = AbstractC22353AkE.A14();
            C22561Ang c22561Ang = new C22561Ang(c99824lLA02, fbUserSession, context, null, 23);
            c29009DkzA01.A00 = 1;
            objA00 = AbstractC42681u7.A00(c29009DkzA01, abstractC63382trA14, c22561Ang);
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA00);
        }
        Object obj = ((C0AW) objA00).value;
        Throwable thA00 = C0AW.A00(obj);
        if (thA00 != null) {
            strA0e = AbstractC22364AkP.A0e(thA00);
        } else {
            AbstractC1519679d abstractC1519679d = (AbstractC1519679d) (obj instanceof C0AK ? null : obj);
            if (abstractC1519679d != null && (ht4 = (HT4) abstractC1519679d.A03) != null && (ht4A0J = C18N.A0J(ht4, B9A.class, 567254181, 1819558225)) != null && (treeJNIA0L = ht4A0J.A0L(-41738235, B99.class, -1125915864)) != null) {
                int intValue = treeJNIA0L.getIntValue(117382490);
                Iterator<E> it = CL4.A00.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (((CL4) next).frequency == intValue) {
                        break;
                    }
                }
                CL4 cl42 = (CL4) next;
                if (cl42 == null) {
                    cl42 = CL4.A04;
                }
                return new C22571Anq(cl42);
            }
            strA0e = "GraphQL response is null";
        }
        return new C23962BSz(strA0e, 4);
    }

    /* JADX WARN: Removed duplicated region for block: B:221:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x02a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A01(Context context, FbUserSession fbUserSession, String str, InterfaceC09350Kg interfaceC09350Kg) throws Throwable {
        C22460Am0 c22460Am0;
        String strA0e;
        HT4 ht4;
        HT4 ht4A0J;
        Integer num;
        MetaAiDigestAction metaAiDigestAction;
        String strName;
        String strName2;
        String strA0o;
        if (C22460Am0.A02(46, interfaceC09350Kg)) {
            c22460Am0 = (C22460Am0) interfaceC09350Kg;
            int i = c22460Am0.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22460Am0.A00 = i - Integer.MIN_VALUE;
            } else {
                c22460Am0 = new C22460Am0(this, interfaceC09350Kg, 46);
            }
        }
        Object objA00 = c22460Am0.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c22460Am0.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            C24750yX.A0G(str, 0);
            graphQlQueryParamSetA0U.A06("digest_id", str);
            C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(B95.class, null, "MSGMetaAIDigestGraphQLQuery", null, "fbandroid", null, -972000566, 0, 3717183679L, 3717183679L, false, true));
            c84793wtA0F.A0B(3600L);
            c84793wtA0F.A0C(86400L);
            AbstractC63382tr abstractC63382trA14 = AbstractC22353AkE.A14();
            C22561Ang c22561Ang = new C22561Ang(c84793wtA0F, fbUserSession, context, null, 21);
            c22460Am0.A01 = this;
            c22460Am0.A00 = 1;
            objA00 = AbstractC42681u7.A00(c22460Am0, abstractC63382trA14, c22561Ang);
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA00);
        }
        Object obj = ((C0AW) objA00).value;
        Throwable thA00 = C0AW.A00(obj);
        if (thA00 != null) {
            strA0e = AbstractC22364AkP.A0e(thA00);
        } else {
            AbstractC1519679d abstractC1519679d = (AbstractC1519679d) (obj instanceof C0AK ? null : obj);
            if (abstractC1519679d != null && (ht4 = (HT4) abstractC1519679d.A03) != null && (ht4A0J = C18N.A0J(ht4, B94.class, -660946075, 1229562244)) != null) {
                ImmutableList immutableListA0a = ht4A0J.A0a(-1658686565, B93.class);
                ArrayList arrayListA0y = AbstractC22356AkH.A0y(immutableListA0a);
                Iterator<E> it = immutableListA0a.iterator();
                while (it.hasNext()) {
                    HT4 ht4A0V = AbstractC93734aB.A0V(it);
                    CMK cmk = (CMK) ht4A0V.A0g(CMK.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                    if (cmk == null) {
                        num = C0RG.A00;
                    } else {
                        int iOrdinal = cmk.ordinal();
                        if (iOrdinal == 3) {
                            num = C0RG.A0C;
                        } else if (iOrdinal == 5) {
                            num = C0RG.A0N;
                        } else if (iOrdinal == 4) {
                            num = C0RG.A01;
                        }
                    }
                    MetaAiDigestBackgroundMedia metaAiDigestBackgroundMedia = null;
                    if (num != C0RG.A00) {
                        HT4 ht4A0J2 = C18N.A0J(ht4A0V, C23454B8x.class, 2045709715, -1857317133);
                        if (ht4A0J2 != null) {
                            String strA0o2 = ht4A0J2.A0o();
                            metaAiDigestBackgroundMedia = new MetaAiDigestBackgroundMedia();
                            metaAiDigestBackgroundMedia.A00 = strA0o2;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        }
                        ImmutableList immutableListA0x = AbstractC165607oQ.A0x(ht4A0V, B91.class, 103772132, 714908814);
                        ArrayList arrayListA1S = AnonymousClass177.A1S(immutableListA0x);
                        Iterator<E> it2 = immutableListA0x.iterator();
                        while (true) {
                            String str2 = "";
                            if (!it2.hasNext()) {
                                break;
                            }
                            String strA0o3 = AbstractC93734aB.A0V(it2).A0o();
                            if (strA0o3 != null) {
                                str2 = strA0o3;
                            }
                            MetaAiDigestMedia metaAiDigestMedia = new MetaAiDigestMedia();
                            metaAiDigestMedia.A00 = str2;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA1S.add(metaAiDigestMedia);
                        }
                        String strA0q = ht4A0V.A0q();
                        if (strA0q == null) {
                            strA0q = "";
                        }
                        String strA0i = ht4A0V.A0i();
                        if (strA0i == null) {
                            strA0i = "";
                        }
                        ImmutableList immutableListA0x2 = AbstractC165607oQ.A0x(ht4A0V, C23456B8z.class, 831777247, 1690373397);
                        ArrayList arrayListA1S2 = AnonymousClass177.A1S(immutableListA0x2);
                        Iterator<E> it3 = immutableListA0x2.iterator();
                        while (it3.hasNext()) {
                            HT4 ht4A0V2 = AbstractC93734aB.A0V(it3);
                            String strA0k = ht4A0V2.A0k();
                            if (strA0k == null) {
                                strA0k = "";
                            }
                            HT4 ht4A0J3 = C18N.A0J(ht4A0V2, C23455B8y.class, 103772132, 1461594899);
                            if (ht4A0J3 == null || (strA0o = ht4A0J3.A0o()) == null) {
                                strA0o = "";
                            }
                            MetaAiDigestMedia metaAiDigestMedia2 = new MetaAiDigestMedia();
                            metaAiDigestMedia2.A00 = strA0o;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            MetaAiDigestContentRow metaAiDigestContentRow = new MetaAiDigestContentRow();
                            metaAiDigestContentRow.A01 = strA0k;
                            metaAiDigestContentRow.A00 = metaAiDigestMedia2;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA1S2.add(metaAiDigestContentRow);
                        }
                        ImmutableList immutableListA0x3 = AbstractC165607oQ.A0x(ht4A0V, B92.class, -190724127, 1933555908);
                        ArrayList arrayListA1S3 = AnonymousClass177.A1S(immutableListA0x3);
                        Iterator<E> it4 = immutableListA0x3.iterator();
                        while (it4.hasNext()) {
                            HT4 ht4A0V3 = AbstractC93734aB.A0V(it4);
                            String strA0k2 = ht4A0V3.A0k();
                            if (strA0k2 == null) {
                                strA0k2 = "";
                            }
                            String strA0r = AbstractC22356AkH.A0r(ht4A0V3, 870694330);
                            CML cml = (CML) ht4A0V3.A0g(CML.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                            if (cml == null || (strName2 = cml.name()) == null) {
                                strName2 = "";
                            }
                            MetaAiDigestSuggestedAction metaAiDigestSuggestedAction = new MetaAiDigestSuggestedAction();
                            metaAiDigestSuggestedAction.A00 = strA0k2;
                            metaAiDigestSuggestedAction.A01 = strA0r;
                            metaAiDigestSuggestedAction.A02 = strName2;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA1S3.add(metaAiDigestSuggestedAction);
                        }
                        HT4 ht4A0J4 = C18N.A0J(ht4A0V, C23453B8w.class, -1422950858, 537326749);
                        if (ht4A0J4 != null) {
                            CMJ cmj = (CMJ) ht4A0J4.A0g(CMJ.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                            if (cmj == null || (strName = cmj.name()) == null) {
                                strName = "";
                            }
                            ImmutableList immutableListA0R = AbstractC93764aE.A0R(ht4A0J4, -1442735800);
                            String strA0o4 = ht4A0J4.A0o();
                            if (strA0o4 == null) {
                                strA0o4 = "";
                            }
                            metaAiDigestAction = new MetaAiDigestAction(strName, immutableListA0R, strA0o4);
                        } else {
                            metaAiDigestAction = new MetaAiDigestAction("", C17700kr.A00, "");
                        }
                        ImmutableList immutableListA0x4 = AbstractC165607oQ.A0x(ht4A0V, B90.class, 497541391, 1266533491);
                        ArrayList arrayListA1S4 = AnonymousClass177.A1S(immutableListA0x4);
                        Iterator<E> it5 = immutableListA0x4.iterator();
                        while (it5.hasNext()) {
                            HT4 ht4A0V4 = AbstractC93734aB.A0V(it5);
                            String strA0r2 = AbstractC22356AkH.A0r(ht4A0V4, -877823861);
                            String strA0r3 = AbstractC22356AkH.A0r(ht4A0V4, -147132913);
                            MetaAiDigestFacepileItem metaAiDigestFacepileItem = new MetaAiDigestFacepileItem();
                            metaAiDigestFacepileItem.A00 = strA0r2;
                            metaAiDigestFacepileItem.A01 = strA0r3;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA1S4.add(metaAiDigestFacepileItem);
                        }
                        String strA0r4 = AbstractC22356AkH.A0r(ht4A0V, 265360233);
                        C24750yX.A0G(num, 7);
                        MetaAiDigestItem metaAiDigestItem = new MetaAiDigestItem();
                        metaAiDigestItem.A01 = metaAiDigestBackgroundMedia;
                        metaAiDigestItem.A08 = arrayListA1S;
                        metaAiDigestItem.A05 = strA0q;
                        metaAiDigestItem.A04 = strA0i;
                        metaAiDigestItem.A06 = arrayListA1S2;
                        metaAiDigestItem.A09 = arrayListA1S3;
                        metaAiDigestItem.A02 = num;
                        metaAiDigestItem.A00 = metaAiDigestAction;
                        metaAiDigestItem.A07 = arrayListA1S4;
                        metaAiDigestItem.A03 = strA0r4;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0y.add(metaAiDigestItem);
                    }
                }
                BUx bUx = new BUx();
                bUx.A00 = arrayListA0y;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return bUx;
            }
            strA0e = "GraphQL response is null";
        }
        C24750yX.A0G(strA0e, 1);
        BUw bUw = new BUw();
        bUw.A00 = strA0e;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return bUw;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00ea  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A02(Context context, FbUserSession fbUserSession, InterfaceC09350Kg interfaceC09350Kg) throws Throwable {
        C29009Dkz c29009DkzA01;
        HT4 ht4;
        HT4 ht4A0F;
        HT4 ht4A0J;
        Object next;
        BUz bUz;
        if (C29009Dkz.A03(39, interfaceC09350Kg)) {
            c29009DkzA01 = (C29009Dkz) interfaceC09350Kg;
            int i = c29009DkzA01.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29009DkzA01.A00 = i - Integer.MIN_VALUE;
            } else {
                c29009DkzA01 = C29009Dkz.A01(this, interfaceC09350Kg, 39);
            }
        }
        Object objA00 = c29009DkzA01.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c29009DkzA01.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            C84793wt c84793wtA0F = C18O.A0F(AbstractC93734aB.A0U(), new C84783ws(B98.class, null, "MetaAIDigestOptInSettingsFetchQuery", null, "fbandroid", null, 465984347, 0, 2569117613L, 2569117613L, false, true));
            AbstractC63382tr abstractC63382trA14 = AbstractC22353AkE.A14();
            C22561Ang c22561Ang = new C22561Ang(c84793wtA0F, fbUserSession, context, null, 22);
            c29009DkzA01.A00 = 1;
            objA00 = AbstractC42681u7.A00(c29009DkzA01, abstractC63382trA14, c22561Ang);
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA00);
        }
        Object obj = ((C0AW) objA00).value;
        Throwable thA00 = C0AW.A00(obj);
        if (thA00 != null) {
            String strA0e = AbstractC22364AkP.A0e(thA00);
            C24750yX.A0G(strA0e, 1);
            BUy bUy = new BUy();
            bUy.A00 = strA0e;
            bUz = bUy;
        } else {
            if (obj instanceof C0AK) {
                obj = null;
            }
            AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
            if (abstractC1519679d == null || (ht4 = (HT4) abstractC1519679d.A03) == null || (ht4A0F = AbstractC165607oQ.A0F(ht4, B97.class, 978985914)) == null || (ht4A0J = C18N.A0J(ht4A0F, B96.class, -41738235, -1047624641)) == null) {
                BUy bUy2 = new BUy();
                bUy2.A00 = "GraphQL response is null";
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return bUy2;
            }
            boolean z = ht4A0J.A0h(CMY.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -965033536) == CMY.OPTED_IN;
            int intValue = ht4A0J.getIntValue(117382490);
            Iterator<E> it = CL4.A00.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((CL4) next).frequency == intValue) {
                    break;
                }
            }
            CL4 cl4 = (CL4) next;
            if (cl4 == null) {
                cl4 = CL4.A04;
            }
            BUz bUz2 = new BUz();
            bUz2.A01 = z;
            bUz2.A00 = cl4;
            bUz = bUz2;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return bUz;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0093  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A03(Context context, FbUserSession fbUserSession, InterfaceC09350Kg interfaceC09350Kg, boolean z) throws Throwable {
        C29009Dkz c29009DkzA01;
        BV0 bv0;
        HT4 ht4;
        HT4 ht4A0J;
        HT4 ht4A0J2;
        Enum enumA0h;
        if (C29009Dkz.A03(41, interfaceC09350Kg)) {
            c29009DkzA01 = (C29009Dkz) interfaceC09350Kg;
            int i = c29009DkzA01.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29009DkzA01.A00 = i - Integer.MIN_VALUE;
            } else {
                c29009DkzA01 = C29009Dkz.A01(this, interfaceC09350Kg, 41);
            }
        }
        Object objA00 = c29009DkzA01.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c29009DkzA01.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            String str = z ? "OPTED_IN" : "OPTED_OUT";
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            graphQlQueryParamSetA0U.A06(ECE.A00(189), str);
            C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(B9E.class, "MetaAiDigestOptInSettingMutation", null, null, "fbandroid", 1081727136, 0, 2300619347L, 2300619347L, false, true));
            AbstractC63382tr abstractC63382trA14 = AbstractC22353AkE.A14();
            C22561Ang c22561Ang = new C22561Ang(c99824lLA02, fbUserSession, context, null, 24);
            c29009DkzA01.A00 = 1;
            objA00 = AbstractC42681u7.A00(c29009DkzA01, abstractC63382trA14, c22561Ang);
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA00);
        }
        Object obj = ((C0AW) objA00).value;
        Throwable thA00 = C0AW.A00(obj);
        if (thA00 != null) {
            String strA0e = AbstractC22364AkP.A0e(thA00);
            C24750yX.A0G(strA0e, 1);
            BV0 bv02 = new BV0();
            bv02.A00 = strA0e;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return bv02;
        }
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) (obj instanceof C0AK ? null : obj);
        if (abstractC1519679d == null || (ht4 = (HT4) abstractC1519679d.A03) == null || (ht4A0J = C18N.A0J(ht4, B9D.class, -430789143, 1144239862)) == null || (ht4A0J2 = C18N.A0J(ht4A0J, B9C.class, -41738235, 1957811183)) == null || (enumA0h = ht4A0J2.A0h(CMY.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -965033536)) == null) {
            BV0 bv03 = new BV0();
            bv03.A00 = "GraphQL response is null";
            bv0 = bv03;
        } else {
            boolean z2 = enumA0h == CMY.OPTED_IN;
            BV1 bv1 = new BV1();
            bv1.A00 = z2;
            bv0 = bv1;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return bv0;
    }
}
