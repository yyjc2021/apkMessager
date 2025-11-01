package p000X;

import android.content.Context;
import android.text.Spannable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.magicwords.model.MagicWordRange;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.AKb */
/* loaded from: classes5.dex */
public final class C21375AKb implements InterfaceC22271Air {
    public final Context A00 = C18N.A0D();

    /* JADX WARN: Multi-variable type inference failed */
    public final void A00(Spannable spannable, FbUserSession fbUserSession, ThreadKey threadKey, String str, List list, boolean z) {
        C99n c99n;
        int length = spannable.length();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MagicWordRange magicWordRange = (MagicWordRange) it.next();
            int i = magicWordRange.A01;
            int iMin = Math.min(length, magicWordRange.A00 + i);
            if (i <= iMin) {
                if (z) {
                    Context context = this.A00;
                    C1931099d c1931099d = new C1931099d();
                    c1931099d.A01 = fbUserSession;
                    c1931099d.A02 = threadKey;
                    c1931099d.A00 = context;
                    c1931099d.A03 = str;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c99n = c1931099d;
                } else {
                    c99n = new C99n(1);
                }
                spannable.setSpan(c99n, i, iMin, 33);
            }
        }
    }
}
