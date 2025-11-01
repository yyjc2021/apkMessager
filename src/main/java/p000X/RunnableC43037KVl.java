package p000X;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: X.KVl, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43037KVl implements Runnable {
    public static final String __redex_internal_original_name = "DebugFragment$refresh$1";
    public final /* synthetic */ C41795Jni A00;
    public final /* synthetic */ AbstractC37439Hqf A01;

    public RunnableC43037KVl(C41795Jni c41795Jni, AbstractC37439Hqf abstractC37439Hqf) {
        this.A01 = abstractC37439Hqf;
        this.A00 = c41795Jni;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        AbstractC37439Hqf abstractC37439Hqf = this.A01;
        String str = AbstractC37439Hqf.__redex_internal_original_name;
        C0K4 c0k4 = abstractC37439Hqf.A02;
        View view = (View) C18N.A0q(c0k4);
        C41795Jni c41795Jni = this.A00;
        View viewFindViewWithTag = view.findViewWithTag(Integer.valueOf(c41795Jni.A02));
        if (viewFindViewWithTag != null) {
            int iIndexOfChild = ((ViewGroup) C18N.A0q(c0k4)).indexOfChild(viewFindViewWithTag);
            ((ViewGroup) C18N.A0q(c0k4)).removeView(viewFindViewWithTag);
            ((ViewGroup) C18N.A0q(c0k4)).addView(AbstractC37439Hqf.A09(c41795Jni, abstractC37439Hqf, 0), iIndexOfChild);
        }
    }
}
