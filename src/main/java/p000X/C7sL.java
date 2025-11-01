package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbavatar.config.AvatarConfigRepository;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.threadview.model.sticker.StickerPackMetadata;
import java.util.Calendar;
import java.util.concurrent.TimeUnit;

/* renamed from: X.7sL, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C7sL implements InterfaceC44631Kzp {
    public final C0K4 A00;

    public C7sL(C0K4 c0k4) {
        C24750yX.A0G(c0k4, 1);
        this.A00 = c0k4;
    }

    public static final boolean A00(C170317xO c170317xO, InterfaceC164647mX interfaceC164647mX, int i) {
        C24750yX.A0G(c170317xO, 0);
        if (i != 0 || !((AbstractC187088rA) interfaceC164647mX).A0F || !(interfaceC164647mX instanceof C113935Wc)) {
            return false;
        }
        C113935Wc c113935Wc = (C113935Wc) interfaceC164647mX;
        if (C24750yX.areEqual(c113935Wc.A03, "1414612202018851") && ((AbstractC187088rA) c113935Wc).A04 != C2ZY.A07 && ((C146096ru) c170317xO.A02.A00.get()).A09.get()) {
            return C9ZC.A09.A02(null, C273418w.A0B(((C209039wd) C273418w.A0D(c170317xO.A03)).A02)) < C18N.A0B(C1CO.A08(), 36601075641423527L);
        }
        return false;
    }

    public final boolean A01(C170317xO c170317xO, InterfaceC164647mX interfaceC164647mX, StickerPackMetadata stickerPackMetadata, int i) {
        C24750yX.A0G(c170317xO, 0);
        if (i != 0 || ((AbstractC187088rA) interfaceC164647mX).A0F) {
            return false;
        }
        return C24750yX.areEqual(stickerPackMetadata != null ? stickerPackMetadata.A05 : null, "2191329907595522") && !((C146096ru) C273418w.A0D(c170317xO.A02)).A09.get() && ((C209039wd) C273418w.A0D(c170317xO.A03)).A01(c170317xO.A06);
    }

    public final boolean A02(C170317xO c170317xO, InterfaceC164647mX interfaceC164647mX, StickerPackMetadata stickerPackMetadata, int i) {
        C24750yX.A0G(c170317xO, 0);
        if (i != 0 || ((AbstractC187088rA) interfaceC164647mX).A0F) {
            return false;
        }
        if (!C24750yX.areEqual(stickerPackMetadata != null ? stickerPackMetadata.A05 : null, "2191329907595522") || !((C146096ru) C273418w.A0D(c170317xO.A02)).A09.get()) {
            return false;
        }
        C141366jS c141366jS = ((AvatarConfigRepository) C273418w.A0D(c170317xO.A01)).A00;
        if ((c141366jS != null ? c141366jS.A03 : null) != C0RG.A00) {
            return false;
        }
        if ((stickerPackMetadata != null ? stickerPackMetadata.A01 : null) != C0RG.A01) {
            return false;
        }
        C209039wd c209039wd = (C209039wd) C273418w.A0D(c170317xO.A03);
        FbUserSession fbUserSession = c170317xO.A00;
        ThreadKey threadKey = c170317xO.A06;
        long timeInMillis = Calendar.getInstance().getTimeInMillis();
        if (!c209039wd.A03.contains(threadKey)) {
            C9ZC c9zc = C9ZC.A06;
            if (c9zc.A01(null, C273418w.A0B(c209039wd.A02)) + TimeUnit.DAYS.toMillis(1L) >= timeInMillis || c9zc.A02(threadKey, C273418w.A0B(c209039wd.A02)) >= 1 || c9zc.A02(null, C273418w.A0B(c209039wd.A02)) >= 3) {
                return false;
            }
            C273418w.A0G(c209039wd.A01);
            if (!C157607aJ.A00(fbUserSession)) {
                return false;
            }
        }
        return true;
    }

    @Override // p000X.InterfaceC44631Kzp
    public boolean BZY(InterfaceC21908AcS interfaceC21908AcS, int i) {
        C24750yX.A0G(interfaceC21908AcS, 0);
        InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
        StickerPackMetadata stickerPackMetadata = (StickerPackMetadata) interfaceC164647mX.B09(C5WU.A00);
        C0K4 c0k4 = this.A00;
        return A00((C170317xO) c0k4.getValue(), interfaceC164647mX, i) || A01((C170317xO) c0k4.getValue(), interfaceC164647mX, stickerPackMetadata, i) || A02((C170317xO) c0k4.getValue(), interfaceC164647mX, stickerPackMetadata, i);
    }
}
