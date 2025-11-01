package p000X;

import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.ValueMapFilterModel;
import com.facebook.videolite.transcoder.base.composition.MediaEffect;
import java.util.TreeMap;

/* renamed from: X.R5v, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54437R5v implements InterfaceC55909RsB {
    public static final void A00(C53912QiU c53912QiU, P6V p6v, String str, String str2) {
        C54356R2d c54356R2dA03;
        TreeMap treeMap;
        TreeMap treeMap2;
        R71 r71A04 = c53912QiU.A04(str2);
        if (r71A04 == null || (c54356R2dA03 = c53912QiU.A03(str2)) == null) {
            return;
        }
        boolean z = p6v != null && (!((treeMap2 = ((MediaEffect) p6v).A01) == null || treeMap2.isEmpty()) || p6v.A00 < 1.0f);
        ValueMapFilterModel valueMapFilterModel = r71A04.A05.A07;
        valueMapFilterModel.setEnabled(z);
        if (p6v != null && ((treeMap = ((MediaEffect) p6v).A01) == null || treeMap.isEmpty())) {
            AbstractC50863Ofy.A1L(valueMapFilterModel, "alpha_multiplier", p6v.A00);
        }
        c54356R2dA03.A00(p6v, str, new C22377Akd(r71A04, 33));
        c53912QiU.A05.A00();
    }

    @Override // p000X.InterfaceC55909RsB
    public void A5k(C53912QiU c53912QiU, MediaEffect mediaEffect, String str, String str2) {
        AbstractC93764aE.A13(c53912QiU, mediaEffect, str);
        C24750yX.A0G(str2, 3);
        if (mediaEffect instanceof P6V) {
            A00(c53912QiU, (P6V) mediaEffect, str, str2);
        }
    }

    @Override // p000X.InterfaceC55909RsB
    public void CoV(C53912QiU c53912QiU, MediaEffect mediaEffect, String str, String str2) {
        AbstractC93764aE.A0j(0, c53912QiU, str, str2);
        A00(c53912QiU, null, str, str2);
    }

    @Override // p000X.InterfaceC55909RsB
    public boolean DHz(C53912QiU c53912QiU) {
        return false;
    }

    @Override // p000X.InterfaceC55909RsB
    public boolean isEffectSupported(MediaEffect mediaEffect) {
        C24750yX.A0G(mediaEffect, 0);
        return mediaEffect instanceof P6V;
    }
}
