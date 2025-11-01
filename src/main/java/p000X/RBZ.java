package p000X;

import com.facebook.videolite.transcoder.base.composition.MediaEffect;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes10.dex */
public final class RBZ implements InterfaceC55728RnT {
    public final /* synthetic */ C54094Qom A00;

    public RBZ(C54094Qom c54094Qom) {
        this.A00 = c54094Qom;
    }

    @Override // p000X.InterfaceC55728RnT
    public final void CDx(C52606PqD c52606PqD, String str) {
        C24750yX.A0G(c52606PqD, 1);
        C54094Qom c54094Qom = this.A00;
        long j = C54094Qom.A0r;
        QRI qri = c54094Qom.A0U;
        String str2 = c52606PqD.A03;
        MediaEffect mediaEffect = c52606PqD.A02;
        C24750yX.A0H(str2, 1, mediaEffect);
        Iterator itA12 = AnonymousClass001.A12(qri.A0D);
        while (itA12.hasNext()) {
            ((C54578RBn) C18P.A0g(itA12)).Cob(mediaEffect, str2, str);
        }
        Map mapA12 = C18N.A12(str2, c54094Qom.A0a);
        if (mapA12 != null) {
            mapA12.remove(str);
        }
    }
}
