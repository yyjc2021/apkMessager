package p000X;

import android.content.Context;
import android.telephony.TelephonyManager;
import com.facebook.common.connectionstatus.FbDataConnectionManager;
import com.facebook.inject.FbInjector;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.google.common.base.Platform;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.LuU */
/* loaded from: classes9.dex */
public final class C46236LuU extends MZ3 {
    public List A00;

    public C46236LuU() {
        FbDataConnectionManager fbDataConnectionManager = (FbDataConnectionManager) C272118f.A01(16831);
        C0NH c0nhA0O = C18P.A0O();
        C48370N0n c48370N0n = (C48370N0n) C272118f.A01(132609);
        TelephonyManager telephonyManager = (TelephonyManager) AbstractC44811L6q.A0S(131203);
        Context contextA00 = FbInjector.A00();
        C4BJ c4bj = (C4BJ) C272118f.A01(66262);
        this.A06 = C1CO.A08();
        this.A03 = fbDataConnectionManager;
        this.A05 = c48370N0n;
        this.A01 = telephonyManager;
        super.A00 = contextA00;
        this.A04 = c0nhA0O;
        this.A02 = c4bj;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = AnonymousClass001.A0t();
    }

    public C48097Mte A02(MediaResource mediaResource, EFY efy) {
        if (A01(C18N.A0v(this.A06, 36873651448512685L).toLowerCase())) {
            HashMap mapA00 = super.A00();
            if (!Platform.stringIsNullOrEmpty("control")) {
                mapA00.put("configuration", "control".toLowerCase());
            }
            mapA00.put("video_trimmed_duration_sec", String.valueOf(mediaResource.A00() / SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE));
            mapA00.put("video_duration_sec", String.valueOf(efy.A0D));
            mapA00.put("video_width", String.valueOf(efy.A0C));
            mapA00.put(AbstractC93724aA.A00(1692), String.valueOf(efy.A0A));
            mapA00.put("video_orientation", String.valueOf(efy.A0B));
            mapA00.put("video_bitrate_kbps", String.valueOf(efy.A09 / SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE));
            mapA00.put("video_file_size", String.valueOf(efy.A0E));
            mapA00.put(AbstractC93724aA.A00(170), mediaResource.A10);
            Iterator it = this.A00.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                C46234LuS c46234LuS = (C46234LuS) it.next();
                if (c46234LuS.A00(mapA00)) {
                    if (!c46234LuS.A04) {
                        return c46234LuS.A00;
                    }
                }
            }
        }
        return null;
    }
}
