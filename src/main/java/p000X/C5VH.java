package p000X;

import com.facebook.messaging.chatheads.service.ChatHeadService;
import com.google.common.collect.ImmutableSet;

/* renamed from: X.5VH, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5VH extends AbstractC70923Ob {
    public final /* synthetic */ ChatHeadService A00;

    public C5VH(ChatHeadService chatHeadService) {
        this.A00 = chatHeadService;
    }

    @Override // p000X.AbstractC70923Ob
    public void A01(C1A9 c1a9, int i) {
        ChatHeadService chatHeadService = this.A00;
        ImmutableSet immutableSet = ChatHeadService.A0x;
        C0M4 c0m4 = chatHeadService.A05;
        if (c0m4 != null) {
            ((C1CI) c0m4.get()).A04(new Runnable() { // from class: X.H9g
                public static final String __redex_internal_original_name = "ChatHeadService$2$$ExternalSyntheticLambda0";

                @Override // java.lang.Runnable
                public final void run() {
                    ChatHeadService.A0n(this.A00.A00);
                }
            });
        }
    }
}
