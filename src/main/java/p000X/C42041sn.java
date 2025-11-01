package p000X;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.facebook.litho.ComponentHost;
import com.facebook.litho.ComponentsSystrace;

/* renamed from: X.1sn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C42041sn {
    public int A00;
    public int A01;
    public Canvas A02;
    public final /* synthetic */ ComponentHost A03;

    public C42041sn(ComponentHost componentHost) {
        this.A03 = componentHost;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0020, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001e, code lost:
    
        r8.A00 = r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A00() {
        int i;
        if (this.A02 == null) {
            return;
        }
        C0AF c0af = this.A03.A0M;
        int iA00 = c0af.A00();
        int i2 = this.A00;
        while (true) {
            if (i2 >= iA00) {
                i = this.A01;
                break;
            }
            C50372Jt c50372Jt = (C50372Jt) c0af.A05(i2);
            Object obj = c50372Jt.A04;
            if (obj instanceof View) {
                i = i2 + 1;
                break;
            }
            if (c50372Jt.A02) {
                boolean zBc3 = ComponentsSystrace.A00.Bc3();
                if (zBc3) {
                    String simpleName = AbstractC63612uM.A00(c50372Jt.A01).A03.getSimpleName();
                    C24750yX.A0C(simpleName);
                    ComponentsSystrace.A01(AbstractC10760Rg.A0Z("draw: ", simpleName));
                }
                Drawable drawable = (Drawable) obj;
                Canvas canvas = this.A02;
                if (canvas == null) {
                    throw C18N.A0j();
                }
                drawable.draw(canvas);
                if (zBc3) {
                    ComponentsSystrace.A00();
                }
            }
            i2++;
        }
    }
}
