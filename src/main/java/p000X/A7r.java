package p000X;

import android.view.View;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* loaded from: classes5.dex */
public final class A7r implements View.OnClickListener {

    /* renamed from: $t */
    public final int f729$t;
    public final long A00;
    public final Object A01;
    public final Object A02;

    public A7r(C174088Ay c174088Ay, C144476ot c144476ot, int i, long j) {
        this.f729$t = i;
        this.A02 = c144476ot;
        this.A01 = c174088Ay;
        this.A00 = j;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int iA05;
        int i;
        switch (this.f729$t) {
            case 0:
                iA05 = C0DX.A05(-2072005629);
                InterfaceC22212Ahp interfaceC22212Ahp = ((C144476ot) this.A02).A00;
                C174088Ay c174088Ay = (C174088Ay) this.A01;
                int i2 = c174088Ay.A00;
                String str = c174088Ay.A0K;
                C24750yX.A0C(str);
                Long lValueOf = Long.valueOf(this.A00);
                HeterogeneousMap heterogeneousMapA00 = c174088Ay.A00();
                C24750yX.A0C(heterogeneousMapA00);
                interfaceC22212Ahp.AOv(heterogeneousMapA00, lValueOf, str, i2);
                i = 575141061;
                break;
            case 1:
                iA05 = C0DX.A05(-1448421729);
                InterfaceC22212Ahp interfaceC22212Ahp2 = ((C144476ot) this.A02).A00;
                C174088Ay c174088Ay2 = (C174088Ay) this.A01;
                int i3 = c174088Ay2.A00;
                String str2 = c174088Ay2.A0M;
                C24750yX.A0C(str2);
                Long lValueOf2 = Long.valueOf(this.A00);
                HeterogeneousMap heterogeneousMapA002 = c174088Ay2.A00();
                C24750yX.A0C(heterogeneousMapA002);
                interfaceC22212Ahp2.AOv(heterogeneousMapA002, lValueOf2, str2, i3);
                i = 2023995128;
                break;
            default:
                return;
        }
        C0DX.A0B(i, iA05);
    }
}
