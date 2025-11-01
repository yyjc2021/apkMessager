package p000X;

import android.os.Handler;
import androidx.media3.common.util.Util;
import com.facebook.video.heroplayer.setting.HeroPlayerSetting;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.PriorityQueue;

/* renamed from: X.Qj8, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53929Qj8 {
    public Handler A00;
    public Handler A01;
    public C6LQ A02;
    public C7ZO A03;
    public C6LL A04;
    public C54289Qzj A05;
    public InterfaceC55520Rjl A06;
    public C115635cD A07;
    public HeroPlayerSetting A08;
    public Object A09;
    public Object A0A;
    public Comparator A0B;
    public Map A0C;
    public PriorityQueue A0D;

    public static void A00(InterfaceC56006RuA interfaceC56006RuA, C53929Qj8 c53929Qj8) {
        synchronized (c53929Qj8.A09) {
            if (A01(interfaceC56006RuA, c53929Qj8)) {
                do {
                    PriorityQueue priorityQueue = c53929Qj8.A0D;
                    priorityQueue.poll();
                    if (priorityQueue.isEmpty()) {
                        break;
                    }
                } while (!A02(c53929Qj8));
            }
        }
    }

    public static boolean A01(InterfaceC56006RuA interfaceC56006RuA, C53929Qj8 c53929Qj8) {
        PriorityQueue priorityQueue = c53929Qj8.A0D;
        if (priorityQueue.isEmpty()) {
            return false;
        }
        Object objPeek = priorityQueue.peek();
        AbstractC116205dI.A01(objPeek);
        return ((RKG) objPeek).A00 == interfaceC56006RuA;
    }

    public static boolean A02(C53929Qj8 c53929Qj8) {
        if (!c53929Qj8.A06()) {
            return false;
        }
        Object objPeek = c53929Qj8.A0D.peek();
        AbstractC116205dI.A01(objPeek);
        RKG rkg = (RKG) objPeek;
        InterfaceC55520Rjl interfaceC55520Rjl = c53929Qj8.A06;
        C52462Pnm c52462Pnm = (C52462Pnm) rkg.A01;
        C115445br c115445br = ((R00) interfaceC55520Rjl).A00.A07.gen;
        C53675QWh c53675QWh = new C53675QWh(c115445br.set_preload_start_position ? c52462Pnm.A01 : 0L, c115445br.default_preload_to_duration, 2);
        c53929Qj8.A0A = c53675QWh;
        final C51454Otb c51454Otb = (C51454Otb) rkg.A00;
        final long jA0B = Util.A0B(c53675QWh.A02);
        c51454Otb.A01.post(new Runnable() { // from class: X.RPe
            public static final String __redex_internal_original_name = "PreloadMediaSource$$ExternalSyntheticLambda3";

            @Override // java.lang.Runnable
            public final void run() {
                C51454Otb c51454Otb2 = c51454Otb;
                long j = jA0B;
                c51454Otb2.A0C = true;
                c51454Otb2.A00 = j;
                c51454Otb2.A0A = false;
                if (AbstractC50863Ofy.A1T(((AbstractC51019Oid) c51454Otb2).A05)) {
                    C51454Otb.A02(c51454Otb2);
                    return;
                }
                ((AbstractC51019Oid) c51454Otb2).A00 = C6M5.A03;
                c51454Otb2.A0C(c51454Otb2.A09.getTransferListener());
                C51454Otb.A01(c51454Otb2);
            }
        });
        return true;
    }

    public final void A03(final InterfaceC56006RuA interfaceC56006RuA) {
        synchronized (this.A09) {
            if (A01(interfaceC56006RuA, this)) {
                this.A00.post(new Runnable() { // from class: X.RPc
                    public static final String __redex_internal_original_name = "BasePreloadManager$$ExternalSyntheticLambda2";

                    @Override // java.lang.Runnable
                    public final void run() {
                        C53929Qj8 c53929Qj8 = this;
                        InterfaceC56006RuA interfaceC56006RuA2 = interfaceC56006RuA;
                        C6LQ c6lq = c53929Qj8.A02;
                        c6lq.A03(new C54224Qyc(interfaceC56006RuA2, 1), -1);
                        c6lq.A01();
                        C53929Qj8.A00(interfaceC56006RuA2, c53929Qj8);
                    }
                });
            }
        }
    }

    public final void A04(final InterfaceC56006RuA interfaceC56006RuA) {
        synchronized (this.A09) {
            if (A01(interfaceC56006RuA, this)) {
                Util.A0O(this.A00, new Runnable() { // from class: X.RPd
                    public static final String __redex_internal_original_name = "BasePreloadManager$$ExternalSyntheticLambda3";

                    @Override // java.lang.Runnable
                    public final void run() {
                        C53929Qj8.A00(interfaceC56006RuA, this);
                    }
                });
            }
        }
    }

    public final void A05(InterfaceC56006RuA interfaceC56006RuA) {
        C6LV c6lvAyV = interfaceC56006RuA.AyV();
        Map map = this.A0C;
        if (map.containsKey(c6lvAyV) && interfaceC56006RuA == ((RKG) map.get(c6lvAyV)).A00) {
            map.remove(c6lvAyV);
            C51454Otb c51454Otb = (C51454Otb) interfaceC56006RuA;
            c51454Otb.A02.post(new RLI(c51454Otb));
        }
    }

    public boolean A06() {
        int iBKO;
        C6L8 c6l8;
        InterfaceC163387kN interfaceC163387kNAYe;
        HeroPlayerSetting heroPlayerSetting = this.A08;
        if (heroPlayerSetting.gen.preload_allocated_threshold_bytes <= 0) {
            return true;
        }
        C116395db c116395db = this.A07.A0g;
        synchronized (c116395db) {
            Iterator itA0u = C18O.A0u(c116395db.A03.A06());
            iBKO = 0;
            while (itA0u.hasNext()) {
                C118845ii c118845ii = (C118845ii) itA0u.next();
                iBKO += (c118845ii.A1N == null || (c6l8 = c118845ii.A1N.A0I) == null || (interfaceC163387kNAYe = c6l8.AYe()) == null) ? 0 : interfaceC163387kNAYe.BKO();
            }
        }
        return ((long) iBKO) <= heroPlayerSetting.gen.preload_allocated_threshold_bytes;
    }
}
