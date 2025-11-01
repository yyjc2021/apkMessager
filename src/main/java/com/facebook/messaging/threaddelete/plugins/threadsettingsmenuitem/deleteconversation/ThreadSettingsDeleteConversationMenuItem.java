package com.facebook.messaging.threaddelete.plugins.threadsettingsmenuitem.deleteconversation;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.mutators.DeleteThreadDialogFragment;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC165617oR;
import p000X.AbstractC165627oS;
import p000X.AbstractC22352AkD;
import p000X.AbstractC26328Cbf;
import p000X.AbstractC272018e;
import p000X.AbstractC93734aB;
import p000X.C0A8;
import p000X.C0X0;
import p000X.C1289065j;
import p000X.C139736gO;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C18Q;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C2PF;
import p000X.C2TH;
import p000X.C33901cz;
import p000X.C34103G5k;
import p000X.C35215Gna;
import p000X.C4A5;
import p000X.ECF;
import p000X.ECI;
import p000X.ECJ;
import p000X.FND;
import p000X.GCL;
import p000X.GG7;
import p000X.GnV;
import p000X.HPU;

/* loaded from: classes7.dex */
public abstract class ThreadSettingsDeleteConversationMenuItem {
    public static final GCL A00(FbUserSession fbUserSession, ThreadSummary threadSummary) {
        int i;
        if (C18N.A1X(C1CO.A0B(fbUserSession, 1), 36311251248286673L)) {
            i = 2132035563;
        } else {
            i = 2132034138;
            if (ThreadKey.A0a(ECI.A0O(threadSummary))) {
                i = 2132034136;
            }
        }
        return new GCL(FND.A0w, i);
    }

    public static final void A01(Context context, C0X0 c0x0, FbUserSession fbUserSession, ThreadSummary threadSummary, HPU hpu) {
        int i;
        C18Q.A0J(0, context, c0x0, hpu, fbUserSession);
        if (C0A8.A01(c0x0)) {
            if (threadSummary == null) {
                throw C18N.A0j();
            }
            ThreadKey threadKeyA0b = AbstractC22352AkD.A0b(threadSummary);
            Boolean bool = null;
            String strValueOf = null;
            String strA0f = null;
            String strA0t = null;
            String strA0t2 = null;
            ImmutableList immutableListA0y = AbstractC93734aB.A0y(threadKeyA0b);
            if (ThreadKey.A0a(threadKeyA0b)) {
                C1289065j c1289065j = C1289065j.A00;
                long j = threadSummary.A06;
                boolean zA03 = c1289065j.A03(j);
                if (GG7.A01(threadSummary)) {
                    strA0t2 = AbstractC165627oS.A14(context, threadSummary.A1s, 2132019862);
                    strA0f = C18N.A0t(context, zA03 ? 2132033380 : 2132019860);
                    strA0t = C18N.A0t(context, 2132033234);
                } else {
                    int i2 = zA03 ? 2132033381 : 2132019861;
                    String str = threadSummary.A1s;
                    strA0t2 = AbstractC165627oS.A14(context, str, i2);
                    strA0f = AbstractC165627oS.A14(context, str, zA03 ? 2132033379 : 2132019859);
                }
                bool = true;
                ThreadKey threadKey = threadSummary.A0g;
                strA0g = threadKey != null ? C18O.A0g(threadKey) : null;
                strValueOf = String.valueOf(j);
            } else {
                if (C2TH.A04(threadSummary)) {
                    strA0t2 = C18N.A0t(context, 2132021731);
                    i = 2132021730;
                } else if (threadKeyA0b.A12()) {
                    strA0t2 = C18N.A0t(context, 2132018724);
                    strA0f = C18O.A0f(context, threadSummary.A1s, 2132018723);
                    C24750yX.A0C(strA0f);
                } else if (threadKeyA0b.A11()) {
                    strA0t2 = C18N.A0t(context, 2132018724);
                    i = 2132018722;
                } else if (threadKeyA0b.A1L()) {
                    C272118f.A01(100108);
                    boolean zA00 = C2PF.A00(fbUserSession, threadSummary);
                    C4A5 c4a5A03 = C1CO.A03();
                    if (zA00 && C18N.A1X(c4a5A03, 72341147779013205L)) {
                        strA0t2 = C18N.A0t(context, 2132029586);
                        i = 2132029585;
                    } else if (C18N.A1X(c4a5A03, 72341147779078742L)) {
                        strA0t2 = C18N.A0t(context, 2132029584);
                        i = 2132029583;
                    }
                }
                strA0f = context.getString(i);
                C24750yX.A0C(strA0f);
            }
            DeleteThreadDialogFragment deleteThreadDialogFragmentA00 = DeleteThreadDialogFragment.A0L.A00(new C34103G5k(immutableListA0y, null, bool, null, strA0g, null, "ThreadSettingsDeleteConversationMenuItem", strValueOf, strA0f, strA0t, strA0t2));
            if (GG7.A01(threadSummary)) {
                deleteThreadDialogFragmentA00.A06 = new C35215Gna(threadSummary, deleteThreadDialogFragmentA00);
            }
            deleteThreadDialogFragmentA00.A05 = new GnV(hpu, 3);
            deleteThreadDialogFragmentA00.A0x(c0x0, "delete_thread_request_dialog");
            ((C139736gO) AbstractC272018e.A05(67786)).A0D(fbUserSession, threadKeyA0b, "entrypoint_thread_detail");
        }
    }

    public static final boolean A02(ThreadSummary threadSummary, Capabilities capabilities, C33901cz c33901cz) {
        ThreadKey threadKey;
        Community community;
        C18P.A1I(capabilities, c33901cz);
        if (threadSummary == null || ECJ.A1J() || !capabilities.A00(74)) {
            return false;
        }
        return (ECF.A1b(threadSummary) && ((threadKey = threadSummary.A0g) == null || AbstractC165617oR.A0j(threadKey) == null || (community = (Community) c33901cz.A01(Community.class)) == null || AbstractC26328Cbf.A00(community))) ? false : true;
    }
}
