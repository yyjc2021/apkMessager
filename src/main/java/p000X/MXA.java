package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.time.AwakeTimeSinceBootClock;
import com.meta.foa.cds.CdsOpenScreenCallerDismissCallback;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.enums.EnumEntries;

/* loaded from: classes9.dex */
public final class MXA {
    public Context A00;
    public C273418w A01;
    public C273418w A02;

    public void A00(FbUserSession fbUserSession, InterfaceC50452OTi interfaceC50452OTi, C42028Ju8 c42028Ju8, String str, String str2, String str3, boolean z) {
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, c42028Ju8);
        Context context = this.A00;
        HXU.A00(context);
        String str4 = c42028Ju8.A01.A01;
        C273418w.A0G(this.A01);
        HashMap mapA0w = AnonymousClass001.A0w();
        long jNow = AwakeTimeSinceBootClock.INSTANCE.now();
        C94234b2 c94234b2 = C94234b2.A03;
        mapA0w.put("last_touch_up_event_ts", Long.valueOf(C4KQ.A01(jNow, c94234b2.A02.get(), c94234b2.A01.get())));
        C273418w.A0G(this.A02);
        C03G c03gA0x = AbstractC22352AkD.A0x();
        C273418w.A0G(this.A02);
        HashMap mapA0w2 = AnonymousClass001.A0w();
        C41600JkG c41600JkG = c42028Ju8.A02;
        String str5 = c41600JkG.A00;
        if (str5 == null) {
            str5 = c41600JkG.A01;
        }
        mapA0w2.put("logging_session_id", str5);
        mapA0w2.put("logging_surface", c42028Ju8.A01.A01);
        mapA0w2.put("logging_mechanism", c42028Ju8.A01.A00);
        mapA0w2.put("logging_referrer_surface", c42028Ju8.A01.A03);
        mapA0w2.put("logging_referrer_mechanism", c42028Ju8.A01.A02);
        mapA0w2.put(AbstractC36434HSp.A00(330), Boolean.valueOf(zA0Q));
        mapA0w2.put(AbstractC22351AkC.A00(577), false);
        mapA0w2.put("fires_launcher_exposurer_controller", false);
        mapA0w2.put("deeplink_url", str2);
        mapA0w2.put("target_user_id", str3);
        mapA0w2.put("is_workplace_internal", Boolean.valueOf(z));
        if (str != null) {
            mapA0w2.put(AbstractC76793hO.A00(597), str.equalsIgnoreCase("OutfitStyle") ? "STORE_CATEGORY" : "PRESELECTED_CATEGORY");
            mapA0w2.put(AbstractC76793hO.A00(598), str);
        }
        HashMap mapA01 = C3K5.A01(mapA0w2);
        C48198Mvn c48198Mvn = new C48198Mvn();
        C36193HIv c36193HIv = new C36193HIv(c42028Ju8, fbUserSession, c03gA0x, this, str4, 0);
        MJA mja = LG4.A0Y;
        MJ6 mj6 = LG4.A0a;
        Integer num = C0RG.A0C;
        EnumEntries enumEntries = LFq.A01;
        c48198Mvn.A07 = L7U.A02(mja, mj6, EnumC44982LFw.A06, new CdsOpenScreenCallerDismissCallback(new C49951O5m(fbUserSession, interfaceC50452OTi, c36193HIv)), num);
        C49946O5f c49946O5f = new C49946O5f(c48198Mvn);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        HashMap mapA0w3 = AnonymousClass001.A0w();
        HTZ htz = new HTZ(13784);
        htz.A06.put(45, "avatar_editor_launcher");
        L7Y.A00(context, c49946O5f, htz, null, null, "com.bloks.www.avatar.editor.cds.launcher", "avatar_editor_launcher", arrayListA0t, mapA0w3, mapA0w, mapA01, 719983200, 32, false);
    }
}
