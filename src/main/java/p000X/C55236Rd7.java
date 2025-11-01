package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.proxygen.TraceFieldType;
import java.util.HashMap;

/* renamed from: X.Rd7, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55236Rd7 extends HashMap<String, Object> {
    public final /* synthetic */ AbstractC51389OsH this$0;
    public final /* synthetic */ long val$currentTime;
    public final /* synthetic */ String val$surface;

    public C55236Rd7(AbstractC51389OsH abstractC51389OsH, String str, long j) {
        this.this$0 = abstractC51389OsH;
        this.val$currentTime = j;
        this.val$surface = str;
        double d = AbstractC51389OsH.A0p;
        put(TraceFieldType.Duration, Long.valueOf(j - abstractC51389OsH.A0I));
        put("surface", str == null ? XplatRemoteAsset.UNKNOWN : str);
    }
}
