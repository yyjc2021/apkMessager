package p000X;

import android.os.Handler;
import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.Td9, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58815Td9 implements InterfaceC44415KwJ {
    public final /* synthetic */ C56319S0n A00;

    public C58815Td9(C56319S0n c56319S0n) {
        this.A00 = c56319S0n;
    }

    @Override // p000X.InterfaceC44415KwJ
    public void Bnj() {
    }

    @Override // p000X.InterfaceC44415KwJ
    public void Bpc() {
        C56319S0n c56319S0n = this.A00;
        if (C56319S0n.A12(c56319S0n)) {
            if (c56319S0n.A1i) {
                c56319S0n.A1i = false;
                new Handler().post(new SIL(c56319S0n));
            }
            if (!c56319S0n.A1g) {
                THE the = c56319S0n.A1W;
                if (the != null && !the.A04() && !(!c56319S0n.A1C.A01.isEmpty())) {
                    C56319S0n.A0d(c56319S0n);
                }
                if (c56319S0n.A15.A0A && (!r1.A07.Ac7(C1DM.A0X, false))) {
                    C56319S0n.A0f(c56319S0n, 0);
                }
                C56319S0n.A0X(c56319S0n);
                return;
            }
            C58538TMj c58538TMj = c56319S0n.A15;
            c58538TMj.A09 = true;
            c58538TMj.A02(c56319S0n.A0L);
            FbSharedPreferences fbSharedPreferences = c58538TMj.A07;
            C28051Cd c28051Cd = C1DM.A0X;
            if (!fbSharedPreferences.Ac7(c28051Cd, false)) {
                C48c c48cEdit = c58538TMj.A07.edit();
                c48cEdit.putBoolean(c28051Cd, true);
                c48cEdit.commit();
                c58538TMj.A0A = false;
            }
        }
    }
}
