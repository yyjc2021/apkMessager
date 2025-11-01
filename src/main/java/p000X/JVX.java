package p000X;

import com.facebook.common.callercontext.CallerContext;
import java.util.Iterator;

/* loaded from: classes8.dex */
public final class JVX {
    public final /* synthetic */ C42349K4c A00;

    public JVX(C42349K4c c42349K4c) {
        this.A00 = c42349K4c;
    }

    public boolean A00() {
        C42349K4c c42349K4c = this.A00;
        CallerContext callerContext = C42349K4c.A1j;
        C41977Jt8 c41977Jt8 = c42349K4c.A1G;
        InterfaceC44639Kzy interfaceC44639KzyA03 = c41977Jt8.A03();
        if (interfaceC44639KzyA03 != null && interfaceC44639KzyA03.Bqr()) {
            return true;
        }
        Iterator it = c41977Jt8.A0A.iterator();
        while (it.hasNext()) {
            if (AbstractC36435HSq.A0u(it).A0N()) {
                return true;
            }
        }
        return false;
    }
}
