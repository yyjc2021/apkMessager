package p000X;

import android.view.View;
import com.facebook.litho.ComponentHost;
import com.facebook.litho.LithoView;

/* renamed from: X.O0c, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49824O0c implements InterfaceC50541OXp {

    /* renamed from: $t */
    public final int f2965$t;

    public C49824O0c(int i) {
        this.f2965$t = i;
    }

    @Override // p000X.InterfaceC50541OXp
    public /* bridge */ /* synthetic */ NMM AJK(View view, NMM nmm, Object obj) {
        switch (this.f2965$t) {
            case 0:
                return new C46449M1x((ComponentHost) view, nmm);
            case 1:
                return new C46445M1t(nmm, (C46878MUc) obj);
            case 2:
                return new C46448M1w((LithoView) view, nmm);
            default:
                return null;
        }
    }

    @Override // p000X.InterfaceC50541OXp
    public Class B29() {
        switch (this.f2965$t) {
            case 0:
                return C46449M1x.class;
            case 1:
                return C46445M1t.class;
            case 2:
                return C46448M1w.class;
            default:
                return null;
        }
    }

    @Override // p000X.InterfaceC50541OXp
    public Class B2x() {
        switch (this.f2965$t) {
            case 0:
                return ComponentHost.class;
            case 1:
                return C46878MUc.class;
            case 2:
                return LithoView.class;
            default:
                return null;
        }
    }
}
