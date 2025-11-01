package p000X;

import android.content.Context;
import android.content.pm.ShortcutManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.63s */
/* loaded from: classes4.dex */
public final class C1285363s {
    public final C273418w A01;
    public final C273418w A03;
    public final C273418w A04;
    public final C1Ae A05;
    public final C273418w A00 = C273518x.A00(98381);
    public final C273418w A02 = C273518x.A00(32937);

    public C1285363s(C1Ae c1Ae) {
        this.A05 = c1Ae;
        InterfaceC76673fl interfaceC76673fl = c1Ae.A00.A00;
        this.A01 = C273318u.A03(interfaceC76673fl, 98378);
        this.A04 = C273318u.A03(interfaceC76673fl, 98379);
        this.A03 = C273518x.A00(98380);
    }

    public final C63y A00(Context context, Bitmap bitmap, FbUserSession fbUserSession, C63y c63y, ThreadSummary threadSummary) {
        C63w c63w = (C63w) C273418w.A0D(this.A00);
        String id = c63y.A02.getId();
        C24750yX.A0C(id);
        C63y c63yA02 = C63w.A02(context, bitmap, fbUserSession, c63w, threadSummary, id);
        ((ShortcutManager) C273418w.A0D(this.A03)).pushDynamicShortcut(c63yA02.A02);
        return c63yA02;
    }

    public final void A01(Context context, FbUserSession fbUserSession, C63y c63y, ThreadSummary threadSummary) throws Resources.NotFoundException {
        C24750yX.A0G(context, 1);
        C876846i c876846i = (C876846i) C273418w.A0D(this.A02);
        C876846i.A02(fbUserSession, null, threadSummary.A0i, threadSummary, new GoG(context, fbUserSession, c63y, this, threadSummary), c876846i);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A02(FbUserSession fbUserSession, ThreadSummary threadSummary) {
        boolean z;
        C24750yX.A0G(fbUserSession, 0);
        String strA00 = ((C1285463t) C273418w.A0D(this.A01)).A00(fbUserSession, threadSummary);
        if (strA00 != null) {
            z = strA00.length() == 0;
        }
        return !z;
    }
}
