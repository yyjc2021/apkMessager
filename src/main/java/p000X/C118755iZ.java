package p000X;

import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.messenger.app.accountcustomdata.MessengerAccountCustomDataListener;
import java.util.HashMap;

/* renamed from: X.5iZ */
/* loaded from: classes4.dex */
public final class C118755iZ {
    public final C0M4 A00;
    public final C0M4 A01;
    public final C0M4 A02;
    public final C0M4 A03;
    public final C0M4 A04;
    public final C0M4 A05;
    public final InterfaceC12750aj A06;

    public C118755iZ(int i) {
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public HashMap A00() {
        boolean z;
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("push_receiver_userid", ((C5H5) this.A03.get()).A00());
        mapA0w.put("is_account_switching_supported", Boolean.toString(C18P.A1Q(81920)));
        if (((C40321pS) this.A01.get()).A00().A02()) {
            z = ((C40331pT) this.A05.get()).A03();
        }
        mapA0w.put("is_showing_message_notification", Boolean.toString(Boolean.valueOf(z).booleanValue()));
        mapA0w.put("is_chathead_enabled", Boolean.toString(Boolean.valueOf(AnonymousClass001.A1U(AbstractC93744aC.A0b(98399)) && ((L77) this.A04.get()).A0B()).booleanValue()));
        mapA0w.put("admin_logged_userid", AbstractC272018e.A05(98345) != null ? ((ViewerContext) AbstractC272018e.A05(98345)).mUserId : null);
        mapA0w.put(AnonymousClass000.A00(242), Boolean.toString(((C2AO) this.A02.get()).A09()));
        mapA0w.put("underlying_account_id", AbstractC272018e.A05(66266));
        mapA0w.put(ECE.A00(731), "2");
        mapA0w.put(ECE.A00(175), this.A06.get());
        long jCurrentTimeMillis = System.currentTimeMillis();
        mapA0w.put("timestamp_roundoff_day", Long.toString(jCurrentTimeMillis - (jCurrentTimeMillis % 86400000)));
        MessengerAccountCustomDataListener messengerAccountCustomDataListener = (MessengerAccountCustomDataListener) this.A00.get();
        if (!messengerAccountCustomDataListener.A01) {
            C18N.A0Q(messengerAccountCustomDataListener.A04).CmX(messengerAccountCustomDataListener.A06, C24N.A09);
            messengerAccountCustomDataListener.A01 = true;
        }
        return mapA0w;
    }

    public C118755iZ() {
        this.A01 = AbstractC93744aC.A0I(16689);
        this.A04 = C271818c.A00(65777);
        this.A05 = AbstractC93744aC.A0I(67053);
        this.A02 = C271818c.A00(66068);
        this.A03 = C271918d.A00(49260);
        this.A00 = C271818c.A00(49711);
        this.A06 = new C22473AmD(this, 3);
    }
}
