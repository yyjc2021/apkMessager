package p000X;

import com.facebook.p116ui.emoji.model.Emoji;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.Cfk, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26561Cfk {
    public static final int A00(String str) {
        C24750yX.A0G(str, 0);
        List listAlg = AbstractC165627oS.A0x().Alg(str);
        Iterator it = listAlg.iterator();
        int iA06 = 0;
        while (it.hasNext()) {
            iA06 += AbstractC22358AkJ.A06(((Emoji) it.next()).A00());
        }
        return (str.length() - iA06) + listAlg.size();
    }
}
