package p000X;

import com.facebook.messaging.analytics.ttrc.surface.fragment.event.FragmentInvisible;
import com.facebook.messaging.analytics.ttrc.surface.fragment.event.FragmentVisible;
import com.google.common.base.Preconditions;

/* renamed from: X.6Ww */
/* loaded from: classes4.dex */
public final class C135506Ww {
    public final /* synthetic */ C34231dc A00;

    public C135506Ww(C34231dc c34231dc) {
        this.A00 = c34231dc;
    }

    public void A00() {
        C34231dc c34231dc = this.A00;
        c34231dc.A0Y.CZg();
        C60O c60o = c34231dc.A0R;
        if (c60o == null) {
            Preconditions.checkNotNull(c60o);
            throw C0RU.createAndThrow();
        }
        InterfaceC165357np interfaceC165357np = c60o.A03;
        if (interfaceC165357np != null) {
            interfaceC165357np.CZl(c34231dc.A08);
        }
        C35441fy c35441fy = (C35441fy) c34231dc.A1G.get();
        ((InterfaceC875945w) c35441fy.A01.getValue()).Cjl(new FragmentInvisible(c35441fy.A00));
    }

    public void A01() {
        C34231dc c34231dc = this.A00;
        c34231dc.A0Y.Ca6();
        C60O c60o = c34231dc.A0R;
        if (c60o == null) {
            Preconditions.checkNotNull(c60o);
            throw C0RU.createAndThrow();
        }
        InterfaceC165357np interfaceC165357np = c60o.A03;
        if (interfaceC165357np != null) {
            interfaceC165357np.Ca7(c34231dc.A08);
        }
        C35441fy c35441fy = (C35441fy) c34231dc.A1G.get();
        ((InterfaceC875945w) c35441fy.A01.getValue()).Cjl(new FragmentVisible(c35441fy.A00));
    }
}
