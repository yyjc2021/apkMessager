package p000X;

import android.view.PointerIcon;
import androidx.compose.p002ui.platform.AndroidComposeView;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.util.List;

/* loaded from: classes11.dex */
public final class S6C extends AbstractC58722TbZ implements InterfaceC60170UCa, InterfaceC60171UCb, UCP {
    public InterfaceC56034Rui A00;
    public boolean A01;

    public static final void A00(S6C s6c) {
        InterfaceC56034Rui interfaceC56034Rui;
        C03G c03g = new C03G();
        AbstractC58545TNe.A01(s6c, U3P.A00(c03g, 18));
        S6C s6c2 = (S6C) c03g.element;
        if (s6c2 == null || (interfaceC56034Rui = s6c2.A00) == null) {
            interfaceC56034Rui = s6c.A00;
        }
        s6c.A0F(interfaceC56034Rui);
    }

    public static final void A01(S6C s6c) {
        if (s6c.A01) {
            s6c.A01 = false;
            if (s6c.A09) {
                C03G c03g = new C03G();
                AbstractC58545TNe.A01(s6c, U3P.A00(c03g, 15));
                S6C s6c2 = (S6C) c03g.element;
                if (s6c2 != null) {
                    A00(s6c2);
                } else {
                    s6c.A0F(null);
                }
            }
        }
    }

    private void A0F(InterfaceC56034Rui interfaceC56034Rui) {
        U68 u68 = (U68) AbstractC57405Smj.A00(TRj.A06, this);
        if (u68 != null) {
            C58678Taq c58678Taq = (C58678Taq) u68;
            if (interfaceC56034Rui == null) {
                interfaceC56034Rui = QVR.A00;
            }
            c58678Taq.A00 = interfaceC56034Rui;
            AndroidComposeView androidComposeView = c58678Taq.A01;
            PointerIcon systemIcon = PointerIcon.getSystemIcon(androidComposeView.getContext(), interfaceC56034Rui instanceof C58677Tap ? ((C58677Tap) interfaceC56034Rui).A00 : SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
            if (C24750yX.areEqual(androidComposeView.getPointerIcon(), systemIcon)) {
                return;
            }
            androidComposeView.setPointerIcon(systemIcon);
        }
    }

    @Override // p000X.InterfaceC60171UCb
    public /* bridge */ /* synthetic */ Object BKz() {
        return "androidx.compose.ui.input.pointer.PointerHoverIcon";
    }

    @Override // p000X.InterfaceC60170UCa
    public /* synthetic */ boolean BUQ() {
        return false;
    }

    @Override // p000X.InterfaceC60170UCa
    /* renamed from: BtC */
    public void CeB() {
        A01(this);
    }

    @Override // p000X.InterfaceC60170UCa
    public void CL7(TCs tCs, SUB sub, long j) {
        if (sub == SUB.A04) {
            List list = tCs.A03;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                int i2 = AbstractC56225RyY.A0Y(list, i).A01;
                if (i2 != 3 && i2 != 4) {
                    int i3 = tCs.A00;
                    if (i3 != 4) {
                        if (i3 == 5) {
                            A01(this);
                            return;
                        }
                        return;
                    }
                    this.A01 = true;
                    C0BN c0bn = new C0BN();
                    c0bn.element = true;
                    AbstractC58545TNe.A02(this, U3P.A00(c0bn, 16));
                    if (c0bn.element) {
                        A00(this);
                        return;
                    }
                    return;
                }
            }
        }
    }

    @Override // p000X.InterfaceC60170UCa
    public /* synthetic */ void CeB() {
        A01(this);
    }

    @Override // p000X.InterfaceC60170UCa
    public /* synthetic */ boolean D7G() {
        return false;
    }
}
