package p000X;

import android.os.Handler;
import com.facebook.orca.R;
import dalvik.annotation.optimization.NeverInline;
import java.util.AbstractMap;

/* loaded from: classes9.dex */
public final class MY5 {
    public long A00;
    public Handler A01;
    public C48083MtK A02;
    public Runnable A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;

    @NeverInline
    public void A00() {
        this.A04 = true;
        this.A01.removeCallbacks(this.A03);
        C48083MtK c48083MtK = this.A02;
        C118825ig c118825ig = (C118825ig) c48083MtK.A03.get();
        if (c118825ig != null) {
            ((AbstractMap) c118825ig.A00(R.id._name_removed__res_0x7f0b0251)).remove(c48083MtK.A02);
        }
    }
}
