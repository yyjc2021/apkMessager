package p000X;

import android.content.Context;
import kotlin.jvm.functions.Function0;

/* loaded from: classes6.dex */
public final class DL3 implements OWU {
    public final /* synthetic */ C27593CyE A00;

    public DL3(C27593CyE c27593CyE) {
        this.A00 = c27593CyE;
    }

    @Override // p000X.OWU
    public void Bde() {
        Function0 function0 = this.A00.A02;
        if (function0 == null) {
            C24750yX.A0O("errorCallback");
            throw C0RU.createAndThrow();
        }
        function0.invoke();
    }

    @Override // p000X.OWU
    public void Bdf() {
        String str;
        C27593CyE c27593CyE = this.A00;
        HPU hpu = c27593CyE.A01;
        if (hpu == null) {
            str = "threadChangeListener";
        } else {
            hpu.CBZ();
            if (!c27593CyE.A03) {
                return;
            }
            Context context = c27593CyE.A00;
            if (context != null) {
                AbstractC165607oQ.A1D(context, 2132021533, 0);
                c27593CyE.A03 = false;
                return;
            }
            str = "context";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
