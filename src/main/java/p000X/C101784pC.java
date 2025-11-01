package p000X;

import android.net.NetworkRequest;
import android.os.Build;
import java.util.LinkedHashSet;
import java.util.Set;

/* renamed from: X.4pC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C101784pC {
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public C101794pD A02 = new C101794pD(null);
    public Integer A03 = C0RG.A00;
    public long A01 = -1;
    public long A00 = -1;
    public Set A04 = new LinkedHashSet();

    public final C101884pM A00() {
        return new C101884pM(this.A02, this.A03, AbstractC12100Xa.A0x(this.A04), this.A01, this.A00, this.A06, this.A07, this.A05, this.A08);
    }

    public final void A01(NetworkRequest networkRequest, Integer num) {
        C24750yX.A0G(num, 1);
        if (Build.VERSION.SDK_INT >= 31 && AbstractC155957Th.A00(networkRequest) != null) {
            throw AnonymousClass001.A0L("NetworkRequests with NetworkSpecifiers set aren't supported.");
        }
        this.A02 = new C101794pD(networkRequest);
        this.A03 = C0RG.A00;
    }

    public final void A02(Integer num) {
        C24750yX.A0G(num, 0);
        this.A03 = num;
        this.A02 = new C101794pD(null);
    }
}
