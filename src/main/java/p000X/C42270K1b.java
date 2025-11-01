package p000X;

import android.widget.SeekBar;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* renamed from: X.K1b */
/* loaded from: classes8.dex */
public final class C42270K1b implements SeekBar.OnSeekBarChangeListener {
    public final /* synthetic */ C39353Ina A00;
    public final /* synthetic */ C118825ig A01;
    public final /* synthetic */ HTZ A02;
    public final /* synthetic */ boolean A03;

    public C42270K1b(C39353Ina c39353Ina, C118825ig c118825ig, HTZ htz, boolean z) {
        this.A02 = htz;
        this.A01 = c118825ig;
        this.A00 = c39353Ina;
        this.A03 = z;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        Set setKeySet;
        C24750yX.A0G(seekBar, 0);
        HTZ htz = this.A02;
        float fAp7 = i / (htz.Ap7(46, 0.0f) > 0.0f ? 1.0f / htz.Ap7(46, 0.0f) : 100.0f);
        C118825ig c118825ig = this.A01;
        JPP jpp = (JPP) HYL.A06(htz, c118825ig);
        if (jpp != null) {
            jpp.A00 = Float.valueOf(fAp7);
        }
        InterfaceC44543KyP interfaceC44543KyPAnO = htz.AnO(48);
        if (interfaceC44543KyPAnO != null) {
            Map map = (Map) AbstractC36766Hcw.A01(htz, c118825ig, C44871L9k.A01, interfaceC44543KyPAnO);
            LinkedHashMap linkedHashMapA10 = C18N.A10();
            if (map != null && (setKeySet = map.keySet()) != null) {
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                for (Object obj : setKeySet) {
                    String str = (String) obj;
                    if (str != null && str.length() != 0) {
                        arrayListA0t.add(obj);
                    }
                }
                for (Object obj2 : arrayListA0t) {
                    Object obj3 = map.get(obj2);
                    if (obj3 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    InterfaceC44543KyP interfaceC44543KyP = ((LDQ) obj3).A00;
                    C36443HSz c36443HSz = new C36443HSz();
                    c36443HSz.A04(Float.valueOf(fAp7), 0);
                    c36443HSz.A03(c118825ig);
                    Object objA01 = AbstractC36766Hcw.A01(htz, c118825ig, C36443HSz.A00(c36443HSz), interfaceC44543KyP);
                    C24750yX.A0K(objA01, "null cannot be cast to non-null type kotlin.Number");
                    linkedHashMapA10.put(obj2, Float.valueOf(C18N.A00(objA01)));
                }
            }
            if (!linkedHashMapA10.isEmpty()) {
                JPI jpi = JPI.A01;
                if (jpi == null) {
                    jpi = new JPI();
                    JPI.A01 = jpi;
                }
                Iterator it = jpi.A00.iterator();
                if (it.hasNext()) {
                    it.next();
                    throw AnonymousClass001.A0R("onBodyParametricSliderMoveEvent");
                }
            }
        }
        InterfaceC44543KyP interfaceC44543KyPA0A = htz.A0A();
        if (interfaceC44543KyPA0A != null) {
            C36443HSz c36443HSz2 = new C36443HSz();
            c36443HSz2.A04(Float.valueOf(fAp7), 0);
            c36443HSz2.A03(c118825ig);
            AbstractC36766Hcw.A03(htz, c118825ig, c36443HSz2, interfaceC44543KyPA0A);
        }
        if (this.A03) {
            C39353Ina.A06(seekBar);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
        HTZ htz = this.A02;
        InterfaceC44543KyP interfaceC44543KyPAnO = htz.AnO(40);
        C118825ig c118825ig = this.A01;
        if (interfaceC44543KyPAnO != null) {
            AbstractC36766Hcw.A03(htz, c118825ig, AbstractC22355AkG.A0k(c118825ig), interfaceC44543KyPAnO);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
        HTZ htz = this.A02;
        AnonymousClass001.A09().postDelayed(new KXH(this.A00, this.A01, htz, htz.A0C()), 200L);
    }
}
