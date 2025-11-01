package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mci.PrivacyContext;

/* renamed from: X.ThX, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59058ThX implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ C1070751e A02;
    public final /* synthetic */ PrivacyContext A03;
    public final /* synthetic */ C1070651d A04;
    public final /* synthetic */ Number A05;
    public final /* synthetic */ String A06;

    public C59058ThX(C1070751e c1070751e, PrivacyContext privacyContext, C1070651d c1070651d, Number number, String str, int i, int i2) {
        this.A04 = c1070651d;
        this.A00 = i;
        this.A02 = c1070751e;
        this.A03 = privacyContext;
        this.A01 = i2;
        this.A06 = str;
        this.A05 = number;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        AbstractC1070851f.A06(this.A00);
        C1070751e c1070751e = this.A02;
        MailboxNullable mailboxNullableA0x = ECF.A0x(null);
        PrivacyContext privacyContext = this.A03;
        C56229Ryd c56229RydA00 = C56229Ryd.A00(this, 96);
        L7B l7b = C1070651d.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, c1070751e, mailboxNullableA0x, 0, 0, null, privacyContext, "MCAMailboxSearch", "MessageSearchResults", c56229RydA00);
    }
}
