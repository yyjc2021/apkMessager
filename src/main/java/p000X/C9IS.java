package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.9IS, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9IS extends C0JW implements InterfaceC118405he {

    /* renamed from: $t */
    public final int f685$t;
    public final Object A00;
    public final String A01;

    @NeverInline
    public C9IS(Integer num, String str, int i) {
        this.f685$t = i;
        if (i != 0) {
            C24750yX.A0H(num, 1, str);
        } else {
            C24750yX.A0G(num, 1);
        }
        this.A00 = num;
        this.A01 = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0022 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x000c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        int i;
        int i2;
        switch (this.f685$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                i = 0;
                if (obj instanceof C9IS) {
                    return false;
                }
                C9IS c9is = (C9IS) obj;
                return c9is.f685$t == i && this.A00 == c9is.A00 && C24750yX.areEqual(this.A01, c9is.A01);
            case 1:
                if (this == obj) {
                    return true;
                }
                i2 = 1;
                if (obj instanceof C9IS) {
                    return false;
                }
                C9IS c9is2 = (C9IS) obj;
                return c9is2.f685$t == i2 && C24750yX.areEqual(this.A01, c9is2.A01) && this.A00 == c9is2.A00;
            case 2:
                if (this == obj) {
                    return true;
                }
                i2 = 2;
                if (obj instanceof C9IS) {
                }
                break;
            default:
                if (this == obj) {
                    return true;
                }
                i = 3;
                if (obj instanceof C9IS) {
                }
                break;
        }
    }

    public int hashCode() {
        int iA03;
        int iA01;
        String strA00;
        int iHashCode;
        String str;
        String str2;
        switch (this.f685$t) {
            case 0:
                int iA012 = AnonymousClass001.A01(this.A00);
                switch (iA012) {
                    case 1:
                        str = "NULL_STATE_PILLS";
                        break;
                    case 2:
                        str = "SUGGESTED_PROMPT_PILLS";
                        break;
                    case 3:
                        str = "ICEBREAKERS";
                        break;
                    case 4:
                        str = "THREAD_SURFING_PROMPT";
                        break;
                    case 5:
                        str = "ASK_ANYTHING";
                        break;
                    case 6:
                        str = "META_AI_VOICE_CONVERSATION_STARTER";
                        break;
                    case 7:
                        str = "META_AI_TEXT_CONVERSATION_STARTER";
                        break;
                    case 8:
                        str = "META_AI_FAB_HINT";
                        break;
                    case 9:
                        str = "UNSET";
                        break;
                    default:
                        str = "PROMPT_LIBRARY";
                        break;
                }
                iA03 = (str.hashCode() + iA012) * 31;
                str2 = this.A01;
                if (str2 != null) {
                    iHashCode = str2.hashCode();
                    break;
                } else {
                    iHashCode = 0;
                    break;
                }
            case 1:
                iA03 = AbstractC93734aB.A03(this.A01);
                iA01 = AnonymousClass001.A01(this.A00);
                strA00 = 1 != iA01 ? "MESSENGER" : ECE.A00(109);
                iHashCode = strA00.hashCode() + iA01;
                break;
            case 2:
                iA03 = AbstractC93734aB.A03(this.A01);
                iA01 = AnonymousClass001.A01(this.A00);
                switch (iA01) {
                    case 1:
                        strA00 = "IN_PROGRESS";
                        break;
                    case 2:
                        strA00 = "ERROR";
                        break;
                    case 3:
                        strA00 = "SUCCESS";
                        break;
                    case 4:
                        strA00 = "UNSUPPORTED_LANGUAGE";
                        break;
                    default:
                        strA00 = "READY";
                        break;
                }
                iHashCode = strA00.hashCode() + iA01;
                break;
            default:
                int iA013 = AnonymousClass001.A01(this.A00);
                iA03 = ((1 != iA013 ? "YOUTUBE_VIDEO" : "YOUTUBE_SHORTS").hashCode() + iA013) * 31;
                str2 = this.A01;
                iHashCode = str2.hashCode();
                break;
        }
        return iA03 + iHashCode;
    }

    @NeverInline
    public C9IS(String str, Integer num, int i) {
        this.f685$t = 2;
        C24750yX.A0G(num, 2);
        this.A01 = str;
        this.A00 = num;
    }
}
