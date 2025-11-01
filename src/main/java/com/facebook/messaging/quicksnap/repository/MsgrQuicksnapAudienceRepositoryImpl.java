package com.facebook.messaging.quicksnap.repository;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.montage.common.model.ResourceCoroutineExtKt;
import com.facebook.messaging.quicksnap.data.datasource.MsgrQuicksnapAudienceDataSourceImpl;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapAudienceList;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import p000X.AbstractC12100Xa;
import p000X.AbstractC165607oQ;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC26039CPi;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.AnonymousClass067;
import p000X.BTQ;
import p000X.C06T;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0VW;
import p000X.C0WC;
import p000X.C18N;
import p000X.C18P;
import p000X.C23703BIm;
import p000X.C23704BIn;
import p000X.C23706BIp;
import p000X.C23707BIq;
import p000X.C23708BIr;
import p000X.C23709BIs;
import p000X.C23715BIy;
import p000X.C24750yX;
import p000X.C27162Cpt;
import p000X.C273418w;
import p000X.C27573Cxr;
import p000X.C27697D0h;
import p000X.C27708D0t;
import p000X.C29004Dku;
import p000X.C29005Dkv;
import p000X.C4V;
import p000X.C84803wu;
import p000X.C99824lL;
import p000X.EZI;
import p000X.HT4;
import p000X.InterfaceC09350Kg;

/* loaded from: classes6.dex */
public final class MsgrQuicksnapAudienceRepositoryImpl {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;

