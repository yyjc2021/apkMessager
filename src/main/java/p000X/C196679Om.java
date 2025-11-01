package p000X;

import com.facebook.messaging.composer.mediaclips.avataraudiomessages.msys.data.AvatarAudioMessagePose;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Om, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C196679Om extends C4DG {
    public float A00 = 0.0f;
    public float A01;
    public float A02;
    public AvatarAudioMessagePose A03;
    public InterfaceC30098E8k A04;

    public C196679Om(AvatarAudioMessagePose avatarAudioMessagePose, InterfaceC30098E8k interfaceC30098E8k, float f, float f2) {
        this.A04 = interfaceC30098E8k;
        this.A01 = f;
        this.A02 = f2;
        this.A03 = avatarAudioMessagePose;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.C4DG
    public C2G1 A0A(C49352Fl c49352Fl) {
        C24750yX.A0G(c49352Fl, 0);
        Object objA00 = C2J4.A00(c49352Fl, C21688AXb.A00, new Object[0]);
        Object objA002 = C2J4.A00(c49352Fl, C21690AXd.A00, new Object[0]);
        Object objA003 = C2J4.A00(c49352Fl, C21689AXc.A00, new Object[0]);
        AnonymousClass663 anonymousClass663 = AnonymousClass663.A00;
        C49402Fq c49402Fq = new C49402Fq(new C2TK(C49382Fo.A00, DV1.A00, 3, false), new C29979E3u(22, objA00, objA003, this, objA002), c49352Fl.A02());
        C29Y c29y = C29X.A02;
        C2GD c2gd = C2GD.ABSOLUTE;
        Integer num = C0RG.A0Y;
        C29X c29xA00 = C61682qx.A00(C61682qx.A00(C61692qy.A01(null, num, c2gd, 1), num, 1, ((int) this.A01) | 9221401712017801216L), C0RG.A0j, 1, ((int) this.A00) | 9221401712017801216L);
        long j = ((int) this.A02) | 9221401712017801216L;
        Integer num2 = C0RG.A00;
        return new C2G1(C61692qy.A01(AbstractC165647oU.A0P(c29xA00, num2, 0, j), num2, C28u.CENTER, 1), anonymousClass663, c49402Fq);
    }
}
