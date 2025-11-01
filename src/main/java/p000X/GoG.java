package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;

/* loaded from: classes7.dex */
public final class GoG implements InterfaceC44449Kwr {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C63y A02;
    public final /* synthetic */ C1285363s A03;
    public final /* synthetic */ ThreadSummary A04;

    public GoG(Context context, FbUserSession fbUserSession, C63y c63y, C1285363s c1285363s, ThreadSummary threadSummary) {
        this.A03 = c1285363s;
        this.A01 = fbUserSession;
        this.A00 = context;
        this.A04 = threadSummary;
        this.A02 = c63y;
    }

    @Override // p000X.InterfaceC44449Kwr
    public void Bru() {
        C18960nH.A0N("BubblesShortcutsUpdater", "Failed to fetch Bitmap for threadKey: %s", this.A04.A0i);
    }

    @Override // p000X.InterfaceC44449Kwr
    public void Bw2(C2D2 c2d2) {
        C24750yX.A0G(c2d2, 0);
        try {
            Bitmap bitmapA05 = c2d2.A09() instanceof C2D5 ? ECJ.A05(c2d2) : null;
            c2d2.close();
            if (bitmapA05 != null) {
                this.A03.A00(this.A00, bitmapA05, this.A01, this.A02, this.A04);
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                C0GM.A00(c2d2, th);
                throw th2;
            }
        }
    }
}
