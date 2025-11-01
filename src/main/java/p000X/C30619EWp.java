package p000X;

import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.chatheads.service.ChatHeadService;
import java.util.List;
import java.util.concurrent.Executor;

/* renamed from: X.EWp, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30619EWp extends AbstractC68673Co {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ ChatHeadService A01;

    public C30619EWp(FbUserSession fbUserSession, ChatHeadService chatHeadService) {
        this.A01 = chatHeadService;
        this.A00 = fbUserSession;
    }

    @Override // p000X.AbstractC68673Co
    public Executor A00() {
        return C4aJ.A00;
    }

    @Override // p000X.AbstractC68673Co
    public void A01() throws Resources.NotFoundException {
        ChatHeadService chatHeadService = this.A01;
        FbUserSession fbUserSession = this.A00;
        ChatHeadService.A0h(fbUserSession, chatHeadService);
        List<G06> list = chatHeadService.A0e;
        for (G06 g06 : list) {
            ChatHeadService.A0I(g06.A01, fbUserSession, chatHeadService, g06.A00);
        }
        list.clear();
        chatHeadService.A04 = null;
    }
}
