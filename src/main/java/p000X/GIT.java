package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

/* loaded from: classes7.dex */
public final class GIT {
    public final C273418w A02 = AbstractC22354AkF.A09();
    public final C273418w A00 = AbstractC165607oQ.A0O();
    public final C273418w A01 = AbstractC22354AkF.A0T();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:57:0x003a  */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v5, types: [X.GIT] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(Context context, Uri uri, FbUserSession fbUserSession, GIT git) {
        boolean z;
        PackageManager packageManager;
        String strA00 = AbstractC93724aA.A00(258);
        boolean z2 = false;
        boolean zA1N = AnonymousClass001.A1N(C18N.A1X(C1CO.A08(), 36325802597571348L) ? 1 : 0);
        boolean zA1N2 = AnonymousClass001.A1N(C18N.A1X(C1CO.A08(), 36326481202338935L) ? 1 : 0);
        PackageManager packageManager2 = context.getPackageManager();
        if (packageManager2 != null) {
            z = packageManager2.getLaunchIntentForPackage("com.oculus.twilight") != null;
        }
        PackageManager packageManager3 = context.getPackageManager();
        if ((packageManager3 != null && packageManager3.getLaunchIntentForPackage("com.facebook.wakizashi") != null) || ((packageManager = context.getPackageManager()) != null && packageManager.getLaunchIntentForPackage("com.facebook.katana") != null)) {
            z2 = true;
        }
        Intent intent = new Intent("android.intent.action.VIEW", uri);
        GIT git2 = 268435456;
        intent.setFlags(268435456);
        try {
            git2 = git;
            String strA0i = C18P.A0i();
            String strEncode = URLEncoder.encode(uri.toString(), StandardCharsets.UTF_8.toString());
            C24750yX.A0F(strEncode);
            String strA0Z = AbstractC18140lj.A0Z(AbstractC18140lj.A0Z(strEncode, "http://", "https://"), "http%3A%2F%2F", "https%3A%2F%2F");
            if (zA1N2) {
                String str = z ? "TWILIGHT" : "CUSTOM";
                if (AbstractC93754aD.A0c(git2.A02).A0B(context, new Intent("android.intent.action.VIEW", AbstractC93734aB.A0F(AbstractC10760Rg.A18("fb-messenger", "://hzw_launcher/?referral_source=", "messenger_share_link", "&target_destination=", str, "&hz_session_linking_id=", strA0i, "&custom_deeplink_uri=", strA0Z))))) {
                    return;
                } else {
                    C18960nH.A0F(strA00, AbstractC10760Rg.A0Z("Failed to launch uri using B2MV AL - destination: ", str));
                }
            }
            if (z) {
                if (ECI.A0c(git2.A02).A0B(context, new Intent(intent).setPackage("com.oculus.twilight"))) {
                    return;
                } else {
                    C18960nH.A0F(strA00, "Failed to launch Horizon app directly");
                }
            }
            if (zA1N && z2) {
                if (ECI.A0c(git2.A02).A0B(context, new Intent("android.intent.action.VIEW", AbstractC93734aB.A0F(AbstractC10760Rg.A15(C33651cP.A1C, "hzw_launcher/?world_id=&intent_id=&referrer=", "messenger_share_link", "&target_destination=CUSTOM&hz_session_linking_id=", strA0i, "&custom_deeplink_uri=", strA0Z))))) {
                    return;
                } else {
                    C18960nH.A0F(strA00, "Failed to launch uri with family other app first");
                }
            }
            if (((C06I) C273418w.A0D(git2.A02)).A03().A0B(context, intent)) {
                return;
            }
            C18960nH.A0F(strA00, "Failed to launch uri using third party app. Launching in-app browser.");
            ((GTB) C273418w.A0D(git2.A01)).A0D(context, uri, fbUserSession, EnumC93794aH.A13);
        } catch (Exception e) {
            if (C18N.A1X(C1CO.A08(), 36321069543474432L)) {
                C273418w.A06(git2.A00).softReport(strA00, AnonymousClass001.A0Z(uri, "ActivityNotFoundException from Uri : ", AnonymousClass001.A0k()), e);
            }
        }
    }
}
