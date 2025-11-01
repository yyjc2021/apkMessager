package p000X;

import android.content.ContentResolver;
import java.util.concurrent.Executor;

/* loaded from: classes8.dex */
public final class K97 implements InterfaceC88784By {
    public ContentResolver A00;
    public Executor A01;

    @Override // p000X.InterfaceC88784By
    public void CjS(InterfaceC877346o interfaceC877346o, C4Hb c4Hb) {
        C46J c46j = (C46J) c4Hb;
        InterfaceC90394Jt interfaceC90394Jt = c46j.A05;
        C2CD c2cd = c46j.A07;
        c4Hb.CkD("local", "video");
        IEF ief = new IEF(interfaceC877346o, this, c4Hb, c4Hb, interfaceC90394Jt, interfaceC90394Jt, c2cd);
        c4Hb.A5V(new C64472w1(this, ief, 2));
        this.A01.execute(ief);
    }
}
