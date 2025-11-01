package p000X;

import android.content.Context;
import android.view.View;
import android.widget.SeekBar;
import java.util.List;

/* renamed from: X.InU */
/* loaded from: classes8.dex */
public final class C39347InU extends AbstractC22836AsU {
    public SeekBar.OnSeekBarChangeListener A00;
    public C37380HpD A01;

    @Override // p000X.AbstractC22836AsU
    public /* bridge */ /* synthetic */ View A0O(Context context) {
        C24750yX.A0G(context, 0);
        return new C37380HpD(context, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a4  */
    @Override // p000X.AbstractC22836AsU
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object A0Q(View view, C118825ig c118825ig, HTZ htz, Object obj) {
        JAU jau;
        C37380HpD c37380HpD = (C37380HpD) view;
        C24750yX.A0G(c37380HpD, 0);
        C18P.A1I(c118825ig, htz);
        JRD jrd = (JRD) HYL.A06(htz, c118825ig);
        Float fValueOf = Float.valueOf(htz.Ap7(43, 0.0f));
        List listAwH = htz.AwH(40);
        List listAwH2 = htz.AwH(46);
        C24750yX.A0C(listAwH2);
        boolean z = htz.getBoolean(45, false);
        int i = htz.getInt(48, 8);
        JAU jau2 = new JAU();
        jau2.A02 = fValueOf;
        jau2.A04 = listAwH;
        jau2.A03 = listAwH2;
        jau2.A05 = z;
        jau2.A00 = 50;
        jau2.A01 = i;
        if (jrd == null) {
            c37380HpD.getViewTreeObserver().addOnGlobalLayoutListener(jrd == null ? jrd.A01 : null);
        } else if (jrd.A01 == null) {
            jrd.A01 = new ViewTreeObserverOnGlobalLayoutListenerC42268K0z(c37380HpD, jrd, 0);
            c37380HpD.getViewTreeObserver().addOnGlobalLayoutListener(jrd == null ? jrd.A01 : null);
        }
        this.A01 = c37380HpD;
        if (!C24750yX.areEqual(jau2.A04, (jrd == null || (jau = jrd.A02) == null) ? null : jau.A04)) {
            if (jrd != null) {
                c37380HpD.A02(jrd, c37380HpD.getHeight());
            }
            Float f = jau2.A02;
            if (f != null) {
                c37380HpD.setProgress((int) (f.floatValue() * 100.0f));
            }
        }
        K1Z k1z = new K1Z(this, c118825ig, htz);
        this.A00 = k1z;
        C37380HpD c37380HpD2 = this.A01;
        if (c37380HpD2 == null) {
            C24750yX.A0O("parametricSlider");
            throw C0RU.createAndThrow();
        }
        c37380HpD2.setOnSeekBarChangeListener(k1z);
        if (jrd == null) {
            return null;
        }
        jrd.A02 = jau2;
        return null;
    }

    @Override // p000X.AbstractC22836AsU
    public /* bridge */ /* synthetic */ void A0R(View view, C118825ig c118825ig, HTZ htz) {
        SeekBar seekBar = (SeekBar) view;
        AbstractC93764aE.A13(seekBar, c118825ig, htz);
        seekBar.setOnSeekBarChangeListener(null);
        JRD jrd = (JRD) HYL.A06(htz, c118825ig);
        if (jrd != null) {
            jrd.A02 = null;
            jrd.A01 = null;
            jrd.A00 = null;
        }
    }

    @Override // p000X.AbstractC22836AsU
    public /* bridge */ /* synthetic */ void A0S(View view, C118825ig c118825ig, HTZ htz, Object obj) {
        SeekBar seekBar = (SeekBar) view;
        C24750yX.A0G(seekBar, 0);
        seekBar.setOnSeekBarChangeListener(null);
    }

    @Override // p000X.C4E5
    public /* bridge */ /* synthetic */ Object AJp(Context context) {
        C24750yX.A0G(context, 0);
        return new C37380HpD(context, null);
    }
}
