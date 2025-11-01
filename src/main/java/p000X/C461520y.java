package p000X;

import android.app.Activity;
import com.google.common.base.Present;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.20y */
/* loaded from: classes2.dex */
public final class C461520y {
    public Activity A01;
    public AbstractC90794Lp A02;
    public Set A03;
    public boolean A04;
    public boolean A05 = true;
    public boolean A06 = false;
    public int A00 = 0;

    public C461520y() {
        this.A04 = false;
        AbstractC90794Lp abstractC90794Lp = (AbstractC90794Lp) C272118f.A01(98397);
        this.A04 = abstractC90794Lp.A0R();
        this.A02 = abstractC90794Lp;
        ((C41801sJ) abstractC90794Lp).A00 = new Present(this);
        this.A03 = new HashSet();
    }

    public boolean A00() {
        boolean zA1T;
        Activity activity;
        if (!this.A02.A0R()) {
            return true;
        }
        synchronized (this) {
            zA1T = C18O.A1T(this.A00);
        }
        return !zA1T || (activity = this.A01) == null || (activity instanceof InterfaceC44081Kqm);
    }
}
