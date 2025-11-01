package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxNullable;

/* loaded from: classes5.dex */
public final class AF4 implements MailboxCallback {
    public final /* synthetic */ C56332fO A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ ThreadKey A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ boolean A05;

    public AF4(C56332fO c56332fO, FbUserSession fbUserSession, ThreadKey threadKey, String str, String str2, boolean z) {
        this.A01 = fbUserSession;
        this.A05 = z;
        this.A00 = c56332fO;
        this.A04 = str;
        this.A02 = threadKey;
        this.A03 = str2;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxNullable mailboxNullable = (MailboxNullable) obj;
        C24750yX.A0G(mailboxNullable, 0);
        Number number = (Number) mailboxNullable.value;
        if (number != null) {
            long jLongValue = number.longValue();
            C131266Fs c131266Fs = (C131266Fs) AbstractC29061Hl.A06(this.A01, 66407);
            boolean z = this.A05;
            c131266Fs.A02(new AF3(this.A00, this.A02, this.A04, this.A03, jLongValue, z), jLongValue);
        }
    }
}
