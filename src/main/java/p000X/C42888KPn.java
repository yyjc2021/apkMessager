package p000X;

import java.util.Map;
import java.util.UUID;
import kotlin.jvm.functions.Function2;

/* renamed from: X.KPn, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42888KPn implements InterfaceC44500Kxh {
    public InterfaceC44500Kxh A00;
    public Object A01;
    public Object A02;
    public Map A03;
    public Map A04;

    @Override // p000X.InterfaceC44500Kxh
    public C42891KPq BkX(Function2 function2) {
        C42891KPq c42891KPq;
        synchronized (this.A02) {
            C36627Hac c36627Hac = new C36627Hac(40, function2, this);
            UUID uuidRandomUUID = UUID.randomUUID();
            this.A04.put(uuidRandomUUID, C18N.A17(this.A00.BkX(c36627Hac), c36627Hac));
            c42891KPq = new C42891KPq(new HZE(12, this, uuidRandomUUID));
        }
        return c42891KPq;
    }

    @Override // p000X.InterfaceC44500Kxh
    public void start() {
        this.A00.start();
    }
}
