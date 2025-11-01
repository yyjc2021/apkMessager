package p000X;

import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import com.facebook.user.model.UserKey;
import com.google.common.base.Function;

/* loaded from: classes10.dex */
public final class RE0 implements Function {

    /* renamed from: $t */
    public final int f3182$t;
    public final int A00;
    public final int A01;
    public final Object A02;

    public RE0(Object obj, int i, int i2, int i3) {
        this.f3182$t = i3;
        this.A02 = obj;
        this.A00 = i;
        this.A01 = i2;
    }

    @Override // com.google.common.base.Function
    public final Object apply(Object obj) {
        Uri uriA03;
        if (this.f3182$t != 0) {
            UserKey userKey = (UserKey) obj;
            C24750yX.A0F(userKey);
            C51182Of c51182Of = ((C35876H5o) this.A02).A01;
            return (c51182Of == null || (uriA03 = c51182Of.A03(C53512a1.A02(userKey), this.A01, this.A00)) == null) ? Uri.EMPTY : uriA03;
        }
        C51786P2r c51786P2r = (C51786P2r) this.A02;
        int i = this.A00;
        int i2 = this.A01;
        if (c51786P2r.A00 == null) {
            InterfaceC55992Rtt interfaceC55992Rtt = ((R6O) c51786P2r).A00;
            AnonymousClass066.A00(interfaceC55992Rtt);
            RWK rwk = new RWK(interfaceC55992Rtt.B7k());
            c51786P2r.A00 = rwk;
            rwk.A00();
        }
        c51786P2r.A00.A01(GradientDrawable.Orientation.BOTTOM_TOP, i, i2);
        c51786P2r.A00.run();
        AbstractC56314S0i.A02("LayoutMediaGraphRenderer::runGradientUnderlayProgram", C18N.A1Z());
        return null;
    }
}
