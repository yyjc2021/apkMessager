package p000X;

import android.util.SparseArray;
import com.facebook.videolite.transcoder.base.composition.MediaEffect;
import java.util.TreeMap;

/* renamed from: X.R5w, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54438R5w implements InterfaceC55909RsB {
    public static final void A00(C53912QiU c53912QiU, P6R p6r, String str, String str2) {
        C54356R2d c54356R2dA03;
        QX4 qx4;
        boolean z = false;
        R71 r71A04 = c53912QiU.A04(str2);
        if (r71A04 == null || (c54356R2dA03 = c53912QiU.A03(str2)) == null) {
            return;
        }
        if (p6r != null) {
            TreeMap treeMap = ((MediaEffect) p6r).A01;
            if (treeMap == null || treeMap.isEmpty()) {
                r71A04.A02(1, 1.0f / p6r.A04, -p6r.A03, -p6r.A01, -p6r.A02);
            } else {
                QX4 qx42 = r71A04.A02;
                SparseArray sparseArray = qx42.A02;
                if (sparseArray.get(1) != null) {
                    sparseArray.remove(1);
                    QX4.A00(qx42);
                }
            }
            float f = p6r.A00;
            qx4 = r71A04.A02;
            qx4.A00 = f;
            z = p6r.A05;
        } else {
            qx4 = r71A04.A02;
            SparseArray sparseArray2 = qx4.A02;
            if (sparseArray2.get(1) != null) {
                sparseArray2.remove(1);
                QX4.A00(qx4);
            }
            qx4.A00 = 0.0f;
        }
        qx4.A01 = z;
        c54356R2dA03.A00(p6r, str, new C22377Akd(r71A04, 34));
        c53912QiU.A05.A00();
    }

    @Override // p000X.InterfaceC55909RsB
    public void A5k(C53912QiU c53912QiU, MediaEffect mediaEffect, String str, String str2) {
        AbstractC93764aE.A13(c53912QiU, mediaEffect, str);
        C24750yX.A0G(str2, 3);
        if (mediaEffect instanceof P6R) {
            A00(c53912QiU, (P6R) mediaEffect, str, str2);
        }
    }

    @Override // p000X.InterfaceC55909RsB
    public void CoV(C53912QiU c53912QiU, MediaEffect mediaEffect, String str, String str2) {
        AbstractC93764aE.A13(c53912QiU, mediaEffect, str);
        C24750yX.A0G(str2, 3);
        if (mediaEffect instanceof P6R) {
            A00(c53912QiU, null, str, str2);
        }
    }

    @Override // p000X.InterfaceC55909RsB
    public boolean DHz(C53912QiU c53912QiU) {
        return false;
    }

    @Override // p000X.InterfaceC55909RsB
    public boolean isEffectSupported(MediaEffect mediaEffect) {
        C24750yX.A0G(mediaEffect, 0);
        return mediaEffect instanceof P6R;
    }
}
