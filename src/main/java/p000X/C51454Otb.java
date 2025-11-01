package p000X;

import android.os.Handler;
import android.util.LruCache;
import android.util.Pair;
import androidx.media3.common.Timeline;
import java.io.IOException;
import redex.C$StoreFenceHelper;

/* renamed from: X.Otb */
/* loaded from: classes10.dex */
public final class C51454Otb extends AbstractC51022Oig {
    public long A00;
    public Handler A01;
    public Handler A02;
    public Pair A03;
    public Pair A04;
    public Timeline A05;
    public InterfaceC55608RlV A06;
    public C7B9 A07;
    public InterfaceC163387kN A08;
    public C5Jz A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public InterfaceC55898Rs0[] A0E;

    public static C54284Qze A00(C132726Lz c132726Lz, C51454Otb c51454Otb, InterfaceC163387kN interfaceC163387kN, long j) {
        C54284Qze c54284Qze;
        C52812Pto c52812Pto = new C52812Pto();
        c52812Pto.A00 = c132726Lz;
        c52812Pto.A01 = Long.valueOf(j);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Pair pair = c51454Otb.A04;
        if (pair == null || !c52812Pto.equals(pair.second)) {
            Pair pair2 = c51454Otb.A04;
            if (pair2 != null) {
                ((AbstractC51022Oig) c51454Otb).A00.Cmz(((C54284Qze) pair2.first).A01);
                c51454Otb.A04 = null;
            }
            InterfaceC165217nY interfaceC165217nYALM = ((AbstractC51022Oig) c51454Otb).A00.ALM(c132726Lz, interfaceC163387kN, j);
            c54284Qze = new C54284Qze();
            c54284Qze.A01 = interfaceC165217nYALM;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            if (!AbstractC50863Ofy.A1T(((AbstractC51019Oid) c51454Otb).A05)) {
                c51454Otb.A04 = AbstractC36435HSq.A0e(c54284Qze, c52812Pto);
                return c54284Qze;
            }
        } else {
            Pair pair3 = c51454Otb.A04;
            AbstractC116205dI.A01(pair3);
            c54284Qze = (C54284Qze) pair3.first;
            if (AbstractC50863Ofy.A1T(((AbstractC51019Oid) c51454Otb).A05)) {
                c51454Otb.A04 = null;
                c51454Otb.A03 = AbstractC36435HSq.A0e(c54284Qze, c132726Lz);
            }
        }
        return c54284Qze;
    }

    public static void A01(final C51454Otb c51454Otb) {
        try {
            c51454Otb.Bjk();
            Pair pair = c51454Otb.A04;
            if (pair != null) {
                C54284Qze c54284Qze = (C54284Qze) pair.first;
                if (c54284Qze.A04) {
                    C52633Pqf c52633Pqf = c54284Qze.A02;
                    if (c52633Pqf != null) {
                        for (InterfaceC133076Ni interfaceC133076Ni : c52633Pqf.A01) {
                            if (interfaceC133076Ni != null) {
                                interfaceC133076Ni.Bji();
                            }
                        }
                    }
                } else {
                    c54284Qze.Bjj();
                }
            }
            c51454Otb.A01.postDelayed(new Runnable() { // from class: X.RLK
                public static final String __redex_internal_original_name = "PreloadMediaSource$$ExternalSyntheticLambda2";

                @Override // java.lang.Runnable
                public final void run() {
                    C51454Otb.A01(this.A00);
                }
            }, 100L);
        } catch (IOException e) {
            InterfaceC55608RlV interfaceC55608RlV = c51454Otb.A06;
            C6LV c6lvAyV = ((AbstractC51022Oig) c51454Otb).A00.AyV();
            Pk4 pk4 = new Pk4(null, e);
            pk4.mediaItem = c6lvAyV;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            interfaceC55608RlV.CLe(pk4, c51454Otb);
            c51454Otb.A01.removeCallbacksAndMessages(null);
        }
    }

    public static void A02(C51454Otb c51454Otb) {
        C54305Qzz c54305Qzz = (C54305Qzz) c51454Otb.A06;
        c54305Qzz.A00.A04(c51454Otb);
        InterfaceC56006RuA interfaceC56006RuA = ((AbstractC51022Oig) c51454Otb).A00;
        if (interfaceC56006RuA.AyV() != null) {
            String str = interfaceC56006RuA.AyV().A07;
            C53571QOn c53571QOn = c54305Qzz.A01;
            synchronized (c53571QOn.A08) {
                LruCache lruCache = c53571QOn.A05;
                if (lruCache.get(str) != null) {
                    lruCache.remove(str);
                }
            }
        }
        c51454Otb.A01.removeCallbacksAndMessages(null);
        c51454Otb.A0B = true;
    }

    public static boolean A03(C132726Lz c132726Lz, C132726Lz c132726Lz2) {
        return c132726Lz.A04.equals(c132726Lz2.A04) && c132726Lz.A00 == c132726Lz2.A00 && c132726Lz.A01 == c132726Lz2.A01 && c132726Lz.A02 == c132726Lz2.A02;
    }

    @Override // p000X.AbstractC51021Oif, p000X.AbstractC51019Oid
    public void A0B() {
        if (AbstractC50863Ofy.A1T(super.A05)) {
            return;
        }
        this.A0B = false;
        if (this.A0C) {
            return;
        }
        this.A05 = null;
        this.A0D = false;
        super.A0B();
    }

    @Override // p000X.InterfaceC56006RuA
    public /* bridge */ /* synthetic */ InterfaceC165217nY ALM(C132726Lz c132726Lz, InterfaceC163387kN interfaceC163387kN, long j) {
        return A00(c132726Lz, this, interfaceC163387kN, j);
    }

    @Override // p000X.InterfaceC56006RuA
    public void Cmz(InterfaceC165217nY interfaceC165217nY) {
        C54284Qze c54284Qze = (C54284Qze) interfaceC165217nY;
        Pair pair = this.A04;
        if (pair == null || c54284Qze != pair.first) {
            Pair pair2 = this.A03;
            if (pair2 != null && c54284Qze == pair2.first) {
                this.A03 = null;
            }
        } else {
            this.A04 = null;
        }
        ((AbstractC51022Oig) this).A00.Cmz(c54284Qze.A01);
    }
}
