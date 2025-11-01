package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.xapp.messaging.composer.avatar.viewer.event.AvatarStickerMenuLauncherEvent;
import com.facebook.xapp.messaging.threadview.model.sticker.StickerPackMetadata;
import redex.C$StoreFenceHelper;

/* renamed from: X.7tw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C168267tw implements InterfaceC22181AhA {
    public final C273418w A00;
    public final FbUserSession A01;
    public final C4H5 A02;

    public C168267tw(FbUserSession fbUserSession, C4H5 c4h5) {
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(c4h5, 2);
        this.A01 = fbUserSession;
        this.A02 = c4h5;
        this.A00 = C273318u.A00(68492);
    }

    @Override // p000X.InterfaceC22181AhA
    public int AX0(InterfaceC21908AcS interfaceC21908AcS) {
        return 2132017770;
    }

    @Override // p000X.InterfaceC22181AhA
    public boolean BVO(InterfaceC21908AcS interfaceC21908AcS) {
        C24750yX.A0G(interfaceC21908AcS, 0);
        StickerPackMetadata stickerPackMetadata = (StickerPackMetadata) ((C131016Ek) interfaceC21908AcS).A00.B09(C5WU.A00);
        return C24750yX.areEqual(stickerPackMetadata != null ? stickerPackMetadata.A05 : null, "2191329907595522") && ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36317483246236238L);
    }

    @Override // p000X.InterfaceC22181AhA
    public void Bud(Context context, View view, InterfaceC21908AcS interfaceC21908AcS) {
        Integer num;
        Long l;
        C4H5 c4h5;
        String str;
        InterfaceC164647mX interfaceC164647mXA0f = AbstractC165617oR.A0f(interfaceC21908AcS, 2);
        StickerPackMetadata stickerPackMetadataA0g = AbstractC165617oR.A0g(interfaceC164647mXA0f);
        C273418w.A0G(this.A00);
        FbUserSession fbUserSession = this.A01;
        if (stickerPackMetadataA0g != null) {
            num = stickerPackMetadataA0g.A01;
            l = stickerPackMetadataA0g.A02;
        } else {
            num = null;
            l = null;
        }
        AbstractC187088rA abstractC187088rA = (AbstractC187088rA) interfaceC164647mXA0f;
        D1B.A00(fbUserSession, Boolean.valueOf(abstractC187088rA.A0F), num, l, false);
        if (C18N.A1X(C1CO.A08(), 36326468317502581L)) {
            String str2 = abstractC187088rA.A05.A06;
            C24750yX.A0C(str2);
            if (interfaceC164647mXA0f instanceof C6EA) {
                str = ((C6EA) interfaceC164647mXA0f).A00.A0G;
                C24750yX.A0C(str);
                c4h5 = this.A02;
            } else {
                c4h5 = this.A02;
                str = stickerPackMetadataA0g != null ? stickerPackMetadataA0g.A04 : null;
                str = "";
            }
            String strA00 = AbstractC93724aA.A00(44);
            String strA002 = AbstractC36434HSp.A00(404);
            AvatarStickerMenuLauncherEvent avatarStickerMenuLauncherEvent = new AvatarStickerMenuLauncherEvent();
            avatarStickerMenuLauncherEvent.A00 = str2;
            avatarStickerMenuLauncherEvent.A03 = str;
            avatarStickerMenuLauncherEvent.A02 = str;
            avatarStickerMenuLauncherEvent.A04 = strA00;
            avatarStickerMenuLauncherEvent.A01 = strA002;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c4h5.ARf(avatarStickerMenuLauncherEvent);
        }
    }
}
