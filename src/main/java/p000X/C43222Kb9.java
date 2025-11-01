package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import java.util.function.Consumer;

/* renamed from: X.Kb9, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43222Kb9 implements Consumer {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C37524HsJ A01;

    public C43222Kb9(FbUserSession fbUserSession, C37524HsJ c37524HsJ) {
        this.A01 = c37524HsJ;
        this.A00 = fbUserSession;
    }

    @Override // java.util.function.Consumer
    public /* bridge */ /* synthetic */ void accept(Object obj) {
        MediaResource mediaResource = (MediaResource) obj;
        C24750yX.A0G(mediaResource, 0);
        C37524HsJ.A00(this.A00, this.A01, mediaResource);
    }
}
