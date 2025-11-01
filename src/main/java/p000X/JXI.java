package p000X;

import android.content.Context;

/* loaded from: classes8.dex */
public final class JXI {
    public static final Integer A09 = C0RG.A01;
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public float A04;
    public EnumC41571rt A05;
    public EnumC39875IwK A06;
    public Integer A07;
    public Integer A08;

    public final float A00(C41681s6 c41681s6) {
        HTD htd;
        C24750yX.A0G(c41681s6, 0);
        if (this.A08.intValue() != 1 || (htd = (HTD) C273418w.A0D(new JTH(c41681s6).A03)) == null) {
            return 1.0f;
        }
        Context contextA00 = C41681s6.A00(c41681s6);
        double dMax = (float) Math.max(AbstractC36435HSq.A02(contextA00, 0.0f) / htd.A04(), AbstractC36435HSq.A02(contextA00, 0.0f) / htd.A03());
        if (dMax < 0.2d) {
            return 1.05f;
        }
        return dMax <= 0.4d ? 1.03f : 1.01f;
    }
}
