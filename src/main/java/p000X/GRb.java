package p000X;

import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function1;

/* loaded from: classes7.dex */
public final class GRb {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;

    public static final Uri A00(Uri.Builder builder, ThreadKey threadKey) {
        String strA0g = C18O.A0g(threadKey);
        if (strA0g.length() != 0) {
            builder.appendQueryParameter("fb_shorts_source_thread_id_from_reshared_uri", strA0g);
            builder.appendQueryParameter("fb_shorts_source_thread_type_from_reshared_uri", threadKey.A1A() ? "group_e2ee" : threadKey.A1B() ? "one_to_one_e2ee" : threadKey.A1L() ? "group" : ThreadKey.A0q(threadKey) ? "one_to_one" : null);
        }
        return ECG.A06(builder);
    }

    public static final Uri A01(Uri.Builder builder, EnumC93794aH enumC93794aH, C113955Wf c113955Wf) {
        if (!((AbstractC187088rA) c113955Wf).A0F) {
            C5W0 c5w0 = ((AbstractC187088rA) c113955Wf).A05;
            String str = c5w0.A07;
            C24750yX.A0C(str);
            String str2 = c5w0.A06;
            C24750yX.A0C(str2);
            if (str2.length() > 0) {
                builder.appendQueryParameter("fb_shorts_sender_id_from_reshared_uri", str2);
            }
            if (str.length() > 0) {
                builder.appendQueryParameter("fb_shorts_sender_name_from_reshared_uri", str);
            }
            String str3 = enumC93794aH.value;
            if (str3 != null && str3.length() != 0) {
                builder.appendQueryParameter("fb_shorts_source_type_from_reshared_uri", str3);
            }
        }
        return ECG.A06(builder);
    }

    private final boolean A02(Uri uri) {
        if (AbstractC139826gX.A03(uri) || AbstractC139826gX.A02(uri) || AbstractC83543uH.A00(uri)) {
            return true;
        }
        if (AbstractC83543uH.A02(uri)) {
            C273418w.A0G(this.A02);
            if (C18N.A1X(C1CO.A0A(this.A00), 36323659408822816L)) {
                return true;
            }
        }
        if (!AbstractC139826gX.A04(uri)) {
            return false;
        }
        C273418w.A0G(this.A02);
        return C18N.A1X(C1CO.A0A(this.A00), 36323659409609256L);
    }

    private final boolean A03(EnumC93794aH enumC93794aH) {
        long j;
        InterfaceC88924Cq interfaceC88924CqA08 = C1CO.A08();
        int iOrdinal = enumC93794aH.ordinal();
        if (iOrdinal == 12) {
            j = 36323659409019427L;
        } else if (iOrdinal == 10) {
            j = 36323659409412645L;
        } else {
            if (iOrdinal != 92) {
                return false;
            }
            interfaceC88924CqA08 = AbstractC165617oR.A0Q(this.A03);
            j = 72341792024960722L;
        }
        return ((MobileConfigUnsafeContext) interfaceC88924CqA08).Ac4(j);
    }

    public final Uri A04(Uri uri, ThreadKey threadKey, EnumC93794aH enumC93794aH, C113955Wf c113955Wf) {
        String str;
        PackageInfo packageInfoA01 = ((AbstractC18840mw) C273418w.A0D(this.A01)).A01("com.facebook.katana", 0);
        if (packageInfoA01 != null && (str = packageInfoA01.versionName) != null && new C51V().compare("528.0", str) <= 0 && A02(uri) && ((GAQ) C273418w.A0D(this.A02)).A00(this.A00) && A03(enumC93794aH)) {
            if (threadKey.A12()) {
                Uri.Builder builderBuildUpon = uri.buildUpon();
                C24750yX.A0C(builderBuildUpon);
                Uri.Builder builderBuildUpon2 = A01(builderBuildUpon, enumC93794aH, c113955Wf).buildUpon();
                C24750yX.A0C(builderBuildUpon2);
                return A00(builderBuildUpon2, threadKey);
            }
            if (threadKey.A1F()) {
                Uri.Builder builderBuildUpon3 = uri.buildUpon();
                C24750yX.A0C(builderBuildUpon3);
                Uri.Builder builderBuildUpon4 = A01(builderBuildUpon3, enumC93794aH, c113955Wf).buildUpon();
                C24750yX.A0C(builderBuildUpon4);
                uri = A00(builderBuildUpon4, threadKey);
                if (C18N.A1X(C1CO.A08(), 36323659408888353L)) {
                    Uri.Builder builderBuildUpon5 = uri.buildUpon();
                    C24750yX.A0C(builderBuildUpon5);
                    builderBuildUpon5.appendQueryParameter("fb_shorts_message_id_from_reshared_uri", ((AbstractC187088rA) c113955Wf).A08);
                    return ECG.A06(builderBuildUpon5);
                }
            }
        }
        return uri;
    }

    public final boolean A05(Uri uri, ThreadKey threadKey, InterfaceC21956AdF interfaceC21956AdF, EnumC93794aH enumC93794aH, C113955Wf c113955Wf) throws NumberFormatException {
        PackageInfo packageInfoA01;
        String str;
        if (threadKey.A12() && (packageInfoA01 = ((AbstractC18840mw) C273418w.A0D(this.A01)).A01("com.facebook.katana", 0)) != null && (str = packageInfoA01.versionName) != null && new C51V().compare("528.0", str) <= 0 && A02(uri) && ((GAQ) C273418w.A0D(this.A02)).A00(this.A00) && A03(enumC93794aH)) {
            String str2 = ((AbstractC187088rA) c113955Wf).A08;
            if (C18N.A1X(C1CO.A08(), 36323659409281572L) && AbstractC18180ln.A0g(str2) != null) {
                Uri.Builder builderBuildUpon = uri.buildUpon();
                C24750yX.A0F(builderBuildUpon);
                long j = Long.parseLong(str2);
                Handler handlerA09 = AnonymousClass001.A09();
                AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                HE3 he3 = new HE3(builderBuildUpon, interfaceC21956AdF, atomicBoolean);
                FbUserSession fbUserSession = this.A00;
                handlerA09.postDelayed(he3, C18N.A0B(C1CO.A08(), 36605134386044414L));
                C32639FSr c32639FSr = (C32639FSr) AbstractC29061Hl.A06(fbUserSession, 100089);
                C21748AZj c21748AZj = new C21748AZj(handlerA09, he3, atomicBoolean, builderBuildUpon, interfaceC21956AdF, "fb_shorts_message_id_from_reshared_uri", 3);
                MailboxFeature mailboxFeature = (MailboxFeature) AbstractC29061Hl.A06(c32639FSr.A00, 66406);
                ECr eCr = new ECr((Function1) c21748AZj, 76);
                InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeature, 0);
                MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, eCr);
                if (!interfaceExecutorC879147rA0P.CtE(C35681Gye.A00(mailboxFeature, mailboxFutureImplA06, 30, j))) {
                    mailboxFutureImplA06.cancel(false);
                }
                return true;
            }
        }
        return false;
    }
}
