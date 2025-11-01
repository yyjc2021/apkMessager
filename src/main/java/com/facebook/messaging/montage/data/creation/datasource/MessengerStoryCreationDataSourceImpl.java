package com.facebook.messaging.montage.data.creation.datasource;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22362AkN;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C23640BGb;
import p000X.C23641BGc;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C27573Cxr;
import p000X.C27697D0h;
import p000X.C29004Dku;
import p000X.C4V;
import p000X.C58472je;
import p000X.C84803wu;
import p000X.C99824lL;
import p000X.EZH;
import p000X.InterfaceC09350Kg;

/* loaded from: classes6.dex */
public final class MessengerStoryCreationDataSourceImpl {
    public final C273418w A01 = C273318u.A00(81941);
    public final C273418w A00 = C273318u.A00(82708);

    /* JADX WARN: Removed duplicated region for block: B:38:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A00(Context context, EZH ezh, FbUserSession fbUserSession, String str, InterfaceC09350Kg interfaceC09350Kg) {
        C29004Dku c29004DkuA00;
        MessengerStoryCreationDataSourceImpl messengerStoryCreationDataSourceImpl;
        if (C29004Dku.A02(14, interfaceC09350Kg)) {
            c29004DkuA00 = (C29004Dku) interfaceC09350Kg;
            int i = c29004DkuA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29004DkuA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c29004DkuA00 = C29004Dku.A00(this, interfaceC09350Kg, 14);
            }
        }
        Object objA00 = c29004DkuA00.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c29004DkuA00.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(objA00);
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                C24750yX.A0G(ezh, 0);
                graphQlQueryParamSetA0U.A01(ezh, "input");
                C84803wu c84803wu = new C84803wu(C23640BGb.class, "MessengerStoryCreateMutation", null, "input", "fbandroid", -682561791, 192, 2468970235L, 2468970235L, false, true);
                AbstractC22362AkN.A1K(graphQlQueryParamSetA0U, c84803wu);
                C99824lL c99824lL = new C99824lL(c84803wu);
                C27573Cxr c27573CxrA0X = AbstractC22357AkI.A0X(this.A01);
                c29004DkuA00.A01 = this;
                c29004DkuA00.A00 = 1;
                objA00 = c27573CxrA0X.A00(context, fbUserSession, c99824lL, str, c29004DkuA00);
                if (objA00 == c0ay) {
                    return c0ay;
                }
                messengerStoryCreationDataSourceImpl = this;
            } else {
                if (i2 != 1) {
                    throw AnonymousClass001.A0N();
                }
                messengerStoryCreationDataSourceImpl = (MessengerStoryCreationDataSourceImpl) c29004DkuA00.A01;
                C0AX.A01(objA00);
            }
            C273418w.A0G(messengerStoryCreationDataSourceImpl.A00);
            return C27697D0h.A00((GraphQLResult) objA00);
        } catch (Exception e) {
            return new C4V(null, e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A01(Context context, FbUserSession fbUserSession, C58472je c58472je, String str, InterfaceC09350Kg interfaceC09350Kg) {
        C29004Dku c29004DkuA00;
        MessengerStoryCreationDataSourceImpl messengerStoryCreationDataSourceImpl;
        if (C29004Dku.A02(15, interfaceC09350Kg)) {
            c29004DkuA00 = (C29004Dku) interfaceC09350Kg;
            int i = c29004DkuA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29004DkuA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c29004DkuA00 = C29004Dku.A00(this, interfaceC09350Kg, 15);
            }
        }
        Object objA00 = c29004DkuA00.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c29004DkuA00.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(objA00);
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                C24750yX.A0G(c58472je, 0);
                graphQlQueryParamSetA0U.A01(c58472je, "input");
                C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C23641BGc.class, "MessengerStoryCreationMusicRegistration", null, null, "fbandroid", -68403039, 0, 4102171028L, 4102171028L, false, true));
                C27573Cxr c27573CxrA0X = AbstractC22357AkI.A0X(this.A01);
                c29004DkuA00.A01 = this;
                c29004DkuA00.A00 = 1;
                objA00 = c27573CxrA0X.A00(context, fbUserSession, c99824lLA02, str, c29004DkuA00);
                if (objA00 == c0ay) {
                    return c0ay;
                }
                messengerStoryCreationDataSourceImpl = this;
            } else {
                if (i2 != 1) {
                    throw AnonymousClass001.A0N();
                }
                messengerStoryCreationDataSourceImpl = (MessengerStoryCreationDataSourceImpl) c29004DkuA00.A01;
                C0AX.A01(objA00);
            }
            C273418w.A0G(messengerStoryCreationDataSourceImpl.A00);
            return C27697D0h.A00((GraphQLResult) objA00);
        } catch (Exception e) {
            return new C4V(null, e);
        }
    }
}
