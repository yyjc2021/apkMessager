package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes10.dex */
public final class R4T implements C4G0, InterfaceC50454OTk {
    public Context A00;
    public FbUserSession A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;

    @Override // p000X.InterfaceC50454OTk
    public boolean AEC(FbUserSession fbUserSession, String str) {
        InterfaceC55873RrS interfaceC55873RrS;
        C0SJ c0sj = ((MWD) this.A03.get()).A02;
        synchronized (c0sj) {
            interfaceC55873RrS = (InterfaceC55873RrS) c0sj.remove(str);
        }
        if (interfaceC55873RrS != null) {
            interfaceC55873RrS.cancel();
        }
        return ((N3R) this.A06.get()).A01(str);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:430:0x07b0
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1178)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    /* JADX WARN: Removed duplicated region for block: B:261:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x035e A[Catch: Exception -> 0x03b7, Exception -> 0x074b, TryCatch #8 {Exception -> 0x03b7, blocks: (B:337:0x032e, B:339:0x033c, B:340:0x0340, B:342:0x0346, B:344:0x034c, B:345:0x0350, B:348:0x035e, B:350:0x036e, B:351:0x0372, B:353:0x0378, B:355:0x037e, B:356:0x0382, B:358:0x038b, B:361:0x03a4, B:362:0x03ac, B:363:0x03b6, B:359:0x039f, B:346:0x0359), top: B:460:0x032e, outer: #6 }] */
    @Override // p000X.C4G0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public com.facebook.fbservice.service.OperationResult BQf(p000X.C1NL r75) {
        /*
            Method dump skipped, instructions count: 2092
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000X.R4T.BQf(X.1NL):com.facebook.fbservice.service.OperationResult");
    }
}
