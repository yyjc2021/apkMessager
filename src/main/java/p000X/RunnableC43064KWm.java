package p000X;

import java.util.Map;

/* renamed from: X.KWm, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43064KWm implements Runnable {
    public static final String __redex_internal_original_name = "StateHelper$2";
    public final /* synthetic */ C36599HaA A00;
    public final /* synthetic */ C118825ig A01;
    public final /* synthetic */ Map A02;

    public RunnableC43064KWm(C36599HaA c36599HaA, C118825ig c118825ig, Map map) {
        this.A00 = c36599HaA;
        this.A02 = map;
        this.A01 = c118825ig;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A00.A03(this.A01, this.A02);
    }
}
