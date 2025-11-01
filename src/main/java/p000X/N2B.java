package p000X;

import android.util.LruCache;
import com.facebook.common.stringformat.StringFormatUtil;
import com.google.common.collect.ImmutableMap;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class N2B {
    public final LruCache A00;
    public final N2T A01;
    public final StringBuilder A02;

    public N2B() {
        InterfaceC17960lN interfaceC17960lN = N2T.A07;
        C47122Mci c47122Mci = N2T.A06;
        N2T n2t = new N2T();
        n2t.A02 = Integer.MAX_VALUE;
        n2t.A01 = 100;
        n2t.A04 = interfaceC17960lN;
        n2t.A03 = c47122Mci;
        synchronized (n2t) {
            n2t.A05 = new ArrayDeque();
            n2t.A00 = 0;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = n2t;
        this.A02 = AnonymousClass001.A0k();
        this.A00 = new LruCache(10);
    }

    public final void A00(ImmutableMap immutableMap, String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        LruCache lruCache = this.A00;
        Map mapA0w = (Map) lruCache.get(str);
        if (mapA0w == null) {
            mapA0w = AnonymousClass001.A0w();
            lruCache.put(str, mapA0w);
        }
        if (immutableMap == null) {
            throw AnonymousClass001.A0O();
        }
        mapA0w.putAll(immutableMap);
    }

    public final void A01(Integer num, String str, String str2, Object... objArr) {
        String str3;
        switch (AbstractC36436HSr.A0E(num, 1)) {
            case 0:
                str3 = "LIVE_POLLER_START";
                break;
            case 1:
                str3 = "LIVE_POLLER_SUCCEED";
                break;
            default:
                str3 = "LIVE_POLLER_FAIL";
                break;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        C24750yX.A0G(objArrCopyOf, 3);
        String strA0Z = AbstractC10760Rg.A0Z("videoId=", str);
        String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe(str2, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        C24750yX.A0G(strA0Z, 0);
        StringBuilder sb = this.A02;
        sb.setLength(0);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append('[');
        sbA0k.append(strA0Z);
        sbA0k.append("] ");
        AnonymousClass001.A1H(sb, sbA0k);
        sb.append(str3);
        String strA0n = C18P.A0n(", ", strLocaleSafe, sb);
        C24750yX.A0C(strA0n);
        this.A01.A00(strA0n);
    }
}
