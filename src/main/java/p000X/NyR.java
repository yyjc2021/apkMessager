package p000X;

import com.facebook.graphql.calls.GraphQlCallInput;

/* loaded from: classes9.dex */
public final class NyR implements InterfaceC50847OfJ {
    public final Integer A00;
    public final String A01;
    public final String A02;

    public NyR(Integer num, String str, String str2) {
        this.A00 = num;
        this.A02 = str;
        this.A01 = str2;
    }

    @Override // p000X.InterfaceC50847OfJ
    public C58472je AM8() {
        C58472je c58472jeA0H = AbstractC22352AkD.A0H(86);
        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, this.A00, "conversation_depth");
        C06T.A00(c06tA0Q, this.A01, "page_id");
        C06T.A00(c06tA0Q, this.A02, "customer_id");
        AbstractC22354AkF.A1B(c06tA0Q, c58472jeA0H, "messenger_p2b_thread_context");
        return c58472jeA0H;
    }

    @Override // p000X.InterfaceC50847OfJ
    public Long Ad2() {
        return null;
    }

    @Override // p000X.InterfaceC50469OUg
    public String BL8() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("type:MarketingMessageOptIn|conversationDepth:");
        sbA0k.append(this.A00);
        sbA0k.append("|customerId:");
        sbA0k.append(this.A02);
        sbA0k.append("|pageId:");
        return AnonymousClass001.A0e(this.A01, sbA0k);
    }
}
