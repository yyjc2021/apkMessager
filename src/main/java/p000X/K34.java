package p000X;

import android.view.View;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.montage.composer.art.circularpicker.CircularArtPickerView;
import java.util.Iterator;

/* loaded from: classes8.dex */
public final class K34 implements InterfaceC12370Yv {
    public boolean A00 = false;
    public final /* synthetic */ C41977Jt8 A01;

    public K34(C41977Jt8 c41977Jt8) {
        this.A01 = c41977Jt8;
    }

    @Override // p000X.InterfaceC12370Yv
    public void CJ4(int i) {
        C41977Jt8 c41977Jt8 = this.A01;
        boolean zA1N = AnonymousClass001.A1N(i);
        Iterator it = c41977Jt8.A0A.iterator();
        while (it.hasNext()) {
            AbstractC36435HSq.A0u(it).A0L(zA1N);
        }
        this.A00 = true;
        if (i == 0) {
            this.A00 = false;
            C41977Jt8.A02(c41977Jt8, c41977Jt8.A09.A0I());
        }
    }

    @Override // p000X.InterfaceC12370Yv
    public void CJ5(int i, float f, int i2) {
        Object obj;
        CircularArtPickerView circularArtPickerView;
        C41977Jt8 c41977Jt8 = this.A01;
        C37443Hqk c37443Hqk = c41977Jt8.A06;
        Object obj2 = c37443Hqk == null ? C6HZ.A05 : c37443Hqk.A02.get(i);
        float fA04 = 0.0f;
        if (f > 0.0f) {
            int i3 = i + 1;
            C37443Hqk c37443Hqk2 = c41977Jt8.A06;
            obj = c37443Hqk2 == null ? C6HZ.A05 : c37443Hqk2.A02.get(i3);
        } else {
            obj = null;
        }
        Iterator it = c41977Jt8.A0A.iterator();
        while (it.hasNext()) {
            AbstractC41979JtA abstractC41979JtAA0u = AbstractC36435HSq.A0u(it);
            float f2 = f;
            C24750yX.A0G(obj2, 0);
            Object obj3 = abstractC41979JtAA0u.A06;
            if (obj3 != null) {
                boolean zA1W = C18O.A1W(obj3, obj2);
                boolean z = obj3 == obj;
                if (!zA1W) {
                    if (z) {
                        f2 = 1.0f - f;
                    }
                }
                int iA04 = (int) (AbstractC36435HSq.A04(abstractC41979JtAA0u.A04) * f2);
                if (zA1W) {
                    iA04 = -iA04;
                }
                View viewA04 = abstractC41979JtAA0u.A04();
                if (viewA04 != null) {
                    viewA04.setTranslationX(iA04);
                }
            }
        }
        C42349K4c c42349K4c = c41977Jt8.A04.A00;
        CallerContext callerContext = C42349K4c.A1j;
        C42041JuR c42041JuR = c42349K4c.A11;
        if (obj2 == null || obj == null || (circularArtPickerView = c42041JuR.A0V) == null) {
            return;
        }
        if (obj2 != C6HZ.A02 || f != 0.0f) {
            fA04 = (obj == C6HZ.A06 ? -f : 1.0f - f) * AbstractC36435HSq.A04(c42041JuR.A0a);
            circularArtPickerView = c42041JuR.A0V;
        }
        circularArtPickerView.setTranslationX(fA04);
    }

    @Override // p000X.InterfaceC12370Yv
    public void CJ6(int i) {
        C62082rd c62082rdA00;
        C41977Jt8 c41977Jt8 = this.A01;
        C37443Hqk c37443Hqk = c41977Jt8.A06;
        if (c37443Hqk != null && (c62082rdA00 = C37443Hqk.A00(c37443Hqk, i)) != null) {
            C41977Jt8.A01(c62082rdA00, c41977Jt8);
        }
        if (this.A00) {
            return;
        }
        C41977Jt8.A02(c41977Jt8, c41977Jt8.A09.A0I());
    }
}
