package p000X;

import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;

/* renamed from: X.Nsd, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49643Nsd implements MailboxCallback {

    /* renamed from: $t */
    public final int f2930$t;
    public final long A00;
    public final long A01;
    public final long A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final String A06;
    public final String A07;
    public final boolean A08;

    public C49643Nsd(MailboxCallback mailboxCallback, MailboxCallback mailboxCallback2, C46268LvK c46268LvK, String str, String str2, int i, long j, long j2, long j3, boolean z) {
        this.f2930$t = i;
        this.A04 = c46268LvK;
        if (i != 0) {
            this.A06 = str;
            this.A08 = z;
            this.A01 = j;
            this.A07 = str2;
            this.A02 = j2;
            this.A00 = j3;
        } else {
            this.A00 = j;
            this.A01 = j2;
            this.A06 = str;
            this.A02 = j3;
            this.A07 = str2;
            this.A08 = z;
        }
        this.A03 = mailboxCallback;
        this.A05 = mailboxCallback2;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        if (this.f2930$t == 0) {
            if (AnonymousClass001.A1U(obj)) {
                C46268LvK c46268LvK = (C46268LvK) this.A04;
                long j = this.A00;
                long j2 = this.A01;
                String str = this.A06;
                long j3 = this.A02;
                String str2 = this.A07;
                c46268LvK.A00(new C49643Nsd((MailboxCallback) this.A03, (MailboxCallback) this.A05, c46268LvK, str, str2, 1, j2, j3, j, this.A08), str2);
                return;
            }
            return;
        }
        ECS ecsA0n = AbstractC22354AkF.A0n((MailboxNullable) obj);
        if (ecsA0n == null || C18N.A04(ecsA0n) < 1) {
            return;
        }
        long j4 = ecsA0n.mResultSet.getLong(0, 0);
        C46268LvK c46268LvK2 = (C46268LvK) this.A04;
        String str3 = this.A06;
        boolean z = this.A08;
        long j5 = this.A01;
        C49644Nse c49644Nse = new C49644Nse((MailboxCallback) this.A03, (MailboxCallback) this.A05, c46268LvK2, str3, this.A07, j5, j4, this.A02, this.A00, z);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c46268LvK2, 0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, c49644Nse);
        if (interfaceExecutorC879147rA0P.CtE(new Ns7(c46268LvK2, mailboxFutureImplA06, str3, 3, j4))) {
            return;
        }
        mailboxFutureImplA06.cancel(false);
    }
}
