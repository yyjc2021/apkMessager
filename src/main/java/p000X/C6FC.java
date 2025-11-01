package p000X;

/* renamed from: X.6FC, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C6FC {
    public static final void A00(Integer num, Integer num2) {
        String str;
        C24750yX.A0G(num, 0);
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(1746));
        if (c62112rgA0A.isSampled()) {
            switch (num.intValue()) {
                case 0:
                    str = "START_LOAD";
                    break;
                case 1:
                    str = "LOADED_FACEBOOK_SHARE_WITH_YOU";
                    break;
                case 2:
                    str = "PROCESSED_REELS_QUEUE";
                    break;
                default:
                    str = "POG_IMPRESSION";
                    break;
            }
            c62112rgA0A.A7f("event", str);
            c62112rgA0A.A6X("reels_retrieved_count", num2 != null ? C18O.A0b(num2) : null);
            c62112rgA0A.A6Z("extra_attr", null);
            c62112rgA0A.Beo();
        }
    }
}
