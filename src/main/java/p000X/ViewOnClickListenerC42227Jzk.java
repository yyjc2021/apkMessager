package p000X;

import android.view.View;
import java.lang.ref.WeakReference;

/* renamed from: X.Jzk */
/* loaded from: classes8.dex */
public final class ViewOnClickListenerC42227Jzk implements View.OnClickListener {
    public final WeakReference A00;
    public final /* synthetic */ C37517HsC A01;

    public ViewOnClickListenerC42227Jzk(C37517HsC c37517HsC, WeakReference weakReference) {
        this.A01 = c37517HsC;
        this.A00 = weakReference;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int i;
        int iA05 = C0DX.A05(-331835847);
        JN2 jn2 = this.A01.A00;
        if (jn2 == null) {
            i = -2083135496;
        } else {
            WeakReference weakReference = this.A00;
            if (weakReference.get() != null) {
                weakReference.get();
                C41707JmA c41707JmA = jn2.A00;
                if (c41707JmA.A0J != null) {
                    c41707JmA.A01();
                    if (c41707JmA.A0J != null) {
                        throw AnonymousClass001.A0R("isAnimatedImage");
                    }
                }
            }
            i = -147403351;
        }
        C0DX.A0B(i, iA05);
    }
}
