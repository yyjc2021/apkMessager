package p000X;

import com.facebook.common.callercontext.CallerContext;

/* loaded from: classes8.dex */
public final class JVW {
    public final /* synthetic */ C42349K4c A00;

    public JVW(C42349K4c c42349K4c) {
        this.A00 = c42349K4c;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A00(C2D2 c2d2) {
        boolean z;
        C42349K4c c42349K4c = this.A00;
        CallerContext callerContext = C42349K4c.A1j;
        KDA kda = c42349K4c.A1L;
        kda.DHw();
        if (EnumC40731qI.A03 != c42349K4c.A1a && c42349K4c.A0c()) {
            C42349K4c.A0I(c42349K4c, kda.A0G.Al3());
        }
        if (c2d2 == null || c42349K4c.A1I == null) {
            return;
        }
        if (C18N.A1X(AbstractC36438HSt.A0l(c42349K4c.A0Z), 2342157112320467047L)) {
            z = c42349K4c.A1D.A1S().contains(EnumC84593wU.A03) ? false : true;
        }
        c42349K4c.A1I.A05(c2d2, z);
    }
}
