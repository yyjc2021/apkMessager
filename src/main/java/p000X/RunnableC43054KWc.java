package p000X;

import java.util.Map;

/* renamed from: X.KWc */
/* loaded from: classes8.dex */
public final class RunnableC43054KWc implements Runnable {
    public static final String __redex_internal_original_name = "BaseArtPickerLoader$LoadSuccessNotification";
    public final C201629hV A00;
    public final C21065A0w A01;
    public final /* synthetic */ AbstractC36548HYb A02;

    public RunnableC43054KWc(C201629hV c201629hV, C21065A0w c21065A0w, AbstractC36548HYb abstractC36548HYb) {
        this.A02 = abstractC36548HYb;
        this.A00 = c201629hV;
        this.A01 = c21065A0w;
    }

    @Override // java.lang.Runnable
    public void run() {
        AbstractC36548HYb abstractC36548HYb = this.A02;
        Map map = abstractC36548HYb.A02;
        C201629hV c201629hV = this.A00;
        map.remove(c201629hV);
        C4G2 c4g2 = abstractC36548HYb.A00;
        if (c4g2 != null) {
            c4g2.CCl(c201629hV, this.A01);
        }
    }
}
