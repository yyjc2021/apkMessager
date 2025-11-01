package p000X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableSet;

/* renamed from: X.6ut, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C147836ut {
    public final C147846uu A00;

    public C147836ut(Context context, Fragment fragment, FbUserSession fbUserSession, ThreadKey threadKey, C113775Vj c113775Vj, C113775Vj c113775Vj2, ImmutableSet immutableSet, String str) {
        if (!str.equals("AdvancedCrypto")) {
            throw C18P.A0h(str);
        }
        this.A00 = new C147846uu(context, fragment, fbUserSession, threadKey, c113775Vj, c113775Vj2, immutableSet);
    }
}
