package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.fbavatar.artifacto.AvatarArtifactRepository;
import com.facebook.fbavatar.config.AvatarConfigRepository;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.Aop, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22627Aop {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final CopyOnWriteArraySet A05;
    public final AtomicBoolean A06;
    public final AtomicBoolean A07;
    public final AtomicReference A08;
    public final InterfaceC17500kW A09;
    public final boolean A0A;
    public final boolean A0B;

    public C22627Aop(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A03 = AbstractC29061Hl.A00(C18N.A0D(), fbUserSession, 67685);
        this.A08 = new AtomicReference(null);
        this.A02 = AbstractC29061Hl.A02(fbUserSession, 82633);
        this.A04 = AbstractC29061Hl.A00(C18N.A0D(), fbUserSession, 100760);
        this.A01 = C273318u.A00(82541);
        this.A07 = new AtomicBoolean(false);
        this.A05 = new CopyOnWriteArraySet();
        boolean zA1X = C18N.A1X(C1CO.A08(), 36319080973941663L);
        this.A0B = zA1X;
        this.A0A = C18N.A1V(C1DO.A0A, C1CO.A08(), 36319080973745052L);
        this.A06 = new AtomicBoolean(false);
        this.A09 = C22372AkY.A08(((AvatarConfigRepository) C273418w.A0D(this.A03)).A04, C22440Alf.A00(this, AvatarArtifactRepository.A00(C22626Aoo.A00, AbstractC22357AkI.A0H(this.A02), null, C24750yX.A07(((FbUserSessionImpl) fbUserSession).A00)), 4), 1);
        if (zA1X) {
            return;
        }
        C22672ApY.A03(this, AbstractC93754aD.A10(), 1);
    }
}
