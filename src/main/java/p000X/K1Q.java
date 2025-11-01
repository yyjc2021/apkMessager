package p000X;

import android.view.View;
import android.widget.CompoundButton;

/* loaded from: classes8.dex */
public final class K1Q implements CompoundButton.OnCheckedChangeListener {
    public final /* synthetic */ View A00;
    public final /* synthetic */ C39352InZ A01;
    public final /* synthetic */ C118825ig A02;
    public final /* synthetic */ HTZ A03;
    public final /* synthetic */ InterfaceC44543KyP A04;
    public final /* synthetic */ boolean A05;
    public final /* synthetic */ boolean A06;

    public K1Q(View view, C39352InZ c39352InZ, C118825ig c118825ig, HTZ htz, InterfaceC44543KyP interfaceC44543KyP, boolean z, boolean z2) {
        this.A01 = c39352InZ;
        this.A06 = z;
        this.A00 = view;
        this.A05 = z2;
        this.A04 = interfaceC44543KyP;
        this.A03 = htz;
        this.A02 = c118825ig;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        if (this.A06) {
            C37310HnD c37310HnD = (C37310HnD) ((EAR) this.A00);
            c37310HnD.A00.setOnCheckedChangeListener(null);
            c37310HnD.A00.setChecked(this.A05);
            c37310HnD.A00.setOnCheckedChangeListener(this);
        }
        InterfaceC44543KyP interfaceC44543KyP = this.A04;
        if (interfaceC44543KyP != null) {
            HTZ htz = this.A03;
            C36443HSz c36443HSzA0k = AbstractC22355AkG.A0k(htz);
            c36443HSzA0k.A03(Boolean.valueOf(z));
            C118825ig c118825ig = this.A02;
            c36443HSzA0k.A04(c118825ig, 2);
            AbstractC36766Hcw.A03(htz, c118825ig, c36443HSzA0k, interfaceC44543KyP);
        }
    }
}
