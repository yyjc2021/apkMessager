package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.tigon.nativeservice.authed.NativeAuthedTigonServiceHolder;
import java.util.concurrent.Callable;

/* renamed from: X.4Mb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class CallableC90894Mb implements Callable {

    /* renamed from: $t */
    public final int f353$t;

    public CallableC90894Mb(int i) {
        this.f353$t = i;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() {
        switch (this.f353$t) {
            case 0:
                return C19510oB.A02();
            case 1:
                String strA01 = C19510oB.A01();
                if (strA01.isEmpty()) {
                    return null;
                }
                return strA01;
            case 2:
                if (C19510oB.A04 == null) {
                    return XplatRemoteAsset.UNKNOWN;
                }
                boolean z = C19510oB.A04.A06;
                return Boolean.valueOf(z) != null ? Boolean.toString(z) : XplatRemoteAsset.UNKNOWN;
            case 3:
                C58792kd c58792kd = NativeAuthedTigonServiceHolder.Companion;
                return C272118f.A01(65927);
            case 4:
                C58792kd c58792kd2 = NativeAuthedTigonServiceHolder.Companion;
                return C272118f.A01(68476);
            default:
                return null;
        }
    }
}
