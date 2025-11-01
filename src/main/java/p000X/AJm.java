package p000X;

import android.content.Context;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.quickreply.event.QuickReplyImpressionLoggingEvent;
import com.facebook.xapp.messaging.composer.quickreply.event.QuickReplySendEvent;
import com.facebook.xapp.messaging.composer.quickreply.event.QuickReplyTapLoggingEvent;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* loaded from: classes5.dex */
public final class AJm implements InterfaceC164527mK {
    public HashSet A00 = null;
    public boolean A01;
    public final ThreadKey A02;

    public AJm(ThreadKey threadKey) {
        this.A02 = threadKey;
    }

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A00;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSetA0y = AnonymousClass001.A0y(new Class[]{QuickReplySendEvent.class, QuickReplyImpressionLoggingEvent.class, QuickReplyTapLoggingEvent.class});
        this.A00 = hashSetA0y;
        return hashSetA0y;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "MarketplaceQuickReplyPlugin";
    }

    @Override // p000X.InterfaceC164527mK
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        if (composerEvent instanceof QuickReplySendEvent) {
            if (!this.A01) {
                this.A01 = true;
            }
            QuickReplySendEvent quickReplySendEvent = (QuickReplySendEvent) composerEvent;
            ThreadKey threadKey = this.A02;
            AbstractC93764aE.A13(c137236bs, quickReplySendEvent, threadKey);
            AbstractC272018e.A05(148151);
            Context context = c137236bs.A00;
            String str = quickReplySendEvent.A02;
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, C18O.A0g(threadKey), "thread_id");
            C06T.A00(c06tA0Q, str, "cta_identifier");
            GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0U, "data");
            C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C9GW.class, "MarketplaceOnQuickReplyClickMutation", null, "data", "fbandroid", -436159991, 128, 4003376317L, 4003376317L, false, true));
            C1OB c1obA02 = C1O9.A02(AbstractC93764aE.A08(context));
            AbstractC93734aB.A1N(c99824lLA02, 768532487015031L);
            c1obA02.A04(c99824lLA02);
            return;
        }
        if (!(composerEvent instanceof QuickReplyImpressionLoggingEvent)) {
            if (composerEvent instanceof QuickReplyTapLoggingEvent) {
                if (!this.A01) {
                    this.A01 = true;
                }
                QuickReplyTapLoggingEvent quickReplyTapLoggingEvent = (QuickReplyTapLoggingEvent) composerEvent;
                ThreadKey threadKey2 = this.A02;
                C18P.A1I(quickReplyTapLoggingEvent, threadKey2);
                A21 a21 = (A21) AbstractC272018e.A05(69317);
                Long lA0j = AbstractC165617oR.A0j(threadKey2);
                String str2 = quickReplyTapLoggingEvent.A00.A08;
                if (str2 == null || str2.length() == 0) {
                    return;
                }
                C273418w.A0E(a21.A00).execute(new ATH(lA0j, str2));
                return;
            }
            return;
        }
        if (!this.A01) {
            this.A01 = true;
        }
        QuickReplyImpressionLoggingEvent quickReplyImpressionLoggingEvent = (QuickReplyImpressionLoggingEvent) composerEvent;
        ThreadKey threadKey3 = this.A02;
        C18P.A1I(quickReplyImpressionLoggingEvent, threadKey3);
        A21 a212 = (A21) AbstractC272018e.A05(69317);
        List<C9HX> list = quickReplyImpressionLoggingEvent.A00;
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        for (C9HX c9hx : list) {
            Long lA0j2 = AbstractC165617oR.A0j(threadKey3);
            String str3 = c9hx.A08;
            if (str3 != null && str3.length() != 0) {
                C273418w.A0E(a212.A00).execute(new ATI(lA0j2, str3));
            }
            arrayListA1R.add(C0Es.A00);
        }
    }

    @Override // p000X.InterfaceC164527mK
    public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
        if (z || this.A01) {
            return;
        }
        this.A01 = true;
    }
}
