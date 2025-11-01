package p000X;

/* loaded from: classes8.dex */
public abstract class JH2 {
    public static final Integer A00(String str) {
        String str2;
        C24750yX.A0G(str, 0);
        for (Integer num : AbstractC22354AkF.A1b()) {
            switch (num.intValue()) {
                case 1:
                    str2 = "MEMU_FACE_CT_CHANGE";
                    break;
                case 2:
                    str2 = "MEMU_DETECTION_RESULT";
                    break;
                default:
                    str2 = "MEMU_EFFECT_READY";
                    break;
            }
            if (str2.equals(AbstractC93754aD.A0t(str))) {
                return num;
            }
        }
        return null;
    }
}
