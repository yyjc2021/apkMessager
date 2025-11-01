package p000X;

import android.view.View;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes6.dex */
public final class DH3 implements E73 {
    public final List A00 = AnonymousClass001.A0t();

    @Override // p000X.E73
    public void DFm(View view, float f) {
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            ((E73) it.next()).DFm(view, f);
        }
    }
}
