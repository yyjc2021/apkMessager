package p000X;

import java.util.HashMap;

/* renamed from: X.KXz, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43103KXz implements Runnable {
    public static final String __redex_internal_original_name = "StateHelper$1";
    public final /* synthetic */ C36599HaA A00;
    public final /* synthetic */ C118825ig A01;
    public final /* synthetic */ Object A02;
    public final /* synthetic */ String A03;

    public RunnableC43103KXz(C36599HaA c36599HaA, C118825ig c118825ig, Object obj, String str) {
        this.A01 = c118825ig;
        this.A00 = c36599HaA;
        this.A03 = str;
        this.A02 = obj;
    }

    @Override // java.lang.Runnable
    public void run() {
        C118825ig c118825ig = this.A01;
        C36599HaA c36599HaA = this.A00;
        String str = this.A03;
        Object obj = this.A02;
        C36598Ha9 c36598Ha9A01 = AbstractC42032JuC.A01(c118825ig);
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put(str, obj);
        c36598Ha9A01.A01.A06(c118825ig, new RunnableC43064KWm(c36599HaA, c118825ig, mapA0w));
    }
}
