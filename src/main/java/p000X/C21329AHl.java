package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.time.AwakeTimeSinceBootClock;
import com.facebook.xapp.messaging.composer.bump.event.SendBumpEvent;
import com.facebook.xapp.messaging.threadview.model.sticker.StickerPackMetadata;
import redex.C$StoreFenceHelper;

/* renamed from: X.AHl, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21329AHl implements InterfaceC22127AgD {
    public C4H5 A00;

    @Override // p000X.InterfaceC22127AgD
    public void CEn(C41681s6 c41681s6, C6BA c6ba, C209489xe c209489xe, InterfaceC21908AcS interfaceC21908AcS) {
        String str;
        C24750yX.A0G(interfaceC21908AcS, 2);
        C4H5 c4h5 = this.A00;
        InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
        C24750yX.A0G(interfaceC164647mX, 0);
        C6m0 c6m0 = (C6m0) interfaceC164647mX.B09(C1298369i.A00);
        if (c6m0 == null || (str = c6m0.A00) == null) {
            str = ((AbstractC187088rA) interfaceC164647mX).A08;
        }
        StickerPackMetadata stickerPackMetadataA0g = AbstractC165617oR.A0g(interfaceC164647mX);
        String str2 = C6EU.A00(interfaceC164647mX).A00;
        C24750yX.A0G(str, 0);
        C24750yX.A0G(str2, 2);
        long jNowNanos = AwakeTimeSinceBootClock.INSTANCE.nowNanos();
        SendBumpEvent sendBumpEvent = new SendBumpEvent();
        sendBumpEvent.A02 = str;
        sendBumpEvent.A00 = jNowNanos;
        sendBumpEvent.A01 = stickerPackMetadataA0g;
        sendBumpEvent.A03 = str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c4h5.ARf(sendBumpEvent);
    }

    @Override // p000X.InterfaceC22127AgD
    public /* synthetic */ void CEq(FbUserSession fbUserSession, InterfaceC21908AcS interfaceC21908AcS) {
    }
}
