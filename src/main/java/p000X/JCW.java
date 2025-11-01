package p000X;

import android.content.Context;
import com.facebook.dsp.core.ColorData;
import java.util.Iterator;

/* loaded from: classes8.dex */
public abstract class JCW {
    public static final int A00(EnumC41571rt enumC41571rt, C41681s6 c41681s6) {
        C24750yX.A0I(c41681s6, enumC41571rt);
        Context context = c41681s6.A0C;
        if (context == null) {
            throw AnonymousClass001.A0O();
        }
        C41922Jrn c41922JrnA02 = C41966Jsb.A02(c41681s6);
        boolean zA00 = JCU.A00(context, C41611rx.A00);
        Iterator it = c41922JrnA02.A01.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            ColorData colorDataAGr = AbstractC36438HSt.A0c(it).AGr(enumC41571rt);
            if (colorDataAGr != null) {
                Integer numValueOf = Integer.valueOf(zA00 ? colorDataAGr.A00 : colorDataAGr.A01);
                if (numValueOf != null) {
                    return numValueOf.intValue();
                }
            }
        }
        return AbstractC22353AkE.A03(context, enumC41571rt);
    }
}
