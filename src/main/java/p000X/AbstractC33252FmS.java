package p000X;

import android.os.Bundle;

/* renamed from: X.FmS, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33252FmS {
    public static final void A00(C0X0 c0x0, EnumC25946CKs enumC25946CKs, Integer num, String str, String str2, String str3) {
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("event_key", AbstractC33251FmR.A00(num));
        bundleA0G.putString("group_name", str);
        bundleA0G.putString("user_id", str2);
        bundleA0G.putString(AbstractC22351AkC.A00(11), enumC25946CKs != null ? enumC25946CKs.strVal : null);
        bundleA0G.putString("community_id", str3);
        c0x0.A1P("OmnipickerPublicGroupChatCreationScreenFragment_fragmentResult", bundleA0G);
    }
}
