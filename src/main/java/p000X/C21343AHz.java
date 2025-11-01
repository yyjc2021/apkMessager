package p000X;

import android.content.Context;
import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.threadview.model.sticker.StickerPackMetadata;

/* renamed from: X.AHz, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21343AHz implements InterfaceC22127AgD {
    public FbUserSession A00;
    public ThreadKey A01;
    public C4H5 A02;
    public InterfaceC90084Ig A03;

    /* JADX WARN: Removed duplicated region for block: B:8:0x0033  */
    @Override // p000X.InterfaceC22127AgD
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CEn(C41681s6 c41681s6, C6BA c6ba, C209489xe c209489xe, InterfaceC21908AcS interfaceC21908AcS) {
        boolean z;
        int iA04 = AbstractC93754aD.A04(c41681s6, interfaceC21908AcS, 0);
        C4H5 c4h5 = this.A02;
        InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
        AbstractC165607oQ.A1U(C9ZB.A0j, c4h5, interfaceC164647mX);
        C0X0 c0x0BjJ = this.A03.BjJ();
        if (c0x0BjJ != null) {
            Context contextA00 = C41681s6.A00(c41681s6);
            AbstractC272018e.A07(contextA00, 98811);
            C6EC c6ec = (C6EC) interfaceC164647mX.B09(C1296068l.A00);
            if (c6ec != null) {
                z = c6ec.A00 > 0;
            }
            StickerPackMetadata stickerPackMetadataA0g = AbstractC165617oR.A0g(interfaceC164647mX);
            String str = stickerPackMetadataA0g != null ? stickerPackMetadataA0g.A04 : null;
            ThreadKey threadKey = this.A01;
            EnumC113315Th enumC113315Th = EnumC113315Th.A0P;
            AbstractC187088rA abstractC187088rA = (AbstractC187088rA) interfaceC164647mX;
            String str2 = abstractC187088rA.A08;
            String str3 = abstractC187088rA.A05.A06;
            C24750yX.A0C(str3);
            FbUserSession fbUserSession = this.A00;
            C18O.A1M(threadKey, iA04, str2);
            C24750yX.A0G(fbUserSession, 8);
            LiveData liveDataAU7 = ((E9N) C272118f.A01(65894)).AU7(threadKey);
            liveDataAU7.observeForever(new C34567Gbe(contextA00, c0x0BjJ, liveDataAU7, fbUserSession, enumC113315Th, str3, str2, str, z));
        }
    }

    @Override // p000X.InterfaceC22127AgD
    public /* synthetic */ void CEq(FbUserSession fbUserSession, InterfaceC21908AcS interfaceC21908AcS) {
    }
}
