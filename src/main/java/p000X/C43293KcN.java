package p000X;

import java.util.List;
import java.util.TimerTask;

/* renamed from: X.KcN, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43293KcN extends TimerTask {
    public static final String __redex_internal_original_name = "RotatingStickerSuggestionsComponent$render$1$invoke$$inlined$fixedRateTimer$1";
    public final /* synthetic */ C2JG A00;
    public final /* synthetic */ List A01;

    public C43293KcN(C2JG c2jg, List list) {
        this.A00 = c2jg;
        this.A01 = list;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        this.A00.A05(C43990Kol.A01(this.A01, 17));
    }
}
