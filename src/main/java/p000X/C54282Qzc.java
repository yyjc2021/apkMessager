package p000X;

import android.util.Pair;
import androidx.media3.common.Timeline;
import redex.C$StoreFenceHelper;

/* renamed from: X.Qzc, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54282Qzc implements InterfaceC56111RwB {
    public boolean A00;
    public final long A01;
    public final /* synthetic */ C51454Otb A02;

    public C54282Qzc(C51454Otb c51454Otb, long j) {
        this.A02 = c51454Otb;
        this.A01 = j;
    }

    @Override // p000X.InterfaceC55605RlS
    public /* bridge */ /* synthetic */ void ByI(InterfaceC55948Rt3 interfaceC55948Rt3) {
        final InterfaceC165217nY interfaceC165217nY = (InterfaceC165217nY) interfaceC55948Rt3;
        this.A02.A01.post(new Runnable() { // from class: X.RPh
            public static final String __redex_internal_original_name = "PreloadMediaSource$PreloadMediaPeriodCallback$$ExternalSyntheticLambda1";

            /* JADX WARN: Code restructure failed: missing block: B:12:0x003e, code lost:
            
                if (p000X.C54305Qzz.A00(r6, (p000X.C54305Qzz) r2, new p000X.RE3(), false) == false) goto L9;
             */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                C54282Qzc c54282Qzc = this;
                InterfaceC165217nY interfaceC165217nY2 = interfaceC165217nY;
                C51454Otb c51454Otb = c54282Qzc.A02;
                if (AbstractC50863Ofy.A1T(((AbstractC51019Oid) c51454Otb).A05)) {
                    return;
                }
                C54284Qze c54284Qze = (C54284Qze) interfaceC165217nY2;
                if (c54282Qzc.A00) {
                    long jAcf = interfaceC165217nY2.Acf();
                    InterfaceC55608RlV interfaceC55608RlV = c51454Otb.A06;
                    if (jAcf == Long.MIN_VALUE) {
                        ((C54305Qzz) interfaceC55608RlV).A00.A03(c51454Otb);
                    } else {
                        final long j = jAcf - c54282Qzc.A01;
                    }
                    c51454Otb.A01.removeCallbacksAndMessages(null);
                    return;
                }
                c54284Qze.AIC(new C6OA(-3.4028235E38f, -9223372036854775807L, c54282Qzc.A01));
            }
        });
    }

    @Override // p000X.InterfaceC56111RwB
    public void CM0(final InterfaceC165217nY interfaceC165217nY) {
        this.A00 = true;
        this.A02.A01.post(new Runnable() { // from class: X.RPg
            public static final String __redex_internal_original_name = "PreloadMediaSource$PreloadMediaPeriodCallback$$ExternalSyntheticLambda0";

            @Override // java.lang.Runnable
            public final void run() {
                C54282Qzc c54282Qzc = this;
                InterfaceC165217nY interfaceC165217nY2 = interfaceC165217nY;
                C51454Otb c51454Otb = c54282Qzc.A02;
                if (AbstractC50863Ofy.A1T(((AbstractC51019Oid) c51454Otb).A05)) {
                    return;
                }
                C54284Qze c54284Qze = (C54284Qze) interfaceC165217nY2;
                C6M2 c6m2BKe = c54284Qze.A01.BKe();
                Pair pair = c51454Otb.A04;
                AbstractC116205dI.A01(pair);
                C52812Pto c52812Pto = (C52812Pto) pair.second;
                try {
                    C7B9 c7b9 = c51454Otb.A07;
                    InterfaceC55898Rs0[] interfaceC55898Rs0Arr = c51454Otb.A0E;
                    C132726Lz c132726Lz = c52812Pto.A00;
                    Timeline timeline = c51454Otb.A05;
                    AbstractC116205dI.A01(timeline);
                    InterfaceC132646Lr[] interfaceC132646LrArr = c7b9.A04(timeline, c132726Lz, c6m2BKe, interfaceC55898Rs0Arr).A04;
                    long j = c54282Qzc.A01;
                    int length = interfaceC132646LrArr.length;
                    InterfaceC133076Ni[] interfaceC133076NiArr = new InterfaceC133076Ni[length];
                    boolean[] zArr = new boolean[length];
                    boolean[] zArr2 = new boolean[length];
                    long jA00 = C54284Qze.A00(c54284Qze, interfaceC133076NiArr, interfaceC132646LrArr, zArr2, zArr, j);
                    C52633Pqf c52633Pqf = new C52633Pqf();
                    c52633Pqf.A02 = interfaceC132646LrArr;
                    c52633Pqf.A03 = zArr2;
                    c52633Pqf.A01 = interfaceC133076NiArr;
                    c52633Pqf.A04 = zArr;
                    c52633Pqf.A00 = jA00;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c54284Qze.A02 = c52633Pqf;
                    if (C54305Qzz.A00(c51454Otb, (C54305Qzz) c51454Otb.A06, new RE2(2), false)) {
                        c54284Qze.AIC(new C6OA(-3.4028235E38f, -9223372036854775807L, j));
                        return;
                    }
                } catch (Ot0 e) {
                    AbstractC116545dq.A05("PreloadMediaSource", "Failed to select tracks", e);
                }
                c51454Otb.A01.removeCallbacksAndMessages(null);
            }
        });
    }
}
