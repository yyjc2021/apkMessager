package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxNullable;

/* renamed from: X.Thu, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59081Thu implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C1070751e A01;
    public final /* synthetic */ C1070651d A02;
    public final /* synthetic */ Object A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ boolean A05;
    public final /* synthetic */ boolean A06;
    public final /* synthetic */ boolean A07;
    public final /* synthetic */ boolean A08;

    public C59081Thu(C1070751e c1070751e, C1070651d c1070651d, Object obj, String str, int i, boolean z, boolean z2, boolean z3, boolean z4) {
        this.A02 = c1070651d;
        this.A00 = i;
        this.A01 = c1070751e;
        this.A04 = str;
        this.A03 = obj;
        this.A07 = z;
        this.A08 = z2;
        this.A06 = z3;
        this.A05 = z4;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        AbstractC1070851f.A06(this.A00);
        C1070751e c1070751e = this.A01;
        MailboxNullable mailboxNullableA0R = AbstractC165617oR.A0R();
        C56229Ryd c56229RydA00 = C56229Ryd.A00(this, 97);
        L7B l7b = C1070651d.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, c1070751e, mailboxNullableA0R, 0, 1, "MCAMailboxSearch", "SdkQuerySearchAndroidMessengerBcf", c56229RydA00);
    }
}
