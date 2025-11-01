package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.proxygen.TraceFieldType;
import java.util.HashMap;

/* renamed from: X.KcD */
/* loaded from: classes8.dex */
public final class C43283KcD extends HashMap<String, String> {
    public final /* synthetic */ C37737Hvp this$2;

    public C43283KcD(C37737Hvp c37737Hvp) {
        this.this$2 = c37737Hvp;
        long jNanoTime = System.nanoTime();
        C37738Hvq c37738Hvq = c37737Hvp.A01;
        put(TraceFieldType.Duration, String.valueOf(jNanoTime - c37738Hvq.A02.A03));
        String str = c37738Hvq.A03;
        put("surface", str == null ? XplatRemoteAsset.UNKNOWN : str);
    }
}
