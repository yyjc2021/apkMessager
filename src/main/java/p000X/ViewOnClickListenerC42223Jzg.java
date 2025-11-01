package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.p116ui.emoji.model.Emoji;
import com.google.common.collect.ImmutableList;
import java.lang.ref.WeakReference;

/* renamed from: X.Jzg, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class ViewOnClickListenerC42223Jzg implements View.OnClickListener {
    public final WeakReference A00;
    public final /* synthetic */ C37516HsB A01;

    public ViewOnClickListenerC42223Jzg(C37516HsB c37516HsB, WeakReference weakReference) {
        this.A01 = c37516HsB;
        this.A00 = weakReference;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int i;
        ImmutableList immutableList;
        int iA03;
        int iA05 = C0DX.A05(1213945028);
        C37516HsB c37516HsB = this.A01;
        JN4 jn4 = c37516HsB.A01;
        if (jn4 == null || (immutableList = c37516HsB.A02) == null) {
            i = 720557646;
        } else {
            C44C c44c = (C44C) this.A00.get();
            if (c44c == null || (iA03 = c44c.A03()) == -1) {
                i = 113945098;
            } else {
                J4L j4l = (J4L) immutableList.get(iA03);
                Emoji emoji = j4l != null ? j4l.A01 : null;
                C37627Hu0 c37627Hu0 = jn4.A00;
                JN0 jn0 = c37627Hu0.A0G;
                if (jn0 != null && emoji != null) {
                    String strA00 = JE0.A00(C0RG.A0C);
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
                i = 222239848;
            }
        }
        C0DX.A0B(i, iA05);
    }
}
