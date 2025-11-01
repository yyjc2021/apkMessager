package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.base.Preconditions;

/* renamed from: X.GtR, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35502GtR implements HQI {
    public C35503GtS A00;
    public final FbUserSession A01;
    public final H30 A02;

    public C35502GtR(FbUserSession fbUserSession, H30 h30) {
        this.A01 = fbUserSession;
        Preconditions.checkNotNull(h30);
        this.A02 = h30;
        Preconditions.checkNotNull(h30.newMessage);
        Preconditions.checkNotNull(h30.newMessage.messageMetadata);
    }

    @Override // p000X.HQI
    public Long B16() {
        return this.A02.newMessage.messageMetadata.actorFbId;
    }

    @Override // p000X.HQI
    public HR6 B1m() {
        C35503GtS c35503GtS = this.A00;
        if (c35503GtS != null) {
            return c35503GtS;
        }
        C35503GtS c35503GtS2 = new C35503GtS(this.A01, this.A02.newMessage);
        this.A00 = c35503GtS2;
        return c35503GtS2;
    }

    @Override // p000X.HQI
    public Long BIq() {
        return this.A02.newMessage.messageMetadata.threadKey.threadFbId;
    }
}
