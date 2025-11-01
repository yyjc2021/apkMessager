package p000X;

import android.widget.Filter;
import android.widget.Filterable;
import com.google.common.base.Preconditions;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public abstract class EY9 extends EON implements HMO, Filterable, HRM, HMG {
    public InterfaceC36424HSe A02() {
        EY8 ey8 = (EY8) this;
        InterfaceC12750aj interfaceC12750aj = ey8.A09;
        Preconditions.checkNotNull(interfaceC12750aj);
        if (ey8.A01 == null) {
            InterfaceC36424HSe interfaceC36424HSe = (InterfaceC36424HSe) interfaceC12750aj.get();
            C35869H5h c35869H5h = new C35869H5h(ey8, 1);
            C34798GfV c34798GfV = new C34798GfV();
            C35311Gpt c35311Gpt = new C35311Gpt(c34798GfV, 1);
            c34798GfV.A01 = c35311Gpt;
            c34798GfV.A02 = new C30239EEm();
            c34798GfV.A00 = interfaceC36424HSe;
            c34798GfV.A03 = c35869H5h;
            interfaceC36424HSe.A5S(c35311Gpt);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            ey8.A01 = c34798GfV;
            c34798GfV.BTM(ey8);
        }
        return ey8.A01;
    }

    @Override // android.widget.Filterable
    public Filter getFilter() {
        return new EOQ(this);
    }
}
