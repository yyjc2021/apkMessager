package p000X;

import android.view.View;

/* renamed from: X.KXr */
/* loaded from: classes8.dex */
public final class RunnableC43095KXr implements Runnable {
    public static final String __redex_internal_original_name = "CircularArtPickerSnapController$2$1";
    public final /* synthetic */ float A00;
    public final /* synthetic */ View A01;
    public final /* synthetic */ View A02;
    public final /* synthetic */ RunnableC42942KRu A03;

    public RunnableC43095KXr(View view, View view2, RunnableC42942KRu runnableC42942KRu, float f) {
        this.A03 = runnableC42942KRu;
        this.A02 = view;
        this.A00 = f;
        this.A01 = view2;
    }

    @Override // java.lang.Runnable
    public void run() {
        View view = this.A02;
        if (view != null) {
            C40980JaA c40980JaAA00 = ((JVG) this.A03.A00.A08.get()).A00(view);
            C865641e c865641e = C42022Jty.A0G;
            C24750yX.A0G(c865641e, 0);
            c40980JaAA00.A06 = c865641e;
            c40980JaAA00.A03(this.A00);
        }
        View view2 = this.A01;
        if (view2 != null) {
            C40980JaA c40980JaAA002 = ((JVG) this.A03.A00.A08.get()).A00(view2);
            C865641e c865641e2 = C42022Jty.A0G;
            C24750yX.A0G(c865641e2, 0);
            c40980JaAA002.A06 = c865641e2;
            c40980JaAA002.A03(this.A00);
        }
    }
}
