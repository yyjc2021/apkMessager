package com.facebook.messaging.nativepagereply.shortcuts.updatereciever;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import com.facebook.auth.viewercontext.ViewerContext;
import java.util.ArrayList;
import p000X.C0OQ;
import p000X.InterfaceC09600Lq;

/* loaded from: classes4.dex */
public class BusinessInboxShortcutBadgeUpdateListener extends C0OQ {
    public BusinessInboxShortcutBadgeUpdateListener() {
        super(new InterfaceC09600Lq() { // from class: X.5XG
            public C0M4 A00;
            public final C0M4 A01 = C271818c.A00(66068);

            @Override // p000X.InterfaceC09600Lq
            public ArrayList Aty() {
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                arrayListA0t.add(new IntentFilter("com.facebook.orca.ACTION_PAGE_BADGE_UPDATED"));
                return arrayListA0t;
            }

            @Override // p000X.InterfaceC09600Lq
            public void CO9(Context context, Intent intent, C0NL c0nl) throws Resources.NotFoundException {
                this.A00 = new C271918d(context, 100707);
                ViewerContext viewerContext = (ViewerContext) AbstractC272018e.A05(98345);
                String stringExtra = intent.getStringExtra("page_id");
                String str = viewerContext == null ? null : viewerContext.mUserId;
                if (!((C2AO) this.A01.get()).A07() || stringExtra == null || str == null) {
                    return;
                }
                C34339GIv c34339GIv = (C34339GIv) this.A00.get();
                AbstractC93744aC.A17(context);
                C34339GIv.A00(context, c34339GIv, C0RG.A0C, stringExtra, str);
            }
        });
    }
}
