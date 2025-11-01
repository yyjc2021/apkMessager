package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;

/* renamed from: X.Gln, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35173Gln implements HP8 {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ HP4 A01;
    public final /* synthetic */ GIU A02;
    public final /* synthetic */ ThreadKey A03;
    public final /* synthetic */ String A04;

    public C35173Gln(FbUserSession fbUserSession, HP4 hp4, GIU giu, ThreadKey threadKey, String str) {
        this.A02 = giu;
        this.A00 = fbUserSession;
        this.A01 = hp4;
        this.A03 = threadKey;
        this.A04 = str;
    }

    @Override // p000X.HP8
    public void CCL() {
    }

    @Override // p000X.HP8
    public void CCj(MessagesCollection messagesCollection) {
        ImmutableList immutableList = messagesCollection.A01;
        if (immutableList.isEmpty()) {
            return;
        }
        GIU giu = this.A02;
        FbUserSession fbUserSession = this.A00;
        ArrayList arrayListA00 = GIU.A00(immutableList);
        GIU.A01(fbUserSession, this.A01, giu, this.A03, C18N.A0c(), this.A04, arrayListA00);
    }
}
