package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.functions.Function1;

/* renamed from: X.O1x, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49871O1x implements OXD {
    public FbUserSession A00;
    public C84793wt A01;
    public C95214d3 A02;
    public Map A03;
    public Function1 A04;

    public static final void A00(C49871O1x c49871O1x, OVF ovf) {
        if (c49871O1x.A01 != null) {
            String strA0t = AbstractC93744aC.A0t(ovf, c49871O1x.A03);
            C95214d3 c95214d3 = c49871O1x.A02;
            FbUserSession fbUserSession = c49871O1x.A00;
            C84793wt c84793wt = c49871O1x.A01;
            C24750yX.A0F(c84793wt);
            c95214d3.A09(fbUserSession, new C49374Nmy(ovf, 13), new C49376Nn0(c49871O1x, ovf, 1), c84793wt, strA0t, C1E5.A01);
        }
    }

    @Override // p000X.OXD
    public synchronized void A6q(OVF ovf) {
        C24750yX.A0G(ovf, 0);
        this.A03.put(ovf, C24750yX.A03(UUID.randomUUID()));
        A00(this, ovf);
    }

    @Override // p000X.OXD
    public synchronized void ANd(OVF ovf) {
        C24750yX.A0G(ovf, 0);
        Map map = this.A03;
        String strA0c = AnonymousClass001.A0c(ovf, map);
        if (strA0c != null) {
            this.A02.A0E(strA0c);
        }
        map.remove(ovf);
    }
}
