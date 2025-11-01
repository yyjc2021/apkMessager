package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.nativepagereply.notification.directreply.PageMessageNotificationDirectReplyIntentHandler;

/* renamed from: X.4NH, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4NH implements InterfaceC09450Kv {

    /* renamed from: $t */
    public final int f361$t;
    public final Object A00;

    public C4NH(Object obj, int i) {
        this.f361$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x014c  */
    @Override // p000X.InterfaceC09450Kv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void CO9(Context context, Intent intent, C0NL c0nl) {
        int iA00;
        int i;
        int i2;
        C5JV c5jv;
        C62112rg c62112rgA0A;
        String str;
        String str2;
        switch (this.f361$t) {
            case 0:
                iA00 = C0D8.A00(1727337552);
                C24750yX.A0G(context, 0);
                C85383yL c85383yL = (C85383yL) this.A00;
                ((C85393yM) C273418w.A0D(c85383yL.A02)).A03(context, ((C85413yO) C273418w.A0D(c85383yL.A01)).A04());
                InterfaceC93344Yu interfaceC93344Yu = c85383yL.A00;
                if (interfaceC93344Yu != null) {
                    interfaceC93344Yu.BnO();
                }
                i = 1507985029;
                break;
            case 1:
                iA00 = C0D8.A00(-1737058543);
                String stringExtra = intent.getStringExtra("action");
                boolean booleanExtra = intent.getBooleanExtra("message_sent_result", false);
                if (intent.getBooleanExtra("retry", false)) {
                    C070909i c070909iA0M = C18O.A0M();
                    C90774Ll c90774Ll = (C90774Ll) this.A00;
                    String stringExtra2 = intent.getStringExtra("page_id");
                    String stringExtra3 = intent.getStringExtra("sender_id");
                    String stringExtra4 = intent.getStringExtra("action");
                    c90774Ll.A0A.get();
                    C24750yX.A0G(stringExtra2, 0);
                    C18P.A1I(stringExtra3, stringExtra4);
                    Intent intentA07 = C18Q.A07("fb-messenger-secure://page_notification_direct_reply");
                    intentA07.putExtra("page_id", stringExtra2);
                    intentA07.putExtra("sender_id", stringExtra3);
                    intentA07.putExtra("action", stringExtra4);
                    intentA07.setFlags(268435456);
                    intentA07.putExtra("retry", true);
                    c070909iA0M.A0B(context, intentA07);
                    i = 833611505;
                    break;
                } else {
                    FbUserSession fbUserSessionA08 = C1BN.A08(AbstractC76803hP.A0G(context));
                    C90774Ll c90774Ll2 = (C90774Ll) this.A00;
                    CallerContext callerContext = C90774Ll.A0J;
                    PageMessageNotificationDirectReplyIntentHandler pageMessageNotificationDirectReplyIntentHandler = (PageMessageNotificationDirectReplyIntentHandler) c90774Ll2.A09.get();
                    C18O.A1K(fbUserSessionA08, 0, stringExtra);
                    if (!"com.facebook.orca.notify.ACTION_LIKE".equals(stringExtra)) {
                        if (C18M.A00(6).equals(stringExtra)) {
                            i2 = 2132021675;
                            if (booleanExtra) {
                                i2 = 2132021674;
                            }
                        }
                        c5jv = (C5JV) C273418w.A0D(pageMessageNotificationDirectReplyIntentHandler.A04);
                        c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), C18M.A00(1662));
                        if (C5JV.A04(c5jv) && c62112rgA0A.isSampled()) {
                            c62112rgA0A.A7f("event_location", AbstractC93724aA.A00(31));
                            C4OY c4oy = new C4OY();
                            str = c5jv.A00;
                            if (str == null) {
                                str = "";
                            }
                            c4oy.A07(AbstractC93724aA.A00(186), str);
                            str2 = c5jv.A03;
                            if (str2 == null) {
                                str2 = "";
                            }
                            c4oy.A07(AbstractC93724aA.A00(424), str2);
                            String str3 = c5jv.A01;
                            c4oy.A07(AbstractC93724aA.A00(423), str3 != null ? str3 : "");
                            c4oy.A07("notification_type", "page_message");
                            c4oy.A07("notification_clicked_quick_action", !"com.facebook.orca.notify.ACTION_LIKE".equals(stringExtra) ? "like" : C18M.A00(6).equals(stringExtra) ? "reply" : XplatRemoteAsset.UNKNOWN);
                            c4oy.A03("notification_message_sent_is_success_by_quick_action", Boolean.valueOf(booleanExtra));
                            c62112rgA0A.A7h(c4oy, "event_data");
                            c62112rgA0A.A6X("page_id", C5JV.A00(fbUserSessionA08));
                            c62112rgA0A.Beo();
                        }
                        i = 43780682;
                        break;
                    } else {
                        i2 = 2132024688;
                        if (booleanExtra) {
                            i2 = 2132024687;
                        }
                    }
                    ((C133746Pz) pageMessageNotificationDirectReplyIntentHandler.A01.get()).A01(new C152387Av(i2));
                    c5jv = (C5JV) C273418w.A0D(pageMessageNotificationDirectReplyIntentHandler.A04);
                    c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), C18M.A00(1662));
                    if (C5JV.A04(c5jv)) {
                        c62112rgA0A.A7f("event_location", AbstractC93724aA.A00(31));
                        C4OY c4oy2 = new C4OY();
                        str = c5jv.A00;
                        if (str == null) {
                        }
                        c4oy2.A07(AbstractC93724aA.A00(186), str);
                        str2 = c5jv.A03;
                        if (str2 == null) {
                        }
                        c4oy2.A07(AbstractC93724aA.A00(424), str2);
                        String str32 = c5jv.A01;
                        c4oy2.A07(AbstractC93724aA.A00(423), str32 != null ? str32 : "");
                        c4oy2.A07("notification_type", "page_message");
                        c4oy2.A07("notification_clicked_quick_action", !"com.facebook.orca.notify.ACTION_LIKE".equals(stringExtra) ? "like" : C18M.A00(6).equals(stringExtra) ? "reply" : XplatRemoteAsset.UNKNOWN);
                        c4oy2.A03("notification_message_sent_is_success_by_quick_action", Boolean.valueOf(booleanExtra));
                        c62112rgA0A.A7h(c4oy2, "event_data");
                        c62112rgA0A.A6X("page_id", C5JV.A00(fbUserSessionA08));
                        c62112rgA0A.Beo();
                    }
                    i = 43780682;
                }
            default:
                iA00 = C0D8.A00(-537397515);
                C85413yO c85413yO = (C85413yO) this.A00;
                synchronized (c85413yO) {
                    c85413yO.A05 = true;
                    c85413yO.A06.Cus("com.facebook.orca.ACTION_ADMINED_PAGES_INVALIDATE_COMPLETED");
                }
                i = -1949428340;
                break;
        }
        C0D8.A01(i, iA00);
    }
}
