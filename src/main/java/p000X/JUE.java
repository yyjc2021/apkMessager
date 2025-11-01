package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;

/* loaded from: classes8.dex */
public final class JUE {
    public Context A00;
    public FbUserSession A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C178148Ze A05;
    public C48332Ba A06;
    public HashMap A07;

    public static void A00(Context context, JUE jue, String str, long j) {
        try {
            ((GSD) jue.A02.get()).A05(context, StringFormatUtil.formatStrLocaleSafe(C33651cP.A0r, Long.valueOf(j), 0L, "THREAD_INTENT_CTA", URLEncoder.encode(str, "UTF-8"), null));
        } catch (UnsupportedEncodingException e) {
            C18960nH.A0H("CreateAppointmentUtil", "Error encoding customer name", e);
        }
    }
}
