package p000X;

import com.facebook.privacy.e2ee.KeyPairVersion;
import com.meta.compose.material3.bottomsheet.AnchoredDraggableState;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class K2J implements UAT {
    public final /* synthetic */ EnumC56735STs A00;
    public final /* synthetic */ JYC A01;
    public final /* synthetic */ Function1 A02;

    public K2J(EnumC56735STs enumC56735STs, JYC jyc, Function1 function1) {
        this.A01 = jyc;
        this.A02 = function1;
        this.A00 = enumC56735STs;
    }

    @Override // p000X.UAT
    public Object CLP(InterfaceC09350Kg interfaceC09350Kg, long j, long j2) {
        this.A02.invoke(new Float(C58566TSu.A00(j2)));
        return new C58566TSu(j2);
    }

    @Override // p000X.UAT
    public long CLT(long j, long j2, int i) {
        if (i != 1) {
            return 0L;
        }
        AnchoredDraggableState anchoredDraggableState = this.A01.A03;
        float fA05 = anchoredDraggableState.A05(Float.intBitsToFloat((int) (j2 & KeyPairVersion.UINT32MAX)));
        float fA00 = L0E.A00(anchoredDraggableState);
        anchoredDraggableState.A02.Cz8(fA05);
        float f = fA05 - fA00;
        if (this.A00 != EnumC56735STs.A03) {
            f = 0.0f;
        }
        return (Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits(f) & KeyPairVersion.UINT32MAX);
    }

    @Override // p000X.UAT
    public Object CLW(InterfaceC09350Kg interfaceC09350Kg, long j) {
        float fA00 = C58566TSu.A00(j);
        AnchoredDraggableState anchoredDraggableState = this.A01.A03;
        float fA04 = anchoredDraggableState.A04();
        float fA002 = AnchoredDraggableState.A01(anchoredDraggableState).A00();
        if (fA00 >= 0.0f || fA04 <= fA002) {
            j = 0;
        } else {
            this.A02.invoke(new Float(fA00));
        }
        return new C58566TSu(j);
    }

    @Override // p000X.UAT
    public long CLX(long j, int i) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j & KeyPairVersion.UINT32MAX));
        if (fIntBitsToFloat >= 0.0f || i != 1) {
            return 0L;
        }
        AnchoredDraggableState anchoredDraggableState = this.A01.A03;
        float fA05 = anchoredDraggableState.A05(fIntBitsToFloat);
        float fA00 = L0E.A00(anchoredDraggableState);
        anchoredDraggableState.A02.Cz8(fA05);
        float f = fA05 - fA00;
        if (this.A00 != EnumC56735STs.A03) {
            f = 0.0f;
        }
        return (Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits(f) & KeyPairVersion.UINT32MAX);
    }
}
