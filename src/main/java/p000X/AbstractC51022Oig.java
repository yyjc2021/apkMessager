package p000X;

import android.os.Looper;
import android.util.Pair;
import androidx.media3.common.Timeline;

/* renamed from: X.Oig, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC51022Oig extends AbstractC51021Oif {
    public final InterfaceC56006RuA A00;

    public AbstractC51022Oig(InterfaceC56006RuA interfaceC56006RuA) {
        this.A00 = interfaceC56006RuA;
    }

    @Override // p000X.AbstractC51021Oif, p000X.AbstractC51019Oid
    public final void A0C(InterfaceC55897Rrz interfaceC55897Rrz) {
        super.A0C(interfaceC55897Rrz);
        A0H();
    }

    public C132726Lz A0G(C132726Lz c132726Lz) {
        C51454Otb c51454Otb;
        Pair pair;
        if (!(this instanceof C51454Otb) || (pair = (c51454Otb = (C51454Otb) this).A03) == null || !C51454Otb.A03(c132726Lz, (C132726Lz) pair.second)) {
            return c132726Lz;
        }
        Pair pair2 = c51454Otb.A03;
        AbstractC116205dI.A01(pair2);
        return (C132726Lz) pair2.second;
    }

    public void A0H() {
        if (!(this instanceof C51454Otb)) {
            A0F(this.A00, null);
            return;
        }
        C51454Otb c51454Otb = (C51454Otb) this;
        AbstractC116205dI.A06(C18O.A1W(Looper.myLooper(), c51454Otb.A01.getLooper()));
        if (AbstractC50863Ofy.A1T(((AbstractC51019Oid) c51454Otb).A05) && !c51454Otb.A0B) {
            C51454Otb.A02(c51454Otb);
        }
        Timeline timeline = c51454Otb.A05;
        if (timeline != null) {
            c51454Otb.A0I(timeline);
        } else {
            if (c51454Otb.A0D) {
                return;
            }
            c51454Otb.A0D = true;
            c51454Otb.A0F(((AbstractC51022Oig) c51454Otb).A00, null);
        }
    }

    public void A0I(final Timeline timeline) {
        if (this instanceof C51454Otb) {
            final C51454Otb c51454Otb = (C51454Otb) this;
            c51454Otb.A05 = timeline;
            c51454Otb.A0A(timeline);
            c51454Otb.A01.post(new Runnable() { // from class: X.RPf
                public static final String __redex_internal_original_name = "PreloadMediaSource$$ExternalSyntheticLambda4";

                @Override // java.lang.Runnable
                public final void run() {
                    C51454Otb c51454Otb2 = c51454Otb;
                    Timeline timeline2 = timeline;
                    if (AbstractC50863Ofy.A1T(((AbstractC51019Oid) c51454Otb2).A05) || c51454Otb2.A0A) {
                        return;
                    }
                    c51454Otb2.A0A = true;
                    if (!C54305Qzz.A00(c51454Otb2, (C54305Qzz) c51454Otb2.A06, new RE2(3), true)) {
                        c51454Otb2.A01.removeCallbacksAndMessages(null);
                        return;
                    }
                    Pair pairA09 = timeline2.A09(new C6LS(), new C6LW(), 0, c51454Otb2.A00);
                    C54284Qze c54284QzeA00 = C51454Otb.A00(new C132726Lz(pairA09.first), c51454Otb2, c51454Otb2.A08, AnonymousClass001.A07(pairA09.second));
                    long jA07 = AnonymousClass001.A07(pairA09.second);
                    C54282Qzc c54282Qzc = new C54282Qzc(c51454Otb2, jA07);
                    c54284QzeA00.A00 = c54282Qzc;
                    if (c54284QzeA00.A04) {
                        c54282Qzc.CM0(c54284QzeA00);
                    }
                    if (c54284QzeA00.A03) {
                        return;
                    }
                    c54284QzeA00.A03 = true;
                    c54284QzeA00.A01.CiS(new C54281Qzb(c54284QzeA00), jA07);
                }
            });
            return;
        }
        C51453Ota c51453Ota = (C51453Ota) this;
        if (c51453Ota.A00 == null) {
            C51453Ota.A00(timeline, c51453Ota);
        }
    }

    @Override // p000X.InterfaceC56006RuA
    public C6LV AyV() {
        return this.A00.AyV();
    }
}
