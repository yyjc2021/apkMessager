package p000X;

import android.os.Handler;
import java.util.List;

/* renamed from: X.JlW, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41672JlW {
    public static final String[] A03 = new String[0];
    public static final Object[] A02 = new Object[0];
    public String[] A01 = A03;
    public Object[] A00 = A02;

    public L02 A00(L02 l02, C118825ig c118825ig, Object obj, List list) {
        if (list.size() != this.A01.length) {
            this.A01 = new String[list.size()];
            this.A00 = new Object[list.size()];
        }
        for (int i = 0; i < this.A00.length; i++) {
            L02 l02A15 = AbstractC36435HSq.A15(list, i);
            boolean zA1P = AnonymousClass001.A1P(l02A15.BGX(), 50750);
            String strA05 = zA1P ? null : L02.A05(l02A15);
            String str = this.A01[i];
            Handler handler = C42033JuD.A00;
            if (!AbstractC57752iI.A00(strA05, str)) {
                this.A01[i] = strA05;
                this.A00[i] = zA1P ? null : AbstractC41819JoC.A00(c118825ig, strA05);
            }
            if (AbstractC41819JoC.A02(obj, this.A00[i])) {
                return L02.A02(l02A15);
            }
        }
        return l02;
    }
}
