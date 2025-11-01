package p000X;

import com.facebook.orca.R;
import java.util.Map;

/* renamed from: X.HaL, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC36610HaL {
    public static C36651Hb0 A00(C118825ig c118825ig, C36611HaM c36611HaM, C36651Hb0 c36651Hb0, Map map) {
        C36704Hbr c36704Hbr = C36704Hbr.A00;
        L00 l00 = c118825ig == null ? null : (L00) c118825ig.A01.get(R.id._name_removed__res_0x7f0b024a);
        int andIncrement = AbstractC36715Hc3.A00.getAndIncrement();
        if (l00 != null) {
            l00.ASO(4, andIncrement);
            l00.ASH(4, andIncrement, "instance", andIncrement);
        }
        AbstractC40851qU.A01("Bloks Bind");
        C36651Hb0 c36651Hb0A00 = C36613HaO.A00(c118825ig, c36611HaM.A00.A07(map), c36651Hb0, c36611HaM.A02, c36704Hbr);
        HYM.A00.incrementAndGet();
        AbstractC40851qU.A00();
        if (l00 != null) {
            l00.ASM(4, andIncrement);
        }
        return c36651Hb0A00;
    }
}
