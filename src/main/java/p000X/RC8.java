package p000X;

import java.util.Map;
import java.util.concurrent.ExecutorService;

/* loaded from: classes10.dex */
public final class RC8 implements InterfaceC55827RqN {
    public InterfaceC55827RqN A00;
    public ExecutorService A01;

    @Override // p000X.InterfaceC55827RqN
    public void Bwl(String str, int i, Map map) {
        this.A01.execute(new RV5(this, str, map, i));
    }

    @Override // p000X.InterfaceC55827RqN
    public void C4m(Exception exc, Map map, int i, boolean z) {
        C24750yX.A0G(map, 3);
        this.A01.execute(new RVS(this, exc, map, i, z));
    }
}
