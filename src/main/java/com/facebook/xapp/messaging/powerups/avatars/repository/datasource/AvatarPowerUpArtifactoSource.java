package com.facebook.xapp.messaging.powerups.avatars.repository.datasource;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.fbavatar.artifacto.AvatarArtifactRepository;
import p000X.AbstractC22357AkI;
import p000X.AbstractC29061Hl;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C18N;
import p000X.C1BN;
import p000X.C1CO;
import p000X.C22440Alf;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C29057DmO;
import p000X.C43307Kcp;
import p000X.DIH;
import p000X.DII;
import p000X.DIJ;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC17500kW;
import p000X.InterfaceC30036E5z;

/* loaded from: classes6.dex */
public final class AvatarPowerUpArtifactoSource {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final InterfaceC17500kW A04;

    public AvatarPowerUpArtifactoSource(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession, 82633);
        this.A01 = c273418wA02;
        this.A02 = C273318u.A00(82651);
        this.A03 = C273318u.A00(68572);
        AvatarArtifactRepository avatarArtifactRepositoryA0H = AbstractC22357AkI.A0H(c273418wA02);
        DIH dih = DIH.A00;
        String str = ((FbUserSessionImpl) fbUserSession).A00;
        C22440Alf c22440AlfA00 = AvatarArtifactRepository.A00(dih, avatarArtifactRepositoryA0H, null, C24750yX.A07(str));
        AvatarArtifactRepository avatarArtifactRepositoryA0H2 = AbstractC22357AkI.A0H(this.A01);
        C273418w.A0G(this.A03);
        C1BN.A0A();
        this.A04 = C29057DmO.A01(this, c22440AlfA00, AvatarArtifactRepository.A00(C18N.A1X(C1CO.A08(), 36320322221129966L) ? DII.A00 : DIJ.A00, avatarArtifactRepositoryA0H2, null, C24750yX.A07(str)), 20);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(InterfaceC09350Kg interfaceC09350Kg) {
        C43307Kcp c43307Kcp;
        AvatarPowerUpArtifactoSource avatarPowerUpArtifactoSource = this;
        if (C43307Kcp.A01(12, interfaceC09350Kg)) {
            c43307Kcp = (C43307Kcp) interfaceC09350Kg;
            int i = c43307Kcp.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43307Kcp.A00 = i - Integer.MIN_VALUE;
            } else {
                c43307Kcp = new C43307Kcp(this, interfaceC09350Kg, 12);
            }
        }
        Object obj = c43307Kcp.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c43307Kcp.A00;
        if (i2 == 0) {
            C0AX.A01(obj);
            c43307Kcp.A01 = this;
            c43307Kcp.A00 = 1;
            if (AbstractC22357AkI.A0H(this.A01).A03(DIH.A00, ((FbUserSessionImpl) this.A00).A00, null, c43307Kcp, new String[0]) == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                return C0Es.A00;
            }
            avatarPowerUpArtifactoSource = (AvatarPowerUpArtifactoSource) c43307Kcp.A01;
            C0AX.A01(obj);
        }
        AvatarArtifactRepository avatarArtifactRepositoryA0H = AbstractC22357AkI.A0H(avatarPowerUpArtifactoSource.A01);
        C273418w.A0G(avatarPowerUpArtifactoSource.A03);
        C1BN.A0A();
        InterfaceC30036E5z interfaceC30036E5z = C18N.A1X(C1CO.A08(), 36320322221129966L) ? DII.A00 : DIJ.A00;
        c43307Kcp.A01 = null;
        c43307Kcp.A00 = 2;
        if (avatarArtifactRepositoryA0H.A03(interfaceC30036E5z, ((FbUserSessionImpl) avatarPowerUpArtifactoSource.A00).A00, null, c43307Kcp, new String[0]) == c0ay) {
            return c0ay;
        }
        return C0Es.A00;
    }
}
