package p000X;

import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;

/* renamed from: X.Nsf, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49645Nsf implements MailboxCallback {
    public final /* synthetic */ long A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ MailboxCallback A03;
    public final /* synthetic */ MailboxCallback A04;
    public final /* synthetic */ C46268LvK A05;
    public final /* synthetic */ Integer A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ String A08;
    public final /* synthetic */ boolean A09;

    public C49645Nsf(MailboxCallback mailboxCallback, MailboxCallback mailboxCallback2, C46268LvK c46268LvK, Integer num, String str, String str2, long j, long j2, long j3, boolean z) {
        this.A03 = mailboxCallback;
        this.A08 = str;
        this.A09 = z;
        this.A05 = c46268LvK;
        this.A02 = j;
        this.A07 = str2;
        this.A06 = num;
        this.A01 = j2;
        this.A00 = j3;
        this.A04 = mailboxCallback2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        String str;
        C5Qk c5QkA01;
        ECS ecsA0n = AbstractC22354AkF.A0n((MailboxNullable) obj);
        if (ecsA0n != null && C18N.A04(ecsA0n) >= 1) {
            int iA04 = C18N.A04(ecsA0n);
            for (int i = 0; i < iA04; i++) {
                if (ecsA0n.mResultSet.getBoolean(i, 3) && ((str = this.A08) == null || str.equals(AbstractC22357AkI.A0q(ecsA0n, i)) || str.equals(AbstractC22357AkI.A0r(ecsA0n, i)))) {
                    boolean z = this.A09;
                    C46268LvK c46268LvK = this.A05;
                    if (z) {
                        long j = this.A02;
                        String str2 = this.A07;
                        long jA02 = ECS.A02(ecsA0n, i);
                        Integer num = this.A06;
                        if (num == null) {
                            num = C0RG.A01;
                        }
                        int iA00 = AbstractC47394MhP.A00(num);
                        if (str == null) {
                            str = "";
                        }
                        long j2 = this.A01;
                        long j3 = this.A00;
                        MailboxCallback mailboxCallback = this.A03;
                        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c46268LvK, 0);
                        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, mailboxCallback);
                        C18P.A1A(mailboxFutureImplA06, interfaceExecutorC879147rA0P, new C49640Nsa(mailboxFutureImplA06, c46268LvK, str2, str, iA00, j, jA02, j2, j3), false);
                        c5QkA01 = mailboxFutureImplA06;
                    } else {
                        long j4 = this.A00;
                        long j5 = this.A02;
                        String str3 = this.A07;
                        long j6 = this.A01;
                        long jA022 = ECS.A02(ecsA0n, i);
                        long j7 = ecsA0n.mResultSet.getLong(i, 0);
                        Integer num2 = this.A06;
                        if (num2 == null) {
                            num2 = C0RG.A01;
                        }
                        int iA002 = AbstractC47394MhP.A00(num2);
                        if (str == null) {
                            str = "";
                        }
                        c5QkA01 = c46268LvK.A01(this.A03, this.A04, null, str3, str, iA002, j4, j5, j6, jA022, j7, false);
                    }
                    C24750yX.A0F(c5QkA01);
                    return;
                }
            }
        }
        this.A03.onCompletion(true);
    }
}
