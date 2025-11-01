package p000X;

import android.text.TextUtils;
import com.facebook.locationsharing.core.models.LiveLocationSharer;
import com.facebook.locationsharing.core.models.Location;

/* renamed from: X.EzU, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32130EzU extends AbstractC32132EzW implements InterfaceC36294HMv {
    public C142996mO A00;

    @Override // p000X.InterfaceC36294HMv
    public void Bzw(H5A h5a) {
        C24750yX.A0G(h5a, 1);
        try {
            C35848H4m c35848H4m = h5a.coordinate;
            Long l = h5a.expirationTime;
            long jLongValue = (l == null || c35848H4m == null) ? 0L : l.longValue() * 1000;
            TDX tdx = new TDX();
            tdx.A00 = jLongValue;
            tdx.A01 = new Location(AnonymousClass001.A0x(), jLongValue != 0 ? c35848H4m.latitude.longValue() / 1.0E8d : 0.0d, jLongValue != 0 ? c35848H4m.longitude.longValue() / 1.0E8d : 0.0d, -1, jLongValue != 0 ? (int) c35848H4m.timestampMilliseconds.longValue() : 0);
            String string = h5a.senderId.toString();
            tdx.A04 = string;
            C2N6.A07(string, "userId");
            String str = h5a.senderName;
            if (str == null) {
                str = "";
            }
            tdx.A05 = str;
            String str2 = h5a.fullAddress;
            tdx.A02 = str2 != null ? str2 : "";
            tdx.A03 = h5a.messageId;
            LiveLocationSharer liveLocationSharer = new LiveLocationSharer(tdx);
            if (!TextUtils.equals(this.A01, liveLocationSharer.A04)) {
                ((AbstractC32132EzW) this).A00.DJp(new C34584Gbv(this, 0), liveLocationSharer, ((EUE) this).A00);
            }
            C142996mO c142996mO = this.A00;
            String str3 = ((EUE) this).A00;
            C24750yX.A0B(str3);
            String str4 = liveLocationSharer.A04;
            C24750yX.A0C(str4);
            c142996mO.A01(str3, str4, liveLocationSharer.A00);
        } catch (J00 e) {
            A05(e);
        }
    }
}
