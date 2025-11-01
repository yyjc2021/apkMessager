package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.contacts.graphql.Contact;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.SingletonImmutableSet;

/* renamed from: X.8NI */
/* loaded from: classes5.dex */
public final class C8NI {
    public final FbUserSession A00;
    public final C8ND A01;
    public final C472926b A02;
    public final C8NJ A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C100994nc A07;
    public final C48332Ba A08;

    public C8NI(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A04 = C273518x.A00(16424);
        this.A05 = C273518x.A00(131160);
        this.A01 = (C8ND) C1C7.A02(null, fbUserSession, 66355);
        this.A07 = (C100994nc) C1C7.A02(null, fbUserSession, 49392);
        this.A06 = C273518x.A00(65727);
        this.A03 = (C8NJ) C272118f.A01(66356);
        this.A08 = (C48332Ba) C1C7.A02(null, fbUserSession, 65744);
        this.A02 = (C472926b) AbstractC272018e.A05(16740);
    }

    public final User A00(UserKey userKey) {
        User user;
        Contact contact;
        if (userKey == null) {
            return null;
        }
        User userA00 = this.A08.A00(userKey);
        if (userA00 != null) {
            return userA00;
        }
        Contact contact2 = (Contact) this.A01.A00.AsH(userKey);
        if (contact2 != null) {
            return AbstractC1920093d.A01(contact2);
        }
        C273418w.A07(this.A04).A00();
        C100994nc c100994nc = this.A07;
        ImmutableList immutableListA00 = c100994nc.A00(ImmutableList.m410of(), new SingletonImmutableSet(userKey));
        if (immutableListA00.size() == 1) {
            user = (User) C18N.A0p(immutableListA00);
            if (c100994nc.A01.now() - user.A00 > 86400000) {
                userKey.toString();
                user = null;
            }
        } else {
            user = null;
        }
        if (user == null) {
            try {
                contact = (Contact) this.A03.A00(this.A00, this.A02.A01("messaging fet user handler", userKey.f3830id)).next();
            } catch (Exception e) {
                C273418w.A06(this.A06).softReport("FetchUserHandler", "Exception raised while fetching contact for database.", e);
            }
            if (contact != null) {
                if (C273418w.A00(this.A05) - contact.mLastFetchTime <= 86400000) {
                    return AbstractC1920093d.A01(contact);
                }
                return null;
            }
        }
        return user;
    }
}
