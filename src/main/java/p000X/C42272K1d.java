package p000X;

import android.os.Handler;
import android.widget.SeekBar;

/* renamed from: X.K1d */
/* loaded from: classes8.dex */
public final class C42272K1d implements SeekBar.OnSeekBarChangeListener {
    public final /* synthetic */ C39350InX A00;
    public final /* synthetic */ C40240J6d A01;
    public final /* synthetic */ C118825ig A02;
    public final /* synthetic */ HTZ A03;
    public final /* synthetic */ InterfaceC44543KyP A04;
    public final /* synthetic */ InterfaceC44543KyP A05;

    public C42272K1d(C39350InX c39350InX, C40240J6d c40240J6d, C118825ig c118825ig, HTZ htz, InterfaceC44543KyP interfaceC44543KyP, InterfaceC44543KyP interfaceC44543KyP2) {
        this.A00 = c39350InX;
        this.A01 = c40240J6d;
        this.A05 = interfaceC44543KyP;
        this.A03 = htz;
        this.A02 = c118825ig;
        this.A04 = interfaceC44543KyP2;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        Handler handler = AbstractC41940Js7.A00;
        C40240J6d c40240J6d = this.A01;
        handler.removeMessages(0, c40240J6d);
        c40240J6d.A08 = i;
        C18N.A1C(handler, c40240J6d, 0);
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
        InterfaceC44543KyP interfaceC44543KyP = this.A05;
        if (interfaceC44543KyP != null) {
            HTZ htz = this.A03;
            C36443HSz c36443HSz = new C36443HSz();
            C118825ig c118825ig = this.A02;
            c36443HSz.A02(c118825ig);
            AbstractC36766Hcw.A03(htz, c118825ig, c36443HSz, interfaceC44543KyP);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
        InterfaceC44543KyP interfaceC44543KyP = this.A04;
        if (interfaceC44543KyP != null) {
            HTZ htz = this.A03;
            C36443HSz c36443HSz = new C36443HSz();
            C118825ig c118825ig = this.A02;
            c36443HSz.A02(c118825ig);
            AbstractC36766Hcw.A03(htz, c118825ig, c36443HSz, interfaceC44543KyP);
        }
    }
}
