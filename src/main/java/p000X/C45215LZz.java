package p000X;

import com.facebook.contacts.interfaces.model.ContactsUploadState;
import com.facebook.contacts.upload.ContactsUploadRunner;
import com.facebook.fbservice.service.OperationResult;

/* renamed from: X.LZz */
/* loaded from: classes9.dex */
public final class C45215LZz extends C3CM {
    public final /* synthetic */ ContactsUploadRunner A00;

    public C45215LZz(ContactsUploadRunner contactsUploadRunner) {
        this.A00 = contactsUploadRunner;
    }

    @Override // p000X.C3CM
    public void A00(OperationResult operationResult) {
        ContactsUploadRunner.A00((ContactsUploadState) operationResult.A0A(), this.A00);
    }
}
