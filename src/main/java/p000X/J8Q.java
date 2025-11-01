package p000X;

import com.facebook.messaging.montage.composer.MontageComposerFragment;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class J8Q {
    public C42349K4c A00;
    public MontageComposerFragment A01;
    public KDA A02;

    public J3M A00() {
        KD6 kd6 = this.A02.A0P;
        boolean z = kd6.A0D;
        int size = kd6.A0C.size();
        J3M j3m = new J3M();
        j3m.A01 = z;
        j3m.A00 = size;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return j3m;
    }

    public boolean A01() {
        AbstractC37789HxV abstractC37789HxV = (AbstractC37789HxV) ((InterfaceC44639Kzy) this.A00.A14.A03());
        if (abstractC37789HxV == null) {
            return false;
        }
        IYw iYw = (IYw) abstractC37789HxV;
        if (!iYw.A1a()) {
            return false;
        }
        J3K j3k = iYw.A02;
        if (j3k != null) {
            return j3k.A00.A05();
        }
        throw AnonymousClass001.A0O();
    }
}
