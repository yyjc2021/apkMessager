package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.sharing.broadcastflow.intent.model.BroadcastFlowIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.TextShareIntentModel;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Gsw, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35475Gsw implements HQH {
    public FbUserSession A00;
    public A6P A01;

    @Override // p000X.HQH
    public /* bridge */ /* synthetic */ ImmutableList AJU(ThreadKey threadKey, BroadcastFlowIntentModel broadcastFlowIntentModel, String str) {
        C24750yX.A0G(threadKey, 0);
        return AbstractC93734aB.A0y(this.A01.A0J(this.A00, threadKey, str));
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
        return TextShareIntentModel.class;
    }
}
