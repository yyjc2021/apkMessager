package p000X;

import android.widget.SeekBar;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public final class K1Z implements SeekBar.OnSeekBarChangeListener {
    public final /* synthetic */ C39347InU A00;
    public final /* synthetic */ C118825ig A01;
    public final /* synthetic */ HTZ A02;

    public K1Z(C39347InU c39347InU, C118825ig c118825ig, HTZ htz) {
        this.A01 = c118825ig;
        this.A02 = htz;
        this.A00 = c39347InU;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        C118825ig c118825ig = this.A01;
        HTZ htz = this.A02;
        JRD jrd = (JRD) HYL.A06(htz, c118825ig);
        if (jrd != null) {
            JAU jau = jrd.A02;
            if (jau != null) {
                jau.A00 = i;
                List list = jau.A03;
                ArrayList arrayListA1R = AnonymousClass177.A1R(list);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    String strA0h = AnonymousClass001.A0h(it);
                    if (strA0h == null) {
                        throw AnonymousClass001.A0O();
                    }
                    arrayListA1R.add(AbstractC18130li.A0E("/parameter", AbstractC18130li.A0E("/value", strA0h)));
                }
                JPI jpi = JPI.A01;
                if (jpi == null) {
                    jpi = new JPI();
                    JPI.A01 = jpi;
                }
                Iterator it2 = jpi.A00.iterator();
                if (it2.hasNext()) {
                    it2.next();
                    throw AnonymousClass001.A0R("onParametricSliderMoveEvent");
                }
            }
            JAU jau2 = jrd.A02;
            if (jau2 == null || jau2.A05) {
                return;
            }
            InterfaceC44543KyP interfaceC44543KyPAnO = htz.AnO(42);
            AbstractC63382tr abstractC63382tr = AbstractC42501to.A00;
            AbstractC42681u7.A02(null, null, new C43333Kda(c118825ig, htz, interfaceC44543KyPAnO, (InterfaceC09350Kg) null, i), AbstractC42831uN.A02(AbstractC42631u1.A00), 3);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
        JAU jau;
        C118825ig c118825ig = this.A01;
        HTZ htz = this.A02;
        JRD jrd = (JRD) HYL.A06(htz, c118825ig);
        if (jrd == null || (jau = jrd.A02) == null || !jau.A05) {
            return;
        }
        InterfaceC44543KyP interfaceC44543KyPAnO = htz.AnO(42);
        AbstractC63382tr abstractC63382tr = AbstractC42501to.A00;
        AbstractC42681u7.A02(null, null, new C22561Ang(jau, interfaceC44543KyPAnO, htz, c118825ig, (InterfaceC09350Kg) null, 8), AbstractC42831uN.A02(AbstractC42631u1.A00), 3);
    }
}
