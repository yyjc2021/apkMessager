package p000X;

import android.os.ConditionVariable;

/* loaded from: classes10.dex */
public final class RAU implements InterfaceC55872RrR {
    public final /* synthetic */ P30 A00;

    public RAU(P30 p30) {
        this.A00 = p30;
    }

    @Override // p000X.InterfaceC55872RrR
    public C8F8 B9m() {
        return C8F8.A0L;
    }

    @Override // p000X.InterfaceC55872RrR
    public void disable() {
        R66 r66 = this.A00.A0K;
        if (r66 == null || !r66.A08) {
            return;
        }
        C54122Qpj c54122Qpj = r66.A00;
        c54122Qpj.A0G = false;
        c54122Qpj.A05.post(c54122Qpj.A0B);
        R6I r6i = r66.A04;
        if (r6i != null) {
            r66.A05.A03(r6i);
        }
        r66.A08 = false;
    }

    @Override // p000X.InterfaceC55872RrR
    public void enable() {
        R66 r66 = this.A00.A0K;
        if (r66 == null || r66.A08) {
            return;
        }
        C54122Qpj c54122Qpj = r66.A00;
        c54122Qpj.A0G = true;
        c54122Qpj.A05.post(c54122Qpj.A0A);
        if (c54122Qpj.A0D) {
            ConditionVariable conditionVariable = c54122Qpj.A04;
            conditionVariable.block();
            conditionVariable.close();
        }
        R6I r6i = r66.A04;
        if (r6i != null) {
            R6A r6a = r66.A05;
            r6a.A01(r6a.A02, r6i);
        }
        r66.A08 = true;
        r66.A09 = false;
    }
}
