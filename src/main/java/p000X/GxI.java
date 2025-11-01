package p000X;

import android.graphics.Bitmap;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.util.NotificationScope;
import com.facebook.reportingsdk.mca.MailboxReportingSDKJNI;
import com.google.common.util.concurrent.SettableFuture;
import java.util.AbstractMap;

/* loaded from: classes7.dex */
public final class GxI implements MailboxCallback {

    /* renamed from: $t */
    public final int f1979$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final String A03;
    public final String A04;

    public GxI(Object obj, Object obj2, Object obj3, String str, String str2, int i) {
        this.f1979$t = i;
        this.A00 = obj;
        this.A04 = str;
        this.A02 = obj3;
        this.A03 = str2;
        this.A01 = obj2;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        String str;
        Bitmap bitmap;
        String str2;
        int i;
        C118265hN c118265hNBG0;
        C138736ef c138736efAyI;
        C119085j7 c119085j7A0x;
        String strA15;
        String string;
        switch (this.f1979$t) {
            case 0:
                ECS ecsA0n = AbstractC22354AkF.A0n((MailboxNullable) obj);
                if (ecsA0n != null && C18N.A04(ecsA0n) != 0) {
                    int iA04 = C18N.A04(ecsA0n);
                    for (int i2 = 0; i2 < iA04; i2++) {
                        String strA16 = AbstractC93734aB.A16(ecsA0n, i2, 0);
                        String str3 = this.A03;
                        if (C24750yX.areEqual(strA16, str3)) {
                            if (ecsA0n.mResultSet.getInteger(i2, 1) == 1) {
                                C71Q.A01((FbUserSession) this.A00, (C71Q) this.A02, (SettableFuture) this.A01, this.A04);
                                return;
                            }
                            int iA00 = ECS.A00(ecsA0n, i2, 1);
                            C71Q c71q = (C71Q) this.A02;
                            FbUserSession fbUserSession = (FbUserSession) this.A00;
                            if (iA00 == 2) {
                                C71Q.A02(fbUserSession, c71q, (SettableFuture) this.A01, str3);
                                return;
                            } else {
                                C71Q.A03(fbUserSession, c71q, (SettableFuture) this.A01, this.A04, str3);
                                return;
                            }
                        }
                    }
                }
                C71Q.A03((FbUserSession) this.A00, (C71Q) this.A02, (SettableFuture) this.A01, this.A04, this.A03);
                return;
            case 1:
                Long nullableLong = ((ECS) obj).mResultSet.getNullableLong(0, 11);
                if (nullableLong == null || (string = nullableLong.toString()) == null) {
                    return;
                }
                C34243GEm.A00((FbUserSession) this.A01, this.A04, this.A03, string, C24750yX.A03(this.A00));
                return;
            case 2:
                str = (String) obj;
                bitmap = (Bitmap) this.A00;
                str2 = this.A04;
                C24750yX.A0F(str);
                i = 5;
                break;
            case 3:
                str = (String) obj;
                bitmap = (Bitmap) this.A00;
                str2 = this.A04;
                C24750yX.A0F(str);
                i = 6;
                break;
            case 4:
                GBP gbp = (GBP) this.A02;
                Message message = (Message) this.A00;
                HKD hkd = new HKD(this.A01, gbp, message, this.A03, this.A04, 3);
                InterfaceC22304AjR interfaceC22304AjR = message.A09;
                if (interfaceC22304AjR == null || (c118265hNBG0 = interfaceC22304AjR.BG0()) == null || (c138736efAyI = c118265hNBG0.AyI()) == null || (c119085j7A0x = c138736efAyI.A0x()) == null || (strA15 = AbstractC165607oQ.A15(c119085j7A0x)) == null) {
                    hkd.invoke(null);
                    return;
                }
                C42697KHp c42697KHp = new C42697KHp(hkd, 0);
                C41739Jmk c41739Jmk = (C41739Jmk) C273418w.A0D(gbp.A04);
                try {
                    Uri uriA04 = C0C4.A04(strA15);
                    if (uriA04 != null) {
                        C2F8 c2f8A01 = C2F8.A01(uriA04);
                        C112745Qc c112745Qc = new C112745Qc();
                        c112745Qc.A08 = true;
                        c112745Qc.A0A = true;
                        c2f8A01.A04 = new C82713sZ(c112745Qc);
                        c41739Jmk.A02(c2f8A01.A04(), c42697KHp);
                        return;
                    }
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
                throw AnonymousClass001.A0O();
            case 5:
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, (MailboxFutureImpl) this.A01, new G1R(), 0, 1, "MCAMailboxMessengerSafeBrowsing", "ProcessURLServerLookupResponse", ECV.A02(this, 122));
                return;
            default:
                Mailbox mailbox = (Mailbox) obj;
                String strA1G = ECF.A1G(C46265LvH.A00, 3);
                NotificationScope notificationScopeA00 = ECO.A00(mailbox.getSessionedNotificationCenterCallbackManager(), this, strA1G, 12);
                ECF.A1U(notificationScopeA00, this.A01, strA1G);
                MailboxReportingSDKJNI.dispatchVOOOOO(4, mailbox, this.A04, this.A02, this.A03, notificationScopeA00);
                return;
        }
        BTO bto = new BTO(bitmap, str2, str, i);
        ((AbstractMap) this.A02).put(this.A03, bto);
        ECF.A1Z(this.A01, bto);
    }
}
