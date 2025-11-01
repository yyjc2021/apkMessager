package p000X;

import com.facebook.graphql.calls.GraphQlCallInput;

/* loaded from: classes9.dex */
public final class NyP implements InterfaceC50847OfJ {
    public final String A00;
    public final String A01;
    public final String A02;

    public NyP(String str, String str2, String str3) {
        this.A01 = str;
        this.A02 = str2;
        this.A00 = str3;
    }

    @Override // p000X.InterfaceC50847OfJ
    public C58472je AM8() {
        C58472je c58472jeA0H = AbstractC22352AkD.A0H(86);
        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, this.A01, "community_id");
        C06T.A00(c06tA0Q, this.A02, "fb_group_id");
        C06T.A00(c06tA0Q, this.A00, "thread_id");
        AbstractC22354AkF.A1B(c06tA0Q, c58472jeA0H, "community_messaging_context");
        return c58472jeA0H;
    }

    @Override // p000X.InterfaceC50847OfJ
    public Long Ad2() {
        return C18O.A0Z();
    }

    @Override // p000X.InterfaceC50469OUg
    public String BL8() {
        return AbstractC10760Rg.A13("type:CommunityMessaging|communityId:", this.A01, "|fbGroupId:", this.A02, "|threadId:", this.A00);
    }
}
