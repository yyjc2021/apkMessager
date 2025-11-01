package p000X;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import com.facebook.exoplayer.monitor.VpsEventCallback;
import java.io.UnsupportedEncodingException;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.Puz, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC52879Puz {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public Context A05;
    public Uri A06;
    public Handler A07;
    public C115915ck A08;
    public InterfaceC119595kQ A09;
    public C139576g7 A0A;
    public VpsEventCallback A0B;
    public C139526g2 A0C;
    public C54245Qyx A0D;
    public InterfaceC55814RqA A0E;
    public C115925cl A0F;
    public Object A0G;
    public String A0H;
    public Collection A0I;
    public AtomicInteger A0J;
    public boolean A0K;
    public boolean A0L;
    public volatile Integer A0M;
    public volatile boolean A0N;
    public volatile boolean A0O;

    public void A01() {
        boolean z;
        boolean z2;
        VpsEventCallback vpsEventCallback;
        Collection collection;
        if (this.A0L) {
            synchronized (this) {
                z = false;
                if (this.A0O) {
                    z2 = false;
                } else {
                    Integer num = this.A0M;
                    Integer num2 = C0RG.A01;
                    boolean z3 = false;
                    if (num == num2 && (collection = this.A0I) != null) {
                        Iterator it = collection.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                z3 = true;
                                break;
                            } else if (((C52792PtS) it.next()).A06 != num2) {
                                break;
                            }
                        }
                    }
                    if (!z3) {
                        Integer num3 = this.A0M;
                        Integer num4 = C0RG.A0C;
                        if (num3 == num4 || this.A0M == C0RG.A0Y) {
                            this.A0O = true;
                            break;
                        }
                        Collection collection2 = this.A0I;
                        if (collection2 != null) {
                            Iterator it2 = collection2.iterator();
                            while (it2.hasNext()) {
                                if (((C52792PtS) it2.next()).A06 == num4) {
                                    this.A0O = true;
                                    break;
                                }
                            }
                        }
                    }
                    this.A0O = true;
                    z = true;
                    z2 = z;
                    z = this.A0O;
                }
            }
            if (!z || (vpsEventCallback = this.A0B) == null) {
                return;
            }
            vpsEventCallback.ADL(new C139706gK(this.A0C.A08, EnumC132956Mw.LIVE_MANIFEST.toString(), C6J3.AUDIO_VIDEO.toString(), z2));
        }
    }

    public void A02(Integer num) {
        synchronized (this.A0G) {
            this.A0M = num;
        }
        A01();
    }

    public void A03(boolean z) throws UnsupportedEncodingException {
        final C51832P5l c51832P5l = (C51832P5l) this;
        synchronized (c51832P5l.A0G) {
            Integer num = c51832P5l.A0M;
            Integer num2 = C0RG.A00;
            if (num == num2 || c51832P5l.A0M == C0RG.A01) {
                return;
            }
            c51832P5l.A0M = num2;
            Uri uri = c51832P5l.A06;
            AbstractC103564sq.A02("Exo2DashLiveManifestFetcher", "Manifest single load requested, uri=%s", uri);
            C139526g2 c139526g2 = c51832P5l.A0C;
            C6OE c6oe = new C6OE(c139526g2.A08, c139526g2.A04, c139526g2.A05, z);
            C6OF c6of = C6OF.A02;
            int i = ((AbstractC52879Puz) c51832P5l).A03;
            C6OD c6od = new C6OD(c6of, c6oe, "", null, null, "", "", "", "", null, -1, -1, -1, -1, i, -1, -1, -1, -1, -1L, -1L, -1L, -1L, -1L, -1L, -1L, false, false, false, false, false, false);
            Map mapEmptyMap = Collections.emptyMap();
            AbstractC116205dI.A04(uri, "The uri must be set.");
            C6OB c6ob = new C6OB(uri, c6od, null, mapEmptyMap, null, 1, 0, 0L, 0L, -1L);
            Map mapEmptyMap2 = Collections.emptyMap();
            C6OD c6od2 = new C6OD(c6of, new C6OE(), "", null, null, "", "", "", "", null, -1, -1, -1, -1, i, -1, -1, -1, -1, -1L, -1L, -1L, -1L, -1L, -1L, -1L, false, false, false, false, false, false);
            AbstractC116205dI.A04(uri, "The uri must be set.");
            final R0F r0f = new R0F(c51832P5l.A03.AJw(), new C6OB(uri, c6od2, null, mapEmptyMap2, null, 1, 1, 0L, 0L, -1L), c51832P5l.A02, 4);
            if (c51832P5l.A00.gen.avoid_main_looper_for_manifest_loading) {
                c51832P5l.A04.A01(c51832P5l, r0f, 1);
            } else {
                new Handler(c51832P5l.A05.getMainLooper()).post(new Runnable() { // from class: X.RTy
                    public static final String __redex_internal_original_name = "Exo2DashLiveManifestFetcher$$ExternalSyntheticLambda0";

                    @Override // java.lang.Runnable
                    public final void run() {
                        C51832P5l c51832P5l2 = c51832P5l;
                        R0F r0f2 = r0f;
                        c51832P5l2.A04.A01(c51832P5l, r0f2, 1);
                    }
                });
            }
            C54245Qyx c54245Qyx = c51832P5l.A0D;
            C139576g7 c139576g7 = c54245Qyx.A01;
            EnumC139586g8 enumC139586g8 = EnumC139586g8.NOT_CACHED;
            c139576g7.CbJ(c6ob, enumC139586g8);
            InterfaceC165187nV interfaceC165187nV = c54245Qyx.A02;
            if (interfaceC165187nV != null) {
                interfaceC165187nV.CbJ(c6ob, enumC139586g8);
            }
        }
    }
}
