package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.contacts.graphql.Contact;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.google.common.base.MoreObjects;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes5.dex */
public final class A94 implements InterfaceC876346d {
    public static final C28051Cd A03 = (C28051Cd) AbstractC28041Cc.A05.A06("contacts_db_in_bug_report");
    public final C0M4 A02 = AbstractC93744aC.A0F();
    public final C8NJ A01 = (C8NJ) C272118f.A01(66356);
    public final C472926b A00 = (C472926b) AbstractC272018e.A05(16740);

    @Override // p000X.InterfaceC876346d
    public MMV getExtraFileFromWorkerThread(FbUserSession fbUserSession, File file) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        if (!C18N.A1W((FbSharedPreferences) this.A02.get(), A03)) {
            return new LVO("Contacts DB inclusion disabled in preferences");
        }
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            PrintWriter printWriter = new PrintWriter(fileOutputStream);
            try {
                C8N2 c8n2A00 = this.A01.A00(fbUserSession, this.A00.A00("contacts db bug report"));
                while (c8n2A00.hasNext()) {
                    Contact contact = (Contact) c8n2A00.next();
                    MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(contact);
                    stringHelper.add("name", contact.mName);
                    stringHelper.add("fbid", contact.mProfileFbid);
                    stringHelper.add("pushable", contact.mIsMobilePushable);
                    stringHelper.add("contactRelationshipStatus", contact.mContactRelationshipStatus.name());
                    stringHelper.add("type", contact.mContactProfileType);
                    printWriter.write(stringHelper.toString());
                    printWriter.write("\n");
                }
                printWriter.flush();
                printWriter.close();
                fileOutputStream.close();
                return LVP.A00;
            } finally {
            }
        } catch (Throwable th) {
            try {
                fileOutputStream.close();
                throw th;
            } finally {
                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th);
            }
        }
    }

    @Override // p000X.InterfaceC876346d
    public String getFilename() {
        return "contacts_db.txt";
    }

    @Override // p000X.InterfaceC876346d
    public boolean getShouldSendSynchronously__DO_NOT_USE_OR_YOU_WILL_GET_FIRED() {
        AbstractC93764aE.A0i();
        return !C18N.A1X(C1CO.A08(), 2342153590447997567L);
    }

    @Override // p000X.InterfaceC876346d
    public String getTag() {
        return "ContactsDb";
    }

    @Override // p000X.InterfaceC876346d
    public boolean isMemoryIntensive() {
        return false;
    }

    @Override // p000X.InterfaceC876346d
    public boolean isUserIdentifiable() {
        return false;
    }

    @Override // p000X.InterfaceC876346d
    public void prepareDataForWriting(FbUserSession fbUserSession) {
    }
}
