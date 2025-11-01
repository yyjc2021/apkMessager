package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxNullable;
import com.mapbox.mapboxsdk.constants.MapboxConstants;

/* renamed from: X.Ti6, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59093Ti6 implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ long A03;
    public final /* synthetic */ InterfaceC113135Si A04;
    public final /* synthetic */ C1070751e A05;
    public final /* synthetic */ C37781kC A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ String A08;
    public final /* synthetic */ String A09;
    public final /* synthetic */ String A0A;

    public C59093Ti6(InterfaceC113135Si interfaceC113135Si, C1070751e c1070751e, C37781kC c37781kC, String str, String str2, String str3, String str4, int i, int i2, long j, long j2) {
        this.A06 = c37781kC;
        this.A00 = i;
        this.A05 = c1070751e;
        this.A01 = i2;
        this.A03 = j;
        this.A02 = j2;
        this.A07 = str;
        this.A0A = str2;
        this.A08 = str3;
        this.A09 = str4;
        this.A04 = interfaceC113135Si;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        AbstractC1070851f.A06(this.A00);
        C1070751e c1070751e = this.A05;
        MailboxNullable mailboxNullableA0R = AbstractC165617oR.A0R();
        C56229Ryd c56229RydA00 = C56229Ryd.A00(this, MapboxConstants.ANIMATION_DURATION_SHORT);
        L7B l7b = C37781kC.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, c1070751e, mailboxNullableA0R, 0, 1, "MCAMailboxTam", "TamClientNoteReply", c56229RydA00);
    }
}
