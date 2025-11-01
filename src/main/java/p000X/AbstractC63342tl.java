package p000X;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.GoogleApiAvailability;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.2tl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC63342tl extends C4LL implements InterfaceC880048b, InterfaceC90314Ji {
    public final C34951f2 A00;
    public final Set A01;

    /* JADX WARN: Illegal instructions before constructor call */
    public AbstractC63342tl(Context context, Looper looper, C44r c44r, C4F5 c4f5, C34951f2 c34951f2, int i) {
        C33661cQ c33661cQA00 = C33661cQ.A00(context);
        GoogleApiAvailability googleApiAvailability = GoogleApiAvailability.A00;
        if (c44r == null) {
            C1ZW.A02(c44r);
        } else {
            if (c4f5 != null) {
                super(context, looper, googleApiAvailability, new C35031fD(c44r), new C35041fE(c4f5), c33661cQA00, c34951f2.A02, i);
                this.A00 = c34951f2;
                Set set = c34951f2.A05;
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    if (!set.contains(it.next())) {
                        throw AnonymousClass001.A0P("Expanding scopes is not permitted, use implied scopes instead");
                    }
                }
                this.A01 = set;
                return;
            }
            C1ZW.A02(c4f5);
        }
        throw C0RU.createAndThrow();
    }
}
