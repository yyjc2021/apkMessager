package p000X;

import java.util.Map;

/* renamed from: X.TZf, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58607TZf implements U7T {
    public final /* synthetic */ C58626TZz A00;
    public final /* synthetic */ C58631Ta4 A01;
    public final /* synthetic */ Object A02;

    public C58607TZf(C58626TZz c58626TZz, C58631Ta4 c58631Ta4, Object obj) {
        this.A00 = c58626TZz;
        this.A02 = obj;
        this.A01 = c58631Ta4;
    }

    @Override // p000X.U7T
    public void dispose() {
        C58626TZz c58626TZz = this.A00;
        C42121sv c42121sv = c58626TZz.A01;
        Object obj = this.A02;
        Object objA0A = c42121sv.A0A(obj);
        C58631Ta4 c58631Ta4 = this.A01;
        if (objA0A == c58631Ta4) {
            Map map = c58626TZz.A02;
            Map mapChA = c58631Ta4.A03.ChA();
            if (mapChA.isEmpty()) {
                map.remove(obj);
            } else {
                map.put(obj, mapChA);
            }
        }
    }
}
