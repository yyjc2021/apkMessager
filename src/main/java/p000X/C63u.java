package p000X;

import android.content.Context;
import android.content.pm.ShortcutInfo;
import android.graphics.Bitmap;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.63u */
/* loaded from: classes4.dex */
public final class C63u {
    public final Context A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;

    public C63u() {
        Context contextA0D = C18N.A0D();
        this.A00 = contextA0D;
        this.A01 = AbstractC93734aB.A0Y();
        this.A06 = C273518x.A00(69035);
        this.A0A = C273518x.A00(100507);
        this.A04 = C273518x.A00(100506);
        this.A02 = C273518x.A00(98382);
        this.A05 = C273318u.A01(contextA0D, 98383);
        this.A09 = C273518x.A00(100487);
        this.A07 = C273518x.A00(100090);
        this.A03 = C273318u.A01(contextA0D, 67037);
        this.A08 = C273518x.A00(100476);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C63y A00(Bitmap bitmap, C1518078k c1518078k, FbUserSession fbUserSession, ThreadSummary threadSummary) {
        C24750yX.A0G(fbUserSession, 0);
        C1285563v c1285563v = (C1285563v) C273418w.A0D(this.A02);
        Context context = this.A00;
        C63y c63yA00 = c1285563v.A00(context, bitmap, fbUserSession, threadSummary);
        if (c63yA00 != null) {
            if (bitmap != null) {
                C0M4 c0m4 = this.A05.A00;
                C1285363s c1285363s = (C1285363s) c0m4.get();
                String strA00 = ((C1285463t) C273418w.A0D(c1285363s.A01)).A00(fbUserSession, threadSummary);
                ShortcutInfo shortcutInfo = c63yA00.A02;
                C24750yX.A0C(shortcutInfo);
                if (shortcutInfo.getLongLabel() == null || !AbstractC18140lj.A0a(strA00, shortcutInfo.getLongLabel())) {
                    c63yA00 = ((C1285363s) c0m4.get()).A00(context, bitmap, fbUserSession, c63yA00, threadSummary);
                } else {
                    C273418w.A0G(c1285363s.A04);
                    if (c63yA00.A00 != C63x.A00(fbUserSession, threadSummary)) {
                    }
                }
            }
            c1518078k.A0U = c63yA00.A02.getId();
        }
        return c63yA00;
    }
}
