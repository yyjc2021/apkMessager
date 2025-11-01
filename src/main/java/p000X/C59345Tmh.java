package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.zero.sdk.json.JSONObjectImpl;

/* renamed from: X.Tmh */
/* loaded from: classes11.dex */
public final class C59345Tmh implements InterfaceC60104U8e {
    public static final C59345Tmh A04 = new C59345Tmh();
    public final long A00;
    public final long A01;
    public final long A02;
    public final String A03;

    public C59345Tmh(String str, long j, long j2, long j3) {
        this.A03 = str;
        this.A00 = j;
        this.A02 = j2;
        this.A01 = j3;
    }

    @Override // p000X.InterfaceC60104U8e
    public JSONObjectImpl DF6() {
        C3Jz c3Jz = new C3Jz();
        c3Jz.A05("zero_rating_status", this.A03);
        c3Jz.A03(Long.valueOf(this.A00), "last_fetch_attempt");
        c3Jz.A03(Long.valueOf(this.A02), "last_fetch_success");
        c3Jz.A03(Long.valueOf(this.A01), "last_fetch_failure");
        return c3Jz.A00();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (obj != this) {
                if (obj instanceof C59345Tmh) {
                    C59345Tmh c59345Tmh = (C59345Tmh) obj;
                    if (!this.A03.equals(c59345Tmh.A03) || this.A00 != c59345Tmh.A00 || this.A02 != c59345Tmh.A02 || this.A01 != c59345Tmh.A01) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public C59345Tmh() {
        this.A03 = XplatRemoteAsset.UNKNOWN;
        this.A00 = 0L;
        this.A02 = 0L;
        this.A01 = 0L;
    }
}
