package p000X;

import com.facebook.videolite.transcoder.base.composition.MediaEffect;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.RBc, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54567RBc implements InterfaceC55729RnU {
    public final /* synthetic */ C54094Qom A00;

    public C54567RBc(C54094Qom c54094Qom) {
        this.A00 = c54094Qom;
    }

    @Override // p000X.InterfaceC55729RnU
    public final void CDy(C52606PqD c52606PqD, String str) {
        C24750yX.A0G(c52606PqD, 1);
        C54094Qom c54094Qom = this.A00;
        long j = C54094Qom.A0r;
        QRI qri = c54094Qom.A0U;
        String str2 = c52606PqD.A03;
        MediaEffect mediaEffect = c52606PqD.A02;
        int i = c52606PqD.A00;
        C24750yX.A0H(str2, 1, mediaEffect);
        Iterator itA12 = AnonymousClass001.A12(qri.A0D);
        while (itA12.hasNext()) {
            ((C54578RBn) C18P.A0g(itA12)).A5n(mediaEffect, str2, str, i);
        }
        Map map = c54094Qom.A0a;
        Object objA10 = map.get(str2);
        if (objA10 == null) {
            objA10 = C18N.A10();
            map.put(str2, objA10);
        }
        ((Map) objA10).put(str, c52606PqD);
    }
}
