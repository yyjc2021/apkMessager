package p000X;

import com.facebook.common.util.TriState;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;

/* loaded from: classes6.dex */
public final class DIP implements InterfaceC44507Kxp {
    public final /* synthetic */ C27857DAn A00;

    public DIP(C27857DAn c27857DAn) {
        this.A00 = c27857DAn;
    }

    @Override // p000X.InterfaceC44507Kxp
    public void BeW() {
        C27857DAn.A04(this.A00, true);
    }

    @Override // p000X.InterfaceC44507Kxp
    public void C1Z() {
        boolean z;
        C27857DAn c27857DAn = this.A00;
        if (c27857DAn.A0H != null) {
            z = false;
        } else {
            z = false;
            c27857DAn.A0H = C17700kr.A00;
        }
        C27857DAn.A04(c27857DAn, z);
    }

    @Override // p000X.InterfaceC44507Kxp
    @NeverInline
    public void CWi(TriState triState, List list) {
        C18O.A1K(triState, 0, list);
        TriState triState2 = TriState.NO;
        C27857DAn c27857DAn = this.A00;
        if (triState == triState2) {
            list = C17700kr.A00;
        }
        c27857DAn.A0H = list;
        C27857DAn.A04(c27857DAn, false);
    }
}
