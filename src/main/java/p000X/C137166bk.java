package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.google.common.base.Preconditions;

/* renamed from: X.6bk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final /* synthetic */ class C137166bk {
    public final /* synthetic */ C136646ar A00;

    public /* synthetic */ C137166bk(C136646ar c136646ar) {
        this.A00 = c136646ar;
    }

    public final void A00() {
        ThreadKey threadKey;
        boolean zAc4;
        C136646ar c136646ar = this.A00;
        C180208df c180208df = c136646ar.A0I;
        if (c180208df == null || (threadKey = c180208df.A01) == null) {
            return;
        }
        if (C136646ar.A03(c136646ar) == null || !C136646ar.A03(c136646ar).A0D() || C136646ar.A03(c136646ar).A17 == null) {
            zAc4 = false;
        } else {
            FbUserSession fbUserSession = c136646ar.A00;
            if (fbUserSession == null) {
                Preconditions.checkNotNull(fbUserSession);
                throw C0RU.createAndThrow();
            }
            zAc4 = ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72340533598754207L);
        }
        C136646ar.A0O(c136646ar, threadKey, true, zAc4);
    }
}
