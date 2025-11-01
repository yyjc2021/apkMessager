package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.blocking.p028ui.ManageMessagesFragment;
import com.google.common.collect.ImmutableList;

/* renamed from: X.DQt */
/* loaded from: classes6.dex */
public final class C28221DQt implements InterfaceC50463OTx {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ ManageMessagesFragment A01;
    public final /* synthetic */ C34356GJr A02;

    public C28221DQt(FbUserSession fbUserSession, ManageMessagesFragment manageMessagesFragment, C34356GJr c34356GJr) {
        this.A01 = manageMessagesFragment;
        this.A02 = c34356GJr;
        this.A00 = fbUserSession;
    }

    @Override // p000X.InterfaceC50463OTx
    public ImmutableList Az2() {
        return ImmutableList.m411of((Object) new C22805Ary(null, new C28222DQu(0, this.A00, this, this.A02), 1, 2132034111, 0, 0, false));
    }
}
