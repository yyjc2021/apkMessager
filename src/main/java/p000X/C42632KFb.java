package p000X;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import java.util.Queue;

/* renamed from: X.KFb, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42632KFb implements InterfaceC44328Kuo {
    public final /* synthetic */ View A00;
    public final /* synthetic */ JUP A01;

    public C42632KFb(View view, JUP jup) {
        this.A01 = jup;
        this.A00 = view;
    }

    @Override // p000X.InterfaceC44328Kuo
    public final void Bp5() throws Resources.NotFoundException {
        J3Z j3z;
        JUP jup = this.A01;
        View view = this.A00;
        View view2 = jup.A02;
        if (view2 != null) {
            ((ViewGroup) view2).removeView(view);
        }
        Queue queue = jup.A08;
        if (queue != null) {
            queue.poll();
            Queue queue2 = jup.A08;
            if (queue2 == null || (j3z = (J3Z) queue2.peek()) == null) {
                return;
            }
            JUP.A00(j3z, jup);
        }
    }
}
