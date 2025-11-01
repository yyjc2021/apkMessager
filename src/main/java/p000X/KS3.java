package p000X;

import com.facebook.messaging.montage.composer.art.circularpicker.CircularArtPickerView;

/* loaded from: classes8.dex */
public final class KS3 implements Runnable {
    public static final String __redex_internal_original_name = "CircularPickerInitializerImpl$applyFeaturedArtSectionCollapsed$1";
    public final /* synthetic */ J6P A00;

    public KS3(J6P j6p) {
        this.A00 = j6p;
    }

    @Override // java.lang.Runnable
    public final void run() {
        JYI jyi;
        J6P j6p = this.A00;
        if (j6p.A05.Ahb() == EnumC131556Ha.A06 || j6p.A06.BN9() == C0RG.A01) {
            return;
        }
        j6p.A07.D9g();
        C42041JuR c42041JuR = j6p.A03;
        C42041JuR.A0G(c42041JuR, EnumC39851Ivw.A03);
        if (C42041JuR.A0N(c42041JuR)) {
            C42041JuR.A0B(c42041JuR.A0a, c42041JuR);
            CircularArtPickerView circularArtPickerView = c42041JuR.A0V;
            if (circularArtPickerView == null || (jyi = circularArtPickerView.A0H) == null || !C0DB.A00(jyi.A01)) {
                CircularArtPickerView circularArtPickerView2 = c42041JuR.A0V;
                C40757JRc c40757JRc = new C40757JRc();
                c40757JRc.A00 = EnumC39797Iv4.A02;
                circularArtPickerView2.A0W(c42041JuR.A0G, new JYI(c40757JRc));
            }
            C42041JuR.A0D(c42041JuR);
        }
    }
}
