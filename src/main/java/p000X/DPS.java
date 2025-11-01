package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;

/* loaded from: classes6.dex */
public final class DPS implements EAX {
    public final /* synthetic */ C24517Bh4 A00;
    public final /* synthetic */ BVu A01;

    public DPS(C24517Bh4 c24517Bh4, BVu bVu) {
        this.A00 = c24517Bh4;
        this.A01 = bVu;
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x0007 A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String A00(String str) {
        String str2;
        switch (str.hashCode()) {
            case -2024772949:
                str2 = "PYMK_MESSENGER_PEOPLE_TAB_ALL";
                break;
            case -1498219108:
                str2 = "PYMK_MESSENGER_PEOPLE_TAB_ACTIVE";
                break;
            case -983246326:
                str2 = "PYMK_MESSENGER_PEOPLE_TAB_SCHOOL";
                break;
            case 196216071:
                str2 = "PYMK_MESSENGER_PEOPLE_TAB_HOMETOWN";
                break;
            case 1395004015:
                str2 = "PYMK_MESSENGER_PEOPLE_TAB_FRIEND_REQUESTS";
                break;
            case 1657206567:
                str2 = "PYMK_MESSENGER_PEOPLE_TAB_WORK";
                break;
            case 2117055143:
                str2 = "PYMK_MESSENGER_PEOPLE_TAB_CURRENT_CITY";
                break;
            default:
                return "PYMK_MESSENGER_PEOPLE_TAB";
        }
        if (str.equals(str2)) {
            return str2;
        }
    }

    @Override // p000X.EAX
    public void Bxu(String str) {
        C26173CVz c26173CVz = this.A00.A01;
        c26173CVz.A06.A00(EnumC131656Hr.A0v, c26173CVz.A02, str);
    }

    @Override // p000X.EAX
    public void CMM() {
        C24517Bh4 c24517Bh4 = this.A00;
        C26173CVz c26173CVz = c24517Bh4.A01;
        BVu bVu = this.A01;
        String str = c24517Bh4.A03;
        C24750yX.A0G(str, 1);
        EnumC25922CJu enumC25922CJu = bVu.A00;
        c26173CVz.A09.A02(EnumC25922CJu.A04, bVu);
        C477828k c477828k = (C477828k) C273418w.A0D(c26173CVz.A04);
        Context context = c26173CVz.A00;
        String str2 = bVu.A03;
        String strA00 = A00(str);
        C22490AmU c22490AmU = new C22490AmU(18, c26173CVz, bVu);
        C22472AmC c22472AmCA09 = C22472AmC.A09(bVu, c26173CVz, enumC25922CJu, 10);
        AbstractC93754aD.A1N(context, str2, 1);
        c477828k.A08(str, null, null, strA00, C24750yX.A07(str2), c22490AmU, c22472AmCA09);
    }

    @Override // p000X.EAX
    public void CMo(String str) {
        C26173CVz c26173CVz = this.A00.A01;
        c26173CVz.A06.A00(EnumC131656Hr.A0v, c26173CVz.A02, str);
    }

    @Override // p000X.EAX
    public void CST() {
        BVu bVu = this.A01;
        EnumC25922CJu enumC25922CJu = bVu.A00;
        EnumC25922CJu enumC25922CJu2 = EnumC25922CJu.A04;
        C24517Bh4 c24517Bh4 = this.A00;
        C26173CVz c26173CVz = c24517Bh4.A01;
        if (enumC25922CJu == enumC25922CJu2) {
            String str = c24517Bh4.A03;
            C24750yX.A0G(str, 1);
            EnumC25922CJu enumC25922CJu3 = bVu.A00;
            c26173CVz.A09.A02(EnumC25922CJu.A02, bVu);
            ((C477828k) C273418w.A0D(c26173CVz.A04)).A05(c26173CVz.A00, bVu.A03, str, new C22490AmU(19, c26173CVz, bVu), C22472AmC.A09(bVu, c26173CVz, enumC25922CJu3, 11));
            return;
        }
        String str2 = c24517Bh4.A03;
        C24750yX.A0G(str2, 1);
        EnumC25922CJu enumC25922CJu4 = bVu.A00;
        c26173CVz.A09.A02(EnumC25922CJu.A05, bVu);
        C477828k c477828k = (C477828k) C273418w.A0D(c26173CVz.A04);
        Context context = c26173CVz.A00;
        FbUserSession fbUserSession = c26173CVz.A02;
        String str3 = bVu.A03;
        String strA00 = A00(str2);
        C22490AmU c22490AmU = new C22490AmU(20, c26173CVz, bVu);
        C22472AmC c22472AmCA09 = C22472AmC.A09(bVu, c26173CVz, enumC25922CJu4, 12);
        C24750yX.A0G(context, 0);
        C24750yX.A0H(fbUserSession, 1, str3);
        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str3, "people_you_may_know_id");
        GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, strA00, "people_you_may_know_location");
        GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "input");
        C1E6.A0E(new C28533DcN(c22472AmCA09, c22490AmU, 10), AbstractC22361AkM.A0h(fbUserSession, graphQlQueryParamSetA0E, new C84803wu(BCH.class, "MsgrPeopleYouMayKnowBlacklistCoreMutation", null, "input", "fbandroid", -792942076, 384, 3844547545L, 3844547545L, false, true)), c477828k.A0A);
    }
}
