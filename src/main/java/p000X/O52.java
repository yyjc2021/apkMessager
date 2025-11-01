package p000X;

import android.os.Handler;
import com.facebook.cameracore.ardelivery.xplat.models.XplatModelPaths;
import java.io.File;
import java.util.List;

/* loaded from: classes9.dex */
public final class O52 implements C4LW {
    public final /* synthetic */ Handler A00;
    public final /* synthetic */ OW7 A01;
    public final /* synthetic */ LVx A02;
    public final /* synthetic */ NjK A03;
    public final /* synthetic */ XplatModelPaths A04;
    public final /* synthetic */ C48168MvA A05;
    public final /* synthetic */ File A06;
    public final /* synthetic */ List A07;
    public final /* synthetic */ List A08;

    public O52(Handler handler, OW7 ow7, LVx lVx, NjK njK, XplatModelPaths xplatModelPaths, C48168MvA c48168MvA, File file, List list, List list2) {
        this.A02 = lVx;
        this.A06 = file;
        this.A04 = xplatModelPaths;
        this.A08 = list;
        this.A07 = list2;
        this.A05 = c48168MvA;
        this.A00 = handler;
        this.A03 = njK;
        this.A01 = ow7;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        C24750yX.A0G(th, 0);
        McS.A00(this.A00, new RunnableC50146OEg(this.A01, this.A03, this.A05, th));
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        LVx lVx = this.A02;
        File file = this.A06;
        XplatModelPaths xplatModelPaths = this.A04;
        List list = this.A08;
        if (list == null) {
            list = C17700kr.A00;
        }
        List list2 = this.A07;
        if (list2 == null) {
            list2 = C17700kr.A00;
        }
        lVx.A00(xplatModelPaths, this.A05, file, list, list2);
    }
}
