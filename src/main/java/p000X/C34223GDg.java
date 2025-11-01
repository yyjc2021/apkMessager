package p000X;

import com.facebook.messaging.sharing.broadcastflow.model.SendState;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.Arrays;
import redex.C$StoreFenceHelper;

/* renamed from: X.GDg, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34223GDg {
    public HPQ A01;
    public FKH A02;
    public MigColorScheme A04;
    public String A05;
    public SendState A03 = null;
    public int A00 = 0;
    public boolean A06 = false;

    public C34223GDg(HPQ hpq, FKH fkh, MigColorScheme migColorScheme) {
        this.A01 = hpq;
        this.A02 = fkh;
        String strBLd = hpq.BLd();
        this.A05 = (strBLd == null || strBLd.length() == 0) ? "" : strBLd;
        this.A04 = migColorScheme;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public final boolean A00(C34223GDg c34223GDg) {
        C24750yX.A0G(c34223GDg, 0);
        return C24750yX.areEqual(this.A01.getId(), c34223GDg.A01.getId()) && this.A03 == c34223GDg.A03 && this.A02 == c34223GDg.A02 && C24750yX.areEqual(this.A05, c34223GDg.A05) && C24750yX.areEqual(this.A04, c34223GDg.A04) && this.A06 == c34223GDg.A06;
    }

    public boolean equals(Object obj) {
        if (obj == null || !C24750yX.areEqual(obj.getClass(), C34223GDg.class)) {
            return false;
        }
        C34223GDg c34223GDg = (C34223GDg) obj;
        return A00(c34223GDg) && this.A00 == c34223GDg.A00;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A01, this.A05, this.A02, this.A03, Integer.valueOf(this.A00), this.A04, null, Boolean.valueOf(this.A06)});
    }
}
