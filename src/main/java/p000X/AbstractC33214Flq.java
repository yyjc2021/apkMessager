package p000X;

/* renamed from: X.Flq, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33214Flq {
    public static final FOC A00(Integer num) {
        C24750yX.A0G(num, 0);
        switch (num.intValue()) {
            case 0:
            case 1:
            case 2:
                return FOC.COMMUNITIES;
            case 3:
                return FOC.FACEBOOK_GROUPS;
            case 4:
            default:
                return FOC.OTHER;
            case 5:
                return FOC.MORE;
            case 6:
                return FOC.CHATS;
            case 7:
                return FOC.FACEBOOK_SHORTCUTS;
        }
    }
}
