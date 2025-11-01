package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.message.click.logging.event.ShareButtonClickedEvent;
import com.facebook.xapp.messaging.threadview.model.botresponse.BotResponseMetadata;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes5.dex */
public final class AKH implements InterfaceC30531Og {
    public final FbUserSession A00;
    public final ThreadKey A01;
    public final Context A02;

    @NeverInline
    public AKH(Context context, FbUserSession fbUserSession, ThreadKey threadKey) {
        C18Q.A0W(context, threadKey, fbUserSession);
        this.A02 = context;
        this.A01 = threadKey;
        this.A00 = fbUserSession;
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C24750yX.A0I(interfaceC872644c, str);
        if (!str.equals("com.facebook.xapp.messaging.message.click.logging.event.ShareButtonClickedEvent")) {
            throw C18P.A0c(str);
        }
        ShareButtonClickedEvent shareButtonClickedEvent = (ShareButtonClickedEvent) interfaceC872644c;
        C24750yX.A0G(shareButtonClickedEvent, 0);
        C138236df c138236df = (C138236df) AbstractC29061Hl.A06(this.A00, 67155);
        ThreadKey threadKey = this.A01;
        InterfaceC164647mX interfaceC164647mX = shareButtonClickedEvent.A00;
        C83W c83w = C83W.CLICK;
        EnumC125845w6 enumC125845w6 = EnumC125845w6.A07;
        C24750yX.A0G(interfaceC164647mX, 2);
        BotResponseMetadata botResponseMetadataA0e = AbstractC165617oR.A0e(interfaceC164647mX);
        AbstractC187088rA abstractC187088rA = (AbstractC187088rA) interfaceC164647mX;
        C138236df.A01(c83w, enumC125845w6, null, threadKey, c138236df, abstractC187088rA.A05.A06, abstractC187088rA.A08, botResponseMetadataA0e != null ? botResponseMetadataA0e.A0E : null, abstractC187088rA.A02);
    }
}
