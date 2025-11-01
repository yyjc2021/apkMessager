package p000X;

import com.facebook.privacy.e2ee.KeyPairVersion;
import redex.C$StoreFenceHelper;

/* renamed from: X.HpY */
/* loaded from: classes8.dex */
public final class C37395HpY extends AbstractC57232SjJ {
    public C37395HpY() {
        this.A00 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.AbstractC57232SjJ
    public float A00(InterfaceC60153UAx interfaceC60153UAx, InterfaceC60153UAx interfaceC60153UAx2, float f) {
        float fA01 = AbstractC36435HSq.A01((int) (interfaceC60153UAx.BEH() & KeyPairVersion.UINT32MAX));
        return AbstractC36439HSu.A01(interfaceC60153UAx2.Bec(interfaceC60153UAx, (Float.floatToRawIntBits(fA01) & KeyPairVersion.UINT32MAX) | (Float.floatToRawIntBits(f) << 32)));
    }
}
