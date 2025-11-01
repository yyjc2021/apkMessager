package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.notify.type.MessagingNotification;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.push.constants.PushProperty;

/* renamed from: X.H8h, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35943H8h implements C4LW {
    public final /* synthetic */ int A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ BTP A02;
    public final /* synthetic */ Message A03;
    public final /* synthetic */ C63Q A04;
    public final /* synthetic */ MessagingNotification A05;
    public final /* synthetic */ InterfaceC90164Io A06;
    public final /* synthetic */ String A07;

    public C35943H8h(FbUserSession fbUserSession, BTP btp, Message message, C63Q c63q, MessagingNotification messagingNotification, InterfaceC90164Io interfaceC90164Io, String str, int i) {
        this.A03 = message;
        this.A04 = c63q;
        this.A01 = fbUserSession;
        this.A05 = messagingNotification;
        this.A06 = interfaceC90164Io;
        this.A00 = i;
        this.A07 = str;
        this.A02 = btp;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        C24750yX.A0G(th, 0);
        String str = this.A03.A1f;
        C18960nH.A0H("MediaPreviewUpdater", AbstractC10760Rg.A0Z("Couldn't fetch FileData for message: ", str), th);
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) this.A06;
        if (!mobileConfigUnsafeContext.AcD(C1DO.A0A, 36316233410554845L)) {
            mobileConfigUnsafeContext.Bfl(36316233410292698L);
        }
        C63Q c63q = this.A04;
        C82823sl c82823slA0K = AbstractC93744aC.A0K(c63q.A08);
        MessagingNotification messagingNotification = this.A05;
        c82823slA0K.A0M(messagingNotification, "media_preview_failure", th.toString());
        C1ZI c1zi = c63q.A0A;
        PushProperty pushProperty = messagingNotification.A03;
        c1zi.Bet("notif_processing", AbstractC10760Rg.A13("Notification dropped (Message preview can't fetch file data for message: ", str, "\"), messageId:", pushProperty != null ? pushProperty.A0A : null, ", notificationId:", pushProperty != null ? pushProperty.A0C : null));
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        BTP btp = (BTP) obj;
        if (btp == null) {
            String str = this.A03.A1f;
            C18960nH.A0E("MediaPreviewUpdater", AbstractC10760Rg.A0Z("null FileData for message: ", str));
            C63Q c63q = this.A04;
            C82823sl c82823slA0K = AbstractC93744aC.A0K(c63q.A08);
            MessagingNotification messagingNotification = this.A05;
            c82823slA0K.A0M(messagingNotification, "media_preview_failure", "null FileData for message");
            C1ZI c1zi = c63q.A0A;
            PushProperty pushProperty = messagingNotification.A03;
            c1zi.Bet("notif_processing", AbstractC10760Rg.A13("Notification dropped (Message preview null FileData for message: ", str, "\"), messageId:", pushProperty != null ? pushProperty.A0A : null, ", notificationId:", pushProperty != null ? pushProperty.A0C : null));
            return;
        }
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) this.A06;
        if (mobileConfigUnsafeContext.AcD(C1DO.A0A, 36316233410489308L)) {
            mobileConfigUnsafeContext.Bfl(36316233410292698L);
        }
        C63Q c63q2 = this.A04;
        C273418w.A0G(c63q2.A07);
        FbUserSession fbUserSession = this.A01;
        if (!C18N.A1X(C1CO.A03(), 72342449153975077L)) {
            C63Q.A00(btp, this.A03, c63q2, this.A05, this.A07, this.A00);
            return;
        }
        ((C1BC) C273418w.A0D(c63q2.A02)).A00(EnumC275419y.A06, "MediaPreviewUpdater").postDelayed(new HFM(fbUserSession, this.A02, this.A03, c63q2, this.A05, this.A07, this.A00), C18N.A0B(AbstractC165617oR.A0Q(c63q2.A07), 72623924130743805L));
    }
}
