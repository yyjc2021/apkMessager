package p000X;

import com.mapbox.mapboxsdk.constants.MapboxConstants;
import java.util.ArrayList;

/* renamed from: X.2Px, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C51522Px extends C1H4 {
    public final C43981wX A00;

    public C51522Px(C43981wX c43981wX) {
        this.A00 = c43981wX;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, new C2r6(this, 49));
        this.A00.A01 = new C2Rp(c2jgA00);
        C51932Rw c51932RwA00 = AbstractC51872Rq.A00(AbstractC51872Rq.A04, "banner");
        c51932RwA00.A03(C2IU.A01);
        c51932RwA00.A01(0.0f);
        c51932RwA00.A02 = new C2S0(MapboxConstants.ANIMATION_DURATION);
        C2S1.A00(c479229a, c51932RwA00);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4 = new C2H4(c41681s6, new ArrayList());
        C1GB c1gb = (C1GB) c2jgA00.A00();
        if (c1gb != null) {
            C29Y c29y = C29X.A02;
            C41681s6 c41681s62 = c2h4.A00;
            C29X c29x = new C29X(null, new C123305rI(c41681s62, EnumC51922Rv.GLOBAL, "banner"));
            C2H4 c2h4A00 = C1GB.A00(c41681s62);
            c2h4A00.A00(c1gb);
            c2h4.A00(C2H5.A0Y(c41681s62, c2h4A00, c29x));
        }
        return C2H5.A0g(c41681s6, c2h4, null, null, null, null, null, null, false);
    }
}
