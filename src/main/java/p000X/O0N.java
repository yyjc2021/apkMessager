package p000X;

import com.facebook.storage.cask.fbapps.FBCask;
import java.io.File;

/* loaded from: classes9.dex */
public final class O0N implements C4DH {
    public final /* synthetic */ C72203Tm A00;

    public O0N(C72203Tm c72203Tm) {
        this.A00 = c72203Tm;
    }

    @Override // p000X.C4DH
    public File AWE(C1S5 c1s5) {
        C72203Tm c72203Tm = this.A00;
        C4DH c4dhAw0 = ((FBCask) C273418w.A0D(c72203Tm.A00)).Aw0();
        c1s5.A01 = c72203Tm.A03;
        return c4dhAw0.AWE(c1s5);
    }

    @Override // p000X.C4DH
    public File Cma(C1S5 c1s5, File file) {
        C24750yX.A0G(file, 0);
        C72203Tm c72203Tm = this.A00;
        C4DH c4dhAw0 = ((FBCask) C273418w.A0D(c72203Tm.A00)).Aw0();
        c1s5.A01 = c72203Tm.A03;
        return c4dhAw0.Cma(c1s5, file);
    }
}
