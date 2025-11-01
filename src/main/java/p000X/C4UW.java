package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.HashSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.4UW, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4UW {
    public FbUserSession A00;
    public final HashSet A01 = AnonymousClass001.A0x();

    public C4UW() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public final synchronized void A00(String str) {
        this.A01.remove(str);
    }
}
