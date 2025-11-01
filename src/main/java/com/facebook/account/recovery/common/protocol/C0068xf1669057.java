package com.facebook.account.recovery.common.protocol;

import com.facebook.account.recovery.common.protocol.AccountRecoveryShortUrlHandlerMethodResult;
import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* renamed from: com.facebook.account.recovery.common.protocol.AccountRecoveryShortUrlHandlerMethodResult_UrlHandlerResultDeserializer */
/* loaded from: classes9.dex */
public class C0068xf1669057 extends FbJsonDeserializer {
    public static Map A00;

    public C0068xf1669057() {
        this.A00 = AccountRecoveryShortUrlHandlerMethodResult.UrlHandlerResult.class;
    }

    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (C0068xf1669057.class) {
            Map map = A00;
            try {
                if (map == null) {
                    A00 = AnonymousClass001.A0w();
                } else {
                    fbJsonFieldA0B = ECJ.A0B(str, map);
                    if (fbJsonFieldA0B == null) {
                    }
                }
                int iHashCode = str.hashCode();
                if (iHashCode != -2074075860) {
                    if (iHashCode == 1729103199 && str.equals("is_code_valid")) {
                        fbJsonFieldA0B = C18Q.A0A(AccountRecoveryShortUrlHandlerMethodResult.UrlHandlerResult.class, "mIsCodeValid");
                        A00.put(str, fbJsonFieldA0B);
                    }
                    fbJsonFieldA0B = null;
                } else {
                    if (str.equals("long_url")) {
                        fbJsonFieldA0B = C18Q.A0A(AccountRecoveryShortUrlHandlerMethodResult.UrlHandlerResult.class, "mLongUrl");
                        A00.put(str, fbJsonFieldA0B);
                    }
                    fbJsonFieldA0B = null;
                }
            } catch (Exception e) {
                Throwables.propagate(e);
                throw C0RU.createAndThrow();
            }
        }
        return fbJsonFieldA0B;
    }
}
