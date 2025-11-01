package p000X;

import com.meta.metaai.shared.model.MetaAILoggingParams;

/* renamed from: X.JkR, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41611JkR {
    public final C40933JYn A00;
    public final Integer A01;
    public final Integer A02;

    public /* synthetic */ C41611JkR(AnonymousClass473 anonymousClass473) {
        C40933JYn c40933JYnA00 = JHM.A00(anonymousClass473, new MetaAILoggingParams(EnumC40066Izg.THREAD_DETERMINISTIC, null, C18P.A0i(), C18O.A0e(), null, "thread_deterministic", null, null, null, null, null));
        C24750yX.A0G(c40933JYnA00, 3);
        this.A00 = c40933JYnA00;
        Integer num = C0RG.A05;
        this.A01 = num;
        this.A02 = num;
    }

    public static final String A00(Integer num) {
        switch (num.intValue()) {
            case 11:
                return "image";
            case 12:
            case 17:
            default:
                return "ask";
            case 13:
                return "summary";
            case 14:
                return "task";
            case 15:
                return "theme";
            case 16:
                return "suggested";
            case 18:
                return "poll";
        }
    }
}
