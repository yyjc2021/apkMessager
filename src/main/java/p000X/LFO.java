package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes9.dex */
public final class LFO implements InterfaceC50500OVr {
    public final BTE A00;
    public final MigColorScheme A01;
    public final Boolean A02;
    public final Boolean A03;
    public final Integer A04;
    public final boolean A05;

    @NeverInline
    public LFO(BTE bte, MigColorScheme migColorScheme, Boolean bool, Boolean bool2, Integer num, boolean z) {
        this.A00 = bte;
        this.A01 = migColorScheme;
        this.A04 = num;
        this.A03 = bool;
        this.A02 = bool2;
        this.A05 = z;
    }

    @Override // p000X.InterfaceC50500OVr
    public Integer B6n() {
        return null;
    }

    @Override // p000X.InterfaceC50500OVr
    public int BC9() {
        return 16700;
    }

    public LFO() {
        this(null, null, null, null, null, false);
    }
}
