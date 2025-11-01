package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;

/* renamed from: X.1Xj */
/* loaded from: classes2.dex */
public final class C31961Xj {
    public static final C28061Ce A08;
    public static final C28061Ce A09;
    public static final C28061Ce A0A;
    public static final C28061Ce A0B;
    public static final C28061Ce A0C;
    public static final C28061Ce A0D;
    public final C28061Ce A00;
    public final C28061Ce A01;
    public final C28061Ce A02;
    public final C28061Ce A03;
    public final C28061Ce A04;
    public final C28061Ce A05;
    public final InterfaceC90234Iy A06;
    public final C1Ae A07;

    static {
        C28061Ce c28061Ce = AbstractC28041Cc.A0C;
        A0B = c28061Ce.A06("is_presence_enabled");
        A0A = c28061Ce.A06("is_presence_enabled_migrated");
        A0C = c28061Ce.A06("presence_paused_expiration_ms");
        A0D = c28061Ce.A06("time_ms_confirmation_dialog_can_show");
        A09 = c28061Ce.A06("last_time_presence_changed_ms");
        A08 = c28061Ce.A06("epd_default_presence_has_been_set");
    }

    public C31961Xj(C1Ae c1Ae) {
        this.A07 = c1Ae;
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(null, c1Ae.A00.A00, 65552);
        this.A06 = interfaceC90234Iy;
        FbUserSession fbUserSession = C19p.A07;
        String str = ((FbUserSessionImpl) C1BN.A06(interfaceC90234Iy)).A00;
        C28081Cg c28081Cg = C28061Ce.A01;
        this.A03 = c28081Cg.A03(A0B, str);
        this.A02 = c28081Cg.A03(A0A, str);
        this.A04 = c28081Cg.A03(A0C, str);
        this.A05 = c28081Cg.A03(A0D, str);
        this.A01 = c28081Cg.A03(A09, str);
        this.A00 = c28081Cg.A03(A08, str);
    }
}
