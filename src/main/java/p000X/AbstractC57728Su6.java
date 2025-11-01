package p000X;

/* renamed from: X.Su6, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC57728Su6 {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 0:
                return "initial_voice_state_connecting";
            case 1:
                return "initial_voice_state_ambient";
            case 2:
                return "initial_voice_state_listening";
            case 3:
                return "initial_voice_state_thinking";
            case 4:
                return "initial_voice_state_responding";
            case 5:
                return "ended";
            default:
                return "failure";
        }
    }
}
