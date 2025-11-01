package p000X;

import com.google.common.collect.ImmutableList;
import kotlin.jvm.functions.Function1;

/* loaded from: classes7.dex */
public final class HCF implements Runnable {
    public static final String __redex_internal_original_name = "GqlMontageViewerLoader$loadMontageCardsByUserId$1$onSuccess$1";
    public final /* synthetic */ ImmutableList.Builder A00;
    public final /* synthetic */ Function1 A01;

    public HCF(ImmutableList.Builder builder, Function1 function1) {
        this.A01 = function1;
        this.A00 = builder;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A01.invoke(C1C4.A01(this.A00));
    }
}
