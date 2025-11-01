package p000X;

import android.view.View;
import android.view.ViewTreeObserver;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.messaging.montage.widget.tile.MontageTileView;
import java.lang.ref.WeakReference;

/* loaded from: classes8.dex */
public final class K10 implements ViewTreeObserver.OnPreDrawListener {
    public FbUserSession A00;
    public MontageCard A01;
    public WeakReference A02;
    public boolean A03;
    public boolean A04;

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        View viewA0h = AbstractC36435HSq.A0h(this.A02);
        if (viewA0h == null) {
            return true;
        }
        AbstractC36436HSr.A1C(viewA0h, this);
        MontageTileView montageTileView = (MontageTileView) viewA0h;
        C24750yX.A0G(montageTileView, 0);
        MontageCard montageCard = this.A01;
        if (montageCard == null) {
            return true;
        }
        montageTileView.A00.A0D(this.A00, montageCard, this.A03, this.A04);
        return true;
    }
}
