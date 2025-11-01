package p000X;

import android.view.View;
import com.facebook.messaging.media.ephemeralmedia.viewer.gesture.EphemeralMediaViewerGestureContainer;

/* loaded from: classes6.dex */
public final class DSL implements E8R {

    /* renamed from: $t */
    public final int f1312$t;
    public final Object A00;

    public DSL(Object obj, int i) {
        this.f1312$t = i;
        this.A00 = obj;
    }

    @Override // p000X.E8R
    public final void onClick(View view) {
        EphemeralMediaViewerGestureContainer ephemeralMediaViewerGestureContainer;
        switch (this.f1312$t) {
            case 0:
                C25216BsT c25216BsT = (C25216BsT) this.A00;
                c25216BsT.A02.CdI(c25216BsT.A03);
                break;
            case 1:
                C26918Clh c26918Clh = ((C7Sn) this.A00).A07;
                if (c26918Clh != null && (ephemeralMediaViewerGestureContainer = c26918Clh.A00.A0K) != null) {
                    EphemeralMediaViewerGestureContainer.A01(ephemeralMediaViewerGestureContainer, true);
                    break;
                }
                break;
            default:
                C24750yX.A0G(view, 0);
                C22994Av5 c22994Av5 = (C22994Av5) this.A00;
                C22994Av5 c22994Av52 = C22994Av5.$redex_init_class;
                ((C22995Av6) c22994Av5.A07).A0B.invoke(view);
                ((GRh) C272118f.A01(101295)).A04(c22994Av5.A00, C0RG.A00, null, true);
                break;
        }
    }
}
