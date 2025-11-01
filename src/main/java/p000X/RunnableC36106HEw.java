package p000X;

import android.net.Uri;
import com.google.common.collect.ImmutableList;

/* renamed from: X.HEw, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC36106HEw implements Runnable {
    public static final String __redex_internal_original_name = "MontageViewMorePageFrament$2";
    public final /* synthetic */ int A00;
    public final /* synthetic */ Uri A01;
    public final /* synthetic */ F1Y A02;
    public final /* synthetic */ ImmutableList.Builder A03;
    public final /* synthetic */ ImmutableList.Builder A04;

    public RunnableC36106HEw(Uri uri, F1Y f1y, ImmutableList.Builder builder, ImmutableList.Builder builder2, int i) {
        this.A02 = f1y;
        this.A00 = i;
        this.A01 = uri;
        this.A03 = builder;
        this.A04 = builder2;
    }

    @Override // java.lang.Runnable
    public void run() {
        F1Y.A01(this.A01, this.A02, this.A03, this.A04, this.A00);
    }
}
