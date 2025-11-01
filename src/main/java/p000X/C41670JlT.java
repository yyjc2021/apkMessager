package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.rapidreporting.model.DialogConfig;
import com.facebook.rapidreporting.model.DialogStateData;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import java.util.HashMap;

/* renamed from: X.JlT */
/* loaded from: classes8.dex */
public final class C41670JlT {
    public static final CallerContext A02 = CallerContext.A0B("ReportingCoordinator");
    public InterfaceC76673fl A00;
    public C41800Jnn A01;

    /* JADX WARN: Removed duplicated region for block: B:34:0x0016  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x003c A[PHI: r5
      0x003c: PHI (r5v2 boolean) = (r5v0 boolean), (r5v0 boolean), (r5v3 boolean) binds: [B:40:0x0037, B:42:0x003a, B:38:0x0034] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A00(String str, String str2) {
        boolean z;
        boolean z2;
        boolean z3;
        if (str2 == null) {
            str2 = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
        }
        if (!str2.equals("REPORT_AD_BUTTON")) {
            z = str2.equals("HIDE_AD_BUTTON");
        }
        boolean zA1X = C18N.A1X(C1CO.A08(), 36324986553915431L);
        boolean zA1X2 = C18N.A1X(C1CO.A08(), 36324986553653285L);
        if (z) {
            z2 = true;
            if (!zA1X) {
                z2 = false;
                if (!z) {
                    z3 = zA1X2;
                }
            }
        }
        return (z2 || z3) && (C18N.A0v(C1CO.A08(), 36887936507250448L).contains(str.concat(":").concat(str2)) ^ true);
    }

    public void A01(Context context, FbUserSession fbUserSession, DialogConfig dialogConfig) {
        String str = dialogConfig.A03;
        String str2 = dialogConfig.A02;
        if (A00(str, str2) && dialogConfig.A04 != null) {
            AbstractC272018e.A09(this.A00, 115286);
            throw AnonymousClass001.A0q("Forget to import FbBloksHostProvider or another implementation of FbBloksHostFactory into your app?");
        }
        C41800Jnn c41800Jnn = this.A01;
        c41800Jnn.A00 = context;
        c41800Jnn.A01 = fbUserSession;
        c41800Jnn.A0B.A00 = context;
        c41800Jnn.A0A = new DialogStateData(dialogConfig);
        String str3 = dialogConfig.A04;
        if (str3 != null) {
            c41800Jnn.A04.get();
            if (str2 != null) {
                C41017Jao.A00("entry_point", str2);
            }
            if (str != null) {
                C41017Jao.A00("surface", str);
            }
            C41017Jao.A00("object_id", str3);
        }
        String str4 = dialogConfig.A05;
        if (str4 != null) {
            c41800Jnn.A04.get();
            C41017Jao.A00("is_frx", AnonymousClass001.A0K());
            HashMap mapA0w = AnonymousClass001.A0w();
            mapA0w.put("screen", null);
            mapA0w.put("preselected_tag", str4);
        }
        C41800Jnn.A01(c41800Jnn.A00, fbUserSession, EnumC39839Ivk.FETCH_FEEDBACK, c41800Jnn);
    }
}
