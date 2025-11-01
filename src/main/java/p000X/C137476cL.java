package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.Iterator;

/* renamed from: X.6cL */
/* loaded from: classes4.dex */
public final class C137476cL {
    public final /* synthetic */ C137456cJ A00;

    public C137476cL(C137456cJ c137456cJ) {
        this.A00 = c137456cJ;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A00() {
        boolean z;
        C137456cJ c137456cJ = this.A00;
        Iterator itA0u = C18O.A0u(c137456cJ.A0C);
        while (itA0u.hasNext()) {
            C137516cP c137516cP = (C137516cP) itA0u.next();
            long j = c137456cJ.A00;
            if (j != -2) {
                z = true;
                if (j == -3) {
                    z = false;
                }
            }
            c137516cP.A00(z);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A01(C137466cK c137466cK) {
        boolean z;
        C137456cJ c137456cJ = this.A00;
        c137456cJ.A01 = c137466cK;
        ThreadKey threadKey = c137466cK.A01;
        if (threadKey == null || !c137456cJ.A03(threadKey)) {
            return;
        }
        for (C137516cP c137516cP : c137456cJ.A0C.values()) {
            long j = c137456cJ.A00;
            if (j != -2) {
                z = true;
                if (j == -3) {
                    z = false;
                }
            }
            c137516cP.A00(z);
        }
    }
}
