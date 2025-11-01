package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import java.util.Map;

/* renamed from: X.1pD */
/* loaded from: classes2.dex */
public final class C40201pD {
    public InterfaceC76673fl A00;
    public final Context A01 = (Context) AbstractC272018e.A08(null, null, 66026);
    public final C0M4 A02 = new C271818c(65723);

    public C40201pD(C45U c45u) {
        this.A00 = c45u.BBz();
    }

    public void A00(String str, String str2, String str3) {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(null, this.A00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        A01(str, str2, str3, null);
    }

    public void A01(String str, String str2, String str3, Map map) {
        C2R7 c2r7 = new C2R7(str);
        c2r7.A0E("pigeon_reserved_keyword_module", "MessengerBannerNotifications");
        c2r7.A0E("pigeon_reserved_keyword_obj_type", str2);
        c2r7.A0E("pigeon_reserved_keyword_obj_id", str3);
        Object obj = this.A01;
        if (obj instanceof InterfaceC83863v3) {
            c2r7.A0E("NotificationLocationActivity", ((InterfaceC83863v3) obj).AYw());
        }
        if (map != null) {
            C2R7.A03(c2r7, map, false);
        }
        C35291fi c35291fi = (C35291fi) this.A02.get();
        if (C79723n8.A00 == null) {
            synchronized (C79723n8.class) {
                if (C79723n8.A00 == null) {
                    C79723n8.A00 = new C79723n8(c35291fi);
                }
            }
        }
        C79723n8.A00.A03(c2r7);
    }
}
