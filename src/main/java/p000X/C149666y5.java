package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.6y5 */
/* loaded from: classes4.dex */
public final class C149666y5 {
    public FbUserSession A00;
    public InterfaceC30107E8t A01;
    public C142496lY A02;
    public C159407da A03;
    public C142506lZ A04;

    public boolean A00() {
        C142506lZ c142506lZ;
        C52052Sj eventTrigger;
        if (this.A00 != null && C18N.A1X(C1CO.A03(), 72342152802017619L) && (c142506lZ = this.A04) != null && (!c142506lZ.A03().isEmpty())) {
            C142496lY c142496lY = this.A02;
            if (c142496lY != null && (eventTrigger = C1GB.getEventTrigger(c142496lY.A00, 1096807743, c142496lY.A01)) != null) {
                eventTrigger.A00(new C7VX(), C18N.A1Z());
            }
            return true;
        }
        InterfaceC30107E8t interfaceC30107E8t = this.A01;
        if (interfaceC30107E8t != null && interfaceC30107E8t.BSD()) {
            return true;
        }
        C159407da c159407da = this.A03;
        return c159407da != null && c159407da.AGj();
    }
}
