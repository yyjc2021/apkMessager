package p000X;

import com.facebook.rsys.execution.gen.Task;
import com.facebook.rsys.netobject.gen.NetObjectApi;
import com.facebook.rsys.netobject.gen.NetObjectSessionCreationConfig;
import com.facebook.rsys.realtimesession.gen.RealtimeSessionCreateParams;
import com.mapbox.mapboxsdk.location.LocationComponentOptions;

/* renamed from: X.IeR */
/* loaded from: classes8.dex */
public final class C38997IeR extends Task {
    public final /* synthetic */ NetObjectApi A00;
    public final /* synthetic */ C36556HYj A01;
    public final /* synthetic */ boolean A02;

    public C38997IeR(NetObjectApi netObjectApi, C36556HYj c36556HYj, boolean z) {
        this.A02 = z;
        this.A01 = c36556HYj;
        this.A00 = netObjectApi;
    }

    @Override // com.facebook.rsys.execution.gen.Task
    public void run() {
        RealtimeSessionCreateParams realtimeSessionCreateParams = new RealtimeSessionCreateParams("lms_carousel_items", 0, LocationComponentOptions.STALE_STATE_DELAY_MS, this.A02, false);
        C36556HYj c36556HYj = this.A01;
        this.A00.createSession(c36556HYj.A07, realtimeSessionCreateParams, new NetObjectSessionCreationConfig(16L, String.valueOf(JFE.A00(c36556HYj.A08)), true), new C38998IeV(c36556HYj));
    }
}
