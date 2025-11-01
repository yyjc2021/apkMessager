package p000X;

import android.widget.Chronometer;

/* renamed from: X.DFj, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27936DFj implements Chronometer.OnChronometerTickListener {
    public final /* synthetic */ Chronometer A00;
    public final /* synthetic */ C50122Iq A01;
    public final /* synthetic */ C49352Fl A02;
    public final /* synthetic */ C2JG A03;
    public final /* synthetic */ C25275Btc A04;

    public C27936DFj(Chronometer chronometer, C50122Iq c50122Iq, C49352Fl c49352Fl, C2JG c2jg, C25275Btc c25275Btc) {
        this.A03 = c2jg;
        this.A04 = c25275Btc;
        this.A02 = c49352Fl;
        this.A00 = chronometer;
        this.A01 = c50122Iq;
    }

    @Override // android.widget.Chronometer.OnChronometerTickListener
    public final void onChronometerTick(Chronometer chronometer) {
        C2JG c2jg = this.A03;
        C49352Fl c49352Fl = this.A02;
        CharSequence text = this.A00.getText();
        C24750yX.A0C(text);
        C50122Iq c50122Iq = this.A01;
        C24750yX.A0F(c50122Iq);
        c2jg.A03(C25275Btc.A05(c50122Iq, c49352Fl, text));
    }
}
