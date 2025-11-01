package p000X;

/* loaded from: classes9.dex */
public final class NzF implements InterfaceC44331Kur {

    /* renamed from: $t */
    public final int f2958$t;
    public final Object A00;

    public NzF(LT8 lt8, int i) {
        this.f2958$t = i;
        this.A00 = lt8;
    }

    @Override // p000X.InterfaceC44331Kur
    public final void onFailure(Throwable th) {
        String str;
        String str2;
        int i = this.f2958$t;
        LT8 lt8 = (LT8) this.A00;
        AbstractC44811L6q.A1N(lt8);
        NP2 np2 = lt8.A08;
        switch (i) {
            case 0:
                if (np2 != null) {
                    str = "native_templates_error";
                    str2 = "Error rendering NT Context Switch Dialog";
                    break;
                } else {
                    return;
                }
            case 1:
                if (np2 != null) {
                    str = "native_templates_error";
                    str2 = "Error rendering NT Context Choose Dialog";
                    break;
                } else {
                    return;
                }
            case 2:
                if (np2 != null) {
                    str = "native_templates_error";
                    str2 = "Error rendering NT Context Create Dialog";
                    break;
                } else {
                    return;
                }
            case 3:
                if (np2 != null) {
                    str = "native_templates_error";
                    str2 = "Error rendering NT Game Switch Dialog";
                    break;
                } else {
                    return;
                }
            case 4:
                if (np2 != null) {
                    str = "native_templates_error";
                    str2 = "Error rendering NT Community Hud Dialog";
                    break;
                } else {
                    return;
                }
            case 5:
                if (np2 != null) {
                    str = "native_templates_error";
                    str2 = "Error rendering NT GS Share Dialog";
                    break;
                } else {
                    return;
                }
            default:
                if (np2 != null) {
                    str = "native_templates_error";
                    str2 = "Error rendering NT Player Invite Dialog";
                    break;
                } else {
                    return;
                }
        }
        np2.A0L(str, str2, th);
    }
}
