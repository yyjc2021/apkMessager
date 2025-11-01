package p000X;

import android.content.ContentResolver;
import android.os.CancellationSignal;
import java.util.concurrent.Executor;

/* loaded from: classes8.dex */
public final class HU2 implements InterfaceC88784By {
    public final ContentResolver A00;
    public final Boolean A01;
    public final Boolean A02;
    public final Executor A03;

    public HU2(ContentResolver contentResolver, Boolean bool, Boolean bool2, Executor executor) {
        this.A03 = executor;
        this.A00 = contentResolver;
        this.A01 = bool;
        this.A02 = bool2;
    }

    @Override // p000X.InterfaceC88784By
    public void CjS(InterfaceC877346o interfaceC877346o, C4Hb c4Hb) {
        C46J c46j = (C46J) c4Hb;
        InterfaceC90394Jt interfaceC90394Jt = c46j.A05;
        C2CD c2cd = c46j.A07;
        c4Hb.CkD("local", "thumbnail_bitmap");
        HU4 hu4 = new HU4(new CancellationSignal(), interfaceC877346o, this, c4Hb, c4Hb, interfaceC90394Jt, interfaceC90394Jt, c2cd);
        c4Hb.A5V(new C64472w1(this, hu4, 1));
        this.A03.execute(hu4);
    }
}
