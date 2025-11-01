package p000X;

import android.view.View;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.DEs, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class ViewOnClickListenerC27919DEs implements View.OnClickListener {
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ InterfaceC22212Ahp A02;
    public final /* synthetic */ HeterogeneousMap A03;
    public final /* synthetic */ String A04;

    public ViewOnClickListenerC27919DEs(InterfaceC22212Ahp interfaceC22212Ahp, HeterogeneousMap heterogeneousMap, String str, int i, long j) {
        this.A02 = interfaceC22212Ahp;
        this.A00 = i;
        this.A04 = str;
        this.A01 = j;
        this.A03 = heterogeneousMap;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int iA05 = C0DX.A05(-327580115);
        InterfaceC22212Ahp interfaceC22212Ahp = this.A02;
        int i = this.A00;
        String str = this.A04;
        interfaceC22212Ahp.AOv(this.A03, Long.valueOf(this.A01), str, i);
        C0DX.A0B(231854685, iA05);
    }
}
