package p000X;

import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.ValueMapFilterModel;
import com.facebook.videolite.transcoder.base.composition.MediaEffect;

/* renamed from: X.R5m, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54430R5m implements InterfaceC55909RsB {
    /* JADX WARN: Removed duplicated region for block: B:23:0x005e  */
    @Override // p000X.InterfaceC55909RsB
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A5k(C53912QiU c53912QiU, MediaEffect mediaEffect, String str, String str2) {
        InterfaceC55804Rpy interfaceC55804RpyA01;
        C54356R2d c54356R2dA03;
        boolean zCog;
        AbstractC93764aE.A13(c53912QiU, mediaEffect, str);
        C24750yX.A0G(str2, 3);
        if (mediaEffect instanceof P6Q) {
            P6Q p6q = (P6Q) mediaEffect;
            if (str2.equals("-1")) {
                interfaceC55804RpyA01 = C53912QiU.A01(c53912QiU, 1);
            } else {
                C52869Pup c52869PupA00 = C53912QiU.A00(c53912QiU, str2);
                interfaceC55804RpyA01 = c52869PupA00 != null ? c52869PupA00.A03 : null;
            }
            InterfaceC55804Rpy interfaceC55804Rpy = interfaceC55804RpyA01;
            if (interfaceC55804Rpy == null || (c54356R2dA03 = c53912QiU.A03(str2)) == null) {
                return;
            }
            c54356R2dA03.A01(str);
            if (p6q != null) {
                ValueMapFilterModel valueMapFilterModel = p6q.A00;
                if (C24750yX.areEqual(valueMapFilterModel.getFilterName(), "normal")) {
                    zCog = interfaceC55804Rpy.Cog(str);
                } else {
                    c54356R2dA03.A00(p6q, str, new C22377Akd(valueMapFilterModel, 35));
                    Integer num = p6q.A02.intValue() != 0 ? C0RG.A0N : C0RG.A01;
                    C24750yX.A0G(num, 3);
                    zCog = interfaceC55804Rpy.Cz3(valueMapFilterModel, num, str);
                }
            }
            if (zCog) {
                c53912QiU.A05.A00();
            }
        }
    }

    @Override // p000X.InterfaceC55909RsB
    public void CoV(C53912QiU c53912QiU, MediaEffect mediaEffect, String str, String str2) {
        InterfaceC55804Rpy interfaceC55804RpyA01;
        C54356R2d c54356R2dA03;
        AbstractC93764aE.A0j(0, c53912QiU, str, str2);
        if (str2.equals("-1")) {
            interfaceC55804RpyA01 = C53912QiU.A01(c53912QiU, 1);
        } else {
            C52869Pup c52869PupA00 = C53912QiU.A00(c53912QiU, str2);
            interfaceC55804RpyA01 = c52869PupA00 != null ? c52869PupA00.A03 : null;
        }
        InterfaceC55804Rpy interfaceC55804Rpy = interfaceC55804RpyA01;
        if (interfaceC55804Rpy == null || (c54356R2dA03 = c53912QiU.A03(str2)) == null) {
            return;
        }
        c54356R2dA03.A01(str);
        if (interfaceC55804Rpy.Cog(str)) {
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
        return mediaEffect instanceof P6Q;
    }
}
