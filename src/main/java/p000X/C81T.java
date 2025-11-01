package p000X;

/* renamed from: X.81T, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class C81T {
    public static final EnumC198429Yx A00(C9IS c9is) {
        Number number;
        if (c9is != null && (number = (Number) c9is.A00) != null) {
            switch (number.intValue()) {
                case 0:
                case 1:
                case 3:
                    return EnumC198429Yx.NULL_STATE_PROMPT;
                case 2:
                    return EnumC198429Yx.THREADVIEW_SUGGESTED_PROMPT;
                case 4:
                    return EnumC198429Yx.THREAD_SURFING_PROMPT;
                case 6:
                    return EnumC198429Yx.META_AI_VOICE_CONVERSATION_STARTER;
                case 7:
                    return EnumC198429Yx.META_AI_TEXT_CONVERSATION_STARTER;
                case 8:
                    return EnumC198429Yx.META_AI_FAB_HINT;
            }
        }
        return EnumC198429Yx.USER_INPUT_PROMPT;
    }

    public static final EnumC198429Yx A01(InterfaceC164647mX interfaceC164647mX, boolean z) {
        if (z) {
            return interfaceC164647mX instanceof C5W2 ? A00((C9IS) ((AbstractC187088rA) interfaceC164647mX).B09(C28484Dba.A00)) : EnumC198429Yx.USER_INPUT_PROMPT;
        }
        return null;
    }
}
