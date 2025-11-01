package p000X;

/* renamed from: X.Fkq, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33153Fkq {
    public static C2A9 A00(EnumC32572FPw enumC32572FPw) {
        if (enumC32572FPw != null) {
            switch (enumC32572FPw) {
                case SENT_IN_GROUP:
                    return C2A9.A0L;
                case CANCELED_SENDER_RISK:
                case CANCELED_DECLINED:
                case CANCELED_RECIPIENT_RISK:
                case CANCELED_EXPIRED:
                case CANCELED_SAME_CARD:
                case CANCELED_CUSTOMER_SERVICE:
                case CANCELED_CHARGEBACK:
                case CANCELED_SYSTEM_FAIL:
                    return C2A9.A0K;
            }
        }
        return C2A9.A0J;
    }
}
