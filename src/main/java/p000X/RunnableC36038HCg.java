package p000X;

import com.google.common.collect.ImmutableList;

/* renamed from: X.HCg, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC36038HCg implements Runnable {
    public static final String __redex_internal_original_name = "OmniPickerSuggestionsLoader$startLoading$1";
    public final /* synthetic */ C34418GQk A00;
    public final /* synthetic */ ImmutableList A01;

    public RunnableC36038HCg(C34418GQk c34418GQk, ImmutableList immutableList) {
        this.A00 = c34418GQk;
        this.A01 = immutableList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C34418GQk c34418GQk = this.A00;
        C30415EMd c30415EMd = c34418GQk.A00;
        if (c30415EMd != null) {
            c30415EMd.A0E(new C34222GDf(null, this.A01, null, 0, 40, false, ((C180958fI) C273418w.A0D(c34418GQk.A06)).A02()));
        }
    }
}
