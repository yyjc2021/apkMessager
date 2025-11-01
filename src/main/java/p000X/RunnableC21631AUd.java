package p000X;

import com.facebook.locationsharing.core.models.LiveLocationSharer;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* renamed from: X.AUd, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21631AUd implements Runnable {
    public static final String __redex_internal_original_name = "LiveLocationSharingRepositoryProxy$3";
    public final /* synthetic */ InterfaceC36416HRw A00;
    public final /* synthetic */ C1737989p A01;
    public final /* synthetic */ LiveLocationSharer A02;
    public final /* synthetic */ String A03;

    public RunnableC21631AUd(InterfaceC36416HRw interfaceC36416HRw, C1737989p c1737989p, LiveLocationSharer liveLocationSharer, String str) {
        this.A01 = c1737989p;
        this.A03 = str;
        this.A02 = liveLocationSharer;
        this.A00 = interfaceC36416HRw;
    }

    @Override // java.lang.Runnable
    public void run() {
        C1737989p c1737989p = this.A01;
        InterfaceC22098Afg interfaceC22098Afg = c1737989p.A00;
        String str = this.A03;
        LiveLocationSharer liveLocationSharer = this.A02;
        Executor executor = c1737989p.A01;
        InterfaceC36416HRw interfaceC36416HRw = this.A00;
        C58785Tcd c58785Tcd = new C58785Tcd();
        c58785Tcd.A01 = executor;
        c58785Tcd.A00 = interfaceC36416HRw;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        interfaceC22098Afg.DJp(c58785Tcd, liveLocationSharer, str);
    }
}
