package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.p116ui.emoji.model.Emoji;
import java.lang.ref.WeakReference;

/* renamed from: X.Jzh, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class ViewOnClickListenerC42224Jzh implements View.OnClickListener {
    public final WeakReference A00;
    public final /* synthetic */ C37528HsN A01;

    public ViewOnClickListenerC42224Jzh(C37528HsN c37528HsN, WeakReference weakReference) {
        this.A01 = c37528HsN;
        this.A00 = weakReference;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int i;
        Emoji emoji;
        C37627Hu0 c37627Hu0;
        JN0 jn0;
        int iA05 = C0DX.A05(-978776152);
        JN5 jn5 = this.A01.A06;
        if (jn5 == null) {
            i = -161501088;
        } else {
            AbstractC37596HtV abstractC37596HtV = (AbstractC37596HtV) this.A00.get();
            if (abstractC37596HtV != null && (emoji = abstractC37596HtV.A00) != null && (jn0 = (c37627Hu0 = jn5.A00).A0G) != null) {
                String strA00 = JE0.A00(C0RG.A00);
                C41707JmA c41707JmA = jn0.A00;
                if (c41707JmA.A0J != null) {
                    c41707JmA.A01();
                    JVM jvm = c41707JmA.A0J;
                    if (jvm != null) {
                        jvm.A00(emoji, strA00);
                    }
                }
                Context context = c37627Hu0.A04;
                C24750yX.A0C(context);
                C41896JrH.A00(context, c37627Hu0, emoji);
            }
            i = 286853695;
        }
        C0DX.A0B(i, iA05);
    }
}
