package p000X;

import android.content.res.Resources;
import com.facebook.litho.LithoView;
import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class G8U {
    public final /* synthetic */ C30229EEa A00;

    public G8U(C30229EEa c30229EEa) {
        this.A00 = c30229EEa;
    }

    public void A00(ImmutableList immutableList, int i) throws Resources.NotFoundException {
        C30230EEb c30230EEb;
        C30229EEa c30229EEa = this.A00;
        C31770EsN c31770EsN = c30229EEa.A0P;
        if (c31770EsN != null) {
            if (c31770EsN.A00 == 0 && (c30230EEb = (C30230EEb) c30229EEa.A0v.get(c30229EEa.A1Y())) != null) {
                c30230EEb.A1Z(null, C18N.A0c(), null);
            }
            c31770EsN.A02 = immutableList;
            c31770EsN.A00 = i;
            c31770EsN.A01();
            LithoView lithoView = c30229EEa.A07;
            if (lithoView != null) {
                C30229EEa.A0A(lithoView, c30229EEa);
            }
            C30229EEa.A0R(c30229EEa, false);
        }
    }
}
