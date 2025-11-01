package com.facebook.messaging.quicksnap.data.datasource;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapCreationInfo;
import p000X.AbstractC22357AkI;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.AnonymousClass067;
import p000X.BJL;
import p000X.C06T;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C27573Cxr;
import p000X.C27697D0h;
import p000X.C29004Dku;
import p000X.C4V;
import p000X.C84803wu;
import p000X.C99824lL;
import p000X.InterfaceC09350Kg;

/* loaded from: classes6.dex */
public final class MsgrQuicksnapCreationDataSource {
    public final C273418w A01 = C273318u.A00(81941);
    public final C273418w A00 = C273318u.A00(82708);

    /* JADX WARN: Removed duplicated region for block: B:38:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(Context context, FbUserSession fbUserSession, MsgrQuicksnapCreationInfo msgrQuicksnapCreationInfo, InterfaceC09350Kg interfaceC09350Kg) {
        C29004Dku c29004DkuA00;
        MsgrQuicksnapCreationDataSource msgrQuicksnapCreationDataSource;
        if (C29004Dku.A02(42, interfaceC09350Kg)) {
            c29004DkuA00 = (C29004Dku) interfaceC09350Kg;
            int i = c29004DkuA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29004DkuA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c29004DkuA00 = C29004Dku.A00(this, interfaceC09350Kg, 42);
            }
        }
        Object objA00 = c29004DkuA00.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c29004DkuA00.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(objA00);
                String str = msgrQuicksnapCreationInfo.A02;
                AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
                String str2 = msgrQuicksnapCreationInfo.A04;
                C24750yX.A0G(str2, 0);
                C06T c06tA0Q = AbstractC93734aB.A0Q(anonymousClass067, str2, "client_mutation_id");
                String str3 = msgrQuicksnapCreationInfo.A05;
                C24750yX.A0G(str3, 0);
                C06T.A00(c06tA0Q, str3, "media_id");
                C06T.A00(c06tA0Q, msgrQuicksnapCreationInfo.A03, "caption");
                C24750yX.A0G(str, 0);
                GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, str, "audience_id");
                GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "data");
                C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0E, new C84803wu(BJL.class, "FBQuicksnapCreateMutation", null, "data", "fbandroid", 1750159402, 32, 543936927L, 543936927L, false, true));
                C27573Cxr c27573CxrA0X = AbstractC22357AkI.A0X(this.A01);
                c29004DkuA00.A01 = this;
                c29004DkuA00.A00 = 1;
                objA00 = c27573CxrA0X.A00(context, fbUserSession, c99824lLA02, "uid", c29004DkuA00);
                if (objA00 == c0ay) {
                    return c0ay;
                }
                msgrQuicksnapCreationDataSource = this;
            } else {
                if (i2 != 1) {
                    throw AnonymousClass001.A0N();
                }
                msgrQuicksnapCreationDataSource = (MsgrQuicksnapCreationDataSource) c29004DkuA00.A01;
                C0AX.A01(objA00);
            }
            C273418w.A0G(msgrQuicksnapCreationDataSource.A00);
            return C27697D0h.A00((GraphQLResult) objA00);
        } catch (Exception e) {
            return new C4V(null, e);
        }
    }
}
