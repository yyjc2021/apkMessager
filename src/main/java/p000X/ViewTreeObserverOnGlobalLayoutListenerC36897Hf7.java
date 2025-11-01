package p000X;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import com.google.common.base.Preconditions;
import java.util.Collections;
import java.util.List;

/* renamed from: X.Hf7, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC36897Hf7 implements ViewTreeObserver.OnGlobalLayoutListener {
    public boolean A00;
    public final int A01;
    public final View A02;
    public final List A03 = Collections.synchronizedList(C18N.A11());

    public ViewTreeObserverOnGlobalLayoutListenerC36897Hf7(View view, boolean z) {
        this.A02 = view;
        this.A00 = z;
        float fA05 = 100.0f * AbstractC36438HSt.A05(view.getContext());
        this.A01 = (int) (fA05 >= 0.0f ? fA05 + 0.5f : fA05 - 0.5f);
        view.getViewTreeObserver().addOnGlobalLayoutListener(this);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        Rect rectA0Y = AbstractC36435HSq.A0Y();
        View view = this.A02;
        view.getWindowVisibleDisplayFrame(rectA0Y);
        Object systemService = view.getContext().getSystemService("window");
        if (systemService == null) {
            Preconditions.checkNotNull(systemService);
            throw C0RU.createAndThrow();
        }
        int iA07 = AbstractC36439HSu.A07(view, systemService) - rectA0Y.bottom;
        boolean z = this.A00;
        int i = this.A01;
        if (!z) {
            if (iA07 > i) {
                this.A00 = true;
                List<InterfaceC44504Kxm> list = this.A03;
                synchronized (list) {
                    for (InterfaceC44504Kxm interfaceC44504Kxm : list) {
                        if (interfaceC44504Kxm != null) {
                            interfaceC44504Kxm.CVA(iA07);
                        }
                    }
                }
                return;
            }
            return;
        }
        if (iA07 > i) {
            List<InterfaceC44504Kxm> list2 = this.A03;
            synchronized (list2) {
                for (InterfaceC44504Kxm interfaceC44504Kxm2 : list2) {
                    if (interfaceC44504Kxm2 != null) {
                        interfaceC44504Kxm2.CV9(iA07);
                    }
                }
            }
            return;
        }
        if (iA07 < i) {
            this.A00 = false;
            List<InterfaceC44504Kxm> list3 = this.A03;
            synchronized (list3) {
                for (InterfaceC44504Kxm interfaceC44504Kxm3 : list3) {
                    if (interfaceC44504Kxm3 != null) {
                        interfaceC44504Kxm3.CV8();
                    }
                }
            }
        }
    }
}
