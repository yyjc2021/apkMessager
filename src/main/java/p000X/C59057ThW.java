package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mci.PrivacyContext;

/* renamed from: X.ThW, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59057ThW implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C1070751e A01;
    public final /* synthetic */ PrivacyContext A02;
    public final /* synthetic */ C1070651d A03;
    public final /* synthetic */ Number A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;

    public C59057ThW(C1070751e c1070751e, PrivacyContext privacyContext, C1070651d c1070651d, Number number, String str, String str2, int i) {
        this.A03 = c1070651d;
        this.A00 = i;
        this.A01 = c1070751e;
        this.A02 = privacyContext;
        this.A05 = str;
        this.A04 = number;
        this.A06 = str2;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        AbstractC1070851f.A06(this.A00);
        C1070751e c1070751e = this.A01;
        MailboxNullable mailboxNullableA0x = ECF.A0x(null);
        PrivacyContext privacyContext = this.A02;
        C56229Ryd c56229RydA00 = C56229Ryd.A00(this, 94);
        L7B l7b = C1070651d.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, c1070751e, mailboxNullableA0x, 0, 0, null, privacyContext, "MCAMailboxSearch", "LoadStatusForFilteredQuery", c56229RydA00);
    }
}
