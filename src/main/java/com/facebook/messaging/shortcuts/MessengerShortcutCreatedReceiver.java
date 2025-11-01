package com.facebook.messaging.shortcuts;

import android.content.Context;
import android.content.Intent;
import android.os.Vibrator;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.base.Preconditions;
import java.util.HashMap;
import p000X.AbstractC08530Ft;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22354AkF;
import p000X.AbstractC93724aA;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0LS;
import p000X.C0M4;
import p000X.C0NL;
import p000X.C18M;
import p000X.C18O;
import p000X.C271918d;
import p000X.C27801Bb;
import p000X.C62112rg;

/* loaded from: classes6.dex */
public class MessengerShortcutCreatedReceiver extends C0LS {
    public C0M4 A00;
    public C0M4 A01;

    @Override // p000X.C0Mf
    public void A05(Context context, Intent intent, C0NL c0nl) {
        this.A01 = new C27801Bb(context, 131261);
        this.A00 = C271918d.A00(147626);
        String action = intent.getAction();
        String stringExtra = intent.getStringExtra("extra_thread_id");
        String stringExtra2 = intent.getStringExtra("extra_thread_type");
        String stringExtra3 = intent.getStringExtra("extra_entry_point");
        String strA00 = AbstractC93724aA.A00(1238);
        boolean booleanExtra = intent.getBooleanExtra(strA00, false);
        if ("com.facebook.messaging.shortcuts.MESSENGER_SHORTCUT_CREATED_ACTION".equals(action)) {
            FbUserSession fbUserSessionA0N = AbstractC93754aD.A0N(context);
            C0M4 c0m4 = this.A00;
            Preconditions.checkNotNull(c0m4);
            c0m4.get();
            C62112rg c62112rgA0A = C18O.A0A(AbstractC22354AkF.A04(fbUserSessionA0N, 0), C18M.A00(507));
            if (c62112rgA0A.isSampled()) {
                HashMap mapA0w = AnonymousClass001.A0w();
                mapA0w.put("thread_id", stringExtra);
                mapA0w.put("thread_type", stringExtra2);
                mapA0w.put("entry_point", stringExtra3);
                if (booleanExtra) {
                    mapA0w.put(strA00, Boolean.toString(booleanExtra));
                }
                AbstractC22352AkD.A1D(c62112rgA0A, "thread_shortcut_created");
                c62112rgA0A.A6Z("extra", mapA0w);
                c62112rgA0A.Beo();
            }
            if (AbstractC08530Ft.A00(context, "android.permission.VIBRATE") == 0) {
                C0M4 c0m42 = this.A01;
                Preconditions.checkNotNull(c0m42);
                ((Vibrator) c0m42.get()).vibrate(50L);
            }
        }
    }
}
