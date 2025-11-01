package p000X;

/* renamed from: X.Jcu */
/* loaded from: classes8.dex */
public abstract class AbstractC41145Jcu {
    public static final String A00(EnumC39840Ivl enumC39840Ivl) {
        switch (AbstractC22359AkK.A03(enumC39840Ivl)) {
            case 0:
                return "BOT_FEEDBACK_POSITIVE";
            case 1:
                return "BOT_FEEDBACK_NEGATIVE";
            case 2:
                return "BOT_FEEDBACK_NEGATIVE_HELPFUL";
            case 3:
                return "BOT_FEEDBACK_NEGATIVE_ACCURATE";
            case 4:
                return "BOT_FEEDBACK_NEGATIVE_INTERESTING";
            case 5:
                return "BOT_FEEDBACK_NEGATIVE_SAFE";
            case 6:
                return "BOT_FEEDBACK_NEGATIVE_NOT_VISUALLY_APPEALING";
            case 7:
                return "BOT_FEEDBACK_NEGATIVE_OTHER";
            default:
                throw C18N.A16();
        }
    }

    public static final String A01(J1B j1b) {
        C24750yX.A0G(j1b, 0);
        if (j1b instanceof C39602Irs) {
            return "WRITE_WITH_AI";
        }
        if (j1b instanceof C39601Irr) {
            return "IMAGINE";
        }
        if (j1b instanceof C39598Iro) {
            return "AI_LOOKUP";
        }
        if ((j1b instanceof C39599Irp) || (j1b instanceof C39600Irq)) {
            return "CHAT_DEP_SHEET";
        }
        if (j1b instanceof C39603Irt) {
            return "TRANSPARENCY_AND_CONTROL_SIGNAL_FEEDBACK";
        }
        throw C18N.A16();
    }
}
