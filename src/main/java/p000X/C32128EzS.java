package p000X;

import android.text.TextUtils;
import com.facebook.locationsharing.core.models.LiveLocationSession;

/* renamed from: X.EzS, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32128EzS extends AbstractC32126EzQ implements InterfaceC36294HMv {
    public C142996mO A00;

    @Override // p000X.InterfaceC36294HMv
    public void Bzw(H5A h5a) {
        C24750yX.A0G(h5a, 1);
        try {
            String str = ((EUE) this).A00;
            C24750yX.A0B(str);
            Long l = h5a.expirationTime;
            long jLongValue = l != null ? l.longValue() * 1000 : 0L;
            String string = h5a.f2010id.toString();
            C2N6.A07(string, "sessionId");
            LiveLocationSession liveLocationSession = new LiveLocationSession(null, null, str, h5a.messageId, null, string, "", 0, jLongValue, 0L, false);
            String string2 = h5a.senderId.toString();
            if (TextUtils.equals(this.A01, string2)) {
                ((AbstractC32131EzV) this).A00.AXS(new C37743Hvv(liveLocationSession, this, 0), ((EUE) this).A00);
            }
            this.A00.A01(str, string2, liveLocationSession.A01);
        } catch (J00 e) {
            A05(e);
        }
    }
}
