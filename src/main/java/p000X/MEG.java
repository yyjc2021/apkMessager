package p000X;

import android.content.Context;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.gms.internal.mlkit_vision_text_common.zzp;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class MEG extends TFY {
    public TS2 A00;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.TFY
    public final /* bridge */ /* synthetic */ Object A00(Object obj) {
        C49942O5b c49942O5b;
        N3T n3t = (N3T) obj;
        TS2 ts2 = this.A00;
        boolean z = SST.A04;
        TSo tSoA00 = T8F.A00(n3t.A00());
        Context context = (Context) ts2.A01(Context.class);
        if (GooglePlayServicesUtil.A00(context) >= 204700000 || n3t.A01()) {
            C49942O5b c49942O5b2 = new C49942O5b();
            c49942O5b2.A00 = context;
            c49942O5b2.A01 = n3t;
            c49942O5b = c49942O5b2;
        } else {
            C49941O5a c49941O5a = new C49941O5a();
            zzp zzpVar = new zzp();
            zzpVar.A00 = null;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c49941O5a.A01 = zzpVar;
            c49941O5a.A00 = context;
            c49942O5b = c49941O5a;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C53893Qi9 c53893Qi9 = SST.A05;
        SST sst = new SST();
        ((MXT) sst).A02 = new AtomicInteger(0);
        ((MXT) sst).A01 = AbstractC36435HSq.A1K(false);
        ((MXT) sst).A00 = c53893Qi9;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        sst.A00 = tSoA00;
        sst.A02 = c49942O5b;
        Context context2 = (Context) TS2.A00().A01(Context.class);
        C57133Sfr c57133Sfr = new C57133Sfr();
        c57133Sfr.A01 = new AtomicLong(-1L);
        c57133Sfr.A00 = new M8E(context2, new C44981LFv("mlkit:vision"), M8E.A00, C33561cF.A02);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        sst.A01 = c57133Sfr;
        sst.A03 = n3t;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return sst;
    }
}
