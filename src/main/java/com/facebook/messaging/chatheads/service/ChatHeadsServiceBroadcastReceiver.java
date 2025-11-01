package com.facebook.messaging.chatheads.service;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.google.common.base.Objects;
import java.util.ArrayList;
import java.util.List;
import p000X.AbstractC22520tV;
import p000X.AbstractC272018e;
import p000X.AbstractC68673Co;
import p000X.C0M4;
import p000X.C0NL;
import p000X.C19p;
import p000X.C1BN;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C272118f;
import p000X.C273618z;
import p000X.C48202Ak;
import p000X.C5Uq;
import p000X.EWq;
import p000X.FWg;
import p000X.InterfaceC90234Iy;
import redex.C$StoreFenceHelper;

/* loaded from: classes4.dex */
public class ChatHeadsServiceBroadcastReceiver extends AbstractC22520tV {
    public AbstractC68673Co A00;
    public final C0M4 A01 = new C271818c(68682);
    public final List A02 = new ArrayList();

    public static void A01(Context context, Intent intent, FbUserSession fbUserSession, ChatHeadsServiceBroadcastReceiver chatHeadsServiceBroadcastReceiver, C0NL c0nl) {
        FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSession;
        if (!Objects.equal(intent.getStringExtra("com.facebook.orca.chatheads.EXTRA_LOGGED_IN_USER_ID"), fbUserSessionImpl.A00) || fbUserSessionImpl.A04) {
            return;
        }
        if (c0nl.isOrderedBroadcast()) {
            c0nl.abortBroadcast();
        }
        Intent intent2 = new Intent(intent);
        intent2.setClass(context, ChatHeadService.class);
        ((C5Uq) chatHeadsServiceBroadcastReceiver.A01.get()).A00(context, intent2);
    }

    private void A02(Context context, Intent intent, C0NL c0nl) {
        List list = this.A02;
        FWg fWg = new FWg();
        fWg.A00 = context;
        fWg.A01 = intent;
        fWg.A02 = c0nl;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        list.add(fWg);
    }

    @Override // p000X.C0Mf
    public void A05(Context context, Intent intent, C0NL c0nl) {
        if (((C48202Ak) new C271918d(context, 67037).get()).A01()) {
            return;
        }
        C273618z c273618z = (C273618z) C272118f.A01(67309);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(context, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        if (c273618z.A04()) {
            A01(context, intent, fbUserSessionA06, this, c0nl);
            return;
        }
        if (this.A00 == null) {
            EWq eWq = new EWq(fbUserSessionA06, this);
            this.A00 = eWq;
            c273618z.A03(eWq);
        }
        A02(context, intent, c0nl);
    }
}
