package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.sharing.broadcastflow.intent.model.AiActivityShareIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.BroadcastFlowIntentModel;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Gss, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35471Gss implements HQH {
    public FbUserSession A00;
    public A6P A01;

    @Override // p000X.HQH
    public /* bridge */ /* synthetic */ ImmutableList AJU(ThreadKey threadKey, BroadcastFlowIntentModel broadcastFlowIntentModel, String str) {
        ImmutableList.Builder builderA0i = ECI.A0i(threadKey);
        A6P a6p = this.A01;
        FbUserSession fbUserSession = this.A00;
        if (str == null) {
            str = "";
        }
        Message messageA0J = a6p.A0J(fbUserSession, threadKey, str);
        ImmutableList immutableListA14 = threadKey.A15() ? ECF.A14(builderA0i, a6p.A0E(fbUserSession, messageA0J, threadKey, messageA0J.A18)) : ImmutableList.m411of((Object) messageA0J);
        C24750yX.A0C(immutableListA14);
        return immutableListA14;
    }

    @Override // p000X.HQH
    public /* bridge */ /* synthetic */ ImmutableList AL8(ThreadKey threadKey, BroadcastFlowIntentModel broadcastFlowIntentModel, String str) {
        C24750yX.A0G(threadKey, 0);
        ImmutableList immutableListM410of = (str == null || str.length() == 0) ? ImmutableList.m410of() : ImmutableList.m411of((Object) this.A01.A0J(this.A00, threadKey, str));
        C24750yX.A0C(immutableListM410of);
        return immutableListM410of;
    }

    @Override // p000X.HQH
    public Class BH7() {
        return AiActivityShareIntentModel.class;
    }
}
