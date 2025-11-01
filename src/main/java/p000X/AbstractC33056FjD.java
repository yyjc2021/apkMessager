package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.contactstab.plugins.loader.montage.ContactsTabMontageLoader;
import redex.C$StoreFenceHelper;

/* renamed from: X.FjD, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33056FjD {
    public static ContactsTabMontageLoader A00(Context context, FbUserSession fbUserSession, C33746Fuv c33746Fuv) {
        AbstractC93764aE.A0j(1, context, c33746Fuv, fbUserSession);
        ContactsTabMontageLoader contactsTabMontageLoader = new ContactsTabMontageLoader();
        contactsTabMontageLoader.A00 = context;
        contactsTabMontageLoader.A08 = c33746Fuv;
        contactsTabMontageLoader.A01 = fbUserSession;
        contactsTabMontageLoader.A02 = AbstractC29061Hl.A02(fbUserSession, 100810);
        contactsTabMontageLoader.A04 = AbstractC29061Hl.A02(fbUserSession, 100809);
        contactsTabMontageLoader.A05 = AbstractC29061Hl.A02(fbUserSession, 83033);
        contactsTabMontageLoader.A03 = AbstractC29061Hl.A02(fbUserSession, 83097);
        contactsTabMontageLoader.A0A = new C30219EDq(contactsTabMontageLoader, 1);
        contactsTabMontageLoader.A0B = true;
        EDW edw = EDW.A04;
        contactsTabMontageLoader.A07 = edw;
        EDV edv = new EDV();
        edv.A03 = edw;
        contactsTabMontageLoader.A06 = EDU.A00(edv, "montageLoaderState");
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return contactsTabMontageLoader;
    }
}
