package p000X;

import com.facebook.msys.cql.dataclasses.ReadOnlyMessageMetadataDataclassAdapter;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.util.NotificationScope;
import com.facebook.tam.mca.MailboxTamJNI;

/* renamed from: X.Gxr, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35668Gxr implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ int A02;
    public final /* synthetic */ long A03;
    public final /* synthetic */ InterfaceC113135Si A04;
    public final /* synthetic */ C1070751e A05;
    public final /* synthetic */ C37781kC A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ String A08;
    public final /* synthetic */ String A09;
    public final /* synthetic */ String A0A;
    public final /* synthetic */ String A0B;
    public final /* synthetic */ byte[] A0C;

    public C35668Gxr(InterfaceC113135Si interfaceC113135Si, C1070751e c1070751e, C37781kC c37781kC, String str, String str2, String str3, String str4, String str5, byte[] bArr, int i, int i2, int i3, long j) {
        this.A06 = c37781kC;
        this.A01 = i;
        this.A05 = c1070751e;
        this.A00 = i2;
        this.A02 = i3;
        this.A03 = j;
        this.A0B = str;
        this.A0A = str2;
        this.A09 = str3;
        this.A0C = bArr;
        this.A08 = str4;
        this.A07 = str5;
        this.A04 = interfaceC113135Si;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        AbstractC1070851f.A06(this.A01);
        String strA1G = ECF.A1G(C37781kC.A00, 38);
        NotificationScope notificationScopeA00 = ECO.A00(mailbox.getSessionedNotificationCenterCallbackManager(), this, strA1G, 47);
        this.A05.setNotification(strA1G, notificationScopeA00);
        MailboxTamJNI.dispatchVIIJOOOOOOOOOOOOOOOOO(12, this.A00, this.A02, this.A03, mailbox, "fb_sticker", this.A0B, this.A0A, this.A09, this.A0C, this.A08, null, this.A07, ReadOnlyMessageMetadataDataclassAdapter.INSTANCE.toNullableRawObject(this.A04), null, null, null, null, null, null, notificationScopeA00);
    }
}
