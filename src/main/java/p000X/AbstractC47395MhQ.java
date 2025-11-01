package p000X;

import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.MhQ, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47395MhQ {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v2 */
    public static final void A00(MailboxCallback mailboxCallback, MailboxCallback mailboxCallback2, C46268LvK c46268LvK, Integer num, String str, String str2, long j, long j2, long j3, boolean z) {
        C49645Nsf c49645Nsf;
        ?? r3;
        C4KV c4kv;
        C24750yX.A0G(c46268LvK, 5);
        if (str2 == null) {
            c49645Nsf = new C49645Nsf(mailboxCallback, mailboxCallback2, c46268LvK, num, str2, str, j2, j3, j, z);
            r3 = 0;
            c4kv = c46268LvK.mMailboxApiHandleMetaProvider;
        } else {
            if (num != null) {
                if (num != C0RG.A01 && num != C0RG.A0C) {
                    if (num == C0RG.A00) {
                        c46268LvK.A00(new C49643Nsd(mailboxCallback, mailboxCallback2, c46268LvK, str, str2, 1, j2, j3, j, z), str2);
                        return;
                    }
                }
                c49645Nsf = new C49645Nsf(mailboxCallback, mailboxCallback2, c46268LvK, num, str2, str, j2, j3, j, z);
                r3 = 0;
                c4kv = c46268LvK.mMailboxApiHandleMetaProvider;
            }
            r3 = 0;
            c49645Nsf = new C49645Nsf(new C49643Nsd(mailboxCallback, mailboxCallback2, c46268LvK, str, str2, 0, j, j2, j3, z), mailboxCallback2, c46268LvK, null, null, str, j2, j3, j, z);
            c4kv = c46268LvK.mMailboxApiHandleMetaProvider;
        }
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c4kv.ARm(r3);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, c49645Nsf);
        if (interfaceExecutorC879147rARm.CtE(new L7O(c46268LvK, mailboxFutureImplA06, str, 5))) {
            return;
        }
        mailboxFutureImplA06.cancel(r3);
    }
}
