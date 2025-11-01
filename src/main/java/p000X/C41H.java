package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.accountswitch.model.MessengerAccountInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.resources.compat.RedexResourcesCompat;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import java.util.concurrent.TimeUnit;

/* renamed from: X.41H */
/* loaded from: classes3.dex */
public final class C41H {
    public static final C28061Ce A03;
    public static final C28061Ce A04;
    public static final C28061Ce A05;
    public static final C28061Ce A06;
    public static final C28061Ce A07;
    public Boolean A00;
    public final C273418w A02 = C273518x.A00(131160);
    public final C273418w A01 = C273518x.A00(68133);

    static {
        C28061Ce c28061CeA06 = AbstractC28041Cc.A0B.A06("biim_tas/");
        A07 = c28061CeA06;
        A06 = c28061CeA06.A06("biim_tas_nux/");
        A04 = c28061CeA06.A06("biim_tas_qp_last_shown_timestamp/");
        A05 = c28061CeA06.A06("biim_tas_qp_show_count/");
        A03 = c28061CeA06.A06("biim_tas_qp_dismiss_count/");
    }

    public final void A00(Context context, C0X0 c0x0, ThreadKey threadKey, String str) {
        String str2;
        C24750yX.A0G(context, 0);
        if (c0x0 == null) {
            throw AnonymousClass001.A0P("fragmentManager should not be null");
        }
        C44827L7j c44827L7jA06 = AbstractC76803hP.A06();
        FbSharedPreferences fbSharedPreferencesA0W = C18P.A0W();
        C28061Ce c28061Ce = A06;
        boolean zAc7 = fbSharedPreferencesA0W.Ac7(c28061Ce, false);
        String strValueOf = String.valueOf(threadKey != null ? Long.valueOf(threadKey.A05) : null);
        if (strValueOf == null) {
            throw AnonymousClass001.A0P(AbstractC165597oP.A00(232));
        }
        String strValueOf2 = String.valueOf(threadKey != null ? Long.valueOf(threadKey.A02) : null);
        if (strValueOf2 == null) {
            throw AnonymousClass001.A0P(AbstractC165597oP.A00(213));
        }
        String strValueOf3 = String.valueOf(threadKey != null ? Long.valueOf(threadKey.A0w()) : null);
        if (strValueOf3 == null) {
            throw AnonymousClass001.A0P("threadFbId should not be null");
        }
        if (zAc7) {
            str2 = "com.bloks.www.bmc.tas.chat.labels.screen";
        } else {
            C18N.A1I(fbSharedPreferencesA0W.edit(), c28061Ce, true);
            str2 = "com.bloks.www.bmc.tas.nux.bottomsheet";
        }
        N3I n3i = new N3I(str2);
        n3i.A02("page_id", strValueOf);
        n3i.A02("consumer_id", strValueOf2);
        n3i.A02("thread_id", strValueOf3);
        int identifier = RedexResourcesCompat.getIdentifier(context.getResources(), C18M.A00(101), "dimen", "android");
        int identifier2 = RedexResourcesCompat.getIdentifier(context.getResources(), "config_showNavigationBar", "bool", "android");
        n3i.A02("safe_area_bottom", (identifier <= 0 || identifier2 <= 0 || !context.getResources().getBoolean(identifier2)) ? "10" : String.valueOf(context.getResources().getDimension(identifier) / context.getResources().getDisplayMetrics().density));
        n3i.A02(AbstractC165597oP.A00(106), str);
        C44827L7j.A02(context, c0x0, null, c44827L7jA06, n3i.A00(), 90, 48);
    }

    public final boolean A01(FbUserSession fbUserSession, ThreadKey threadKey) {
        User userA00;
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(threadKey, 2);
        if (!ThreadKey.A0q(threadKey)) {
            return false;
        }
        this.A01.A00.get();
        if (C24750yX.areEqual(String.valueOf(threadKey.A0w()), "272444046603812")) {
            return false;
        }
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        if (!threadKey.A16()) {
            if (((MobileConfigUnsafeContext) interfaceC90164IoA08).AcD(C1DO.A0A, 36321597824452319L)) {
                AnonymousClass251 anonymousClass251 = (AnonymousClass251) C1C7.A02(null, fbUserSession, 67908);
                boolean z = anonymousClass251.A00;
                if (z == null) {
                    AnonymousClass251.A00(anonymousClass251, null);
                    z = false;
                }
                this.A00 = z;
            }
        }
        Boolean bool = this.A00;
        if ((bool == null || bool.booleanValue()) && ((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac4(36318088836822382L) && (userA00 = ((C48332Ba) C1C7.A02(null, fbUserSession, 65744)).A00(UserKey.A01(String.valueOf(threadKey.A02)))) != null) {
            return !userA00.A0D();
        }
        MessengerAccountInfo messengerAccountInfoAX5 = ((InterfaceC36412HRm) C272118f.A01(98432)).AX5(String.valueOf(threadKey.A05));
        return messengerAccountInfoAX5 != null && messengerAccountInfoAX5.A0D;
    }

    public final boolean A02(FbUserSession fbUserSession, ThreadKey threadKey) {
        if (A01(fbUserSession, threadKey)) {
            FbSharedPreferences fbSharedPreferencesA0W = C18P.A0W();
            if (TimeUnit.MILLISECONDS.toDays(C273418w.A00(this.A02) - fbSharedPreferencesA0W.AxM(A04, 0L)) >= 1) {
                int iAtr = fbSharedPreferencesA0W.Atr(A05, 0);
                int iAtr2 = fbSharedPreferencesA0W.Atr(A03, 0);
                if (iAtr <= 2 && iAtr2 <= 2) {
                    return true;
                }
            }
        }
        return false;
    }
}
