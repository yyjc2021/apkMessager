package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.chatheads.service.ChatHeadService;
import com.google.common.collect.ImmutableSet;

/* renamed from: X.TFd, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58432TFd {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ ChatHeadService A01;

    public C58432TFd(FbUserSession fbUserSession, ChatHeadService chatHeadService) {
        this.A01 = chatHeadService;
        this.A00 = fbUserSession;
    }

    public void A00() {
        ChatHeadService chatHeadService = this.A01;
        ImmutableSet immutableSet = ChatHeadService.A0x;
        ((C5VM) chatHeadService.A0Z.get()).A00(this.A00, "EXPANDED");
        C0M4 c0m4 = chatHeadService.A05;
        if (c0m4 != null) {
            ECF.A0M(c0m4).A08(new Runnable() { // from class: X.8pD
                public static final String __redex_internal_original_name = "ChatHeadService$4$$ExternalSyntheticLambda0";

                @Override // java.lang.Runnable
                public final void run() {
                    ChatHeadService chatHeadService2 = this.A00.A01;
                    ImmutableSet immutableSet2 = ChatHeadService.A0x;
                    if (chatHeadService2.A0X.A0R()) {
                        return;
                    }
                    ChatHeadService.A0o(chatHeadService2);
                }
            }, 500L);
        }
        ((AbstractC63092tJ) chatHeadService.A0c.get()).A0I("chat_head_expanded");
        ((AbstractC63092tJ) chatHeadService.A0Y.get()).A0G("chat_head_expanded");
    }

    public void A01() {
        ChatHeadService chatHeadService = this.A01;
        ImmutableSet immutableSet = ChatHeadService.A0x;
        ((C5VM) chatHeadService.A0Z.get()).A00(this.A00, "NOT_SHOWN");
        ChatHeadService.A0m(chatHeadService);
        ChatHeadService.A0p(chatHeadService);
    }
}
