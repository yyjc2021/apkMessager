package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.sharing.broadcastflow.intent.model.BroadcastFlowIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.ContactShareIntentModel;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Gst, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35472Gst implements HQH {
    public FbUserSession A00;
    public A6P A01;

    @Override // p000X.HQH
    public /* bridge */ /* synthetic */ ImmutableList AJU(ThreadKey threadKey, BroadcastFlowIntentModel broadcastFlowIntentModel, String str) {
        ImmutableList.Builder builderA0i = ECI.A0i(threadKey);
        A6P a6p = this.A01;
        FbUserSession fbUserSession = this.A00;
        Message messageA0J = a6p.A0J(fbUserSession, threadKey, str);
        ImmutableList immutableListM411of = (str == null || !threadKey.A15()) ? ImmutableList.m411of((Object) messageA0J) : ECF.A14(builderA0i, a6p.A0E(fbUserSession, messageA0J, threadKey, messageA0J.A18));
        C24750yX.A0C(immutableListM411of);
        return immutableListM411of;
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
        return ContactShareIntentModel.class;
    }
}
