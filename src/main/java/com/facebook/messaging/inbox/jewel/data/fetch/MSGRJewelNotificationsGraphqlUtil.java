package com.facebook.messaging.inbox.jewel.data.fetch;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import java.util.List;
import p000X.AbstractC10760Rg;
import p000X.AbstractC119455kA;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C0AK;
import p000X.C0AW;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C122725q8;
import p000X.C153887Hb;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C29006Dkw;
import p000X.C2AH;
import p000X.C5L7;
import p000X.C84783ws;
import p000X.C84803wu;
import p000X.C8q0;
import p000X.C99824lL;
import p000X.InterfaceC09350Kg;

/* loaded from: classes4.dex */
public final class MSGRJewelNotificationsGraphqlUtil {
    public final Context A00;

    public MSGRJewelNotificationsGraphqlUtil(Context context) {
        C24750yX.A0G(context, 1);
        this.A00 = context;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x000f  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(FbUserSession fbUserSession, String str, String str2, InterfaceC09350Kg interfaceC09350Kg, int i) {
        boolean z;
        C8q0 c8q0;
        Object c0ak;
        if (interfaceC09350Kg instanceof C8q0) {
            z = ((C8q0) interfaceC09350Kg).f424$t == 2;
        }
        if (z) {
            c8q0 = (C8q0) interfaceC09350Kg;
            int i2 = c8q0.A00;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c8q0.A00 = i2 - Integer.MIN_VALUE;
            } else {
                c8q0 = new C8q0(this, interfaceC09350Kg, 2);
            }
        }
        Object objA00 = c8q0.A01;
        C0AY c0ay = C0AY.A02;
        int i3 = c8q0.A00;
        try {
            if (i3 == 0) {
                C0AX.A01(objA00);
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                C24750yX.A0G(str, 0);
                graphQlQueryParamSetA0U.A06("locale", str);
                C24750yX.A0G(str2, 0);
                graphQlQueryParamSetA0U.A06("since_timestamp", str2);
                graphQlQueryParamSetA0U.A05("max_results", Integer.valueOf(i));
                C2AH c2ahA00 = AbstractC119455kA.A00(AbstractC93744aC.A0T(fbUserSession, C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C122725q8.class, null, "MSGRJewelNotificationsLoadJewelsQuery", null, "fbandroid", null, 900470099, 0, 2739627214L, 2739627214L, false, true))));
                c8q0.A00 = 1;
                objA00 = C5L7.A00(c2ahA00, c8q0);
                if (objA00 == c0ay) {
                    return c0ay;
                }
            } else {
                if (i3 != 1) {
                    throw AnonymousClass001.A0N();
                }
                if (objA00 instanceof C0AK) {
                    C0AX.A01(objA00);
                }
            }
            c0ak = (C122725q8) objA00;
        } catch (Throwable th) {
            c0ak = new C0AK(th);
        }
        Throwable thA00 = C0AW.A00(c0ak);
        if (thA00 != null) {
            C18960nH.A0F("MSGRJewelNotificationsGraphqlUtil", AbstractC10760Rg.A1C("loadJewels fetch failed with error: ", thA00));
        }
        if (c0ak instanceof C0AK) {
            return null;
        }
        return c0ak;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A01(FbUserSession fbUserSession, List list, InterfaceC09350Kg interfaceC09350Kg) {
        C29006Dkw c29006Dkw;
        Object c0ak;
        if (C29006Dkw.A02(28, interfaceC09350Kg)) {
            c29006Dkw = (C29006Dkw) interfaceC09350Kg;
            int i = c29006Dkw.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29006Dkw.A00 = i - Integer.MIN_VALUE;
            } else {
                c29006Dkw = new C29006Dkw(this, interfaceC09350Kg, 28);
            }
        }
        Object objA00 = c29006Dkw.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c29006Dkw.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(objA00);
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                graphQlQueryParamSetA0U.A07("jewel_notif_data", C18N.A0d(list));
                C2AH c2ahA00 = AbstractC119455kA.A00(AbstractC93744aC.A0T(fbUserSession, C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C153887Hb.class, "MSGRJewelRegisterClientNotificationsMutation", null, null, "fbandroid", 1266600064, 0, 1648812887L, 1648812887L, false, true))));
                c29006Dkw.A00 = 1;
                objA00 = C5L7.A00(c2ahA00, c29006Dkw);
                if (objA00 == c0ay) {
                    return c0ay;
                }
            } else {
                if (i2 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA00);
            }
            c0ak = (C153887Hb) objA00;
        } catch (Throwable th) {
            c0ak = new C0AK(th);
        }
        Throwable thA00 = C0AW.A00(c0ak);
        if (thA00 != null) {
            C18960nH.A0F("MSGRJewelNotificationsGraphqlUtil", AbstractC10760Rg.A1C("registerClientNotifications fetch failed with error: ", thA00));
        }
        if (c0ak instanceof C0AK) {
            return null;
        }
        return c0ak;
    }
}
