package p000X;

import android.view.View;
import java.util.Set;

/* renamed from: X.HeC, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC36842HeC implements Runnable {
    public static final String __redex_internal_original_name = "BloksViewpointVisibilityExtensionBinder$unbind$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ View A01;
    public final /* synthetic */ C36779Hd9 A02;
    public final /* synthetic */ HTZ A03;
    public final /* synthetic */ C1071251k A04;
    public final /* synthetic */ Set A05;

    public RunnableC36842HeC(View view, C36779Hd9 c36779Hd9, HTZ htz, C1071251k c1071251k, Set set, int i) {
        this.A04 = c1071251k;
        this.A01 = view;
        this.A05 = set;
        this.A03 = htz;
        this.A02 = c36779Hd9;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A04.A04(this.A01, C36509HWk.A07);
        this.A05.remove(this.A03);
        this.A02.A01.remove(this.A00);
    }
}
