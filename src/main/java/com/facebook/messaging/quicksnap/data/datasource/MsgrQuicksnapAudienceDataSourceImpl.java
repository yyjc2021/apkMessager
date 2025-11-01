package com.facebook.messaging.quicksnap.data.datasource;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import p000X.AbstractC22357AkI;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C18P;
import p000X.C23705BIo;
import p000X.C23710BIt;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C27573Cxr;
import p000X.C27697D0h;
import p000X.C29004Dku;
import p000X.C4V;
import p000X.C84803wu;
import p000X.C99824lL;
import p000X.EZI;
import p000X.InterfaceC09350Kg;

/* loaded from: classes6.dex */
public final class MsgrQuicksnapAudienceDataSourceImpl {
    public final C273418w A01 = C273318u.A00(81941);
    public final C273418w A00 = C273318u.A00(82708);

    /* JADX WARN: Removed duplicated region for block: B:37:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A00(Context context, FbUserSession fbUserSession, EZI ezi, InterfaceC09350Kg interfaceC09350Kg) {
        C29004Dku c29004DkuA00;
        if (C29004Dku.A02(34, interfaceC09350Kg)) {
            c29004DkuA00 = (C29004Dku) interfaceC09350Kg;
            int i = c29004DkuA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29004DkuA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c29004DkuA00 = C29004Dku.A00(this, interfaceC09350Kg, 34);
            }
        }
        Object objA00 = c29004DkuA00.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c29004DkuA00.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(objA00);
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                C24750yX.A0G(ezi, 0);
                graphQlQueryParamSetA0U.A01(ezi, "data");
                C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C23705BIo.class, "FBQuicksnapAudienceListCreateMutation", null, "data", "fbandroid", 940218390, 32, 1476439752L, 1476439752L, false, true));
                C27697D0h c27697D0h = (C27697D0h) C273418w.A0D(this.A00);
                C27573Cxr c27573CxrA0X = AbstractC22357AkI.A0X(this.A01);
                String strA0i = C18P.A0i();
                c29004DkuA00.A01 = c27697D0h;
                c29004DkuA00.A00 = 1;
                objA00 = c27573CxrA0X.A00(context, fbUserSession, c99824lLA02, strA0i, c29004DkuA00);
                if (objA00 == c0ay) {
                    return c0ay;
                }
            } else {
                if (i2 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA00);
            }
            return C27697D0h.A00((GraphQLResult) objA00);
        } catch (Exception e) {
            return new C4V(null, e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A01(Context context, FbUserSession fbUserSession, EZI ezi, InterfaceC09350Kg interfaceC09350Kg) {
        C29004Dku c29004DkuA00;
        if (C29004Dku.A02(36, interfaceC09350Kg)) {
            c29004DkuA00 = (C29004Dku) interfaceC09350Kg;
            int i = c29004DkuA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29004DkuA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c29004DkuA00 = C29004Dku.A00(this, interfaceC09350Kg, 36);
            }
        }
        Object objA00 = c29004DkuA00.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c29004DkuA00.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(objA00);
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                C24750yX.A0G(ezi, 0);
                graphQlQueryParamSetA0U.A01(ezi, "data");
                C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C23710BIt.class, "FBQuicksnapAudienceListEditMutation", null, "data", "fbandroid", 667669217, 32, 3395404281L, 3395404281L, false, true));
                C27697D0h c27697D0h = (C27697D0h) C273418w.A0D(this.A00);
                C27573Cxr c27573CxrA0X = AbstractC22357AkI.A0X(this.A01);
                String strA0i = C18P.A0i();
                c29004DkuA00.A01 = c27697D0h;
                c29004DkuA00.A00 = 1;
                objA00 = c27573CxrA0X.A00(context, fbUserSession, c99824lLA02, strA0i, c29004DkuA00);
                if (objA00 == c0ay) {
                    return c0ay;
                }
            } else {
                if (i2 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA00);
            }
            return C27697D0h.A00((GraphQLResult) objA00);
        } catch (Exception e) {
            return new C4V(null, e);
        }
    }
}
