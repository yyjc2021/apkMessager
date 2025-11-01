package p000X;

import android.content.Intent;
import android.graphics.drawable.Animatable;
import java.util.Map;

/* renamed from: X.8Xc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C177818Xc extends AbstractC37856Hyv {
    public Animatable A00;
    public C177848Xf A01;
    public boolean A02;
    public boolean A03;
    public final C28251Dj A04;
    public final boolean A05;
    public final C8W2 A06;

    public C177818Xc(C28251Dj c28251Dj, C8W2 c8w2, boolean z) {
        this.A05 = z;
        this.A06 = c8w2;
        this.A04 = c28251Dj;
    }

    @Override // p000X.C36444HTb, p000X.InterfaceC44586Kz6
    public void C4d(String str, Throwable th) {
        C8W2 c8w2;
        C8W1 c8w1;
        C24750yX.A0G(th, 1);
        if (this.A01 == null || (c8w2 = this.A06) == null || th.equals(AbstractC1077053x.A00)) {
            return;
        }
        if (this.A02) {
            c8w1 = C8W1.HIDDEN;
        } else if (!this.A03) {
            return;
        } else {
            c8w1 = C8W1.REQUESTED;
        }
        c8w2.A01(c8w1);
    }

    @Override // p000X.C36444HTb, p000X.InterfaceC44586Kz6
    public /* bridge */ /* synthetic */ void C5i(Animatable animatable, Object obj, String str) {
        Map mapAnh;
        InterfaceC90584Kp interfaceC90584Kp = (InterfaceC90584Kp) obj;
        if (this.A05) {
            this.A00 = animatable;
        }
        Intent intentA08 = AnonymousClass001.A08("com.facebook.orca.media.progress.MEDIA_LOAD_COMPLETE");
        String strValueOf = String.valueOf((interfaceC90584Kp == null || (mapAnh = interfaceC90584Kp.Anh()) == null) ? null : mapAnh.get("uri_source"));
        intentA08.putExtra("image_url", strValueOf);
        C96X c96x = C96X.A01;
        Object obj2 = C18O.A0w(strValueOf, "?", 0).get(0);
        synchronized (c96x) {
            C24750yX.A0G(obj2, 0);
            C96X.A00.put(obj2, true);
        }
        C28251Dj c28251Dj = this.A04;
        if (c28251Dj != null) {
            c28251Dj.Cur(intentA08);
        }
    }
}
