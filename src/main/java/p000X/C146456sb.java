package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.stickers.model.Sticker;
import com.facebook.xapp.messaging.composer.sticker.event.RemoveRecentStickerLoggingEvent;
import redex.C$StoreFenceHelper;

/* renamed from: X.6sb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C146456sb implements HOY {
    public final EBH A00;
    public final FbUserSession A01;

    public C146456sb(FbUserSession fbUserSession, EBH ebh) {
        this.A01 = fbUserSession;
        this.A00 = ebh;
    }

    @Override // p000X.HOY
    public void CEo(Context context, View view, C0X0 c0x0, Sticker sticker, InterfaceC22548AnS interfaceC22548AnS) {
        boolean zA0V = C24750yX.A0V(sticker, context);
        EBH ebh = this.A00;
        if (ebh != null) {
            RemoveRecentStickerLoggingEvent removeRecentStickerLoggingEvent = new RemoveRecentStickerLoggingEvent();
            removeRecentStickerLoggingEvent.A00 = sticker;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            ebh.ARc(removeRecentStickerLoggingEvent);
        }
        N0N n0n = (N0N) AbstractC272018e.A07(context, 131906);
        C21304AGk c21304AGk = new C21304AGk(sticker, this);
        FbUserSession fbUserSession = this.A01;
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("removeRecentSticker", sticker);
        C1EZ c1ezA00 = C1ER.A00(((BlueServiceOperationFactory) n0n.A01.get()).newInstance("remove_sticker_by_id", bundleA0G, fbUserSession), zA0V);
        C9CO c9co = new C9CO(c21304AGk, n0n, 2);
        n0n.A00 = new C475727j(c9co, c1ezA00);
        C1E6.A0C(n0n.A03, c9co, c1ezA00);
    }
}
