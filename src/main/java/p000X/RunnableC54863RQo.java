package p000X;

/* renamed from: X.RQo, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class RunnableC54863RQo implements Runnable {
    public static final String __redex_internal_original_name = "IgluDynamicMediaGraph$removeTrack$1";
    public final /* synthetic */ P31 A00;
    public final /* synthetic */ String A01;

    public RunnableC54863RQo(P31 p31, String str) {
        this.A00 = p31;
        this.A01 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        QPm qPm = this.A00.A05;
        String str = this.A01;
        C53912QiU c53912QiU = qPm.A01;
        C52869Pup c52869PupA00 = C53912QiU.A00(c53912QiU, str);
        if (c52869PupA00 != null) {
            c52869PupA00.A03 = null;
            String str2 = (String) c53912QiU.A08.get(c52869PupA00.A04);
            if (str2 != null) {
                R71 r71A04 = c53912QiU.A04(str2);
                if (r71A04 != null) {
                    r71A04.A03(null, c52869PupA00.A01);
                }
            } else {
                R70 r70A01 = C53912QiU.A01(c53912QiU, c52869PupA00.A00);
                int i = c52869PupA00.A01;
                r70A01.A02.remove(i);
                r70A01.A05.A04(AbstractC10760Rg.A0V("element_", i));
            }
            C8F9 c8f9 = c53912QiU.A06;
            C54356R2d c54356R2d = c52869PupA00.A02;
            c8f9.A02(c54356R2d);
            c54356R2d.A01.clear();
            c53912QiU.A05.A00();
        }
    }
}
