package p000X;

import android.util.Pair;
import androidx.media3.common.util.Util;
import com.google.common.base.Predicate;
import java.util.Map;

/* renamed from: X.Qzz, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54305Qzz implements InterfaceC55608RlV {
    public final /* synthetic */ C53929Qj8 A00;
    public final /* synthetic */ C53571QOn A01;

    public C54305Qzz(C53929Qj8 c53929Qj8, C53571QOn c53571QOn) {
        this.A01 = c53571QOn;
        this.A00 = c53929Qj8;
    }

    public static boolean A00(final C51454Otb c51454Otb, C54305Qzz c54305Qzz, Predicate predicate, boolean z) {
        C53929Qj8 c53929Qj8 = c54305Qzz.A00;
        synchronized (c53929Qj8.A09) {
            if (C53929Qj8.A01(c51454Otb, c53929Qj8)) {
                Object obj = c53929Qj8.A0A;
                if (obj != null) {
                    if (predicate.apply(obj)) {
                        return true;
                    }
                    if (z) {
                        AbstractC116205dI.A05(c51454Otb instanceof C51454Otb);
                        Util.A0O(c51454Otb.A01, new Runnable() { // from class: X.RLJ
                            public static final String __redex_internal_original_name = "PreloadMediaSource$$ExternalSyntheticLambda1";

                            @Override // java.lang.Runnable
                            public final void run() {
                                C51454Otb c51454Otb2 = c51454Otb;
                                Pair pair = c51454Otb2.A04;
                                if (pair != null) {
                                    ((AbstractC51022Oig) c51454Otb2).A00.Cmz(((C54284Qze) pair.first).A01);
                                    c51454Otb2.A04 = null;
                                }
                            }
                        });
                    }
                    c53929Qj8.A03(c51454Otb);
                    return false;
                }
            }
        }
        c53929Qj8.A04(c51454Otb);
        return false;
    }

    @Override // p000X.InterfaceC55608RlV
    public void CLe(final Pk4 pk4, final C51454Otb c51454Otb) {
        final C53929Qj8 c53929Qj8 = this.A00;
        synchronized (c53929Qj8.A09) {
            if (C53929Qj8.A01(c51454Otb, c53929Qj8)) {
                c53929Qj8.A00.post(new Runnable() { // from class: X.RSs
                    public static final String __redex_internal_original_name = "BasePreloadManager$$ExternalSyntheticLambda4";

                    @Override // java.lang.Runnable
                    public final void run() {
                        C53929Qj8 c53929Qj82 = c53929Qj8;
                        Pk4 pk42 = pk4;
                        InterfaceC56006RuA interfaceC56006RuA = c51454Otb;
                        C6LQ c6lq = c53929Qj82.A02;
                        c6lq.A03(new C54224Qyc(pk42, 2), -1);
                        c6lq.A01();
                        C53929Qj8.A00(interfaceC56006RuA, c53929Qj82);
                    }
                });
            }
        }
        C53571QOn c53571QOn = this.A01;
        synchronized (c53571QOn.A08) {
            C53929Qj8 c53929Qj82 = c53571QOn.A02;
            C6LV c6lvAyV = ((AbstractC51022Oig) c51454Otb).A00.AyV();
            Map map = c53929Qj82.A0C;
            if (map.containsKey(c6lvAyV)) {
                InterfaceC56006RuA interfaceC56006RuA = ((RKG) map.get(c6lvAyV)).A00;
                map.remove(c6lvAyV);
                C51454Otb c51454Otb2 = (C51454Otb) interfaceC56006RuA;
                c51454Otb2.A02.post(new RLI(c51454Otb2));
            }
        }
    }
}
