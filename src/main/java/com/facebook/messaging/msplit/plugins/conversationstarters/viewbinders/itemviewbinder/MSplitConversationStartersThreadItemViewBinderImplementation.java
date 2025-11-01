package com.facebook.messaging.msplit.plugins.conversationstarters.viewbinders.itemviewbinder;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.util.concurrent.SettableFuture;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C112695Px;
import p000X.C22398Aky;
import p000X.C24391Bf2;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C29004Dku;
import p000X.C51S;
import p000X.C5L7;
import p000X.C673533p;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC877646s;
import p000X.InterfaceC88804Cb;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class MSplitConversationStartersThreadItemViewBinderImplementation {
    public Context A00;
    public LifecycleOwner A01;
    public FbUserSession A02;
    public C273418w A03;
    public C273418w A04;
    public InterfaceC88804Cb A05;

    /* JADX WARN: Removed duplicated region for block: B:19:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(MSplitConversationStartersThreadItemViewBinderImplementation mSplitConversationStartersThreadItemViewBinderImplementation, User user, InterfaceC09350Kg interfaceC09350Kg) {
        C29004Dku c29004DkuA00;
        Object objA00;
        if (C29004Dku.A02(18, interfaceC09350Kg)) {
            c29004DkuA00 = (C29004Dku) interfaceC09350Kg;
            int i = c29004DkuA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29004DkuA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c29004DkuA00 = C29004Dku.A00(mSplitConversationStartersThreadItemViewBinderImplementation, interfaceC09350Kg, 18);
            }
        }
        Object objA002 = c29004DkuA00.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c29004DkuA00.A00;
        if (i2 == 0) {
            C0AX.A01(objA002);
            C51S c51s = (C51S) C273418w.A0D(mSplitConversationStartersThreadItemViewBinderImplementation.A04);
            UserKey userKey = user.A0n;
            C24750yX.A0C(userKey);
            objA00 = C51S.A00(c51s, userKey);
            if (objA00 == null) {
                throw AnonymousClass001.A0O();
            }
            SettableFuture settableFutureA04 = ((C112695Px) C273418w.A0D(mSplitConversationStartersThreadItemViewBinderImplementation.A03)).A04(mSplitConversationStartersThreadItemViewBinderImplementation.A02, user, false);
            c29004DkuA00.A01 = objA00;
            c29004DkuA00.A00 = 1;
            objA002 = C5L7.A00(settableFutureA04, c29004DkuA00);
            if (objA002 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            objA00 = c29004DkuA00.A01;
            C0AX.A01(objA002);
        }
        ThreadKey threadKey = (ThreadKey) objA002;
        return !threadKey.A12() ? objA00 : threadKey;
    }

    public final C24391Bf2 A01(InterfaceC877646s interfaceC877646s, MigColorScheme migColorScheme) {
        C673533p c673533p = (C673533p) interfaceC877646s;
        FbUserSession fbUserSession = this.A02;
        C22398Aky c22398AkyA04 = C22398Aky.A04(c673533p, this, 4);
        C24750yX.A0H(c673533p, 1, fbUserSession);
        C24391Bf2 c24391Bf2 = new C24391Bf2();
        c24391Bf2.A01 = c673533p;
        c24391Bf2.A00 = fbUserSession;
        c24391Bf2.A02 = migColorScheme;
        c24391Bf2.A03 = c22398AkyA04;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24391Bf2;
    }
}
