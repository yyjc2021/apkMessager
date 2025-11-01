package p000X;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.model.platformmetadata.types.quickreply.QuickReplyItem;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.publicchats.broadcastchats.plugins.threadview.listenerhintcard.PublicBroadcastChatListenerHintCardImplementation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* loaded from: classes5.dex */
public final class A7x implements View.OnClickListener {

    /* renamed from: $t */
    public final int f733$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public A7x(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f733$t = i;
        this.A02 = obj3;
        this.A01 = obj2;
        this.A00 = obj;
        this.A03 = obj4;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int iA05;
        int i;
        switch (this.f733$t) {
            case 0:
                iA05 = C0DX.A05(138937125);
                ((C143036mS) this.A03).A0T((FbUserSession) this.A01, C41681s6.A00((C41681s6) this.A00));
                Function1 function1 = (Function1) this.A02;
                if (function1 != null) {
                    C24750yX.A0F(view);
                    function1.invoke(view);
                }
                i = 899884198;
                break;
            case 1:
                iA05 = C0DX.A05(-1199238653);
                ((C143036mS) this.A03).A0T((FbUserSession) this.A01, C41681s6.A00((C41681s6) this.A00));
                Function1 function12 = (Function1) this.A02;
                if (function12 != null) {
                    C24750yX.A0F(view);
                    function12.invoke(view);
                }
                i = 947863058;
                break;
            case 2:
                iA05 = C0DX.A05(-1259692323);
                Function3 function3 = ((C6FX) this.A03).A04;
                if (function3 != null) {
                    function3.invoke(C41681s6.A00((C41681s6) this.A00), this.A01, this.A02);
                }
                i = 1119577443;
                break;
            case 3:
                iA05 = C0DX.A05(1962753409);
                ThreadKey threadKey = (ThreadKey) this.A02;
                if (!ThreadKey.A0b(threadKey)) {
                    InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(view);
                    if (interfaceC875145mA00.Baj()) {
                        ThreadSummary threadSummary = (ThreadSummary) this.A03;
                        if (threadSummary != null && ThreadKey.A0a(threadKey)) {
                            C22724AqU c22724AqUA0a = AbstractC165627oS.A0a();
                            ThreadKey threadKey2 = threadSummary.A0g;
                            String strA0g = threadKey2 != null ? C18O.A0g(threadKey2) : null;
                            String strValueOf = String.valueOf(threadSummary.A06);
                            ThreadKey threadKey3 = threadSummary.A0i;
                            c22724AqUA0a.A03(new CommunityMessagingLoggerModel(null, null, strA0g, strValueOf, threadKey3 != null ? C18O.A0g(threadKey3) : null, null, AbstractC76793hO.A00(90), "thread_view", "render_pinned_message", null, null, null));
                        }
                        B48.A05.A00(interfaceC875145mA00, threadKey);
                    }
                }
                i = 145387266;
                break;
            default:
                iA05 = C0DX.A05(822583062);
                C45611zV c45611zV = (C45611zV) AbstractC272018e.A05(98361);
                AbstractC272018e.A05(69385);
                FbUserSession fbUserSession = ((PublicBroadcastChatListenerHintCardImplementation) this.A03).A01;
                Context context = (Context) this.A00;
                if (GQO.A00(context, fbUserSession)) {
                    String str = ((QuickReplyItem) this.A01).A0A;
                    Intent intentA0D = AbstractC93734aB.A0D(AbstractC93734aB.A0H(String.valueOf(str)));
                    C22369AkV.A00.A0F(String.valueOf(str), AbstractC165607oQ.A12((ThreadKey) this.A02));
                    AbstractC10200Or.A08(context, intentA0D);
                } else {
                    C22369AkV.A00.A0F("fb_app_uninstalled", AbstractC165607oQ.A12((ThreadKey) this.A02));
                    c45611zV.A0J(context, fbUserSession);
                }
                i = -2081222710;
                break;
        }
        C0DX.A0B(i, iA05);
    }
}
