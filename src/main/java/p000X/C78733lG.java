package p000X;

import android.os.Handler;
import android.os.SystemClock;
import com.facebook.quicklog.QuickEventImpl;
import com.google.common.util.concurrent.ListenableFuture;
import com.mapbox.mapboxsdk.location.LocationComponentOptions;
import java.util.concurrent.ConcurrentHashMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.3lG */
/* loaded from: classes3.dex */
public final class C78733lG extends AbstractC882549g {
    @Override // p000X.C4J1
    public /* bridge */ /* synthetic */ ListenableFuture ANI(QuickEventImpl quickEventImpl, Object obj, Object obj2) {
        C13840cV c13840cV = (C13840cV) obj;
        if (c13840cV != null && !c13840cV.A0E && c13840cV.A0F) {
            if (c13840cV.A0B <= c13840cV.A09 - c13840cV.A08) {
                quickEventImpl.B04().A02("message_count", c13840cV.A02);
                quickEventImpl.B04().A03("total_messages_duration", c13840cV.A0B);
                quickEventImpl.B04().A03("longest_message_duration", c13840cV.A05);
                String str = c13840cV.A0D;
                if (str != null) {
                    quickEventImpl.B04().A06("st200ms_longest_message_origin", str);
                }
                quickEventImpl.B04().A02("native_poll_once_count", c13840cV.A03);
                quickEventImpl.B04().A03("native_poll_once_duration", c13840cV.A0A);
                quickEventImpl.B04().A02("st200ms_messages_count", c13840cV.A04);
                quickEventImpl.B04().A03("longest_wait_time", c13840cV.A07);
                quickEventImpl.B04().A07("longest_wait_message", c13840cV.A0C);
                quickEventImpl.B04().A03("longest_wait_message_duration", c13840cV.A06);
            }
        }
        return C1FJ.A01;
    }

    @Override // p000X.C4J1
    public String B84() {
        return "mqd_stats";
    }

    @Override // p000X.C4J1
    public int B85() {
        return 54;
    }

    @Override // p000X.C4J1
    public Class BEY() {
        return C13840cV.class;
    }

    @Override // p000X.C4J1
    public boolean BWv(C31081Rc c31081Rc) {
        return c31081Rc.A04;
    }

    @Override // p000X.AbstractC882549g, p000X.C4J1
    public /* bridge */ /* synthetic */ Object DBb(int i, int i2) {
        C13860cX c13860cXA00 = C13860cX.A00();
        C13830cU c13830cU = c13860cXA00.A00;
        if (c13830cU == null) {
            return null;
        }
        if (c13830cU.A05) {
            c13860cXA00.A01.clear();
            c13860cXA00.A00.A05 = false;
        }
        long j = i2 == 0 ? i : i2 << (i + 32);
        ConcurrentHashMap concurrentHashMap = c13860cXA00.A01;
        Long lValueOf = Long.valueOf(j);
        C13840cV c13840cV = (C13840cV) concurrentHashMap.get(lValueOf);
        if (c13840cV != null) {
            c13840cV.A0E = true;
        }
        C13840cV c13840cV2 = new C13840cV();
        c13840cV2.A0E = false;
        c13840cV2.A0F = false;
        c13840cV2.A09 = -1L;
        c13840cV2.A02 = 0;
        c13840cV2.A0B = 0L;
        c13840cV2.A05 = 0L;
        c13840cV2.A0D = null;
        c13840cV2.A04 = 0;
        c13840cV2.A03 = 0;
        c13840cV2.A0A = 0L;
        c13840cV2.A07 = 0L;
        c13840cV2.A0C = "";
        c13840cV2.A06 = 0L;
        c13840cV2.A01 = i;
        c13840cV2.A00 = i2;
        c13840cV2.A08 = SystemClock.uptimeMillis();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        concurrentHashMap.put(lValueOf, c13840cV2);
        C13830cU c13830cU2 = c13860cXA00.A00;
        if (c13830cU2.A05) {
            return c13840cV2;
        }
        c13830cU2.A00 = SystemClock.uptimeMillis();
        if (c13830cU2.A04) {
            return c13840cV2;
        }
        c13830cU2.A04 = true;
        Handler handlerA09 = c13830cU2.A01;
        if (handlerA09 == null) {
            handlerA09 = AnonymousClass001.A09();
            c13830cU2.A01 = handlerA09;
        }
        handlerA09.postDelayed(new RunnableC13820cT(c13830cU2), LocationComponentOptions.STALE_STATE_DELAY_MS);
        return c13840cV2;
    }
}
