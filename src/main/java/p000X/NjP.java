package p000X;

import com.facebook.contacts.model.PhonebookContact;
import com.facebook.contacts.upload.ContactsUploadServiceHandler;

/* loaded from: classes9.dex */
public final class NjP implements InterfaceC50447OTc {
    public final /* synthetic */ ContactsUploadServiceHandler A00;

    public NjP(ContactsUploadServiceHandler contactsUploadServiceHandler) {
        this.A00 = contactsUploadServiceHandler;
    }

    @Override // p000X.InterfaceC50447OTc
    public /* bridge */ /* synthetic */ Long AT1(Object obj) {
        return C18O.A0c(((PhonebookContact) obj).A0B);
    }
}
