package p000X;

import com.facebook.tigon.tigonhuc.HucClient;

/* renamed from: X.P2p, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public class C51784P2p extends AbstractC52316PkX {
    public C51784P2p(String str, Throwable th) {
        super(str, th, th instanceof AbstractC52316PkX ? ((AbstractC52316PkX) th).mErrorCode : HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS);
    }

    public static C51784P2p A01(String str) {
        return new C51784P2p(HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS, str);
    }

    public static C51784P2p A02(Throwable th) {
        return new C51784P2p(HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS, th);
    }
}
