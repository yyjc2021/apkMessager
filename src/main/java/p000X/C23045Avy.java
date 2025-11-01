package p000X;

import android.graphics.Canvas;
import android.view.View;
import java.util.List;

/* renamed from: X.Avy, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23045Avy extends View {
    public BTS A00;

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        super.onDraw(canvas);
        BTS bts = this.A00;
        if (bts != null) {
            List list = (List) bts.A01;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                ((InterfaceC30089E8a) list.get(i)).APS(canvas, (C41722JmS) bts.A00);
            }
        }
    }
}
