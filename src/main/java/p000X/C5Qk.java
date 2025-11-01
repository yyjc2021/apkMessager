package p000X;

import com.facebook.msys.mca.MailboxCallback;

/* renamed from: X.5Qk, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5Qk {
    public C4AO A00;
    public C4AO A01;

    public C5Qk(C4AO c4ao, C4AO c4ao2) {
        this.A00 = c4ao;
        this.A01 = c4ao2;
    }

    public void A00(MailboxCallback mailboxCallback) {
        this.A00.addResultCallback(mailboxCallback);
    }
}
