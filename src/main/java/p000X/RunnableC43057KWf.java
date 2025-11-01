package p000X;

import androidx.recyclerview.widget.RecyclerView;
import com.facebook.messaging.photos.editing.TextStylesLayout;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.KWf, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43057KWf implements Runnable {
    public static final String __redex_internal_original_name = "FontSelectionComponent$updateTextStyle$1";
    public final /* synthetic */ C120855mo A00;
    public final /* synthetic */ C27144Cpb A01;
    public final /* synthetic */ ILW A02;

    @NeverInline
    public RunnableC43057KWf(C120855mo c120855mo, C27144Cpb c27144Cpb, ILW ilw) {
        this.A01 = c27144Cpb;
        this.A02 = ilw;
        this.A00 = c120855mo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C120855mo c120855mo;
        C27144Cpb c27144Cpb = this.A01;
        int i = c27144Cpb.A00;
        ILW ilw = this.A02;
        C40663JNf c40663JNf = ilw.A00;
        J60 j60 = (J60) ((C03R) ilw.A02.get(i)).first;
        TextStylesLayout textStylesLayout = c40663JNf.A00;
        C40619JLn c40619JLn = textStylesLayout.A03;
        if (c40619JLn != null) {
            c40619JLn.A00.A0o(j60);
        }
        C48c c48cA0V = C18P.A0V(textStylesLayout.A0C);
        c48cA0V.Ck8(C57782iL.A0c, i);
        c48cA0V.commit();
        int iIntValue = c27144Cpb.A01.intValue();
        if (iIntValue == 2) {
            c120855mo = this.A00;
            c120855mo.A02(C0RG.A0Y, i, 0);
        } else {
            if (iIntValue == 0) {
                this.A00.A01(i, 0);
                return;
            }
            c120855mo = this.A00;
        }
        RecyclerView recyclerViewA00 = c120855mo.A00();
        if (recyclerViewA00 != null) {
            AbstractC41812Jo5.A01(recyclerViewA00, 1);
        }
    }
}
