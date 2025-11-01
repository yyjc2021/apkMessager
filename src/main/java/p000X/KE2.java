package p000X;

import com.google.common.collect.ImmutableList;

/* loaded from: classes8.dex */
public final class KE2 implements InterfaceC89264Eg {
    public final /* synthetic */ JTP A00;

    public KE2(JTP jtp) {
        this.A00 = jtp;
    }

    @Override // p000X.InterfaceC89264Eg
    public void CaE(String str) {
        AbstractC37789HxV abstractC37789HxV;
        if ("CLOSE_CAMERA_TIME_OUT_TAG".equals(str)) {
            JTP jtp = this.A00;
            ImmutableList immutableList = jtp.A04;
            C6HZ c6hz = C6HZ.A02;
            if (!immutableList.contains(c6hz) || c6hz.equals(jtp.A03.A04()) || (abstractC37789HxV = (AbstractC37789HxV) jtp.A02.A03()) == null || !abstractC37789HxV.A05) {
                return;
            }
            abstractC37789HxV.A1X();
        }
    }
}
