package p000X;

import com.facebook.msys.cql.dataclasses.ReadOnlyMessageMetadataDataclassAdapter;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.util.NotificationScope;
import com.facebook.tam.mca.MailboxTamJNI;

/* renamed from: X.EGg, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30278EGg implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ int A02;
    public final /* synthetic */ long A03;
    public final /* synthetic */ long A04;
    public final /* synthetic */ InterfaceC113135Si A05;
    public final /* synthetic */ C1070751e A06;
    public final /* synthetic */ C37781kC A07;
    public final /* synthetic */ Number A08;
    public final /* synthetic */ Number A09;
    public final /* synthetic */ String A0A;
    public final /* synthetic */ String A0B;
    public final /* synthetic */ String A0C;
    public final /* synthetic */ String A0D;
    public final /* synthetic */ boolean A0E;

    public C30278EGg(InterfaceC113135Si interfaceC113135Si, C1070751e c1070751e, C37781kC c37781kC, Number number, Number number2, String str, String str2, String str3, String str4, int i, int i2, int i3, long j, long j2, boolean z) {
        this.A07 = c37781kC;
        this.A01 = i;
        this.A06 = c1070751e;
        this.A02 = i2;
        this.A00 = i3;
        this.A04 = j;
        this.A03 = j2;
        this.A0D = str;
        this.A05 = interfaceC113135Si;
        this.A0A = str2;
        this.A0B = str3;
        this.A0C = str4;
        this.A09 = number;
        this.A08 = number2;
        this.A0E = z;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        AbstractC1070851f.A06(this.A01);
        String strA1G = ECF.A1G(C37781kC.A00, 23);
        NotificationScope notificationScopeA00 = ECO.A00(mailbox.getSessionedNotificationCenterCallbackManager(), this, strA1G, 46);
        this.A06.setNotification(strA1G, notificationScopeA00);
        MailboxTamJNI.dispatchVIIJJOOOOOOOOOOOZZ(2, this.A02, this.A00, this.A04, this.A03, mailbox, this.A0D, ReadOnlyMessageMetadataDataclassAdapter.INSTANCE.toNullableRawObject(this.A05), this.A0A, this.A0B, this.A0C, null, this.A09, null, this.A08, notificationScopeA00, this.A0E, false);
    }
}
