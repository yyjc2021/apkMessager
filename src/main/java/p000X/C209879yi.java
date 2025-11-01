package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.contacts.graphql.Contact;
import com.facebook.contacts.server.FetchMultipleContactsByFbidParams;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.collect.SingletonImmutableSet;

/* renamed from: X.9yi */
/* loaded from: classes5.dex */
public final class C209879yi {
    public static User A00(FbUserSession fbUserSession, String str) {
        UserKey userKeyA0a = C18N.A0a(str);
        User userA00 = ((C8NI) C1C7.A04(fbUserSession, 67903)).A00(userKeyA0a);
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        if (userA00 != null) {
            return userA00;
        }
        try {
            return AbstractC1920093d.A01((Contact) C18N.A0p(((C176628Mo) C1C7.A04(fbUserSession, 66346)).A01(new FetchMultipleContactsByFbidParams(EnumC28211Dd.A05, new SingletonImmutableSet(userKeyA0a))).A01));
        } catch (Exception e) {
            MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
            C18960nH.A0H("SecureMessageFetchUserUtil", mobileConfigUnsafeContext.Ac4(36310856115947101L) ? "Failed to fetch contact" : AbstractC10760Rg.A12("Failed to fetch contact", ":", str, ":", e.getMessage()), e);
            String strA0Z = AbstractC10760Rg.A0Z("Contact is null: ", str);
            if (!mobileConfigUnsafeContext.Ac4(36310856115947101L)) {
                strA0Z = AbstractC10760Rg.A0k(strA0Z, ":", str);
            }
            C18960nH.A0E("SecureMessageFetchUserUtil", strA0Z);
            C1CP c1cp = new C1CP();
            c1cp.A01(userKeyA0a.type, userKeyA0a.f3830id);
            return new User(c1cp);
        }
    }
}
