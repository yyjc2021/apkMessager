package com.facebook.messaging.wellbeing.selfremediation.block.plugins.core.threadviewgroupblock;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import p000X.AbstractC272018e;
import p000X.AbstractC32953Ffv;
import p000X.AnonymousClass001;
import p000X.C0X0;
import p000X.C1722582r;
import p000X.C180958fI;
import p000X.C18N;
import p000X.C21163AAt;
import p000X.C24750yX;
import p000X.C271918d;
import p000X.C2TH;
import p000X.C35508GtX;
import p000X.DialogC39082Ift;
import p000X.HTL;
import p000X.InterfaceC163717ku;

/* loaded from: classes5.dex */
public final class BlockGroupWarningThreadViewOpenHandler {
    public ThreadSummary A00;
    public boolean A01;
    public final InterfaceC163717ku A02;
    public final Context A03;
    public final FbUserSession A04;

    public BlockGroupWarningThreadViewOpenHandler(Context context, FbUserSession fbUserSession, InterfaceC163717ku interfaceC163717ku) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        C24750yX.A0G(interfaceC163717ku, 3);
        this.A03 = context;
        this.A04 = fbUserSession;
        this.A02 = interfaceC163717ku;
    }

    public static final void A00(C0X0 c0x0, AbstractC32953Ffv abstractC32953Ffv, BlockGroupWarningThreadViewOpenHandler blockGroupWarningThreadViewOpenHandler) {
        ThreadSummary threadSummary;
        ThreadKey threadKey;
        ThreadSummary threadSummary2;
        C271918d c271918d = new C271918d(67542);
        C271918d c271918d2 = new C271918d(101073);
        ThreadSummary threadSummary3 = blockGroupWarningThreadViewOpenHandler.A00;
        if ((!(ThreadKey.A0a(threadSummary3 != null ? threadSummary3.A0i : null) && C18N.A1X(C180958fI.A00((C180958fI) c271918d2.get()), 36314674337751705L)) && (((threadSummary = blockGroupWarningThreadViewOpenHandler.A00) == null || (threadKey = threadSummary.A0i) == null || !threadKey.A1J()) && !C2TH.A07(threadSummary))) || (threadSummary2 = blockGroupWarningThreadViewOpenHandler.A00) == null || threadSummary2.A0i == null || blockGroupWarningThreadViewOpenHandler.A01) {
            return;
        }
        C1722582r c1722582r = (C1722582r) c271918d.get();
        FbUserSession fbUserSession = blockGroupWarningThreadViewOpenHandler.A04;
        if (c1722582r.A01(fbUserSession, threadSummary2)) {
            HTL htl = (HTL) AbstractC272018e.A05(631);
            blockGroupWarningThreadViewOpenHandler.A01 = true;
            C35508GtX c35508GtXA16 = htl.A16(blockGroupWarningThreadViewOpenHandler.A03, c0x0, fbUserSession, threadSummary2, abstractC32953Ffv);
            c35508GtXA16.A00(false);
            DialogC39082Ift dialogC39082Ift = c35508GtXA16.A03;
            if (dialogC39082Ift == null) {
                throw AnonymousClass001.A0O();
            }
            dialogC39082Ift.A07 = new C21163AAt(blockGroupWarningThreadViewOpenHandler, 1);
        }
    }
}
