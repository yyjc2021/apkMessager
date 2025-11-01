package p000X;

import com.google.common.collect.ImmutableList;

/* renamed from: X.TwA, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class RunnableC59716TwA implements Runnable {
    public static final String __redex_internal_original_name = "DatabaseConnectionStore$3";
    public final /* synthetic */ AbstractC57319SlI A00;
    public final /* synthetic */ C58565TSt A01;
    public final /* synthetic */ SAj A02;
    public final /* synthetic */ SAj A03;

    public RunnableC59716TwA(AbstractC57319SlI abstractC57319SlI, C58565TSt c58565TSt, SAj sAj, SAj sAj2) {
        this.A01 = c58565TSt;
        this.A00 = abstractC57319SlI;
        this.A03 = sAj;
        this.A02 = sAj2;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A01.A06.BzH(this.A03, this.A02, ImmutableList.m411of((Object) this.A00), 1);
    }
}
