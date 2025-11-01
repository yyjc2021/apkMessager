package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.google.common.base.Function;

/* renamed from: X.KIy, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42726KIy implements Function {
    public final FbUserSession A00;
    public final /* synthetic */ JTO A01;

    public C42726KIy(FbUserSession fbUserSession, JTO jto) {
        this.A01 = jto;
        this.A00 = fbUserSession;
    }

    @Override // com.google.common.base.Function
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        return this.A01.A04.A09(this.A00, (MediaResource) obj);
    }
}
