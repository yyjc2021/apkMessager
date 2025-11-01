package com.facebook.messaging.nativepagereply.spam.plugins.spamfolder.menuitem;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import p000X.AbstractC93754aD;
import p000X.C07L;
import p000X.C0X0;
import p000X.C18N;
import p000X.C18Q;
import p000X.C1C7;
import p000X.C24750yX;
import p000X.C34420GQm;
import p000X.ECF;
import p000X.EnumC28011By;
import p000X.EnumC34131dQ;
import p000X.G6k;
import p000X.GSZ;

/* loaded from: classes7.dex */
public abstract class SpamMoveThreadMenuItem {
    public static final C34420GQm A00(Context context) {
        C24750yX.A0G(context, 0);
        String strA0t = C18N.A0t(context, 2132027042);
        GSZ gsz = new GSZ();
        gsz.A00 = 75;
        gsz.A05(EnumC34131dQ.A6z);
        gsz.A06(strA0t);
        gsz.A07(strA0t);
        return C34420GQm.A00(gsz, "spam_move_thread");
    }

    public static final void A01(Context context, C0X0 c0x0, FbUserSession fbUserSession, ThreadSummary threadSummary) {
        FragmentActivity activity;
        C24750yX.A0G(context, 0);
        C18Q.A0W(fbUserSession, c0x0, threadSummary);
        MigColorScheme migColorSchemeA0Y = AbstractC93754aD.A0Y(context);
        G6k g6k = (G6k) C1C7.A02(context, fbUserSession, 69107);
        C07L c07l = c0x0.A0U;
        View viewA0B = null;
        if (c07l.A0B().size() > 0 && (activity = ((Fragment) c07l.A0B().get(c07l.A0B().size() - 1)).getActivity()) != null) {
            viewA0B = ECF.A0B(activity);
        }
        g6k.A00(context, viewA0B, fbUserSession, EnumC28011By.A0M, migColorSchemeA0Y, threadSummary.A0i.A02);
    }
}
