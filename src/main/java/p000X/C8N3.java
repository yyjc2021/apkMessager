package p000X;

import com.facebook.contacts.graphql.Contact;
import com.facebook.user.model.UserKey;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableSet;

/* renamed from: X.8N3, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class C8N3 {
    public static ImmutableSet A00(Contact contact) {
        String str = contact.mProfileFbid;
        if (str == null && contact.mContactId == null) {
            Preconditions.checkArgument(false);
            throw C0RU.createAndThrow();
        }
        C1F6 c1f6 = new C1F6();
        if (str != null) {
            c1f6.A08(new UserKey(EnumC27841Bf.FACEBOOK, str));
        }
        String str2 = contact.mContactId;
        if (str2 != null) {
            c1f6.A08(new UserKey(EnumC27841Bf.FACEBOOK_CONTACT, str2));
        }
        return c1f6.build();
    }
}
