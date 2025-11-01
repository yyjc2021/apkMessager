package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;

/* loaded from: classes8.dex */
public abstract class JHV {
    public static String A00(Integer num) {
        if (num == null) {
            return StrictModeDI.empty;
        }
        switch (num.intValue()) {
            case 1:
                return "TASK";
            case 2:
                return "MUSIC";
            case 3:
                return "WRITE_WITH_AI";
            case 4:
                return "AI_LOOKUP";
            case 5:
                return "AI_PLANNER";
            case 6:
                return "THREAD_PROMPT_SHEET";
            case 7:
                return "PERSISTENT_PROMPT_SHEET";
            case 8:
                return "SIDE_BY_SIDE_SURVEY_SHEET";
            case 9:
                return "CONTEXTUAL_TASK";
            case 10:
                return "PEOPLE_SUMMARY";
            case 11:
                return "PSI_VIEW_MESSAGES";
            case 12:
                return "META_AI_INSTALL";
            case 13:
                return "P13N_TRANSPARENCY";
            case 14:
                return "AI_MEDIA";
            case 15:
                return "DEP_ASK_META_AI_SHEET";
            default:
                return "ARTIFACT";
        }
    }
}
