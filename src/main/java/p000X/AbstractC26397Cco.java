package p000X;

import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.encryptedbackups.basefragment.BaseFragment;

/* renamed from: X.Cco, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26397Cco {
    public static final Intent A00(FbUserSession fbUserSession, BaseFragment baseFragment, String str) {
        C24750yX.A0G(str, 2);
        return baseFragment.A1n() ? NL1.A00(baseFragment.A1a(), fbUserSession, baseFragment, str) : NL1.A01(str, baseFragment.A1a());
    }
}
