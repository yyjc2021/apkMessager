package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.7ar, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C157927ar {
    public static final C157927ar A00 = new C157927ar();

    public final boolean A00(FbUserSession fbUserSession, ThreadKey threadKey, Integer num) {
        AbstractC93764aE.A13(fbUserSession, num, threadKey);
        if (AbstractC148016vC.A01(fbUserSession, threadKey)) {
            return num == C0RG.A00 || (C18N.A1X(C1CO.A03(), 72340525009999257L) ^ true);
        }
        return false;
    }
}
