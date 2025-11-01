package p000X;

import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$drawable.C01903;

/* renamed from: X.Nus, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49708Nus implements L6L {
    public String A00;
    public boolean A01;
    public boolean A02;

    @Override // p000X.L6L
    public String AXI() {
        return this.A00;
    }

    @Override // p000X.L6M
    public MGl Afs() {
        return MGl.ACTIVATE_SECURITY_PIN;
    }

    @Override // p000X.L6L
    public int Ake() {
        return this.A02 ? C01892.fb_ic_settings_outline_20 : C01903.fb_ic_privacy_20;
    }

    @Override // p000X.L6L
    public boolean BV0() {
        return this.A01;
    }
}
