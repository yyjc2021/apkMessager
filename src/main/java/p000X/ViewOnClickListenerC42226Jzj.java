package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.p116ui.emoji.model.Emoji;
import java.lang.ref.WeakReference;

/* renamed from: X.Jzj */
/* loaded from: classes8.dex */
public final class ViewOnClickListenerC42226Jzj implements View.OnClickListener {
    public final WeakReference A00;
    public final /* synthetic */ C37517HsC A01;

    public ViewOnClickListenerC42226Jzj(C37517HsC c37517HsC, WeakReference weakReference) {
        this.A01 = c37517HsC;
        this.A00 = weakReference;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int i;
        int iA05 = C0DX.A05(-1629182231);
        JN2 jn2 = this.A01.A00;
        if (jn2 == null) {
            i = -724148453;
        } else {
            WeakReference weakReference = this.A00;
            if (weakReference.get() != null) {
                AbstractC37596HtV abstractC37596HtV = (AbstractC37596HtV) weakReference.get();
                Emoji emoji = abstractC37596HtV != null ? abstractC37596HtV.A00 : null;
                C41707JmA c41707JmA = jn2.A00;
                if (c41707JmA.A0J != null) {
                    c41707JmA.A01();
                    JVM jvm = c41707JmA.A0J;
                    if (jvm != null) {
                        jvm.A00(emoji, JE0.A00(C0RG.A0C));
                    }
                    C37627Hu0 c37627Hu0 = c41707JmA.A0L;
                    Context context = c37627Hu0.A04;
                    C24750yX.A0B(context);
                    C41896JrH.A00(context, c37627Hu0, emoji);
                }
            }
            i = -779812374;
        }
        C0DX.A0B(i, iA05);
    }
}
