package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import com.facebook.xapp.messaging.threadview.model.sticker.StickerPackMetadata;

/* loaded from: classes5.dex */
public final class AI8 implements InterfaceC22127AgD {
    public View A00;
    public FbUserSession A01;
    public C41710JmF A02;
    public MigColorScheme A03;
    public C93834aM A04;
    public C4H5 A05;
    public N1d A06;
    public boolean A07;

    @Override // p000X.InterfaceC22127AgD
    public void CEn(C41681s6 c41681s6, C6BA c6ba, C209489xe c209489xe, InterfaceC21908AcS interfaceC21908AcS) {
        String str;
        C6EA c6ea;
        Photo photo;
        AbstractC93754aD.A1K(c41681s6, interfaceC21908AcS);
        InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
        C5WU c5wu = C5WU.A00;
        StickerPackMetadata stickerPackMetadata = (StickerPackMetadata) interfaceC164647mX.B09(c5wu);
        if (stickerPackMetadata == null || (str = stickerPackMetadata.A04) == null) {
            return;
        }
        Integer num = (!(interfaceC164647mX instanceof C6EA) || (c6ea = (C6EA) interfaceC164647mX) == null || (photo = c6ea.A00) == null) ? null : photo.A0C;
        Integer num2 = C0RG.A01;
        boolean zA1W = C18O.A1W(num, num2);
        StickerPackMetadata stickerPackMetadata2 = (StickerPackMetadata) interfaceC164647mX.B09(c5wu);
        boolean zAreEqual = C24750yX.areEqual(stickerPackMetadata2 != null ? stickerPackMetadata2.A05 : null, "1107390527603029");
        if (!zA1W) {
            num2 = zAreEqual ? C0RG.A0C : C0RG.A00;
        }
        if (this.A00 != null) {
            this.A06.A01(this.A01, new C21398ALe(0, c41681s6, this, interfaceC21908AcS), num2, str, this.A07);
        }
    }

    @Override // p000X.InterfaceC22127AgD
    public /* synthetic */ void CEq(FbUserSession fbUserSession, InterfaceC21908AcS interfaceC21908AcS) {
    }
}
