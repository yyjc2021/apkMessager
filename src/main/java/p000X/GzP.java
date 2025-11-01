package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes7.dex */
public abstract class GzP implements InterfaceC09450Kv {
    /* JADX WARN: Removed duplicated region for block: B:33:0x009e A[LOOP:3: B:31:0x0098->B:33:0x009e, LOOP_END] */
    @Override // p000X.InterfaceC09450Kv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void CO9(Context context, Intent intent, C0NL c0nl) {
        int i;
        Iterator it;
        int iA00 = C0D8.A00(1705130466);
        ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra("multiple_thread_keys");
        Set setEmptySet = parcelableArrayListExtra == null ? Collections.emptySet() : new C0SN(parcelableArrayListExtra);
        if (this instanceof C32222F6b) {
            C32222F6b c32222F6b = (C32222F6b) this;
            int i2 = c32222F6b.f1737$t;
            GAU gau = (GAU) c32222F6b.A00;
            FbUserSession fbUserSession = (FbUserSession) c32222F6b.A01;
            switch (i2) {
                case 0:
                    i = 4;
                    break;
                case 1:
                    i = 2;
                    break;
                default:
                    i = 1;
                    break;
            }
            C0SN c0snA00 = C34311GHp.A00(gau.A02, i);
            C0SN c0sn = new C0SN(0);
            Iterator it2 = c0snA00.iterator();
            while (it2.hasNext()) {
                it2.next();
            }
            Iterator it3 = c0sn.iterator();
            while (it3.hasNext()) {
                it3.next();
            }
            C36611i3 c36611i3 = (C36611i3) C1C7.A03(gau.A01, fbUserSession, 16671);
            C0SN c0sn2 = new C0SN(0);
            Iterator it4 = setEmptySet.iterator();
            while (it4.hasNext()) {
                ThreadSummary threadSummaryA05 = c36611i3.A05(ECF.A0m(it4));
                if (threadSummaryA05 != null) {
                    Set set = GAU.A03;
                    EnumC28011By enumC28011By = threadSummaryA05.A0c;
                    if (set.contains(enumC28011By)) {
                        c0sn2.add(enumC28011By);
                        if (c0sn2.size() == set.size()) {
                            it = c0sn2.iterator();
                            while (it.hasNext()) {
                                gau.A00((EnumC28011By) it.next(), i);
                            }
                        }
                    } else {
                        continue;
                    }
                }
            }
            it = c0sn2.iterator();
            while (it.hasNext()) {
            }
        } else {
            C32221F6a c32221F6a = (C32221F6a) this;
            ((GAU) c32221F6a.A00).A00(c32221F6a.f1736$t != 0 ? EnumC28011By.A0M : EnumC28011By.A0Q, 1);
        }
        C0D8.A01(1356164982, iA00);
    }
}
