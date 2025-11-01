package p000X;

import com.google.common.collect.ImmutableList;
import kotlin.jvm.functions.Function1;

/* loaded from: classes7.dex */
public final class HCE implements Runnable {
    public static final String __redex_internal_original_name = "GqlMontageViewerLoader$loadMontageBucketInfosByBucketIds$4";
    public final /* synthetic */ ImmutableList A00;
    public final /* synthetic */ Function1 A01;

    public HCE(ImmutableList immutableList, Function1 function1) {
        this.A01 = function1;
        this.A00 = immutableList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A01.invoke(this.A00);
    }
}
