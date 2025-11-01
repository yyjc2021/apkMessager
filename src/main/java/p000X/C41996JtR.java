package p000X;

import android.content.Context;
import android.net.Uri;
import android.os.Environment;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.runtimepermissions.RequestPermissionsConfig;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import java.io.File;
import java.io.IOException;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.JtR */
/* loaded from: classes8.dex */
public final class C41996JtR {
    public final C273418w A02 = C273318u.A00(115536);
    public final C273418w A04 = C273318u.A00(114956);
    public final C273418w A09 = AbstractC165607oQ.A0K();
    public final C273418w A06 = ECF.A0X();
    public final C273418w A03 = C273318u.A00(99412);
    public final C273418w A00 = C273518x.A00(131281);
    public final C273418w A07 = C273318u.A00(49243);
    public final C273418w A05 = C273318u.A00(67727);
    public final C273418w A08 = C273518x.A00(131280);
    public final C273418w A01 = C273518x.A00(49291);
    public final QNI A0A = new QNI();

    public static final void A00(Context context, Uri uri, FbUserSession fbUserSession, L9Q l9q, C41996JtR c41996JtR, String str, Function1 function1, boolean z, boolean z2) throws Exception {
        File file;
        String path;
        String str2 = str;
        if (l9q == null || (path = (file = l9q.A00).getPath()) == null) {
            return;
        }
        try {
            Uri uriA04 = C0C4.A04(path);
            if (uriA04 != null) {
                JSC jsc = (JSC) C273418w.A0D(c41996JtR.A02);
                C0M4 c0m4 = jsc.A00;
                C0M4 c0m42 = jsc.A01;
                if (c0m4.get() != null && c0m42.get() != null) {
                    File file2 = new File(C0RC.A00(Environment.DIRECTORY_MOVIES), (String) c0m4.get());
                    if (file2.exists() || file2.mkdirs()) {
                        QNJ qnj = (QNJ) AbstractC272018e.A05(132669);
                        C0NH c0nhA0D = C18O.A0D();
                        try {
                            String path2 = uriA04.getPath();
                            Preconditions.checkNotNull(path2, "captureUri#getPath should not be null");
                            Optional optional = qnj.A00(AnonymousClass001.A0G(path2)).A00;
                            String str3 = ".mp4";
                            if (optional.isPresent()) {
                                Object obj = optional.get();
                                if (AbstractC50862Ofx.A00(26).equals(obj) || AbstractC50862Ofx.A00(27).equals(obj)) {
                                    str3 = ".3gp";
                                }
                            }
                            StringBuilder sbA0k = AnonymousClass001.A0k();
                            sbA0k.append((String) c0m42.get());
                            sbA0k.append("_");
                            boolean zIsEmpty = TextUtils.isEmpty(str2);
                            Object objValueOf = str2;
                            if (zIsEmpty) {
                                objValueOf = Long.valueOf(C18P.A0E(jsc.A02));
                            }
                            sbA0k.append(objValueOf);
                            File file3 = new File(file2, AnonymousClass001.A0e(str3, sbA0k));
                            if (file3.exists()) {
                                if (!z) {
                                    ((EEN) C273418w.A0D(c41996JtR.A03)).A00(context, 2132035178);
                                }
                                function1.invoke(AbstractC165637oT.A0z("saved media uri", Uri.fromFile(file3).toString(), C18N.A17("save result", "false"), C18N.A17("reason for failure", context.getString(2132035178))));
                                return;
                            } else {
                                if (z2 && file.exists()) {
                                    uri = Uri.fromFile(file);
                                }
                                C24750yX.A0F(uri);
                                c41996JtR.A01(context, uri, fbUserSession, file3, function1, false, false, z);
                                return;
                            }
                        } catch (Exception e) {
                            if (!(e.getCause() instanceof IOException)) {
                                throw e;
                            }
                            c0nhA0D.DBK("FileCreator", "Unable to probe file", e, 1);
                        }
                    }
                }
                if (z) {
                    return;
                }
                A03(context, c41996JtR);
            }
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
    }

    private final void A01(Context context, Uri uri, FbUserSession fbUserSession, File file, Function1 function1, boolean z, boolean z2, boolean z3) {
        C41873Jqt c41873Jqt = (C41873Jqt) C273418w.A0D(this.A04);
        C2AH c2ahA01 = C2AA.A01(new C30351EJj(context, file, 12), ((AnonymousClass469) c41873Jqt.A00.get()).submit(new CallableC43217Kaz(1, context, uri, c41873Jqt, file)));
        C273418w.A0J(this.A09, new KJU(context, fbUserSession, this, file, function1, z2, z3, z), c2ahA01);
    }

    public static final void A02(Context context, Fragment fragment, C41996JtR c41996JtR, Function0 function0) {
        C51p c51p = (C51p) C273418w.A0D(c41996JtR.A07);
        InterfaceC165107nL interfaceC165107nLA01 = fragment != null ? c51p.A01(fragment) : c51p.A00(context);
        String[] strArr = AbstractC105624xc.A00;
        if (interfaceC165107nLA01.BRi(strArr)) {
            function0.invoke();
            return;
        }
        C6F3 c6f3 = new C6F3();
        c6f3.A00 = 1;
        c6f3.A05 = true;
        RequestPermissionsConfig requestPermissionsConfig = new RequestPermissionsConfig(c6f3);
        KGZ kgz = new KGZ();
        kgz.A00 = function0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        interfaceC165107nLA01.AHe(requestPermissionsConfig, kgz, strArr);
    }

    public static final void A03(Context context, C41996JtR c41996JtR) {
        C18960nH.A0E("SaveToGalleryDownloader", "Unable to create output file");
        ((EEN) C273418w.A0D(c41996JtR.A03)).A00(context, 2132023194);
    }

    public final void A04(Context context, Uri uri, Fragment fragment, String str, Function1 function1, boolean z) {
        C24750yX.A0G(uri, 1);
        A02(context, fragment, this, new C43395Keh(context, this, uri, function1, str, 1, z));
    }

    public final void A05(Context context, Uri uri, FbUserSession fbUserSession, String str, String str2, Function1 function1, boolean z, boolean z2) {
        C03R[] c03rArr;
        String str3;
        String str4 = str2;
        C24750yX.A0G(fbUserSession, 0);
        AbstractC165617oR.A1U(context, 1, function1);
        if (uri == null) {
            if (!z2) {
                ((EEN) C273418w.A0D(this.A03)).A00(context, 2132023707);
            }
            c03rArr = new C03R[2];
            AbstractC36436HSr.A1V("save result", "false", c03rArr, 0);
            str3 = "uri is invalid to parse";
        } else {
            JSC jsc = (JSC) C273418w.A0D(this.A02);
            C0M4 c0m4 = jsc.A00;
            C0M4 c0m42 = jsc.A01;
            if (c0m4.get() != null && c0m42.get() != null) {
                File file = new File(C0RC.A00(Environment.DIRECTORY_PICTURES), (String) c0m4.get());
                if (file.exists() || file.mkdir()) {
                    String strReplaceAll = !TextUtils.isEmpty(str) ? str.replaceAll("image/", "") : "jpg";
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append((String) c0m42.get());
                    sbA0k.append("_");
                    boolean zIsEmpty = TextUtils.isEmpty(str4);
                    Object objValueOf = str4;
                    if (zIsEmpty) {
                        objValueOf = Long.valueOf(C18P.A0E(jsc.A02));
                    }
                    sbA0k.append(objValueOf);
                    File file2 = new File(file, C18P.A0n(".", strReplaceAll, sbA0k));
                    if (!file2.exists()) {
                        A01(context, uri, fbUserSession, file2, function1, true, z, z2);
                        return;
                    }
                    if (!z2) {
                        ((EEN) C273418w.A0D(this.A03)).A00(context, 2132023698);
                    }
                    c03rArr = new C03R[]{C18N.A17("save result", "false"), C18N.A17("reason for failure", context.getString(2132023698)), C18N.A17("saved media uri", Uri.fromFile(file2).toString())};
                    function1.invoke(C05A.A0D(c03rArr));
                }
            }
            if (!z2) {
                A03(context, this);
            }
            c03rArr = new C03R[2];
            AbstractC36436HSr.A1V("save result", "false", c03rArr, 0);
            str3 = "invalid filepath";
        }
        AbstractC36436HSr.A1V("reason for failure", str3, c03rArr, 1);
        function1.invoke(C05A.A0D(c03rArr));
    }

    public final void A06(Context context, Fragment fragment, C23927BRe c23927BRe, Function1 function1) {
        C24750yX.A0G(context, 0);
        A02(context, fragment, this, new C22427AlR(6, context, this, c23927BRe, function1, false));
    }

    public final void A07(Context context, Fragment fragment, List list, Function1 function1, boolean z) {
        A02(context, fragment, this, new C22427AlR(7, context, this, list, function1, z));
    }
}
