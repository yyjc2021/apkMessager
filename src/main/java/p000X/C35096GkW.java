package p000X;

import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.messaging.attachments.ImageAttachmentData;
import com.facebook.messaging.deletemessage.p040ui.DeleteMessagesDialogFragment;
import com.facebook.messaging.model.messages.Message;
import com.facebook.p116ui.media.attachments.model.MediaResource;

/* renamed from: X.GkW, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35096GkW implements InterfaceC36372HPx {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ DeleteMessagesDialogFragment A01;

    public C35096GkW(FbUserSession fbUserSession, DeleteMessagesDialogFragment deleteMessagesDialogFragment) {
        this.A01 = deleteMessagesDialogFragment;
        this.A00 = fbUserSession;
    }

    @Override // p000X.InterfaceC36372HPx
    public void Bzp(Exception exc) {
        DeleteMessagesDialogFragment deleteMessagesDialogFragment = this.A01;
        deleteMessagesDialogFragment.A0z();
        G4E g4e = deleteMessagesDialogFragment.A04;
        if (g4e != null) {
            boolean z = ((ServiceException) exc).errorCode != EnumC37701k2.CONNECTION_FAILURE;
            C6U6 c6u6 = g4e.A04;
            Resources resources = g4e.A01;
            C24750yX.A0F(resources);
            c6u6.A00 = ((C125865w9) c6u6.A0K.get()).A01(c6u6.A01, new GRP(null, null, null, resources.getString(z ? 2132034945 : 2132034944), resources.getString(2132034946), AbstractC165627oS.A0o(c6u6.A08).Ajy()));
            AbstractC93744aC.A0O(c6u6.A0I).flowEndFail(g4e.A00, "DeleteMenuItem::openDeleteMessageDialogFragment::onDeleteFailure", exc.toString());
        }
    }

    @Override // p000X.InterfaceC36372HPx
    public void Bzu() {
        MediaResource mediaResource;
        DeleteMessagesDialogFragment deleteMessagesDialogFragment = this.A01;
        FbUserSession fbUserSession = this.A00;
        deleteMessagesDialogFragment.A0z();
        G4E g4e = deleteMessagesDialogFragment.A04;
        if (g4e != null) {
            C6U6 c6u6 = g4e.A04;
            InterfaceC141096ir interfaceC141096ir = g4e.A03;
            Message message = g4e.A02;
            ((C6UZ) C273418w.A0D(c6u6.A05)).A03(c6u6.A02, message);
            C0M4 c0m4 = c6u6.A04.A00;
            if (((C83343tv) c0m4.get()).A0H(message)) {
                C4GG c4ggA0m = ECI.A0m(((C83343tv) c0m4.get()).A0E(message));
                while (c4ggA0m.hasNext()) {
                    ImageAttachmentData imageAttachmentData = (ImageAttachmentData) c4ggA0m.next();
                    if (imageAttachmentData != null && (mediaResource = imageAttachmentData.A09) != null) {
                        Uri uri = mediaResource.A0G;
                        if (uri != null) {
                            ((C2DT) C273418w.A0D(c6u6.A0C)).A0G(uri);
                        }
                        Uri uri2 = mediaResource.A0F;
                        if (uri2 != null) {
                            ((C2DT) C273418w.A0D(c6u6.A0C)).A0G(uri2);
                        }
                    }
                }
            }
            Message messageAfZ = interfaceC141096ir.AfZ();
            if (messageAfZ != null && messageAfZ.equals(message)) {
                interfaceC141096ir.AFQ();
            }
            if (!((C54182bI) C272118f.A01(67425)).A00(message.A0V)) {
                AbstractC165617oR.A1T(ECF.A10(c6u6.A03), 2132025860);
            }
            AbstractC93744aC.A0O(c6u6.A0I).flowEndSuccess(g4e.A00);
            if (deleteMessagesDialogFragment.getContext() != null) {
                AbstractC272018e.A05(68485);
                if (C31481Sx.A00()) {
                    return;
                }
            }
            Bundle bundle = deleteMessagesDialogFragment.mArguments;
            if (bundle == null || !bundle.getBoolean("isCutoverThread", false)) {
                return;
            }
            C271918d c271918dA00 = C271918d.A00(147741);
            Message message2 = deleteMessagesDialogFragment.A02;
            if (message2 == null) {
                C24750yX.A0O("messageToDeleteFromArguments");
                throw C0RU.createAndThrow();
            }
            String str = message2.A1f;
            if (str == null || str.length() == 0) {
                return;
            }
            c271918dA00.get();
            ((C112695Px) AbstractC272018e.A07(deleteMessagesDialogFragment.requireContext(), 82912)).A05(fbUserSession, ECr.A00(fbUserSession, 25), str);
        }
    }

    @Override // p000X.InterfaceC36372HPx
    public boolean D8h() {
        DeleteMessagesDialogFragment deleteMessagesDialogFragment = this.A01;
        return deleteMessagesDialogFragment.getContext() != null && deleteMessagesDialogFragment.isVisible() && deleteMessagesDialogFragment.isResumed();
    }
}
