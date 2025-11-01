package p000X;

import com.facebook.profilo.provider.constants.ExternalProviders;
import com.facebook.systrace.Systrace;

/* renamed from: X.00k, reason: invalid class name */
/* loaded from: classes.dex */
public final class C00k extends AbstractC24870yj {
    public boolean A00;

    public C00k() {
        super(null, null);
    }

    @Override // p000X.AbstractC24870yj
    public int getSupportedProviders() {
        return ExternalProviders.A07.A01;
    }

    @Override // p000X.AbstractC24870yj
    public int getTracingProviders() {
        if (this.A00) {
            return ExternalProviders.A07.A01;
        }
        return 0;
    }

    @Override // p000X.AbstractC24870yj
    public void disable() {
        int iA03 = C0DX.A03(-327011069);
        Systrace.A00 = 0L;
        this.A00 = false;
        C0DX.A09(334625755, iA03);
    }

    @Override // p000X.AbstractC24870yj
    public void enable() {
        int iA03 = C0DX.A03(-1921993945);
        Systrace.A00 = 4855650047762977L;
        this.A00 = true;
        C0DX.A09(1149872055, iA03);
    }
}
