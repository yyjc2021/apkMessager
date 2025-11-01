package p000X;

import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.privacy.e2ee.EncryptedBlob;
import kotlin.jvm.functions.Function0;

/* renamed from: X.DnC, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29103DnC extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f1485$t;
    public final String A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29103DnC(String str, int i) {
        super(0);
        this.f1485$t = i;
        this.A00 = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.f1485$t) {
            case 0:
                C36822Hdq.A02.remove(this.A00);
                break;
            case 1:
                String str = this.A00;
                C24750yX.A0K(str, C18M.A00(EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1));
                return str;
            case 2:
                String strA0M = this.A00;
                if (strA0M.length() > 127) {
                    strA0M = AbstractC10760Rg.A0M(C24750yX.A05(strA0M, 0, 126), '\u2026');
                }
                C0T6.A01(strA0M, 1002497425);
                break;
            case 3:
                return this.A00;
            default:
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                GraphQlQueryParamSet.A00(AbstractC93734aB.A0Q(GraphQlCallInput.A02, this.A00, "prompt_id"), graphQlQueryParamSetA0U, "data");
                graphQlQueryParamSetA0U.A05("msgr_channel_prompt_submissions_paginating_first", 14);
                return C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(BNK.class, null, "MessengerBroadcastChannelPromptFetchResponsesQuery", null, "fbandroid", null, 925031484, 0, 1578899676L, 1578899676L, false, true));
        }
        return C0Es.A00;
    }
}
