package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.PrivacyContextCoding;

/* loaded from: classes7.dex */
public final class GxY implements MailboxCallback {
    public final /* synthetic */ long A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ C0M4 A03;
    public final /* synthetic */ C0M4 A04;
    public final /* synthetic */ HND A05;
    public final /* synthetic */ C41331rM A06;
    public final /* synthetic */ String A07;

    public GxY(FbUserSession fbUserSession, C0M4 c0m4, C0M4 c0m42, HND hnd, C41331rM c41331rM, String str, long j, long j2) {
        this.A04 = c0m4;
        this.A01 = j;
        this.A00 = j2;
        this.A05 = hnd;
        this.A06 = c41331rM;
        this.A03 = c0m42;
        this.A07 = str;
        this.A02 = fbUserSession;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxNullable mailboxNullable = (MailboxNullable) obj;
        C24750yX.A0G(mailboxNullable, 0);
        PrivacyContext privacyContextNewPrivacyContextNative = PrivacyContextCoding.newPrivacyContextNative(null, "AdvancedCrypto", "2971616476299527");
        C24750yX.A0C(privacyContextNewPrivacyContextNative);
        ECS ecs = (ECS) mailboxNullable.value;
        if (ecs == null || C18N.A04(ecs) <= 0 || ecs.mResultSet.getNullableLong(0, 0) == null) {
            C1070651d c1070651d = (C1070651d) this.A04.get();
            long j = this.A01;
            long j2 = this.A00;
            InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c1070651d, 0);
            C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rA0P);
            int iA02 = AbstractC62092re.A02(c1070751eA07, "runSearchLoadResultAndSurroundingMessagesFromEb");
            C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rA0P, new C35685Gyi(c1070751eA07, privacyContextNewPrivacyContextNative, c1070651d, iA02, 3, j, j2), false), iA02);
            C41331rM c41331rM = this.A06;
            c1070751eA07.addResultCallback(new C35655Gxe(this.A05, privacyContextNewPrivacyContextNative, this.A03, c41331rM, this.A02, this.A07, 1, j));
            return;
        }
        C1070651d c1070651d2 = (C1070651d) this.A04.get();
        long j3 = this.A01;
        long j4 = this.A00;
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P2 = C18N.A0P(c1070651d2, 0);
        C1070751e c1070751eA072 = AbstractC62092re.A07(interfaceExecutorC879147rA0P2);
        int iA022 = AbstractC62092re.A02(c1070751eA072, "runSearchLoadResultAndSurroundingMessages");
        C18N.A1U(C18P.A1V(c1070751eA072, interfaceExecutorC879147rA0P2, new C35685Gyi(c1070751eA072, privacyContextNewPrivacyContextNative, c1070651d2, iA022, 2, j3, j4), false), iA022);
        HND hnd = this.A05;
        Long nullableLong = ecs.mResultSet.getNullableLong(0, 0);
        if (nullableLong == null) {
            throw AnonymousClass001.A0O();
        }
        hnd.Bwk(nullableLong);
    }
}
