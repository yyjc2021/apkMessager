package p000X;

import android.content.Context;
import android.net.Uri;
import android.system.Os;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.Luo */
/* loaded from: classes9.dex */
public final class C46247Luo extends GSH {
    /* JADX WARN: Removed duplicated region for block: B:40:0x0057 A[Catch: IOException -> 0x0062, TryCatch #1 {IOException -> 0x0062, blocks: (B:28:0x0004, B:31:0x001d, B:33:0x002d, B:37:0x004d, B:38:0x0051, B:41:0x005a, B:36:0x0048, B:40:0x0057, B:34:0x0031, B:35:0x003c), top: B:48:0x0004, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Uri A00(Context context, File file) throws Throwable {
        Boolean boolA0g;
        Uri uri = null;
        try {
            AbstractC12480a8 abstractC12480a8 = (AbstractC12480a8) AbstractC272018e.A05(100954);
            String strA00 = AbstractC12610aP.A00(file);
            int iLastIndexOf = file.getName().lastIndexOf(46);
            String strSubstring = iLastIndexOf == -1 ? "" : file.getName().substring(iLastIndexOf + 1);
            C12190Xj c12190XjA01 = C12190Xj.A01(context);
            File fileA01 = abstractC12480a8.A01(context, null, strA00, strSubstring);
            Uri uriA06 = c12190XjA01.A06(fileA01);
            if (abstractC12480a8.A01) {
                AbstractC44812L6r.A1T(fileA01);
                try {
                    Os.symlink(file.getCanonicalPath(), fileA01.getCanonicalPath());
                    boolA0g = AnonymousClass001.A0K();
                } catch (Throwable unused) {
                    boolA0g = C18N.A0g();
                }
                if (!boolA0g.booleanValue()) {
                    AbstractC12610aP.A01(file, fileA01);
                }
            }
            uri = uriA06;
            context.grantUriPermission("com.facebook.stella", uriA06, 1);
            return uriA06;
        } catch (IOException e) {
            C18960nH.A0Q("FetchLogsRequestHandler", e, "Failed to fetch logs");
            return uri;
        }
    }

    @Override // p000X.GSH
    public ListenableFuture handleRequest(Context context, C32759Fb1 c32759Fb1, JSONObject jSONObject, FbUserSession fbUserSession) throws Throwable {
        ImmutableList immutableListM410of;
        Uri uriA00;
        JSONArray jSONArrayA12 = AbstractC44810L6p.A12();
        AbstractC272018e.A05(131781);
        try {
            immutableListM410of = C48427N4p.A00(fbUserSession);
        } catch (Exception unused) {
            immutableListM410of = ImmutableList.m410of();
        }
        Iterator<E> it = immutableListM410of.iterator();
        while (it.hasNext()) {
            Uri uriA002 = A00(context, (File) it.next());
            if (uriA002 != null) {
                jSONArrayA12.put(uriA002.toString());
            }
        }
        L9S l9s = (L9S) C272118f.A01(131280);
        Integer num = C0RG.A00;
        L9R l9r = L9R.ONE_DAY;
        AbstractC93764aE.A0i();
        File fileA06 = l9s.A06(l9r, num, "debuglog-latest", ".txt");
        if (fileA06 == null) {
            fileA06 = null;
        } else {
            AbstractC44812L6r.A1T(fileA06);
            try {
                Runtime.getRuntime().exec(new String[]{"logcat", "-v", "threadtime,year,zone", "-t", "1000", "-f", fileA06.getCanonicalPath()}).waitFor();
            } catch (Exception e) {
                C18960nH.A0Q("FetchLogsRequestHandler", e, "Failed to fetch logs");
            }
        }
        if (fileA06 != null && (uriA00 = A00(context, fileA06)) != null) {
            jSONArrayA12.put(uriA00.toString());
        }
        return C1E6.A09(GSH.success(jSONArrayA12));
    }

    @Override // p000X.GSH
    public boolean shouldCheckUserId() {
        return false;
    }
}
