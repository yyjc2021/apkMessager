package p000X;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;

/* renamed from: X.1sG */
/* loaded from: classes2.dex */
public final class C41781sG {
    public final ImmutableMap A00;

    public C41781sG(ImmutableMap immutableMap) {
        this.A00 = immutableMap;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C41781sG)) {
            return false;
        }
        return C42391td.A01(this).equals(C42391td.A01((C41781sG) obj));
    }

    public int hashCode() {
        return C42391td.A01(this).hashCode();
    }

    public String toString() {
        return AbstractC10760Rg.A0x("ZeroEnabledFeaturesWithExperimentsParams:{", ", enabled_ui_features_with_experiments=", this.A00.toString(), "}");
    }

    public C41781sG() {
        this.A00 = RegularImmutableMap.A03;
    }
}
