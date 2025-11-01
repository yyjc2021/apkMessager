package p000X;

import android.content.Context;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.view.View;
import android.widget.SeekBar;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ina, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39353Ina extends AbstractC22836AsU {
    public C118825ig A00;
    public HTZ A01;

    public static final JA2 A05(Context context, C118825ig c118825ig, HTZ htz) {
        AbstractC93754aD.A1K(htz, c118825ig);
        HTZ htzB0l = htz.B0l(41);
        HTZ htzA08 = htz.A08();
        HTZ htzB0l2 = htz.B0l(43);
        int color = context.getColor(C01872._name_removed__res_0x7f180068);
        if (htzB0l != null) {
            color = AbstractC36660Hb9.A00(c118825ig, htzB0l, color);
        }
        int color2 = context.getColor(C01872._name_removed__res_0x7f180068);
        if (htzA08 != null) {
            color2 = AbstractC36660Hb9.A00(c118825ig, htzA08, color2);
        }
        int color3 = context.getColor(C01872._name_removed__res_0x7f180008);
        if (htzB0l2 != null) {
            color3 = AbstractC36660Hb9.A00(c118825ig, htzB0l2, color3);
        }
        float fAp7 = htz.Ap7(46, 0.0f);
        JA2 ja2 = new JA2();
        ja2.A02 = color;
        ja2.A01 = color2;
        ja2.A03 = color3;
        ja2.A00 = fAp7;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ja2;
    }

    public static final void A06(SeekBar seekBar) {
        if (Build.VERSION.SDK_INT < 29) {
            seekBar.performHapticFeedback(4);
            return;
        }
        Object systemService = seekBar.getContext().getSystemService((Class<Object>) Vibrator.class);
        C24750yX.A0K(systemService, C18M.A00(13));
        ((Vibrator) systemService).vibrate(VibrationEffect.createPredefined(2));
    }

    @Override // p000X.AbstractC22836AsU
    public /* bridge */ /* synthetic */ View A0O(Context context) {
        C24750yX.A0G(context, 0);
        return new C37632Hu7(context, A05(context, this.A00, this.A01));
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x002b, code lost:
    
        if (p000X.C24750yX.A0R(r2.A00, r1) == false) goto L9;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0074  */
    @Override // p000X.AbstractC22836AsU
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object A0Q(View view, C118825ig c118825ig, HTZ htz, Object obj) {
        AbstractC37346HoO abstractC37346HoO = (AbstractC37346HoO) view;
        AbstractC93764aE.A13(abstractC37346HoO, c118825ig, htz);
        JPP jpp = (JPP) HYL.A06(htz, c118825ig);
        float fAp7 = htz.Ap7(46, 0.0f);
        float fAp72 = htz.Ap7(44, 0.0f);
        if (!C24750yX.A0R(jpp != null ? jpp.A01 : null, fAp7)) {
            if (jpp != null) {
            }
            abstractC37346HoO.setMax(fAp7 <= 0.0f ? (int) (1.0f / fAp7) : 100);
            AbstractC37346HoO.A01(abstractC37346HoO, (int) (fAp72 * (fAp7 <= 0.0f ? 1.0f / fAp7 : 100.0f)), 0L);
            abstractC37346HoO.setOnSeekBarChangeListener(new C42270K1b(this, c118825ig, htz, AbstractC08530Ft.A00(abstractC37346HoO.getContext(), AbstractC22351AkC.A00(128)) != 0 && fAp7 > 0.0f));
            return null;
        }
        jpp.A01 = Float.valueOf(fAp7);
        jpp.A00 = Float.valueOf(fAp72);
        abstractC37346HoO.setMax(fAp7 <= 0.0f ? (int) (1.0f / fAp7) : 100);
        AbstractC37346HoO.A01(abstractC37346HoO, (int) (fAp72 * (fAp7 <= 0.0f ? 1.0f / fAp7 : 100.0f)), 0L);
        abstractC37346HoO.setOnSeekBarChangeListener(new C42270K1b(this, c118825ig, htz, AbstractC08530Ft.A00(abstractC37346HoO.getContext(), AbstractC22351AkC.A00(128)) != 0 && fAp7 > 0.0f));
        return null;
    }

    @Override // p000X.AbstractC22836AsU
    public /* bridge */ /* synthetic */ void A0R(View view, C118825ig c118825ig, HTZ htz) {
        SeekBar seekBar = (SeekBar) view;
        C24750yX.A0G(seekBar, 0);
        C18P.A1I(c118825ig, htz);
        seekBar.setOnSeekBarChangeListener(null);
        seekBar.setTag(R.id._name_removed__res_0x7f0b0007, false);
    }

    @Override // p000X.AbstractC22836AsU
    public /* bridge */ /* synthetic */ void A0S(View view, C118825ig c118825ig, HTZ htz, Object obj) {
        C18P.A1I(c118825ig, htz);
        JPP jpp = (JPP) HYL.A06(htz, c118825ig);
        if (jpp != null) {
            jpp.A01 = null;
            jpp.A00 = null;
        }
    }

    @Override // p000X.C4E5
    public /* bridge */ /* synthetic */ Object AJp(Context context) {
        C24750yX.A0G(context, 0);
        return new C37632Hu7(context, A05(context, this.A00, this.A01));
    }
}
