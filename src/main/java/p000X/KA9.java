package p000X;

import android.content.Intent;
import android.net.Uri;

/* loaded from: classes8.dex */
public final class KA9 implements InterfaceC44259Ktg {
    public final /* synthetic */ C41681s6 A00;

    public KA9(C41681s6 c41681s6) {
        this.A00 = c41681s6;
    }

    @Override // p000X.InterfaceC44259Ktg
    public void C38(C58462jc c58462jc) {
        Uri uriA04 = C0C4.A04(c58462jc.A0o());
        Intent intentA0C = AbstractC93734aB.A0C();
        intentA0C.setData(uriA04);
        intentA0C.addFlags(268435456);
        AbstractC10200Or.A0B(this.A00.A0C, intentA0C);
    }
}
