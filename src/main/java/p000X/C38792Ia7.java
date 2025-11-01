package p000X;

import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.photos.editing.MediaOverlayLayer;
import com.google.common.collect.ImmutableList;
import java.util.Collection;

/* renamed from: X.Ia7 */
/* loaded from: classes8.dex */
public final class C38792Ia7 extends AbstractC42001JtZ {
    public FbUserSession A00;
    public MediaOverlayLayer A01;
    public C40854JVg A02;

    @Override // p000X.AbstractC42001JtZ
    public void A0D() {
        super.A0D();
        A0K();
    }

    public void A0K() {
        MediaOverlayLayer mediaOverlayLayer = this.A01;
        if (ImmutableList.copyOf((Collection) mediaOverlayLayer.A02) != null) {
            C4GG c4ggA0p = AbstractC36437HSs.A0p(mediaOverlayLayer.A02);
            while (c4ggA0p.hasNext()) {
                View view = (View) c4ggA0p.next();
                if (view.getParent() == null) {
                    ((ViewGroup) this.A05).addView(view);
                }
            }
        }
    }
}
