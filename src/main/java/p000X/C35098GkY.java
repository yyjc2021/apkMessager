package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.attachments.ImageAttachmentData;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.threadview.plugins.contextmenuitems.menuitems.CancelMenuItemPluginImplementation;
import com.facebook.p116ui.media.attachments.model.MediaResource;

/* renamed from: X.GkY, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35098GkY implements InterfaceC36372HPx {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ Message A01;
    public final /* synthetic */ InterfaceC141096ir A02;
    public final /* synthetic */ CancelMenuItemPluginImplementation A03;

    public C35098GkY(FbUserSession fbUserSession, Message message, InterfaceC141096ir interfaceC141096ir, CancelMenuItemPluginImplementation cancelMenuItemPluginImplementation) {
        this.A03 = cancelMenuItemPluginImplementation;
        this.A00 = fbUserSession;
        this.A02 = interfaceC141096ir;
        this.A01 = message;
    }

    @Override // p000X.InterfaceC36372HPx
    public void Bzp(Exception exc) {
    }

    @Override // p000X.InterfaceC36372HPx
    public void Bzu() {
        MediaResource mediaResource;
        CancelMenuItemPluginImplementation cancelMenuItemPluginImplementation = this.A03;
        InterfaceC141096ir interfaceC141096ir = this.A02;
        Message message = this.A01;
        if (((C83343tv) C273418w.A0D(cancelMenuItemPluginImplementation.A02)).A0H(message)) {
            C4GG c4ggA0m = ECI.A0m(((C83343tv) C273418w.A0D(cancelMenuItemPluginImplementation.A02)).A0E(message));
            while (c4ggA0m.hasNext()) {
                ImageAttachmentData imageAttachmentData = (ImageAttachmentData) c4ggA0m.next();
                if (imageAttachmentData != null && (mediaResource = imageAttachmentData.A09) != null) {
                    Uri uri = mediaResource.A0G;
                    if (uri != null) {
                        ((C2DT) C273418w.A0D(cancelMenuItemPluginImplementation.A03)).A0G(uri);
                    }
                    Uri uri2 = mediaResource.A0F;
                    if (uri2 != null) {
                        ((C2DT) C273418w.A0D(cancelMenuItemPluginImplementation.A03)).A0G(uri2);
                    }
                }
            }
        }
        Message messageAfZ = interfaceC141096ir.AfZ();
        if (messageAfZ == null || !messageAfZ.equals(message)) {
            return;
        }
        interfaceC141096ir.AFQ();
    }

    @Override // p000X.InterfaceC36372HPx
    public boolean D8h() {
        return false;
    }
}
