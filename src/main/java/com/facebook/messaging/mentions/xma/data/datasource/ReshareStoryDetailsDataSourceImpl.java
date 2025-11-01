package com.facebook.messaging.mentions.xma.data.datasource;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import p000X.AbstractC22357AkI;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.BGD;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C27573Cxr;
import p000X.C27697D0h;
import p000X.C29004Dku;
import p000X.C4V;
import p000X.C84783ws;
import p000X.C84793wt;
import p000X.InterfaceC09350Kg;

/* loaded from: classes6.dex */
public final class ReshareStoryDetailsDataSourceImpl {
    public final C273418w A01 = C273318u.A00(81941);
    public final C273418w A00 = C273318u.A00(82708);

    /* JADX WARN: Removed duplicated region for block: B:38:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A00(Context context, FbUserSession fbUserSession, String str, InterfaceC09350Kg interfaceC09350Kg) {
        C29004Dku c29004DkuA00;
        ReshareStoryDetailsDataSourceImpl reshareStoryDetailsDataSourceImpl;
        if (C29004Dku.A02(4, interfaceC09350Kg)) {
            c29004DkuA00 = (C29004Dku) interfaceC09350Kg;
            int i = c29004DkuA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29004DkuA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c29004DkuA00 = C29004Dku.A00(this, interfaceC09350Kg, 4);
            }
        }
        Object objA00 = c29004DkuA00.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c29004DkuA00.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(objA00);
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                C24750yX.A0G(str, 0);
                graphQlQueryParamSetA0U.A06("id", str);
                C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(BGD.class, null, "MsgrMontageReshareDetails", null, "fbandroid", null, 69061580, 0, 1569371317L, 1569371317L, false, true));
                c84793wtA0F.A04 = 0L;
                C27573Cxr c27573CxrA0X = AbstractC22357AkI.A0X(this.A01);
                String str2 = ((FbUserSessionImpl) fbUserSession).A02;
                c29004DkuA00.A01 = this;
                c29004DkuA00.A00 = 1;
                objA00 = c27573CxrA0X.A00(context, fbUserSession, c84793wtA0F, str2, c29004DkuA00);
                if (objA00 == c0ay) {
                    return c0ay;
                }
                reshareStoryDetailsDataSourceImpl = this;
            } else {
                if (i2 != 1) {
                    throw AnonymousClass001.A0N();
                }
                reshareStoryDetailsDataSourceImpl = (ReshareStoryDetailsDataSourceImpl) c29004DkuA00.A01;
                C0AX.A01(objA00);
            }
            C273418w.A0G(reshareStoryDetailsDataSourceImpl.A00);
            return C27697D0h.A00((GraphQLResult) objA00);
        } catch (Exception e) {
            return new C4V(null, e);
        }
    }
}
