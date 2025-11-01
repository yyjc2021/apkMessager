package p000X;

import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import java.util.List;

/* loaded from: classes8.dex */
public final class IZE extends AbstractC41979JtA {
    public int A00;
    public FbUserSession A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C40641JMj A06;
    public List A07;
    public boolean A08;

    public static void A00(IZE ize) {
        List list;
        if (ize.A04() == null || (list = ize.A07) == null) {
            return;
        }
        String str = ((J60) list.get(ize.A00)).A06;
        ((TextView) ize.A04()).setText(str);
        ize.A04().setContentDescription(str);
    }
}
