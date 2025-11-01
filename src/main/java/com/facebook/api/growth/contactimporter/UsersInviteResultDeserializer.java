package com.facebook.api.growth.contactimporter;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes9.dex */
public class UsersInviteResultDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public UsersInviteResultDeserializer() {
        this.A00 = UsersInviteResult.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x001a. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (UsersInviteResultDeserializer.class) {
            Map map = A00;
            try {
                if (map == null) {
                    A00 = AnonymousClass001.A0w();
                } else {
                    fbJsonFieldA0B = ECJ.A0B(str, map);
                    if (fbJsonFieldA0B == null) {
                    }
                }
                switch (str.hashCode()) {
                    case -1934405144:
                        if (str.equals("invite_status")) {
                            fbJsonFieldA0B = C18Q.A0A(UsersInviteResult.class, "inviteStatus");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1397164189:
                        if (str.equals("normalized_id")) {
                            fbJsonFieldA0B = C18Q.A0A(UsersInviteResult.class, "normalizedId");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 115792:
                        if (str.equals("uid")) {
                            fbJsonFieldA0B = C18Q.A0A(UsersInviteResult.class, "userId");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 96619420:
                        if (str.equals("email")) {
                            fbJsonFieldA0B = C18Q.A0A(UsersInviteResult.class, "email");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    default:
                        fbJsonFieldA0B = null;
                        break;
                }
            } catch (Exception e) {
                Throwables.propagate(e);
                throw C0RU.createAndThrow();
            }
        }
        return fbJsonFieldA0B;
    }
}
