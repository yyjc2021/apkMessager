package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes9.dex */
public final class N1Y {
    public final /* synthetic */ O50 A00;

    public N1Y(O50 o50) {
        this.A00 = o50;
    }

    public void A00() {
        O50 o50 = this.A00;
        FbUserSession fbUserSession = o50.A02;
        Context context = o50.A00;
        C24750yX.A0G(fbUserSession, 0);
        AbstractC48732NOf.A02(context, AbstractC48732NOf.A00);
    }

    public void A01() {
        O50 o50 = this.A00;
        C4GG it = o50.A06.A07.A05.iterator();
        while (it.hasNext()) {
            if (!((N3y) it.next()).A0C()) {
                return;
            }
        }
        o50.A04.setVisibility(0);
        C46373Lyq c46373Lyq = o50.A07;
        List list = c46373Lyq.A04;
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            c46373Lyq.removeView((View) it2.next());
        }
        list.clear();
    }
}
