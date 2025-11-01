package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;

/* renamed from: X.7p6, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C7p6 implements InterfaceC22189AhI {
    public final C273418w A02 = C273318u.A00(68592);
    public final C273418w A00 = C273518x.A00(16691);
    public final C273418w A01 = C273518x.A00(16758);

    /* JADX WARN: Removed duplicated region for block: B:32:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00de  */
    @Override // p000X.InterfaceC22189AhI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1282862g B3z(Context context, Integer num) {
        Integer num2;
        C40691qE c40691qE;
        String str;
        boolean zA06;
        C24750yX.A0G(context, 0);
        C24750yX.A0G(num, 1);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(context, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            num2 = C0RG.A00;
        } else if (iIntValue == 2) {
            num2 = C0RG.A01;
        } else if (iIntValue == 1) {
            num2 = C0RG.A0C;
        } else if (iIntValue == 3) {
            num2 = C0RG.A0N;
        } else {
            if (iIntValue != 4) {
                return null;
            }
            num2 = C0RG.A0Y;
        }
        C24750yX.A0G(fbUserSessionA06, 0);
        if (iIntValue == 0) {
            c40691qE = (C40691qE) this.A00.A00.get();
            str = "semi_free_messenger_placeholder";
        } else if (iIntValue == 2) {
            c40691qE = (C40691qE) this.A00.A00.get();
            str = "free_messenger_video_placeholder";
        } else {
            if (iIntValue != 1) {
                if (iIntValue == 3) {
                    zA06 = ((C2A6) this.A01.A00.get()).A01();
                } else if (iIntValue == 4) {
                    C40691qE c40691qE2 = ((C2A6) C273418w.A0D(this.A01)).A00;
                    if (c40691qE2.A03()) {
                        zA06 = true;
                        if (!c40691qE2.A06(C18M.A00(214))) {
                            zA06 = false;
                        }
                    }
                }
                AnonymousClass838 anonymousClass838 = (AnonymousClass838) this.A02.A00.get();
                if (zA06) {
                    C24750yX.A0G(num2, 2);
                    return new C1282862g(null, AnonymousClass838.A00(context, anonymousClass838, num2), null, null, null, null, null, false);
                }
                C24750yX.A0G(num2, 2);
                C36485HVc c36485HVcA01 = AnonymousClass838.A01(context, anonymousClass838, num2);
                Uri uriA00 = AnonymousClass838.A00(context, anonymousClass838, num2);
                C0M4 c0m4 = anonymousClass838.A01.A00;
                c0m4.get();
                C2CD c2cdA04 = C2F8.A01(C0CP.A00(C01903.placeholder_bg)).A04();
                c0m4.get();
                return new C1282862g(c36485HVcA01, uriA00, null, c2cdA04, null, null, Integer.valueOf(C01903.placeholder_bg), false);
            }
            c40691qE = (C40691qE) C273418w.A0D(this.A00);
            str = "free_messenger_gif_placeholder";
        }
        zA06 = c40691qE.A06(str);
        AnonymousClass838 anonymousClass8382 = (AnonymousClass838) this.A02.A00.get();
        if (zA06) {
        }
    }

    @Override // p000X.InterfaceC22189AhI
    public /* synthetic */ C1282862g B59(Context context, Photo photo) {
        return null;
    }

    @Override // p000X.InterfaceC22189AhI
    public C1282862g BAz(Context context, Integer num, Integer num2) {
        return null;
    }
}
