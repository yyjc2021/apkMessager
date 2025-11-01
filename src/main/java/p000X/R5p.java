package p000X;

import com.facebook.videolite.transcoder.base.composition.MediaEffect;

/* loaded from: classes10.dex */
public final class R5p implements InterfaceC55909RsB {
    @Override // p000X.InterfaceC55909RsB
    public void A5k(C53912QiU c53912QiU, MediaEffect mediaEffect, String str, String str2) {
        boolean zA0V = C24750yX.A0V(c53912QiU, mediaEffect);
        if (mediaEffect instanceof P6J) {
            P6J p6j = (P6J) mediaEffect;
            String str3 = p6j.A01;
            String str4 = p6j.A00;
            AbstractC93754aD.A1N(str4, str3, zA0V ? 1 : 0);
            c53912QiU.A08.put(str4, str3);
            C52869Pup c52869PupA00 = C53912QiU.A00(c53912QiU, str4);
            if (c52869PupA00 != null) {
                C52869Pup c52869PupA002 = C53912QiU.A00(c53912QiU, str4);
                if (c52869PupA002 != null) {
                    R70 r70A01 = C53912QiU.A01(c53912QiU, c52869PupA002.A00);
                    int i = c52869PupA002.A01;
                    r70A01.A02.remove(i);
                    r70A01.A05.A04(AbstractC10760Rg.A0V("element_", i));
                }
                R71 r71A04 = c53912QiU.A04(str3);
                if (r71A04 != null) {
                    r71A04.A03(c52869PupA00.A03, c52869PupA00.A01);
                }
            }
            c53912QiU.A05.A00();
        }
    }

    @Override // p000X.InterfaceC55909RsB
    public void CoV(C53912QiU c53912QiU, MediaEffect mediaEffect, String str, String str2) {
        boolean zA0V = C24750yX.A0V(c53912QiU, mediaEffect);
        if (mediaEffect instanceof P6J) {
            P6J p6j = (P6J) mediaEffect;
            String str3 = p6j.A01;
            String str4 = p6j.A00;
            AbstractC93754aD.A1N(str4, str3, zA0V ? 1 : 0);
            c53912QiU.A08.remove(str4);
            C52869Pup c52869PupA00 = C53912QiU.A00(c53912QiU, str4);
            if (c52869PupA00 != null) {
                C52869Pup c52869PupA002 = C53912QiU.A00(c53912QiU, str4);
                if (c52869PupA002 != null) {
                    C53912QiU.A02(c52869PupA002, c53912QiU);
                }
                R71 r71A04 = c53912QiU.A04(str3);
                if (r71A04 != null) {
                    r71A04.A03(null, c52869PupA00.A01);
                }
            }
            c53912QiU.A05.A00();
        }
    }

    @Override // p000X.InterfaceC55909RsB
    public boolean DHz(C53912QiU c53912QiU) {
        return false;
    }

    @Override // p000X.InterfaceC55909RsB
    public boolean isEffectSupported(MediaEffect mediaEffect) {
        C24750yX.A0G(mediaEffect, 0);
        return mediaEffect instanceof P6J;
    }
}
