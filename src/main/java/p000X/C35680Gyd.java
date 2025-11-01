package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;

/* renamed from: X.Gyd */
/* loaded from: classes7.dex */
public final class C35680Gyd implements MailboxCallback {

    /* renamed from: $t */
    public final int f1990$t;
    public final Object A00;
    public final Object A01;
    public final String A02;

    public C35680Gyd(FbUserSession fbUserSession, C57132hA c57132hA, String str) {
        this.f1990$t = 0;
        this.A01 = c57132hA;
        this.A02 = str;
        this.A00 = fbUserSession;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        String str;
        ThreadKey threadKey;
        C0NH c0nhA0I;
        String strA0x;
        int i;
        String str2;
        switch (this.f1990$t) {
            case 0:
                C5RU c5ru = (C5RU) obj;
                C2RU c2ru = ((C57132hA) this.A01).A08;
                if (c2ru != null) {
                    String str3 = this.A02;
                    C24750yX.A0F(c5ru);
                    AnonymousClass473 anonymousClass473 = (AnonymousClass473) this.A00;
                    C24750yX.A0G(c5ru, 1);
                    int i2 = c5ru.A00;
                    if (i2 == 0) {
                        MailboxFeature mailboxFeatureA0Z = AbstractC22355AkG.A0Z(anonymousClass473, 65699);
                        PrivacyContext privacyContextA00 = AbstractC22357AkI.A0f(c2ru.A03).A00("1036814007366859");
                        EDK edkA01 = EDK.A01(anonymousClass473, c2ru, 23);
                        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeatureA0Z, 0);
                        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, edkA01);
                        if (interfaceExecutorC879147rA0P.CtE(new C35650Gwz(privacyContextA00, mailboxFeatureA0Z, mailboxFutureImplA06, str3, 1))) {
                            return;
                        }
                        mailboxFutureImplA06.cancel(false);
                        return;
                    }
                    String strA00 = AbstractC93724aA.A00(101);
                    if (i2 == 1) {
                        c2ru.A0N(strA00);
                        str = "selective_sync_remediation_failed";
                    } else {
                        if (i2 != 2) {
                            return;
                        }
                        c2ru.A0N(strA00);
                        str = "selective_sync_remediation_no_task_tracked";
                    }
                    c2ru.A0H(str);
                    return;
                }
                return;
            case 1:
                GTG gtg = (GTG) this.A00;
                threadKey = (ThreadKey) this.A01;
                String str4 = this.A02;
                if (!AnonymousClass001.A1U(obj)) {
                    c0nhA0I = C18N.A0I(gtg.A0A);
                    strA0x = AbstractC10760Rg.A0x("Failed to delete messages, threadKey: ", threadKey.A0z(), ", messageId: ", str4);
                    i = 1;
                    str2 = "MsysDeleteMessages";
                    break;
                } else {
                    return;
                }
            default:
                if (!AnonymousClass001.A1U(obj)) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("delete message fail - threadKey ");
                    threadKey = (ThreadKey) this.A01;
                    sbA0k.append(threadKey);
                    sbA0k.append(", messageID ");
                    sbA0k.append(this.A02);
                    c0nhA0I = C18N.A0I(((GTG) this.A00).A0A);
                    strA0x = sbA0k.toString();
                    i = 1;
                    str2 = "MsysDeleteMessage";
                    break;
                } else {
                    return;
                }
        }
        c0nhA0I.DBJ(str2, strA0x, i);
        GTG.A0H(threadKey, str2);
    }

    public C35680Gyd(ThreadKey threadKey, GTG gtg, String str, int i) {
        this.f1990$t = i;
        if (1 - i != 0) {
            this.A00 = gtg;
            this.A01 = threadKey;
            this.A02 = str;
        } else {
            this.A00 = gtg;
            this.A01 = threadKey;
            this.A02 = str;
        }
    }
}
