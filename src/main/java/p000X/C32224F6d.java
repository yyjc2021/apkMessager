package p000X;

import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.attachments.ImageAttachmentData;
import com.facebook.messaging.integrity.frx.selectmessages.SelectMessagesFragment;
import com.facebook.messaging.media.viewer.fragment.FullScreenPictureViewDialogFragment;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.F6d, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32224F6d extends C183748kl {
    public final /* synthetic */ C33782Fvd A00;

    public C32224F6d(C33782Fvd c33782Fvd) {
        this.A00 = c33782Fvd;
    }

    @Override // p000X.C183748kl, p000X.InterfaceC22117Afz
    public void CJp(ImageAttachmentData imageAttachmentData, C181488gO c181488gO) {
        String string;
        String str;
        C24750yX.A0G(imageAttachmentData, 1);
        SelectMessagesFragment selectMessagesFragment = this.A00.A00;
        F0h f0h = selectMessagesFragment.A03;
        if (f0h == null) {
            str = "presenter";
        } else {
            FbUserSession fbUserSession = selectMessagesFragment.A00;
            if (fbUserSession != null) {
                ThreadSummary threadSummary = f0h.A06;
                if (threadSummary != null) {
                    String strA03 = ((FhC) AbstractC93744aC.A0f(f0h.A00, 98803)).A03(fbUserSession, threadSummary);
                    Uri uri = imageAttachmentData.A06.A01;
                    if (uri == null || ((EDI) f0h).A00 == null) {
                        return;
                    }
                    Fragment fragment = (Fragment) f0h.A04();
                    if (strA03 == null) {
                        strA03 = "";
                    }
                    String strA032 = C24750yX.A03(uri);
                    C0X0 c0x0A0C = AbstractC22355AkG.A0C(fragment);
                    if (c0x0A0C.A0a("image_view_fragment") == null) {
                        Bundle bundleA0G = C18N.A0G();
                        String strA00 = AbstractC22351AkC.A00(176);
                        bundleA0G.putString(strA00, strA032);
                        bundleA0G.putString("picture_title", strA03);
                        if (!bundleA0G.containsKey(strA00) || (string = bundleA0G.getString(strA00)) == null || string.length() == 0) {
                            throw AnonymousClass001.A0P("Picture URI cannot be null or empty");
                        }
                        FullScreenPictureViewDialogFragment fullScreenPictureViewDialogFragment = new FullScreenPictureViewDialogFragment();
                        fullScreenPictureViewDialogFragment.setArguments(bundleA0G);
                        fullScreenPictureViewDialogFragment.A0x(c0x0A0C, "image_view_fragment");
                        return;
                    }
                    return;
                }
                return;
            }
            str = "fbUserSession";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
