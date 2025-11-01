package p000X;

import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.1cw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C33881cw {
    public final /* synthetic */ C33861cu A00;

    public C33881cw(C33861cu c33861cu) {
        this.A00 = c33861cu;
    }

    public final void A00() {
        String str;
        Object next;
        C0A7 c0a7;
        C33861cu c33861cu = this.A00;
        List list = c33861cu.A02;
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                str = "fbUserSession";
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                AnonymousClass475 anonymousClass475 = (AnonymousClass475) next;
                FbUserSession fbUserSession = c33861cu.A00;
                if (fbUserSession == null) {
                    break;
                } else if (anonymousClass475.D8n(fbUserSession)) {
                    break;
                }
            }
            AnonymousClass475 anonymousClass4752 = (AnonymousClass475) next;
            if (anonymousClass4752 == null) {
                c33861cu.A01 = null;
                Fragment fragmentA0X = (c33861cu.mHost != null ? c33861cu.mChildFragmentManager : c33861cu.getChildFragmentManager()).A0X(R.id._name_removed__res_0x7f0b153f);
                if (fragmentA0X == null) {
                    return;
                }
                c0a7 = new C0A7(c33861cu.getChildFragmentManager());
                c0a7.A0L(fragmentA0X);
            } else {
                if (anonymousClass4752.equals(c33861cu.A01)) {
                    return;
                }
                c33861cu.A01 = anonymousClass4752;
                if (c33861cu.A00 != null) {
                    C62082rd c62082rdALw = anonymousClass4752.ALw();
                    c0a7 = new C0A7(c33861cu.mHost != null ? c33861cu.mChildFragmentManager : c33861cu.getChildFragmentManager());
                    c0a7.A0P(c62082rdALw, R.id._name_removed__res_0x7f0b153f);
                }
            }
            c0a7.A06();
            return;
        }
        str = "statusBarFragmentControllers";
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
