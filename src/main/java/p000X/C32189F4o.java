package p000X;

import android.content.Context;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadCriteria;
import com.facebook.messaging.service.model.FetchThreadParams;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.F4o */
/* loaded from: classes7.dex */
public final class C32189F4o extends GSH {
    public final C0M4 A00 = ECG.A0C();
    public final C0M4 A01 = C271818c.A00(67198);

    public static void A00(C32189F4o c32189F4o, SettableFuture settableFuture, InputStream inputStream, OutputStream outputStream, String str) throws IOException {
        try {
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int i = inputStream.read(bArr);
                    if (i == -1) {
                        break;
                    } else {
                        outputStream.write(bArr, 0, i);
                    }
                }
                inputStream.close();
                outputStream.close();
                settableFuture.set(GSH.success(new C47P().A0T(new EUM(c32189F4o, str))));
            } catch (IOException e) {
                settableFuture.setException(new IOException("Failed to write to provided URI", e));
            }
        } finally {
            inputStream.close();
            outputStream.close();
        }
    }

    @Override // p000X.GSH
    public ListenableFuture handleRequest(Context context, C32759Fb1 c32759Fb1, JSONObject jSONObject, FbUserSession fbUserSession) throws JSONException, NumberFormatException {
        Class<C32189F4o> cls;
        String str;
        if (jSONObject != null) {
            String string = jSONObject.getString("thread_id");
            if (TextUtils.isEmpty(string)) {
                cls = C32189F4o.class;
                str = "No sender found";
            } else {
                String string2 = jSONObject.getString("message_id");
                if (TextUtils.isEmpty(string2)) {
                    cls = C32189F4o.class;
                    str = "No message id found";
                } else {
                    long jOptLong = jSONObject.optLong("message_timestamp", -1L);
                    boolean zOptBoolean = jSONObject.optBoolean("is_group_thread", false);
                    boolean zOptBoolean2 = jSONObject.optBoolean("is_e2ee", false);
                    String string3 = jSONObject.getString(AbstractC93724aA.A00(302));
                    if (TextUtils.isEmpty(string3)) {
                        cls = C32189F4o.class;
                        str = "No URI provided to store audio content";
                    } else {
                        SettableFuture settableFutureA0f = C18N.A0f();
                        SettableFuture settableFutureA0f2 = C18N.A0f();
                        if (zOptBoolean2) {
                            C4GJ c4gj = (C4GJ) C1C7.A04(fbUserSession, 16585);
                            F7o f7o = new F7o(c4gj);
                            int iLastIndexOf = string2.lastIndexOf(95);
                            if (iLastIndexOf == -1) {
                                C18960nH.A03(C32189F4o.class, "Failed to parse message id");
                                settableFutureA0f2.setException(AnonymousClass001.A0L("Failed to parse message id, e2ee message id doesn't contain underscore"));
                                return settableFutureA0f2;
                            }
                            try {
                                long j = Long.parseLong(string2.substring(iLastIndexOf + 1));
                                InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(f7o, 0);
                                MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
                                C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, C35681Gye.A00(f7o, mailboxFutureImplA04, 32, j), false);
                                mailboxFutureImplA04.addResultCallback(new DTJ(context, fbUserSession, this, c4gj, settableFutureA0f2, string3, 3));
                                return settableFutureA0f2;
                            } catch (NumberFormatException e) {
                                settableFutureA0f2.setException(new IllegalArgumentException("Failed to parse message id", e));
                                return settableFutureA0f2;
                            }
                        }
                        ThreadKey threadKeyA01 = ECH.A0T(fbUserSession).A01(context, string, zOptBoolean, zOptBoolean2);
                        if (threadKeyA01 != null) {
                            ListenableFuture listenableFutureA00 = ((Ff6) AbstractC272018e.A07(context, 100334)).A00(fbUserSession, new FetchThreadParams(EnumC28211Dd.A04, null, ThreadCriteria.A02.A00(threadKeyA01), null, 20, 0L, false, false, true, false, false), string2, "fetch_thread", jOptLong);
                            EJ7 ej7 = new EJ7(this, settableFutureA0f, string2, 8);
                            C0M4 c0m4 = this.A00;
                            C1E6.A0C(c0m4, ej7, listenableFutureA00);
                            C1E6.A0C(c0m4, new H8V(this, fbUserSession, settableFutureA0f2, context, string3, 2), ECI.A0n(c0m4, new O4S(fbUserSession, this, 0), settableFutureA0f));
                            return settableFutureA0f2;
                        }
                    }
                }
            }
            C18960nH.A02(cls, str);
        }
        return GSH.A01();
    }
}
