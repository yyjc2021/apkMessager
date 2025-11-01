package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.orca.R$drawable.C01903;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.838 */
/* loaded from: classes5.dex */
public final class AnonymousClass838 {
    public final C273418w A00 = C273518x.A00(16691);
    public final C273418w A01 = C273518x.A00(16758);

    @NeverInline
    public static final Uri A00(Context context, AnonymousClass838 anonymousClass838, Integer num) {
        if (num == C0RG.A01) {
            num = C0RG.A00;
        }
        if (A01(context, anonymousClass838, num) == null) {
            return null;
        }
        anonymousClass838.A01.A00.get();
        return C2F8.A00(C01903.placeholder_bg).A04().A05;
    }

    public static final C36485HVc A01(Context context, AnonymousClass838 anonymousClass838, Integer num) {
        Integer num2;
        C24750yX.A0G(num, 2);
        int iIntValue = num.intValue();
        C0M4 c0m4 = anonymousClass838.A00.A00;
        C40691qE c40691qE = (C40691qE) c0m4.get();
        switch (iIntValue) {
            case 0:
                if (c40691qE.A05("semi_free_messenger_placeholder")) {
                    num2 = C0RG.A00;
                    C24750yX.A0G(num2, 2);
                    return new C36485HVc(context, num2);
                }
                return null;
            case 1:
                if (c40691qE.A05("free_messenger_video_placeholder")) {
                    num2 = C0RG.A0C;
                    C24750yX.A0G(num2, 2);
                    return new C36485HVc(context, num2);
                }
                return null;
            case 2:
                if (c40691qE.A05("free_messenger_gif_placeholder")) {
                    num2 = C0RG.A0Y;
                    C24750yX.A0G(num2, 2);
                    return new C36485HVc(context, num2);
                }
                return null;
            case 3:
                if (c40691qE.A03() && ((C40691qE) c0m4.get()).A05("zero_messaging_stickers_placeholder")) {
                    num2 = C0RG.A0j;
                    C24750yX.A0G(num2, 2);
                    return new C36485HVc(context, num2);
                }
                return null;
            default:
                if (c40691qE.A03() && ((C40691qE) c0m4.get()).A05(C18M.A00(214))) {
                    num2 = C0RG.A0u;
                    C24750yX.A0G(num2, 2);
                    return new C36485HVc(context, num2);
                }
                return null;
        }
    }
}
