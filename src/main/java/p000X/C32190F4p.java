package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadCriteria;
import com.facebook.messaging.service.model.FetchThreadParams;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.OutputStream;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.F4p */
/* loaded from: classes7.dex */
public final class C32190F4p extends GSH {
    public static final CallerContext A03 = CallerContext.A0E(C32190F4p.class.toString(), null, null);
    public final C0M4 A00 = ECG.A0C();
    public final C83343tv A01 = (C83343tv) C272118f.A01(32879);
    public final C183388k3 A02 = (C183388k3) C272118f.A01(66543);

    public static void A00(Context context, C2CD c2cd, C32190F4p c32190F4p, SettableFuture settableFuture, String str) {
        Throwable thA0L;
        C4AG c4agA09 = C2CI.A00().A0A().A09(c2cd, A03);
        try {
            try {
                C2D2 c2d2 = (C2D2) AbstractC40378JBv.A00(c4agA09, TimeUnit.MILLISECONDS, -1L);
                if (c2d2 == null) {
                    C18960nH.A02(C32190F4p.class, "No image reference");
                } else {
                    OutputStream outputStreamOpenOutputStream = context.getContentResolver().openOutputStream(C0C4.A04(str));
                    if (outputStreamOpenOutputStream == null) {
                        C18960nH.A02(C32190F4p.class, "Failed to open URI shared by MWA, destinationOutputStream is null");
                        thA0L = AnonymousClass001.A0R("Failed to open URI shared by MWA");
                    } else {
                        C4LQ c4lq = (C4LQ) c2d2.A09();
                        if (c4lq instanceof C2D5) {
                            ((C2D5) c4lq).A04.compress(Bitmap.CompressFormat.JPEG, 85, outputStreamOpenOutputStream);
                            c2d2.close();
                            outputStreamOpenOutputStream.close();
                            settableFuture.set(GSH.success(C37991kY.A00().A0T(new EUN(c32190F4p, str))));
                        } else {
                            C18960nH.A02(C32190F4p.class, "Image cannot be converted to a bitmap");
                            thA0L = AnonymousClass001.A0L("Image cannot be converted to a bitmap");
                        }
                    }
                    settableFuture.setException(thA0L);
                }
                c4agA09.AGF();
            } catch (FileNotFoundException e) {
                C18960nH.A08(C32190F4p.class, "Failed to open URI shared by MWA", e, new Object[0]);
            } catch (IOException e2) {
                C18960nH.A08(C32190F4p.class, "Failed to write image data to URI shared by MWA", e2, new Object[0]);
                throw new RuntimeException(e2);
            } catch (Throwable th) {
                C18960nH.A08(C32190F4p.class, "Something went wrong when waiting for fetch result", th, new Object[0]);
            }
        } catch (Throwable th2) {
            c4agA09.AGF();
            throw th2;
        }
    }

    @Override // p000X.GSH
    public ListenableFuture handleRequest(Context context, C32759Fb1 c32759Fb1, JSONObject jSONObject, FbUserSession fbUserSession) throws JSONException, NumberFormatException {
        String str;
        if (jSONObject == null) {
            str = "Fetch message image request payload is null";
        } else {
            String string = jSONObject.getString("thread_id");
            if (TextUtils.isEmpty(string)) {
                str = "No thread id found";
            } else {
                String string2 = jSONObject.getString("message_id");
                if (TextUtils.isEmpty(string2)) {
                    str = "No message id found";
                } else {
                    String string3 = jSONObject.getString("photo_uri");
                    if (TextUtils.isEmpty(string3)) {
                        str = "No destination image uri found";
                    } else {
                        long jOptLong = jSONObject.optLong("message_timestamp", -1L);
                        boolean zOptBoolean = jSONObject.optBoolean("is_group_thread", false);
                        boolean zOptBoolean2 = jSONObject.optBoolean("is_e2ee", false);
                        SettableFuture settableFutureA0f = C18N.A0f();
                        String string4 = jSONObject.getString("e2ee_image_uri");
                        if (!TextUtils.isEmpty(string4)) {
                            A00(context, C2F8.A01(C0C4.A04(string4)).A04(), this, settableFutureA0f, string3);
                            return settableFutureA0f;
                        }
                        if (zOptBoolean2) {
                            F7o f7o = new F7o((C4GJ) C1C7.A04(fbUserSession, 16585));
                            try {
                                long j = Long.parseLong(string2);
                                InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(f7o, 0);
                                MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
                                C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, C35681Gye.A00(f7o, mailboxFutureImplA04, 32, j), false);
                                mailboxFutureImplA04.addResultCallback(new GxG(fbUserSession, context, this, settableFutureA0f, string3, 7));
                                return settableFutureA0f;
                            } catch (NumberFormatException e) {
                                settableFutureA0f.setException(new IllegalArgumentException("Failed to parse message id", e));
                                return settableFutureA0f;
                            }
                        }
                        ThreadKey threadKeyA01 = ECH.A0T(fbUserSession).A01(context, string, zOptBoolean, zOptBoolean2);
                        if (threadKeyA01 == null) {
                            threadKeyA01 = ECG.A0T(string);
                        }
                        if (threadKeyA01 != null) {
                            ListenableFuture listenableFutureA00 = ((Ff6) AbstractC272018e.A07(context, 100334)).A00(fbUserSession, new FetchThreadParams(EnumC28211Dd.A04, null, ThreadCriteria.A02.A00(threadKeyA01), null, 20, 0L, false, false, true, false, false), string2, "fetch_thread", jOptLong);
                            C1E6.A0C(this.A00, new C3VJ(context, fbUserSession, this, settableFutureA0f, string2, string3, 0), listenableFutureA00);
                            return settableFutureA0f;
                        }
                        str = "Thread key is still null after trying to create thread key with thread id or parse thread id directly";
                    }
                }
            }
        }
        C18960nH.A02(C32190F4p.class, str);
        return GSH.A01();
    }
}
