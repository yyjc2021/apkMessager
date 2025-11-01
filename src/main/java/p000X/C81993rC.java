package p000X;

import java.util.Map;

/* renamed from: X.3rC */
/* loaded from: classes3.dex */
public final class C81993rC extends AbstractC82143rW {
    public final long A00;

    public /* synthetic */ C81993rC(C1HA c1ha, String str, String str2, Map map, long j) {
        String name = Thread.currentThread().getName();
        C24750yX.A0G(str2, 3);
        C24750yX.A0G(name, 4);
        C0GK c0gk = new C0GK();
        c0gk.put("timestamp", Long.valueOf(j));
        c0gk.putAll(map);
        super(c1ha, str, str2, name, c0gk.A06());
        this.A00 = j;
    }
}
