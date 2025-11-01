package p000X;

import android.content.Context;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.0D9, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0D9 implements C12D {
    public final Context A00;

    @NeverInline
    private C11T A00() {
        C07890Cs c07890Cs = (C07890Cs) AbstractC07800Ch.A00;
        Context context = this.A00;
        Object obj = c07890Cs.A01.A00;
        return (obj != null ? (C07870Cq) obj : c07890Cs.A02()).A00(context, AbstractC10760Rg.A0Z("rti.mqtt.", AbstractC07930Cw.A01(C0RG.A07)));
    }

    @Override // p000X.C12D
    public Integer AxY() {
        return null;
    }

    @Override // p000X.C12D
    public Integer AxZ() {
        return null;
    }

    @Override // p000X.C12D
    public Integer Axa() {
        return null;
    }

    @Override // p000X.C12D
    public Integer Axb() {
        return null;
    }

    @Override // p000X.C12D
    public Integer B5i() {
        return null;
    }

    @Override // p000X.C12D
    public Integer BDd() {
        return null;
    }

    public C0D9(Context context) {
        this.A00 = context;
    }

    @Override // p000X.C12D
    public String AYt() {
        return A00().getString("analytics_endpoint", "");
    }

    @Override // p000X.C12D
    public String B1B() {
        return A00().getString("host_name_ipv6", "");
    }
}
