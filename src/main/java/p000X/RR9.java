package p000X;

import android.app.Activity;
import android.content.res.Resources;
import android.view.View;
import java.util.Iterator;

/* loaded from: classes10.dex */
public final class RR9 implements Runnable {
    public static final String __redex_internal_original_name = "CameraLifecycleNotifier$7";
    public final /* synthetic */ View A00;
    public final /* synthetic */ QP5 A01;

    public RR9(View view, QP5 qp5) {
        this.A01 = qp5;
        this.A00 = view;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        Iterator it = this.A01.A00.iterator();
        while (it.hasNext()) {
            it.next();
            View view = this.A00;
            if ((view.getContext() instanceof Activity) && view.getId() != -1) {
                try {
                    view.getResources().getResourceName(view.getId());
                } catch (Resources.NotFoundException unused) {
                }
            }
        }
    }
}
