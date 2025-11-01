package p000X;

import java.io.Serializable;

/* renamed from: X.3t3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C82983t3 implements C4MU, Serializable {
    public static final long serialVersionUID = 1;
    public String _rootValueSeparator = C4MU.A00.toString();
    public C38861m7 _separators;

    public C82983t3() {
        C38861m7 c38861m7 = C4MU.A01;
        EnumC38871m8 enumC38871m8 = EnumC38871m8.NONE;
        if (c38861m7.objectFieldValueSpacing != enumC38871m8) {
            String str = c38861m7.rootSeparator;
            char c = c38861m7.objectFieldValueSeparator;
            char c2 = c38861m7.objectEntrySeparator;
            c38861m7 = new C38861m7(enumC38871m8, c38861m7.objectEntrySpacing, c38861m7.arrayValueSpacing, str, c38861m7.objectEmptySeparator, c38861m7.arrayEmptySeparator, c, c2, c38861m7.arrayValueSeparator);
        }
        this._separators = c38861m7;
    }

    @Override // p000X.C4MU
    public void AB8(C4MK c4mk) {
    }

    @Override // p000X.C4MU
    public void ABE(C4MK c4mk) {
    }

    @Override // p000X.C4MU
    public void DMA(C4MK c4mk) {
        c4mk.A0n(this._separators.arrayValueSeparator);
    }

    @Override // p000X.C4MU
    public void DMG(C4MK c4mk, int i) {
        c4mk.A0n(']');
    }

    @Override // p000X.C4MU
    public void DMH(C4MK c4mk, int i) {
        c4mk.A0n('}');
    }

    @Override // p000X.C4MU
    public void DMT(C4MK c4mk) {
        c4mk.A0n(this._separators.objectEntrySeparator);
    }

    @Override // p000X.C4MU
    public void DMU(C4MK c4mk) {
        c4mk.A0n(this._separators.objectFieldValueSeparator);
    }

    @Override // p000X.C4MU
    public void DMX(C4MK c4mk) {
        String str = this._rootValueSeparator;
        if (str != null) {
            c4mk.A18(str);
        }
    }

    @Override // p000X.C4MU
    public void DMZ(C4MK c4mk) {
        c4mk.A0n('[');
    }

    @Override // p000X.C4MU
    public void DMa(C4MK c4mk) {
        c4mk.A0n('{');
    }
}
