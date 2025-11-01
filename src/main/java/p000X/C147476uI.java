package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.base.Preconditions;

/* renamed from: X.6uI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C147476uI {
    public FbUserSession A01;
    public AnonymousClass799 A05;
    public InterfaceC146526si A0C;
    public InterfaceC146526si A0D;
    public InterfaceC146526si A0E;
    public InterfaceC146526si A0G;
    public EC8 A0H;
    public EC8 A0I;
    public AbstractC22426AlQ A0A = null;
    public C146616sr A08 = null;
    public C146646su A04 = null;
    public InterfaceC30135E9v A06 = null;
    public C147696uf A0K = null;
    public AbstractC22426AlQ A0B = null;
    public InterfaceC163137jx A0J = AbstractC147486uJ.A03;
    public boolean A0M = false;
    public String A0L = null;
    public C113775Vj A03 = null;
    public InterfaceC163037jn A07 = AbstractC147486uJ.A00;
    public boolean A0N = false;
    public boolean A0O = false;
    public InterfaceC163957lL A09 = AbstractC147486uJ.A01;
    public ThreadKey A02 = null;
    public int A00 = 15;
    public InterfaceC146526si A0F = AbstractC147486uJ.A02;
    public boolean A0P = false;

    public final C147476uI A00(AnonymousClass799 anonymousClass799) {
        this.A05 = anonymousClass799;
        return this;
    }

    public final void A01(FbUserSession fbUserSession) {
        if (fbUserSession != null) {
            this.A01 = fbUserSession;
        } else {
            Preconditions.checkNotNull(fbUserSession);
            throw C0RU.createAndThrow();
        }
    }

    public final void A02(InterfaceC146526si interfaceC146526si) {
        this.A0G = interfaceC146526si;
    }
}
