package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.contactstab.plugins.loader.activenow.ContactsTabActiveNowLoader;
import redex.C$StoreFenceHelper;

/* renamed from: X.FjC, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33055FjC {
    public static ContactsTabActiveNowLoader A00(Context context, FbUserSession fbUserSession, C33746Fuv c33746Fuv) {
        C18Q.A0W(context, c33746Fuv, fbUserSession);
        ContactsTabActiveNowLoader contactsTabActiveNowLoader = new ContactsTabActiveNowLoader();
        contactsTabActiveNowLoader.A00 = context;
        contactsTabActiveNowLoader.A06 = c33746Fuv;
        contactsTabActiveNowLoader.A01 = fbUserSession;
        contactsTabActiveNowLoader.A02 = C273318u.A01(context, 98341);
        contactsTabActiveNowLoader.A03 = C273518x.A00(65608);
        contactsTabActiveNowLoader.A04 = C273318u.A01(context, 67046);
        contactsTabActiveNowLoader.A05 = EnumC32435FKc.A03;
        contactsTabActiveNowLoader.A07 = new C30228EDz(contactsTabActiveNowLoader, 1);
        contactsTabActiveNowLoader.A08 = new C30227EDy(contactsTabActiveNowLoader, 1);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return contactsTabActiveNowLoader;
    }
}
