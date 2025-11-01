package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.threadview.model.sticker.StickerPackMetadata;

/* renamed from: X.AHs, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21336AHs implements InterfaceC22127AgD {
    public View A00;
    public InterfaceC22548AnS A01;

    @Override // p000X.InterfaceC22127AgD
    public void CEn(C41681s6 c41681s6, C6BA c6ba, C209489xe c209489xe, InterfaceC21908AcS interfaceC21908AcS) {
        String str;
        AbstractC93754aD.A1K(c41681s6, interfaceC21908AcS);
        StickerPackMetadata stickerPackMetadataA0r = AbstractC165637oT.A0r(interfaceC21908AcS);
        if (stickerPackMetadataA0r == null || (str = stickerPackMetadataA0r.A04) == null || str.length() == 0) {
            return;
        }
        C34376GKp c34376GKp = (C34376GKp) AbstractC272018e.A05(101275);
        Context context = c41681s6.A0C;
        AbstractC165637oT.A12(context);
        c34376GKp.A02(context, this.A00, this.A01, str);
    }

    @Override // p000X.InterfaceC22127AgD
    public /* synthetic */ void CEq(FbUserSession fbUserSession, InterfaceC21908AcS interfaceC21908AcS) {
    }
}
