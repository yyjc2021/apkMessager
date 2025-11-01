package p000X;

import com.facebook.videolite.transcoder.base.composition.MediaEffect;
import java.util.TreeMap;

/* renamed from: X.R5n, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54431R5n implements InterfaceC55909RsB {
    @Override // p000X.InterfaceC55909RsB
    public void A5k(C53912QiU c53912QiU, MediaEffect mediaEffect, String str, String str2) {
        C54356R2d c54356R2dA03;
        float f;
        boolean z;
        int i;
        float f2;
        R71 r71;
        float f3;
        float f4;
        AbstractC93764aE.A13(c53912QiU, mediaEffect, str);
        C24750yX.A0G(str2, 3);
        if (mediaEffect instanceof P6X) {
            P6X p6x = (P6X) mediaEffect;
            R71 r71A04 = c53912QiU.A04(str2);
            if (r71A04 == null || (c54356R2dA03 = c53912QiU.A03(str2)) == null) {
                return;
            }
            if (p6x != null) {
                TreeMap treeMap = ((MediaEffect) p6x).A01;
                if (treeMap == null || treeMap.isEmpty()) {
                    float f5 = p6x.A03;
                    float f6 = p6x.A02;
                    float f7 = p6x.A01;
                    float f8 = p6x.A04;
                    boolean z2 = p6x.A06;
                    f = p6x.A00;
                    z = false;
                    r71A04.A01(f5, f6, f7, f8, 1, z2, false);
                    i = 5;
                    f2 = 0.0f;
                    r71 = r71A04;
                    f3 = 0.0f;
                    f4 = 0.0f;
                } else {
                    boolean z3 = p6x.A06;
                    f = p6x.A00;
                    z = false;
                    r71A04.A01(1.0f, 0.0f, 0.0f, 0.0f, 1, z3, false);
                    i = 5;
                    r71 = r71A04;
                    f2 = 0.0f;
                    f3 = 0.0f;
                    f4 = 0.0f;
                }
                r71.A01(f, f2, f3, f4, i, z, z);
            }
            c54356R2dA03.A00(p6x, str, new C22377Akd(r71A04, 36));
            r71A04.A04 = p6x != null ? AbstractC165627oS.A1V(p6x.A07 ? 1 : 0) : false;
            c53912QiU.A05.A00();
        }
    }

    @Override // p000X.InterfaceC55909RsB
    public void CoV(C53912QiU c53912QiU, MediaEffect mediaEffect, String str, String str2) {
        C54356R2d c54356R2dA03;
        AbstractC93764aE.A0j(0, c53912QiU, str, str2);
        R71 r71A04 = c53912QiU.A04(str2);
        if (r71A04 == null || (c54356R2dA03 = c53912QiU.A03(str2)) == null) {
            return;
        }
        new C22377Akd(r71A04, 36);
        c54356R2dA03.A01(str);
        r71A04.A04 = false;
        c53912QiU.A05.A00();
    }

    @Override // p000X.InterfaceC55909RsB
    public boolean DHz(C53912QiU c53912QiU) {
        return false;
    }

    @Override // p000X.InterfaceC55909RsB
    public boolean isEffectSupported(MediaEffect mediaEffect) {
        C24750yX.A0G(mediaEffect, 0);
        return mediaEffect instanceof P6X;
    }
}
