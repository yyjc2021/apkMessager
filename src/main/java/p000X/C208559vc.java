package p000X;

/* renamed from: X.9vc */
/* loaded from: classes5.dex */
public final class C208559vc {
    public final C273418w A00 = AbstractC93734aB.A0X();

    public final void A00(Integer num, String str, String str2, String str3, String str4) {
        String str5;
        AbstractC93754aD.A1L(num, str3);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), AbstractC93724aA.A00(304));
        if (c62112rgA0A.isSampled()) {
            switch (num.intValue()) {
                case 0:
                    str5 = "SENDER_AVATAR_CREATION_UPSELL_SHOWN";
                    break;
                case 1:
                    str5 = "SENDER_OPT_IN_UPSELL_SHOWN";
                    break;
                case 2:
                    str5 = "FEATURE_ENABLED_FROM_SENDER_OPT_IN_UPSELL";
                    break;
                case 3:
                    str5 = "THREAD_QUICK_REACTION_SET";
                    break;
                case 4:
                    str5 = "AVATAR_HOT_LIKE_SENT";
                    break;
                default:
                    str5 = "AVATAR_HOT_LIKE_FORWARDED";
                    break;
            }
            c62112rgA0A.A7f("action_name", C24750yX.A04(str5));
            c62112rgA0A.A7f(AbstractC56223RyW.A00(45), str3);
            c62112rgA0A.A7f("hot_like_size", str4);
            c62112rgA0A.A7f("emoji", str);
            c62112rgA0A.A7f("instruction_key_name", str2);
            c62112rgA0A.Beo();
        }
    }
}
