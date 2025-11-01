package p000X;

import android.view.View;
import java.util.Iterator;

/* renamed from: X.Ihd, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC39159Ihd extends C7Lo {
    public int A00;

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (this.A00 != i) {
            this.A00 = i;
            Iterator it = C17700kr.A00.iterator();
            while (it.hasNext()) {
                ((View) it.next()).setVisibility(i);
            }
        }
    }
}
