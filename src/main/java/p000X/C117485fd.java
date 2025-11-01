package p000X;

import com.facebook.http.protocol.ApiErrorResult;
import com.facebook.messaging.media.upload.videolite.VideoLiteUploadException;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.google.common.base.Preconditions;
import com.google.common.base.Throwables;
import java.io.FileNotFoundException;
import java.util.Iterator;
import org.apache.http.client.HttpResponseException;
import org.json.JSONException;

/* renamed from: X.5fd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C117485fd {
    public final boolean A00;

    public C117485fd() {
        this.A00 = ((FbSharedPreferences) C272118f.A01(65663)).Ac7(AbstractC117315fM.A00, false);
    }

    public static boolean A00(C152397Aw c152397Aw) {
        Throwable th;
        ApiErrorResult apiErrorResultAnZ;
        if (c152397Aw.A00 != EnumC30327EIj.FAILED || (th = c152397Aw.A01.A06) == null) {
            return false;
        }
        for (Throwable th2 : Throwables.getCausalChain(th)) {
            if ((th2 instanceof C79183m8) && (apiErrorResultAnZ = ((C79183m8) th2).AnZ()) != null && apiErrorResultAnZ.A00() == 368) {
                return true;
            }
        }
        return false;
    }

    public boolean A01(C152397Aw c152397Aw) {
        EnumC30327EIj enumC30327EIj = c152397Aw.A00;
        Preconditions.checkState(C18O.A1W(enumC30327EIj, EnumC30327EIj.FAILED), "Expected FAILED, got: %s", enumC30327EIj);
        return A02(c152397Aw.A01.A06);
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0084, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A02(Throwable th) throws JSONException {
        boolean z = false;
        if (th != null && !this.A00) {
            Iterator it = Throwables.getCausalChain(th).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Throwable th2 = (Throwable) it.next();
                if ((th2 instanceof MLW) || (th2 instanceof RuntimeException) || (th2 instanceof FileNotFoundException)) {
                    break;
                }
                if (th2 instanceof VideoLiteUploadException) {
                    return ((VideoLiteUploadException) th2).isRetriable;
                }
                if (th2 instanceof C52312PkR) {
                    Exception exc = ((C52312PkR) th2).innerException;
                    if (exc instanceof HttpResponseException) {
                        HttpResponseException httpResponseException = (HttpResponseException) exc;
                        if (httpResponseException.getStatusCode() == 400) {
                            String message = httpResponseException.getMessage();
                            if (message != null) {
                                try {
                                    z = C18N.A18(message.split("\n")[1]).getJSONObject("debug_info").getBoolean("retriable");
                                    return z;
                                } catch (Exception unused) {
                                }
                            }
                            return z;
                        }
                    }
                }
                if (th2 instanceof C79183m8) {
                    ApiErrorResult apiErrorResultAnZ = ((C79183m8) th2).AnZ();
                    if (apiErrorResultAnZ != null) {
                        if (apiErrorResultAnZ.A00() != 368) {
                            return apiErrorResultAnZ.A06();
                        }
                    }
                }
            }
        }
        return false;
    }
}
