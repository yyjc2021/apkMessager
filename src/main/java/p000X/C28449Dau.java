package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.forward.MessageForwardUtil;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.xapp.messaging.composer.forward.event.ForwardMessageEvent;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.Dau */
/* loaded from: classes6.dex */
public final class C28449Dau implements InterfaceC44356KvJ {
    public final Context A00;
    public final FbUserSession A01;
    public final String A02;
    public final String A03;

    @NeverInline
    public C28449Dau(Context context, FbUserSession fbUserSession, String str, String str2) {
        C18P.A1I(context, fbUserSession);
        this.A00 = context;
        this.A01 = fbUserSession;
        this.A02 = str;
        this.A03 = str2;
    }

    @Override // p000X.InterfaceC44356KvJ
    public void Bnd(EnumC39805IvC enumC39805IvC, Map map) {
        int iOrdinal = enumC39805IvC.ordinal();
        if (iOrdinal == 0) {
            AbstractC272018e.A05(147887);
            C24750yX.A0K(map, AbstractC44809L6o.A00(141));
            Object obj = map.get("save result");
            String str = obj instanceof String ? (String) obj : null;
            Object obj2 = map.get(AbstractC36434HSp.A00(389));
            String str2 = obj2 instanceof String ? (String) obj2 : null;
            String str3 = this.A02;
            String str4 = this.A03;
            C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(325));
            if (c62112rgA0A.isSampled()) {
                AbstractC93734aB.A1M(c62112rgA0A, str3);
                c62112rgA0A.A7f("media_type", str4);
                c62112rgA0A.A7f("success", str);
                c62112rgA0A.A7f("reason", str2);
                c62112rgA0A.Beo();
                return;
            }
            return;
        }
        if (iOrdinal == 1) {
            FbUserSession fbUserSession = this.A01;
            C24750yX.A0K(map, AbstractC44809L6o.A00(141));
            Object obj3 = map.get("message");
            C24750yX.A0K(obj3, AbstractC93724aA.A00(188));
            AbstractC187088rA abstractC187088rA = (AbstractC187088rA) obj3;
            Object obj4 = map.get("thread_key");
            C24750yX.A0K(obj4, "null cannot be cast to non-null type com.facebook.messaging.model.threadkey.ThreadKey");
            Context context = this.A00;
            GDE gde = (GDE) AbstractC93744aC.A0c(context, 1, 99999);
            C51R c51r = C51R.A60;
            C24750yX.A0G(abstractC187088rA, 0);
            NavigationTrigger navigationTriggerA00 = NavigationTrigger.A00(c51r, "mki-threadview");
            ForwardMessageEvent forwardMessageEvent = new ForwardMessageEvent();
            forwardMessageEvent.A01 = abstractC187088rA;
            forwardMessageEvent.A00 = navigationTriggerA00;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC272018e.A05(69436);
            C24750yX.A0G(context, 0);
            C24750yX.A0G(fbUserSession, 1);
            C149996yd c149996yd = new C149996yd(fbUserSession, context);
            AbstractC272018e.A05(68990);
            C150036yh c150036yh = new C150036yh(fbUserSession, context);
            List list = C149906yU.A01;
            ImmutableList immutableListM412of = ImmutableList.m412of((Object) c149996yd, (Object) c150036yh);
            C24750yX.A0C(immutableListM412of);
            MessageForwardUtil.A02(context, fbUserSession, gde, (ThreadKey) obj4, new C149906yU(immutableListM412of), forwardMessageEvent, ((FbUserSessionImpl) fbUserSession).A00);
        }
    }
}
