package p000X;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.TvK */
/* loaded from: classes11.dex */
public final class RunnableC59678TvK implements Runnable {
    public static final String __redex_internal_original_name = "zzl";
    public final /* synthetic */ C58539TMk A00;
    public final /* synthetic */ C58400TDc A01;

    public RunnableC59678TvK(C58539TMk c58539TMk, C58400TDc c58400TDc) {
        this.A01 = c58400TDc;
        this.A00 = c58539TMk;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C58539TMk c58539TMk = this.A00;
        SRW srw = (SRW) c58539TMk.A05;
        SRT srt = (SRT) c58539TMk.A01(SRT.class);
        if (TextUtils.isEmpty(srt.A02)) {
            C56679SRi c56679SRi = srw.A01.A08;
            TRs.A01(c56679SRi);
            srt.A02 = c56679SRi.A0O();
        }
        if (srw.A00 && TextUtils.isEmpty(srt.A04)) {
            C56683SRm c56683SRm = srw.A01.A05;
            TRs.A01(c56683SRm);
            c56683SRm.A0N();
            AdvertisingIdClient.Info infoA00 = C56683SRm.A00(c56683SRm);
            String str = infoA00 != null ? infoA00.A00 : null;
            if (TextUtils.isEmpty(str)) {
                str = null;
            }
            srt.A04 = str;
            c56683SRm.A0N();
            AdvertisingIdClient.Info infoA002 = C56683SRm.A00(c56683SRm);
            boolean z = false;
            if (infoA002 != null && !infoA002.A01) {
                z = true;
            }
            srt.A06 = z;
        }
        Iterator it = this.A01.A04.iterator();
        if (it.hasNext()) {
            it.next();
            throw AnonymousClass001.A0R("zza");
        }
        C1ZW.A05("deliver should be called from worker thread");
        C1ZW.A08(c58539TMk.A09, "Measurement must be submitted");
        List<InterfaceC60134U9y> list = c58539TMk.A07;
        if (list.isEmpty()) {
            return;
        }
        HashSet hashSetA0x = AnonymousClass001.A0x();
        for (InterfaceC60134U9y interfaceC60134U9y : list) {
            Uri uriDNg = interfaceC60134U9y.DNg();
            if (!hashSetA0x.contains(uriDNg)) {
                hashSetA0x.add(uriDNg);
                interfaceC60134U9y.DNn(c58539TMk);
            }
        }
    }
}
