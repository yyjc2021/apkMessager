package p000X;

import android.content.Context;

/* renamed from: X.Ndp, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48945Ndp implements InterfaceC50438OSr {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ LDX A01;

    public C48945Ndp(Context context, LDX ldx) {
        this.A01 = ldx;
        this.A00 = context;
    }

    @Override // p000X.InterfaceC50438OSr
    public final boolean Bt2(Integer num) {
        LDX ldx;
        C24750yX.A0G(num, 0);
        if (num == C0RG.A01) {
            LDX ldx2 = this.A01;
            ldx2.A08(this.A00);
            ldx2.A00 = 2;
            return false;
        }
        int iIntValue = num.intValue();
        int i = 3;
        if (iIntValue == 0) {
            ldx = this.A01;
        } else {
            if (iIntValue != 2) {
                if (iIntValue == 3) {
                    ldx = this.A01;
                    i = 5;
                }
                return true;
            }
            ldx = this.A01;
            i = 4;
        }
        ldx.A00 = i;
        return true;
    }
}
