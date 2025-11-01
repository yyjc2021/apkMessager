package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.wearable.common.comms.hera.host.applinks.AppLinksTransportProvider;

/* renamed from: X.Lua, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46242Lua extends AbstractC44836L7t {
    public MediaResource A00;
    public final C0M4 A01;
    public final C0M4 A02;
    public final FbUserSession A03;

    public C46242Lua(FbUserSession fbUserSession, MediaResource mediaResource) {
        super(AppLinksTransportProvider.DATAX_OUTGOING_MTU, 880640, 30, 10);
        this.A01 = C271818c.A00(132611);
        this.A02 = C271818c.A00(114957);
        this.A00 = mediaResource;
        this.A03 = fbUserSession;
    }
}
