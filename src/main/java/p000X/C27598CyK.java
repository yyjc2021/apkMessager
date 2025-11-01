package p000X;

import android.view.View;
import com.facebook.litho.ComponentTree;
import com.facebook.media.attachment.Kaleidoscope;

/* renamed from: X.CyK */
/* loaded from: classes6.dex */
public final class C27598CyK {
    public ComponentTree A00;
    public C2Q6 A01;
    public final /* synthetic */ C27836D8t A04;
    public final int A03 = C27836D8t.A09.getAndIncrement();
    public boolean A02 = true;

    public C27598CyK(C27836D8t c27836D8t) {
        this.A04 = c27836D8t;
    }

    public final ComponentTree A00() {
        AbstractC42311tU.A00();
        ComponentTree componentTreeA00 = this.A00;
        if (componentTreeA00 == null) {
            C27836D8t c27836D8t = this.A04;
            C41681s6 c41681s6 = c27836D8t.A04;
            C2Q6 c2q6 = this.A01;
            if (c2q6 == null) {
                throw AnonymousClass001.A0L("Required value was null.");
            }
            AnonymousClass209 anonymousClass209A01 = ComponentTree.A01(c2q6.A00, c41681s6);
            anonymousClass209A01.A01(c27836D8t.A08);
            anonymousClass209A01.A05 = null;
            componentTreeA00 = anonymousClass209A01.A00();
            this.A00 = componentTreeA00;
            this.A02 = false;
        }
        if (componentTreeA00 != null) {
            return componentTreeA00;
        }
        throw AnonymousClass001.A0L("Required value was null.");
    }

    public final void A01() {
        ComponentTree componentTreeA00 = A00();
        C27836D8t c27836D8t = this.A04;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(c27836D8t.A02, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(c27836D8t.A01, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
        if (!this.A02) {
            componentTreeA00.A0K(iMakeMeasureSpec, iMakeMeasureSpec2);
            return;
        }
        C2Q6 c2q6 = this.A01;
        if (c2q6 == null) {
            throw C18N.A0j();
        }
        ComponentTree.A04(c2q6.A00, componentTreeA00, null, null, iMakeMeasureSpec, iMakeMeasureSpec2, 1, -1, true);
        this.A02 = false;
    }
}
