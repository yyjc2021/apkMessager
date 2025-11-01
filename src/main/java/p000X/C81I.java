package p000X;

import com.facebook.sdk.mca.MailboxSDK$Reply;

/* renamed from: X.81I, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C81I {
    public static final C81I A00 = new C81I();

    public final MailboxSDK$Reply A00(InterfaceC164647mX interfaceC164647mX) {
        C6m0 c6m0;
        String strA01 = C6EQ.A01(interfaceC164647mX);
        if (strA01 == null && ((c6m0 = (C6m0) interfaceC164647mX.B09(C1298369i.A00)) == null || (strA01 = c6m0.A00) == null)) {
            interfaceC164647mX.B09(C148626wL.A00);
            return null;
        }
        MailboxSDK$Reply mailboxSDK$Reply = new MailboxSDK$Reply(strA01);
        mailboxSDK$Reply.replySourceType = 1;
        mailboxSDK$Reply.replyType = interfaceC164647mX.B09(C1298369i.A00) == null ? 0 : 1;
        return mailboxSDK$Reply;
    }
}
