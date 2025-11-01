package p000X;

import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.70P */
/* loaded from: classes4.dex */
public final class C70P {
    public ImmutableList A00;
    public boolean A01;

    @NeverInline
    public C70P(C1508870h c1508870h) {
        this.A01 = c1508870h.A01;
        this.A00 = c1508870h.A00;
    }

    @NeverInline
    public void A00(ImmutableList immutableList) {
        this.A00 = immutableList;
        if (immutableList != null) {
            return;
        }
        C2N6.A07(immutableList, "mediaDrawerItems");
        throw C0RU.createAndThrow();
    }

    @NeverInline
    public C70P() {
        this.A00 = ImmutableList.m410of();
    }
}
