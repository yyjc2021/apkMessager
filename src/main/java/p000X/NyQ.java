package p000X;

import com.facebook.graphql.calls.GraphQlCallInput;

/* loaded from: classes9.dex */
public final class NyQ implements InterfaceC50847OfJ {
    public final Integer A00;
    public final String A01;
    public final String A02;

    public NyQ(String str, Integer num, String str2) {
        this.A01 = str;
        this.A02 = str2;
        this.A00 = num;
    }

    @Override // p000X.InterfaceC50847OfJ
    public C58472je AM8() {
        C58472je c58472jeA0H = AbstractC22352AkD.A0H(86);
        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, this.A01, "customer_id");
        C06T.A00(c06tA0Q, this.A02, "page_id");
        C06T.A00(c06tA0Q, this.A00, "conversation_depth");
        AbstractC22354AkF.A1B(c06tA0Q, c58472jeA0H, "messenger_p2b_thread_context");
        return c58472jeA0H;
    }

    @Override // p000X.InterfaceC50847OfJ
    public Long Ad2() {
        return C18O.A0Z();
    }

    @Override // p000X.InterfaceC50469OUg
    public String BL8() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("type:ConversationFeedback|pageId:");
        sbA0k.append(this.A02);
        sbA0k.append("|customerId:");
        sbA0k.append(this.A01);
        sbA0k.append("|conversationDepth:");
        return AnonymousClass001.A0b(this.A00, sbA0k);
    }
}
