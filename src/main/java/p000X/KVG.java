package p000X;

import com.google.common.collect.ImmutableList;

/* loaded from: classes8.dex */
public final class KVG implements Runnable {
    public static final String __redex_internal_original_name = "AvatarContentSearchUtil$Companion$notifyResult$1";
    public final /* synthetic */ J8U A00;
    public final /* synthetic */ ImmutableList A01;

    public KVG(J8U j8u, ImmutableList immutableList) {
        this.A00 = j8u;
        this.A01 = immutableList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A00.A01(new JS7(this.A01, ImmutableList.m410of(), null));
    }
}
