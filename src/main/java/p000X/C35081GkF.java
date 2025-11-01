package p000X;

import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.chatheads.service.ChatHeadService;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableSet;

/* renamed from: X.GkF, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35081GkF implements C4Bx {
    public final /* synthetic */ Intent A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ ChatHeadService A02;
    public final /* synthetic */ String A03;

    public C35081GkF(Intent intent, FbUserSession fbUserSession, ChatHeadService chatHeadService, String str) {
        this.A02 = chatHeadService;
        this.A03 = str;
        this.A00 = intent;
        this.A01 = fbUserSession;
    }

    @Override // p000X.C4Bx
    public void CY1(User user) {
        ChatHeadService chatHeadService = this.A02;
        String str = this.A03;
        Intent intent = this.A00;
        FbUserSession fbUserSession = this.A01;
        ImmutableSet immutableSet = ChatHeadService.A0x;
        C112705Py c112705Py = (C112705Py) C1C7.A04(fbUserSession, 82990);
        Object objA04 = C1C7.A04(fbUserSession, 68027);
        C4H6 c4h6A00 = c112705Py.A00(user, false);
        C1E6.A0C(chatHeadService.A0d, new C35940H8e(intent, fbUserSession, chatHeadService, objA04, user, str, 0), c4h6A00);
    }

    @Override // p000X.C4Bx
    public void onFailure(Throwable th) {
        ChatHeadService chatHeadService = this.A02;
        ChatHeadService.A0K(this.A00, this.A01, chatHeadService, this.A03);
        chatHeadService.A09 = false;
    }
}
