package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.composer.mediaclips.avataraudiomessages.msys.data.AvatarAudioMessagePose;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import java.util.AbstractList;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Jq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C195439Jq extends C1H4 {
    public int A00;
    public FbUserSession A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        AbstractList abstractList;
        C24750yX.A0G(c479229a, 0);
        C273418w c273418w = (C273418w) C2J4.A00(c479229a, C21691AXe.A00, new Object[0]);
        C2JG c2jgA00 = C2JB.A00(c479229a, new C22475AmF(c273418w, 5));
        C2JG c2jgA002 = C2JB.A00(c479229a, new C22475AmF(c2jgA00, 7));
        C2JG c2jgA003 = C2JB.A00(c479229a, new C22475AmF(c273418w, 6));
        C2JI.A00(c479229a, new C22368AkU(29, c273418w, c2jgA003, c2jgA002, c2jgA00), new Object[]{new Object()});
        C41681s6 c41681s6 = c479229a.A06;
        C41731sB c41731sB = c41681s6.A0E;
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.SPACE_EVENLY;
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(AbstractC165637oT.A0K(null, AbstractC165607oQ.A0s(C0RG.A06, 0, c41731sB.A05(C01882._name_removed__res_0x7f190014) | 9221401712017801216L), 0, c41731sB.A05(C01882._name_removed__res_0x7f19000b) | 9221401712017801216L), C0RG.A0C, 0, AbstractC165617oR.A07(c41731sB.A05(C01882._name_removed__res_0x7f19000f)));
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        if (AbstractC165627oS.A1Y(c2jgA002) && (abstractList = (AbstractList) c2jgA003.A00()) != null) {
            int size = abstractList.size();
            for (int i = 0; i < size; i++) {
                Object obj = abstractList.get(i);
                C24750yX.A0C(obj);
                AvatarAudioMessagePose avatarAudioMessagePose = (AvatarAudioMessagePose) obj;
                FbUserSession fbUserSession = this.A01;
                C41681s6 c41681s62 = c2h4A0V.A00;
                Object objA0D = C273418w.A0D(c273418w);
                boolean zAreEqual = C24750yX.areEqual(c2jgA00.A00(), avatarAudioMessagePose);
                String strA08 = C24750yX.areEqual(avatarAudioMessagePose, AvatarAudioMessagePose.A0D) ? AbstractC480029j.A08(c2h4A0V, 2132017714) : avatarAudioMessagePose.A01;
                MigColorScheme migColorSchemeA00 = AbstractC78693lA.A00(c41681s62);
                float fA00 = C5CC.A00(C0RG.A01);
                int i2 = avatarAudioMessagePose.A00;
                EnumC34131dQ enumC34131dQ = i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? EnumC34131dQ.A2K : EnumC34131dQ.A7P : EnumC34131dQ.A3T : EnumC34131dQ.A2p : EnumC34131dQ.A21;
                int i3 = this.A00;
                if (i2 != 1) {
                    i3 = i2 != 2 ? i2 != 3 ? i2 != 4 ? -16777216 : AvatarAudioMessagePose.A0B : AvatarAudioMessagePose.A0C : AvatarAudioMessagePose.A0A;
                }
                C49332Fj c49332FjA0b = AbstractC165607oQ.A0b(new C29969E3k(46, objA0D, avatarAudioMessagePose));
                C24750yX.A0H(fbUserSession, 1, migColorSchemeA00);
                C24750yX.A0G(strA08, 8);
                C9MF c9mf = new C9MF();
                c9mf.A02 = fbUserSession;
                c9mf.A06 = migColorSchemeA00;
                c9mf.A00 = fA00;
                c9mf.A03 = enumC34131dQ;
                c9mf.A01 = i3;
                c9mf.A08 = zAreEqual;
                c9mf.A05 = c49332FjA0b;
                c9mf.A07 = strA08;
                c9mf.A04 = AbstractC165607oQ.A0M();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c2h4A0V.A00(c9mf);
            }
        }
        return C2H5.A0o(c41681s6, c2h4A0V, c29xA00, enumC49622Gn);
    }
}
