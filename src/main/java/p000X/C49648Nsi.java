package p000X;

import com.facebook.messaging.notify.minos.plugins.pushdatahandler.MessengerMinosPushDataHandlerImpl;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.quicklog.reliability.UserFlowLogger;

/* renamed from: X.Nsi, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49648Nsi implements MailboxCallback {
    public final /* synthetic */ long A00;
    public final /* synthetic */ MessengerMinosPushDataHandlerImpl A01;
    public final /* synthetic */ C46263LvF A02;
    public final /* synthetic */ Long A03;
    public final /* synthetic */ Long A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ C03G A07;
    public final /* synthetic */ C03G A08;
    public final /* synthetic */ byte[] A09;
    public final /* synthetic */ byte[] A0A;
    public final /* synthetic */ byte[] A0B;
    public final /* synthetic */ byte[] A0C;

    public C49648Nsi(MessengerMinosPushDataHandlerImpl messengerMinosPushDataHandlerImpl, C46263LvF c46263LvF, Long l, Long l2, String str, String str2, C03G c03g, C03G c03g2, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, long j) {
        this.A03 = l;
        this.A01 = messengerMinosPushDataHandlerImpl;
        this.A06 = str;
        this.A09 = bArr;
        this.A02 = c46263LvF;
        this.A0C = bArr2;
        this.A0A = bArr3;
        this.A0B = bArr4;
        this.A04 = l2;
        this.A08 = c03g;
        this.A05 = str2;
        this.A00 = j;
        this.A07 = c03g2;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        byte[] bArr = (byte[]) ((MailboxNullable) obj).value;
        if (bArr == null) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Failed to fetch MEK for fbid: ");
            C18960nH.A0E("MessengerMinosPushDataHandlerImpl", AnonymousClass001.A0b(this.A03, sbA0k));
            MessengerMinosPushDataHandlerImpl.A00(this.A01).A01(this.A06, "Failed to fetch MEK Key");
            return;
        }
        MessengerMinosPushDataHandlerImpl messengerMinosPushDataHandlerImpl = this.A01;
        C48650NEo c48650NEoA00 = MessengerMinosPushDataHandlerImpl.A00(messengerMinosPushDataHandlerImpl);
        String str = this.A06;
        Number numberA0m = C18N.A0m(str, c48650NEoA00.A01);
        if (numberA0m != null) {
            AbstractC93744aC.A0O(c48650NEoA00.A00).flowMarkPoint(numberA0m.longValue(), "mek_key_fetch_end");
        }
        C48650NEo c48650NEoA002 = MessengerMinosPushDataHandlerImpl.A00(messengerMinosPushDataHandlerImpl);
        byte[] bArr2 = this.A09;
        int length = bArr2.length;
        Number numberA0m2 = C18N.A0m(str, c48650NEoA002.A01);
        if (numberA0m2 != null) {
            UserFlowLogger userFlowLoggerA0O = AbstractC93744aC.A0O(c48650NEoA002.A00);
            long jLongValue = numberA0m2.longValue();
            userFlowLoggerA0O.flowMarkPoint(jLongValue, "message_decryption_start");
            AbstractC93744aC.A0O(c48650NEoA002.A00).flowAnnotate(jLongValue, "encrypted_size_bytes", length);
        }
        C46263LvF c46263LvF = this.A02;
        byte[] bArr3 = this.A0C;
        byte[] bArr4 = this.A0A;
        byte[] bArr5 = this.A0B;
        long jLongValue2 = this.A04.longValue();
        Object obj2 = this.A08.element;
        if (obj2 == null) {
            throw AnonymousClass001.A0O();
        }
        String str2 = this.A05;
        long j = this.A00;
        InterfaceExecutorC879147r interfaceExecutorC879147rA0I = C18O.A0I(c46263LvF);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0I);
        C18P.A19(mailboxFutureImplA04, interfaceExecutorC879147rA0I, new C49646Nsg(c46263LvF, mailboxFutureImplA04, str2, bArr3, bArr, bArr2, bArr4, bArr5, (byte[]) obj2, jLongValue2, j));
        mailboxFutureImplA04.addResultCallback(new Ns8(c46263LvF, messengerMinosPushDataHandlerImpl, this.A07, str, 7));
    }
}
