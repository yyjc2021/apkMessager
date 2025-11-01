package p000X;

import com.facebook.messaging.notify.minos.plugins.pushdatahandler.MessengerMinosPushDataHandlerImpl;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;

/* renamed from: X.Nsh, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49647Nsh implements MailboxCallback {
    public final /* synthetic */ long A00;
    public final /* synthetic */ MessengerMinosPushDataHandlerImpl A01;
    public final /* synthetic */ C46263LvF A02;
    public final /* synthetic */ Long A03;
    public final /* synthetic */ Long A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ C03G A07;
    public final /* synthetic */ byte[] A08;
    public final /* synthetic */ byte[] A09;
    public final /* synthetic */ byte[] A0A;
    public final /* synthetic */ byte[] A0B;

    public C49647Nsh(MessengerMinosPushDataHandlerImpl messengerMinosPushDataHandlerImpl, C46263LvF c46263LvF, Long l, Long l2, String str, String str2, C03G c03g, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, long j) {
        this.A07 = c03g;
        this.A01 = messengerMinosPushDataHandlerImpl;
        this.A06 = str;
        this.A02 = c46263LvF;
        this.A03 = l;
        this.A0A = bArr;
        this.A08 = bArr2;
        this.A0B = bArr3;
        this.A09 = bArr4;
        this.A04 = l2;
        this.A05 = str2;
        this.A00 = j;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        C03G c03g = this.A07;
        Object obj2 = ((MailboxNullable) obj).value;
        c03g.element = obj2;
        if (obj2 == null) {
            C18960nH.A0E("MessengerMinosPushDataHandlerImpl", "Failed to create thread identifier");
            MessengerMinosPushDataHandlerImpl.A00(this.A01).A01(this.A06, "Failed to create thread identifier");
            return;
        }
        C03G c03gA0x = AbstractC22352AkD.A0x();
        MessengerMinosPushDataHandlerImpl messengerMinosPushDataHandlerImpl = this.A01;
        C48650NEo c48650NEoA00 = MessengerMinosPushDataHandlerImpl.A00(messengerMinosPushDataHandlerImpl);
        String str = this.A06;
        Number numberA0m = C18N.A0m(str, c48650NEoA00.A01);
        if (numberA0m != null) {
            AbstractC93744aC.A0O(c48650NEoA00.A00).flowMarkPoint(numberA0m.longValue(), "mek_key_fetch_start");
        }
        C46263LvF c46263LvF = this.A02;
        Long l = this.A03;
        long jLongValue = l.longValue();
        byte[] bArr = this.A0A;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c46263LvF.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new Ns6(2, jLongValue, c46263LvF, bArr, mailboxFutureImplA04), false);
        mailboxFutureImplA04.addResultCallback(new C49648Nsi(messengerMinosPushDataHandlerImpl, c46263LvF, l, this.A04, str, this.A05, c03g, c03gA0x, this.A08, this.A0B, this.A09, bArr, this.A00));
    }
}
