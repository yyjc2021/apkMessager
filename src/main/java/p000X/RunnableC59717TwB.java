package p000X;

import android.graphics.Point;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.TwB, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class RunnableC59717TwB implements Runnable {
    public static final String __redex_internal_original_name = "ChatHeadNuxController$showSideNux$1";
    public final /* synthetic */ Point A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C58538TMj A02;
    public final /* synthetic */ Integer A03;

    public RunnableC59717TwB(Point point, FbUserSession fbUserSession, C58538TMj c58538TMj, Integer num) {
        this.A02 = c58538TMj;
        this.A01 = fbUserSession;
        this.A00 = point;
        this.A03 = num;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C58538TMj c58538TMj = this.A02;
        C58538TMj.A00(this.A00, this.A01, c58538TMj, this.A03);
    }
}
