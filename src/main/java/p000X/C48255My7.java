package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.wellbeing.ixt.model.MessengerIXTSupportResourcesInputType;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Locale;
import org.json.JSONArray;

/* renamed from: X.My7 */
/* loaded from: classes9.dex */
public final class C48255My7 {
    public final C273418w A00 = C273318u.A00(131716);

    /* JADX WARN: Removed duplicated region for block: B:56:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A00(Context context, FbUserSession fbUserSession, ThreadSummary threadSummary, ImmutableList immutableList, Integer num, String str, long j) {
        String strA15;
        String strA0g;
        C24750yX.A0G(num, 5);
        Integer num2 = C0RG.A01;
        MKR mkr = num == num2 ? MKR.QUICK_PROMOTION : MKR.FRX;
        String str2 = num == num2 ? "QUICK_PROMOTION" : "MESSENGER_THREAD";
        EnumC77263iL enumC77263iLA00 = null;
        if (threadSummary != null) {
            ThreadKey threadKey = threadSummary.A0i;
            strA15 = AbstractC93734aB.A15(threadKey);
            strA0g = C18O.A0g(threadKey);
            enumC77263iLA00 = AbstractC77253iK.A00(threadKey);
        } else {
            strA15 = null;
            strA0g = null;
        }
        C48264MyG c48264MyG = (C48264MyG) C273418w.A0D(this.A00);
        String str3 = ((FbUserSessionImpl) fbUserSession).A02;
        Long lValueOf = Long.valueOf(mkr.mValue);
        if (AbstractC46745MNz.A00 != null) {
            Locale locale = Locale.ROOT;
            String strA1B = AbstractC93734aB.A1B(locale, str2);
            C2N6.A07(strA1B, "location");
            String strValueOf = String.valueOf(j);
            String string = new JSONArray((Collection) immutableList).toString();
            if (enumC77263iLA00 == null) {
            }
            if (AbstractC46745MNz.A01 == null) {
                AbstractC46745MNz.A01 = new C47237Mek();
            }
            String strA1B2 = AbstractC93734aB.A1B(locale, "DIRECT_OPEN_SUPPORT_RESOURCES_CSOM");
            C2N6.A07(strA1B2, "triggerEventType");
            c48264MyG.A00(context, new MessengerIXTSupportResourcesInputType(lValueOf, lValueOf, strA1B, strA15, strValueOf, str3, str, string, strA0g, strA1B2, str, str3), 719983200);
            return;
        }
        if (AbstractC46745MNz.A00 == null) {
            AbstractC46745MNz.A00 = new C47237Mek();
        }
        Locale locale2 = Locale.ROOT;
        String strA1B3 = AbstractC93734aB.A1B(locale2, str2);
        C2N6.A07(strA1B3, "location");
        String strValueOf2 = String.valueOf(j);
        String string2 = new JSONArray((Collection) immutableList).toString();
        Long lValueOf2 = enumC77263iLA00 == null ? Long.valueOf(enumC77263iLA00.mValue) : null;
        if (AbstractC46745MNz.A01 == null && AbstractC46745MNz.A01 == null) {
            AbstractC46745MNz.A01 = new C47237Mek();
        }
        String strA1B22 = AbstractC93734aB.A1B(locale2, "DIRECT_OPEN_SUPPORT_RESOURCES_CSOM");
        C2N6.A07(strA1B22, "triggerEventType");
        c48264MyG.A00(context, new MessengerIXTSupportResourcesInputType(lValueOf, lValueOf2, strA1B3, strA15, strValueOf2, str3, str, string2, strA0g, strA1B22, str, str3), 719983200);
        return;
    }
}
