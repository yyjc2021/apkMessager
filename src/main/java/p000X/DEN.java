package p000X;

import android.preference.Preference;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes6.dex */
public final class DEN implements Preference.OnPreferenceClickListener {
    public final /* synthetic */ Preference A00;
    public final /* synthetic */ C27382Cty A01;
    public final /* synthetic */ C10700Qz A02;
    public final /* synthetic */ C03G A03;

    @NeverInline
    public DEN(Preference preference, C27382Cty c27382Cty, C10700Qz c10700Qz, C03G c03g) {
        this.A02 = c10700Qz;
        this.A01 = c27382Cty;
        this.A03 = c03g;
        this.A00 = preference;
    }

    @Override // android.preference.Preference.OnPreferenceClickListener
    public final boolean onPreferenceClick(Preference preference) {
        C471725o c471725o;
        long jA00;
        C10700Qz c10700Qz = this.A02;
        long j = c10700Qz.element;
        C27382Cty c27382Cty = this.A01;
        if (j < 0) {
            jA00 = C273418w.A00(c27382Cty.A05) - 691200000;
            c471725o = (C471725o) c27382Cty.A0L.getValue();
        } else {
            c471725o = (C471725o) c27382Cty.A0L.getValue();
            jA00 = -1;
        }
        c471725o.A03(jA00);
        long jA02 = ((C471725o) c27382Cty.A0L.getValue()).A02();
        c10700Qz.element = jA02;
        C03G c03g = this.A03;
        String strA0w = jA02 < 0 ? "Timestamp is not set.\nTap to set to > 8 days ago" : AbstractC10760Rg.A0w("Current last seen timestamp is ", " which is ", " days ago.\nTap to reset", jA02, (C273418w.A00(c27382Cty.A05) - jA02) / 86400000);
        c03g.element = strA0w;
        this.A00.setSummary(strA0w);
        return true;
    }
}
