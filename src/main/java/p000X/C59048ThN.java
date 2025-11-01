package p000X;

import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxNullable;

/* renamed from: X.ThN, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59048ThN implements MailboxCallback {
    public final /* synthetic */ long A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ C56332fO A03;
    public final /* synthetic */ EnumC77263iL A04;
    public final /* synthetic */ EnumC56823SXl A05;
    public final /* synthetic */ TTy A06;

    public C59048ThN(C56332fO c56332fO, EnumC77263iL enumC77263iL, EnumC56823SXl enumC56823SXl, TTy tTy, long j, long j2, long j3) {
        this.A06 = tTy;
        this.A03 = c56332fO;
        this.A00 = j;
        this.A01 = j2;
        this.A02 = j3;
        this.A05 = enumC56823SXl;
        this.A04 = enumC77263iL;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        String string;
        Object obj2;
        MailboxNullable mailboxNullable = (MailboxNullable) obj;
        C56332fO c56332fO = this.A03;
        C24750yX.A0F(c56332fO);
        if (mailboxNullable == null || (obj2 = mailboxNullable.value) == null || (string = obj2.toString()) == null) {
            string = "-1";
        }
        long j = this.A00;
        long j2 = this.A01;
        long j3 = this.A02;
        EnumC56823SXl enumC56823SXl = this.A05;
        EnumC77263iL enumC77263iL = this.A04;
        S9U s9u = new S9U();
        s9u.A07("thread_id", string);
        s9u.A06("options_added", Long.valueOf(j));
        s9u.A06("options_selected", Long.valueOf(j2));
        s9u.A06("options_unselected", Long.valueOf(j3));
        AbstractC56225RyY.A1C(enumC56823SXl, enumC77263iL, c56332fO, s9u);
    }
}
