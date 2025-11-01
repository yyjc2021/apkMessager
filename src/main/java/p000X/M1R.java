package p000X;

import com.facebook.privacy.e2ee.genericimpl.store.DevicePkeKeypairStoreImplKt;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes9.dex */
public final class M1R extends AbstractC874145a {
    public final /* synthetic */ NiW A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ AtomicReference A02;

    public M1R(NiW niW, String str, AtomicReference atomicReference) {
        this.A00 = niW;
        this.A02 = atomicReference;
        this.A01 = str;
    }

    @Override // p000X.InterfaceC873244m
    public boolean BYb(int i) {
        return i == 4;
    }

    @Override // p000X.InterfaceC873244m
    public void CP3(int i, int i2, String str) {
        if (this.A02.get() != null) {
            throw AnonymousClass001.A0R("onEvicted");
        }
        MOW mow = this.A00.A01;
        String str2 = this.A01;
        C2R7 c2r7A0H = ECF.A0H(C18M.A00(1248));
        c2r7A0H.A0E("key", str);
        c2r7A0H.A0D("reason", i);
        c2r7A0H.A0D("size", 0L);
        c2r7A0H.A0E(DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY, "DiskCacheV2");
        c2r7A0H.A0E("cacheType", str2);
        C35291fi c35291fiA09 = AbstractC44810L6p.A09(mow.A00);
        if (LNO.A00 == null) {
            synchronized (LNO.class) {
                if (LNO.A00 == null) {
                    LNO.A00 = new LNO(c35291fiA09);
                }
            }
        }
        LNO.A00.A03(c2r7A0H);
    }
}
