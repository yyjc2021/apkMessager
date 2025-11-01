package p000X;

import com.facebook.common.smartgc.art.ArtSmartGc;
import com.facebook.common.smartgc.dalvik.DalvikSmartGc;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes11.dex */
public abstract class TKd {
    public static UAC A00;
    public static final AtomicBoolean A01;
    public static final AbstractC58886TeR[] A03 = new AbstractC58886TeR[8];
    public static final C71163Pb[] A02 = new C71163Pb[8];

    static {
        A00 = !DalvikSmartGc.CAN_RUN_ON_THIS_PLATFORM ? !ArtSmartGc.CAN_RUN_ON_THIS_PLATFORM ? C58885TeP.A00 : new ArtSmartGc() : new DalvikSmartGc();
        A01 = AbstractC93744aC.A10();
    }

    public static void A00(int i) {
        UAC uac = A00;
        if (uac != C58885TeP.A00) {
            if ((AbstractC17240jy.A00 ? A02[i] : A03[i]) == null || !A01.getAndSet(false)) {
                return;
            }
            uac.notAsBadTimeToDoGc();
        }
    }
}
