package com.facebook.messaging.threadview.plugins.floatingpill.eventhandler.aiactionsuggestions;

import android.content.Context;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.plugins.floatingpill.aiactionsuggestions.AiActionSuggestionsManager;
import com.facebook.xapp.messaging.tee.data.AiClientAction;
import com.facebook.xapp.messaging.threadview.messagelist.event.OnNewMessagesRendered;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC165637oT;
import p000X.AbstractC187088rA;
import p000X.AbstractC22353AkE;
import p000X.AbstractC29061Hl;
import p000X.AbstractC42681u7;
import p000X.AnonymousClass001;
import p000X.BRE;
import p000X.C0AW;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C144916pb;
import p000X.C18960nH;
import p000X.C18O;
import p000X.C18P;
import p000X.C22371AkX;
import p000X.C22556Anb;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C28995Dkl;
import p000X.C29483DtM;
import p000X.C31781EtH;
import p000X.C36187HIj;
import p000X.C5I4;
import p000X.EnumC34131dQ;
import p000X.GRN;
import p000X.IFG;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC164647mX;
import p000X.InterfaceC30531Og;
import p000X.InterfaceC872644c;
import p000X.InterfaceC90084Ig;

/* loaded from: classes6.dex */
public final class AiActionSuggestionsFloatingPillEventHandler implements InterfaceC30531Og {
    public final Context A00;
    public final LifecycleOwner A01;
    public final C273418w A02;
    public final C273418w A03;
    public final InterfaceC90084Ig A04;
    public final FbUserSession A05;
    public final ThreadKey A06;

    public AiActionSuggestionsFloatingPillEventHandler(Context context, LifecycleOwner lifecycleOwner, FbUserSession fbUserSession, ThreadKey threadKey, InterfaceC90084Ig interfaceC90084Ig) {
        AbstractC165637oT.A1P(context, fbUserSession, interfaceC90084Ig);
        C24750yX.A0G(threadKey, 5);
        this.A00 = context;
        this.A05 = fbUserSession;
        this.A01 = lifecycleOwner;
        this.A04 = interfaceC90084Ig;
        this.A06 = threadKey;
        this.A03 = AbstractC29061Hl.A02(fbUserSession, 68329);
        this.A02 = AbstractC29061Hl.A02(fbUserSession, 82924);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00d2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(AiActionSuggestionsFloatingPillEventHandler aiActionSuggestionsFloatingPillEventHandler, InterfaceC09350Kg interfaceC09350Kg) {
        C28995Dkl c28995Dkl;
        Object objA01;
        AiActionSuggestionsFloatingPillEventHandler aiActionSuggestionsFloatingPillEventHandler2 = aiActionSuggestionsFloatingPillEventHandler;
        if (C28995Dkl.A00(11, interfaceC09350Kg)) {
            c28995Dkl = (C28995Dkl) interfaceC09350Kg;
            int i = c28995Dkl.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28995Dkl.A00 = i - Integer.MIN_VALUE;
            } else {
                c28995Dkl = new C28995Dkl(aiActionSuggestionsFloatingPillEventHandler2, interfaceC09350Kg, 11);
            }
        }
        Object obj = c28995Dkl.A02;
        Object obj2 = C0AY.A02;
        int i2 = c28995Dkl.A00;
        if (i2 == 0) {
            C0AX.A01(obj);
            AiActionSuggestionsManager aiActionSuggestionsManager = (AiActionSuggestionsManager) C273418w.A0D(aiActionSuggestionsFloatingPillEventHandler2.A02);
            Context context = aiActionSuggestionsFloatingPillEventHandler2.A00;
            FbUserSession fbUserSession = aiActionSuggestionsFloatingPillEventHandler2.A05;
            ThreadKey threadKey = aiActionSuggestionsFloatingPillEventHandler2.A06;
            c28995Dkl.A01 = aiActionSuggestionsFloatingPillEventHandler2;
            c28995Dkl.A00 = 1;
            objA01 = aiActionSuggestionsManager.A01(context, fbUserSession, threadKey, c28995Dkl);
            if (objA01 == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                return C0Es.A00;
            }
            aiActionSuggestionsFloatingPillEventHandler2 = (AiActionSuggestionsFloatingPillEventHandler) c28995Dkl.A01;
            C0AX.A01(obj);
            objA01 = ((C0AW) obj).value;
        }
        Throwable thA00 = C0AW.A00(objA01);
        if (thA00 == null) {
            AiClientAction aiClientAction = (AiClientAction) objA01;
            if (aiClientAction instanceof C31781EtH) {
                ((C144916pb) C273418w.A0D(aiActionSuggestionsFloatingPillEventHandler2.A03)).A04(new BRE(EnumC34131dQ.A40, "ai_suggestions", ((C31781EtH) aiClientAction).A01, new C22371AkX(31, aiClientAction, aiActionSuggestionsFloatingPillEventHandler2), C29483DtM.A00, 90));
                C273418w.A0G(aiActionSuggestionsFloatingPillEventHandler2.A02);
                FbUserSession fbUserSession2 = aiActionSuggestionsFloatingPillEventHandler2.A05;
                ThreadKey threadKey2 = aiActionSuggestionsFloatingPillEventHandler2.A06;
                c28995Dkl.A01 = null;
                c28995Dkl.A00 = 2;
                Object objA06 = AbstractC29061Hl.A06(fbUserSession2, 100431);
                String strA0g = C18O.A0g(threadKey2);
                C5I4 c5i4 = GRN.A02;
                Object objA00 = AbstractC42681u7.A00(c28995Dkl, AbstractC22353AkE.A14(), new C36187HIj(objA06, aiClientAction, new IFG(), strA0g, null, 2));
                if (objA00 != obj2) {
                    objA00 = C0Es.A00;
                }
                if (objA00 != obj2) {
                    objA00 = C0Es.A00;
                }
                if (objA00 == obj2) {
                    return obj2;
                }
            }
        } else {
            C18960nH.A0E("AiActionSuggestionsFloatingPillEventHandler", AnonymousClass001.A0Z(thA00, "tee error: ", AnonymousClass001.A0k()));
        }
        return C0Es.A00;
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        LifecycleCoroutineScope lifecycleScope;
        int i;
        InterfaceC872644c interfaceC872644c2;
        C24750yX.A0I(interfaceC872644c, str);
        if (str.equals("com.facebook.xapp.messaging.threadview.messagelist.event.OnInitialMessagesRendered")) {
            lifecycleScope = LifecycleOwnerKt.getLifecycleScope(this.A01);
            i = 27;
            interfaceC872644c2 = interfaceC872644c;
        } else {
            if (!str.equals("com.facebook.xapp.messaging.threadview.messagelist.event.OnNewMessagesRendered")) {
                throw C18P.A0c(str);
            }
            OnNewMessagesRendered onNewMessagesRendered = (OnNewMessagesRendered) interfaceC872644c;
            C24750yX.A0G(onNewMessagesRendered, 0);
            List list = onNewMessagesRendered.A00;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (((AbstractC187088rA) ((InterfaceC164647mX) it.next())).A0F) {
                        return;
                    }
                }
            }
            lifecycleScope = LifecycleOwnerKt.getLifecycleScope(this.A01);
            i = 28;
            interfaceC872644c2 = onNewMessagesRendered;
        }
        C22556Anb.A00(interfaceC872644c2, this, lifecycleScope, i);
    }
}
