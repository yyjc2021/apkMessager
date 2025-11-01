package p000X;

import com.facebook.privacy.e2ee.KeyPairVersion;
import redex.C$StoreFenceHelper;

/* renamed from: X.HpX */
/* loaded from: classes8.dex */
public final class C37394HpX extends AbstractC57232SjJ {
    public C37394HpX() {
        this.A00 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.AbstractC57232SjJ
    public float A00(InterfaceC60153UAx interfaceC60153UAx, InterfaceC60153UAx interfaceC60153UAx2, float f) {
        return Float.intBitsToFloat((int) (interfaceC60153UAx2.Bec(interfaceC60153UAx, (Float.floatToRawIntBits(AbstractC36435HSq.A01((int) (interfaceC60153UAx.BEH() >> 32))) << 32) | (Float.floatToRawIntBits(f) & KeyPairVersion.UINT32MAX)) & KeyPairVersion.UINT32MAX));
    }
}
