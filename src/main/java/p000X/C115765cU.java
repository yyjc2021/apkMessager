package p000X;

/* renamed from: X.5cU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C115765cU {
    public int A00;
    public final C115405bn A01;

    public C115765cU(C115405bn c115405bn) {
        this.A01 = c115405bn;
        this.A00 = c115405bn.defaultValue;
    }

    private void A00(EnumC115775cV enumC115775cV) {
        if (enumC115775cV != null) {
            C115405bn c115405bn = this.A01;
            if (c115405bn.useNetworkQuality) {
                int iOrdinal = enumC115775cV.ordinal();
                this.A00 = iOrdinal != 4 ? iOrdinal != 3 ? iOrdinal != 2 ? iOrdinal != 1 ? iOrdinal != 0 ? c115405bn.defaultValue : c115405bn.degradedValue : c115405bn.poorValue : c115405bn.moderateValue : c115405bn.goodValue : c115405bn.excellentValue;
            }
        }
    }

    public void A01(EnumC115775cV enumC115775cV) {
        C115405bn c115405bn = this.A01;
        if (!c115405bn.useNetworkQuality || !c115405bn.useNetworkType) {
            A00(enumC115775cV);
        } else if (!c115405bn.useNetworkQualityWifiOnly && enumC115775cV != EnumC115775cV.UNKNOWN) {
            A00(enumC115775cV);
            return;
        }
        if (c115405bn.useNetworkType) {
            this.A00 = c115405bn.defaultValue;
        }
    }
}