    /* JADX WARN: Removed duplicated region for block: B:69:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0154  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A00(String str, String str2, String str3, String str4, List list, List list2, InterfaceC09350Kg interfaceC09350Kg) {
        C29004Dku c29004DkuA00;
        MsgrQuicksnapAudienceRepositoryImpl msgrQuicksnapAudienceRepositoryImpl;
        AbstractC26039CPi abstractC26039CPi;
        HT4 ht4A0J;
        HT4 ht4A0J2;
        C23715BIy c23715BIy;
        HT4 ht4A0J3;
        String strA0t;
        if (C29004Dku.A02(46, interfaceC09350Kg)) {
            c29004DkuA00 = (C29004Dku) interfaceC09350Kg;
            int i = c29004DkuA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29004DkuA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c29004DkuA00 = C29004Dku.A00(this, interfaceC09350Kg, 46);
            }
        }
        Object objA01 = c29004DkuA00.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c29004DkuA00.A00;
        if (i2 == 0) {
            C0AX.A01(objA01);
            EZI ezi = new EZI(77);
            C24750yX.A0G(list, 0);
            ezi.A0B("add_member_ids", list);
            C24750yX.A0G(str4, 0);
            ezi.A0A("audience_emoji", str4);
            C24750yX.A0G(str2, 0);
            ezi.A0A("audience_id", str2);
            C24750yX.A0G(str3, 0);
            ezi.A0A("audience_name", str3);
            C24750yX.A0G(str, 0);
            ezi.A0A("client_mutation_id", str);
            C24750yX.A0G(list2, 0);
            ezi.A0B("remove_member_ids", list2);
            MsgrQuicksnapAudienceDataSourceImpl msgrQuicksnapAudienceDataSourceImpl = (MsgrQuicksnapAudienceDataSourceImpl) C273418w.A0D(this.A01);
            FbUserSession fbUserSession = this.A00;
            Context contextA0D = C18N.A0D();
            c29004DkuA00.A01 = this;
            c29004DkuA00.A00 = 1;
            objA01 = msgrQuicksnapAudienceDataSourceImpl.A01(contextA0D, fbUserSession, ezi, c29004DkuA00);
            if (objA01 == c0ay) {
                return c0ay;
            }
            msgrQuicksnapAudienceRepositoryImpl = this;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                abstractC26039CPi = (AbstractC26039CPi) c29004DkuA00.A01;
                C0AX.A01(objA01);
                HT4 ht4 = (HT4) ResourceCoroutineExtKt.A01(abstractC26039CPi);
                return Boolean.valueOf(ht4 == null && (ht4A0J3 = C18N.A0J(ht4, C23709BIs.class, -1260209415, 2057525333)) != null && (strA0t = ht4A0J3.A0t(914102582)) != null && strA0t.length() > 0);
            }
            msgrQuicksnapAudienceRepositoryImpl = (MsgrQuicksnapAudienceRepositoryImpl) c29004DkuA00.A01;
            C0AX.A01(objA01);
        }
        abstractC26039CPi = (AbstractC26039CPi) objA01;
        HT4 ht42 = (HT4) ResourceCoroutineExtKt.A01(abstractC26039CPi);
        if (ht42 != null && (ht4A0J = C18N.A0J(ht42, C23709BIs.class, -1260209415, 2057525333)) != null && (ht4A0J2 = C18N.A0J(ht4A0J, C23708BIr.class, 975628804, 1095863953)) != null && (c23715BIy = (C23715BIy) AbstractC165607oQ.A0H(ht4A0J2, C23715BIy.class, -1274999891, -675688495)) != null) {
            C273418w.A0G(msgrQuicksnapAudienceRepositoryImpl.A02);
            MsgrQuicksnapAudienceList msgrQuicksnapAudienceListA00 = C27708D0t.A00(c23715BIy);
            if (msgrQuicksnapAudienceListA00 != null) {
                C27162Cpt c27162Cpt = (C27162Cpt) C273418w.A0D(msgrQuicksnapAudienceRepositoryImpl.A03);
                c29004DkuA00.A01 = abstractC26039CPi;
                c29004DkuA00.A00 = 2;
                C0WC c0wc = c27162Cpt.A00;
                BTQ btq = (BTQ) c0wc.getValue();
                List list3 = (List) btq.A02;
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                for (Object obj : list3) {
                    AbstractC22358AkJ.A1V(((MsgrQuicksnapAudienceList) obj).A02, msgrQuicksnapAudienceListA00.A02, obj, arrayListA0t);
                }
                ArrayList arrayListA0e = AbstractC12100Xa.A0e(arrayListA0t, C24750yX.A07(msgrQuicksnapAudienceListA00));
                List list4 = (List) btq.A00;
                Set set = (Set) btq.A01;
                AbstractC93754aD.A1N(list4, arrayListA0e, 1);
                C24750yX.A0G(set, 2);
                C0VW.A00(null, new BTQ(list4, arrayListA0e, set), (C0VW) c0wc);
            }
        }
        HT4 ht43 = (HT4) ResourceCoroutineExtKt.A01(abstractC26039CPi);
        return Boolean.valueOf(ht43 == null && (ht4A0J3 = C18N.A0J(ht43, C23709BIs.class, -1260209415, 2057525333)) != null && (strA0t = ht4A0J3.A0t(914102582)) != null && strA0t.length() > 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0121  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A01(String str, String str2, String str3, List list, InterfaceC09350Kg interfaceC09350Kg) {
        C29004Dku c29004DkuA00;
        MsgrQuicksnapAudienceRepositoryImpl msgrQuicksnapAudienceRepositoryImpl;
        AbstractC26039CPi abstractC26039CPi;
        HT4 ht4A0J;
        HT4 ht4A0J2;
        C23715BIy c23715BIy;
        HT4 ht4A0J3;
        String strA0t;
        if (C29004Dku.A02(45, interfaceC09350Kg)) {
            c29004DkuA00 = (C29004Dku) interfaceC09350Kg;
            int i = c29004DkuA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29004DkuA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c29004DkuA00 = C29004Dku.A00(this, interfaceC09350Kg, 45);
            }
        }
        Object objA00 = c29004DkuA00.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c29004DkuA00.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            EZI ezi = new EZI(76);
            C24750yX.A0G(str3, 0);
            ezi.A0A("audience_emoji", str3);
            C24750yX.A0G(str2, 0);
            ezi.A0A("audience_name", str2);
            C24750yX.A0G(str, 0);
            ezi.A0A("client_mutation_id", str);
            C24750yX.A0G(list, 0);
            ezi.A0B("members", list);
            MsgrQuicksnapAudienceDataSourceImpl msgrQuicksnapAudienceDataSourceImpl = (MsgrQuicksnapAudienceDataSourceImpl) C273418w.A0D(this.A01);
            FbUserSession fbUserSession = this.A00;
            Context contextA0D = C18N.A0D();
            c29004DkuA00.A01 = this;
            c29004DkuA00.A00 = 1;
            objA00 = msgrQuicksnapAudienceDataSourceImpl.A00(contextA0D, fbUserSession, ezi, c29004DkuA00);
            if (objA00 == c0ay) {
                return c0ay;
            }
            msgrQuicksnapAudienceRepositoryImpl = this;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                abstractC26039CPi = (AbstractC26039CPi) c29004DkuA00.A01;
                C0AX.A01(objA00);
                HT4 ht4 = (HT4) ResourceCoroutineExtKt.A01(abstractC26039CPi);
                return Boolean.valueOf(ht4 == null && (ht4A0J3 = C18N.A0J(ht4, C23704BIn.class, -326983609, 980585821)) != null && (strA0t = ht4A0J3.A0t(1210412029)) != null && strA0t.length() > 0);
            }
            msgrQuicksnapAudienceRepositoryImpl = (MsgrQuicksnapAudienceRepositoryImpl) c29004DkuA00.A01;
            C0AX.A01(objA00);
        }
        abstractC26039CPi = (AbstractC26039CPi) objA00;
        HT4 ht42 = (HT4) ResourceCoroutineExtKt.A01(abstractC26039CPi);
        if (ht42 != null && (ht4A0J = C18N.A0J(ht42, C23704BIn.class, -326983609, 980585821)) != null && (ht4A0J2 = C18N.A0J(ht4A0J, C23703BIm.class, 975628804, -817614217)) != null && (c23715BIy = (C23715BIy) AbstractC165607oQ.A0H(ht4A0J2, C23715BIy.class, -1274999891, -675688495)) != null) {
            C273418w.A0G(msgrQuicksnapAudienceRepositoryImpl.A02);
            MsgrQuicksnapAudienceList msgrQuicksnapAudienceListA00 = C27708D0t.A00(c23715BIy);
            if (msgrQuicksnapAudienceListA00 != null) {
                C27162Cpt c27162Cpt = (C27162Cpt) C273418w.A0D(msgrQuicksnapAudienceRepositoryImpl.A03);
                c29004DkuA00.A01 = abstractC26039CPi;
                c29004DkuA00.A00 = 2;
                C0WC c0wc = c27162Cpt.A00;
                BTQ btq = (BTQ) c0wc.getValue();
                ArrayList arrayListA0e = AbstractC12100Xa.A0e((Iterable) btq.A00, C24750yX.A07(msgrQuicksnapAudienceListA00));
                List list2 = (List) btq.A02;
                Set set = (Set) btq.A01;
                AbstractC93754aD.A1N(arrayListA0e, list2, 1);
                C24750yX.A0G(set, 2);
                C0VW.A00(null, new BTQ(arrayListA0e, list2, set), (C0VW) c0wc);
            }
        }
        HT4 ht43 = (HT4) ResourceCoroutineExtKt.A01(abstractC26039CPi);
        return Boolean.valueOf(ht43 == null && (ht4A0J3 = C18N.A0J(ht43, C23704BIn.class, -326983609, 980585821)) != null && (strA0t = ht4A0J3.A0t(1210412029)) != null && strA0t.length() > 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:88:0x00e8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x014f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A02(String str, String str2, InterfaceC09350Kg interfaceC09350Kg) {
        C29005Dkv c29005Dkv;
        MsgrQuicksnapAudienceRepositoryImpl msgrQuicksnapAudienceRepositoryImpl;
        HT4 ht4A0J;
        String strA0t;
        Object obj = str2;
        if (C29005Dkv.A01(2, interfaceC09350Kg)) {
            c29005Dkv = (C29005Dkv) interfaceC09350Kg;
            int i = c29005Dkv.A01;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29005Dkv.A01 = i - Integer.MIN_VALUE;
            } else {
                c29005Dkv = new C29005Dkv(this, interfaceC09350Kg, 2);
            }
        }
        Object c4v = c29005Dkv.A04;
        C0AY c0ay = C0AY.A02;
        int i2 = c29005Dkv.A01;
        boolean z = false;
        if (i2 == 0) {
            C0AX.A01(c4v);
            AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
            C24750yX.A0G(obj, 0);
            C06T c06tA0Q = AbstractC93734aB.A0Q(anonymousClass067, obj, "audience_id");
            C24750yX.A0G(str, 0);
            C06T.A00(c06tA0Q, str, "client_mutation_id");
            MsgrQuicksnapAudienceDataSourceImpl msgrQuicksnapAudienceDataSourceImpl = (MsgrQuicksnapAudienceDataSourceImpl) C273418w.A0D(this.A01);
            FbUserSession fbUserSession = this.A00;
            Context contextA0D = C18N.A0D();
            c29005Dkv.A02 = this;
            c29005Dkv.A03 = obj;
            c29005Dkv.A01 = 1;
            if (C29004Dku.A02(35, c29005Dkv)) {
                throw AnonymousClass001.A0R("i3");
            }
            C29004Dku c29004DkuA00 = C29004Dku.A00(msgrQuicksnapAudienceDataSourceImpl, c29005Dkv, 35);
            Object objA00 = c29004DkuA00.A02;
            int i3 = c29004DkuA00.A00;
            try {
            } catch (Exception e) {
                c4v = new C4V(null, e);
            }
            if (i3 == 0) {
                C0AX.A01(objA00);
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0U, "data");
                C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C23707BIq.class, "FBQuicksnapAudienceListDeleteMutation", null, "data", "fbandroid", -1900832714, 32, 774825780L, 774825780L, false, true));
                C27697D0h c27697D0h = (C27697D0h) C273418w.A0D(msgrQuicksnapAudienceDataSourceImpl.A00);
                C27573Cxr c27573CxrA0X = AbstractC22357AkI.A0X(msgrQuicksnapAudienceDataSourceImpl.A01);
                String strA0i = C18P.A0i();
                c29004DkuA00.A01 = c27697D0h;
                c29004DkuA00.A00 = 1;
                objA00 = c27573CxrA0X.A00(contextA0D, fbUserSession, c99824lLA02, strA0i, c29004DkuA00);
                if (objA00 == c0ay) {
                    c4v = c0ay;
                }
                if (c4v != c0ay) {
                    return c0ay;
                }
                msgrQuicksnapAudienceRepositoryImpl = this;
            } else {
                if (i3 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA00);
            }
            c4v = C27697D0h.A00((GraphQLResult) objA00);
            if (c4v != c0ay) {
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                int i4 = c29005Dkv.A00;
                C0AX.A01(c4v);
                if (i4 != 0) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
            obj = c29005Dkv.A03;
            msgrQuicksnapAudienceRepositoryImpl = (MsgrQuicksnapAudienceRepositoryImpl) c29005Dkv.A02;
            C0AX.A01(c4v);
        }
        HT4 ht4 = (HT4) ResourceCoroutineExtKt.A01((AbstractC26039CPi) c4v);
        if (ht4 != null && (ht4A0J = C18N.A0J(ht4, C23706BIp.class, 1920372856, -290189965)) != null && (strA0t = ht4A0J.A0t(1210412029)) != null && strA0t.length() > 0) {
            C27162Cpt c27162Cpt = (C27162Cpt) C273418w.A0D(msgrQuicksnapAudienceRepositoryImpl.A03);
            c29005Dkv.A02 = null;
            c29005Dkv.A03 = null;
            c29005Dkv.A00 = 1;
            c29005Dkv.A01 = 2;
            C0WC c0wc = c27162Cpt.A00;
            BTQ btq = (BTQ) c0wc.getValue();
            Set setA0w = AbstractC12100Xa.A0w((Iterable) btq.A01);
            setA0w.add(obj);
            List list = (List) btq.A00;
            List list2 = (List) btq.A02;
            C24750yX.A0G(list, 0);
            C24750yX.A0G(list2, 1);
            C0VW.A00(null, new BTQ(list, list2, setA0w), (C0VW) c0wc);
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
