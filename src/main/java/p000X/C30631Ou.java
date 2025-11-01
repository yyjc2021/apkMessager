package p000X;

import android.content.Intent;
import android.text.TextUtils;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.http.protocol.ApiErrorResult;
import com.facebook.inject.FbInjector;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.tigon.tigonhuc.HucClient;
import com.google.common.base.Preconditions;
import dalvik.annotation.optimization.NeverInline;
import java.io.IOException;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.StatusLine;
import org.apache.http.client.HttpResponseException;
import org.apache.http.util.EntityUtils;

/* renamed from: X.1Ou */
/* loaded from: classes2.dex */
public final class C30631Ou {
    public C49Y A00;
    public C0M4 A01;
    public final C0M4 A02;
    public final C0M4 A03 = new C271818c(65648);
    public final C0M4 A04 = new C271918d(114906);
    public final C0M4 A05 = new C271818c(98821);

    public C30631Ou() {
        C271818c c271818c = new C271818c(98421);
        C49Y c49y = (C49Y) C28231Dh.A01(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 65619);
        this.A01 = new C271918d(101318);
        this.A02 = c271818c;
        this.A00 = c49y;
    }

    private AbstractC38141kx A00(AbstractC38141kx abstractC38141kx) {
        String strA0J = C0FA.A0J(abstractC38141kx.A0H("error_data"), null);
        if (strA0J != null) {
            try {
                return ((C47P) this.A02.get()).A0F(strA0J);
            } catch (IOException unused) {
            }
        }
        return null;
    }

    public static String A01(AbstractC38141kx abstractC38141kx, String str) {
        return C0FA.A0J(abstractC38141kx.A0H(str), null);
    }

    private void A02(int i) {
        long j;
        C39B c39b;
        C39F c39f;
        Long lA0c;
        C0M4 c0m4 = this.A03;
        if (c0m4.get() != null) {
            String str = ((InterfaceC89084Dk) c0m4.get()).Ax1().mUserId;
            boolean zA0A = AbstractC29281Ij.A0A(str);
            C70413Kw c70413Kw = (C70413Kw) this.A04.get();
            if (!zA0A) {
                j = i;
                c39b = C39B.CLIENT_SESSION_VALIDATION;
                c39f = C39F.SESSION_VALIDATION_ERROR;
                if (str == null) {
                    lA0c = null;
                }
                C70413Kw.A00(c70413Kw, c39f, c39b, lA0c, Long.valueOf(j));
            }
            str = "-1";
            j = i;
            c39b = C39B.CLIENT_SESSION_VALIDATION;
            c39f = C39F.SESSION_VALIDATION_ERROR;
            lA0c = C18O.A0c(str);
            C70413Kw.A00(c70413Kw, c39f, c39b, lA0c, Long.valueOf(j));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:264:0x01f0 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:267:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:314:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A03(C30631Ou c30631Ou, AbstractC38141kx abstractC38141kx) throws C79183m8, C79333mP {
        String string;
        AbstractC38141kx abstractC38141kxA00;
        if (abstractC38141kx != null) {
            if (!abstractC38141kx.A0Y()) {
                if (!abstractC38141kx.A0U()) {
                    throw new C79333mP("Response was neither an array or a dictionary");
                }
                return;
            }
            if (abstractC38141kx.A0d(TraceFieldType.ErrorCode)) {
                AbstractC38141kx abstractC38141kxA002 = c30631Ou.A00(abstractC38141kx);
                throw new C79183m8(new ApiErrorResult(EnumC125885wC.API_EC_DOMAIN, C0FA.A0J((abstractC38141kxA002 == null || !abstractC38141kxA002.A0d("error_message")) ? abstractC38141kx.A0H("error_msg") : abstractC38141kxA002.A0G("error_message"), null), A01(abstractC38141kx, "error_data"), null, null, abstractC38141kx.toString(), null, null, C0FA.A02(abstractC38141kx.A0H(TraceFieldType.ErrorCode), 0), 0, true));
            }
            if (abstractC38141kx.A0d("error") && abstractC38141kx.A0H("error").A0V()) {
                throw new C79183m8(new ApiErrorResult(EnumC125885wC.API_EC_DOMAIN, C0FA.A0J(abstractC38141kx.A0H(AbstractC93724aA.A00(9)), null), null, null, null, abstractC38141kx.toString(), null, null, C0FA.A02(abstractC38141kx.A0H("error"), 0), 0, true));
            }
            if (abstractC38141kx.A0d("error") && abstractC38141kx.A0H("error").A0Y()) {
                AbstractC38141kx abstractC38141kxA0H = abstractC38141kx.A0H("error");
                if (abstractC38141kxA0H.A0d("code") && abstractC38141kxA0H.A0d("description")) {
                    int iA02 = C0FA.A02(abstractC38141kxA0H.A0H("code"), 0);
                    AbstractC38141kx abstractC38141kxA003 = c30631Ou.A00(abstractC38141kx);
                    String strA0L = (abstractC38141kxA003 == null || abstractC38141kxA003.A0G("sso_request_id") == null) ? null : abstractC38141kxA003.A0G("sso_request_id").A0L();
                    ApiErrorResult apiErrorResult = new ApiErrorResult(EnumC125885wC.GRAPHQL_KERROR_DOMAIN, A01(abstractC38141kxA0H, "description"), null, null, null, abstractC38141kx.toString(), null, null, iA02, 0, true);
                    if (iA02 == 102) {
                        throw new C32L(apiErrorResult);
                    }
                    if (iA02 != 190) {
                        if (iA02 == 1675007) {
                            throw new C3mB(apiErrorResult);
                        }
                        if (iA02 == 1675013) {
                            throw new C79213mC(apiErrorResult);
                        }
                        throw new C79183m8(apiErrorResult);
                    }
                    if (abstractC38141kxA0H.A0d("error_subcode")) {
                        int iA022 = C0FA.A02(abstractC38141kxA0H.A0H("error_subcode"), 0);
                        if (iA022 == 490) {
                            c30631Ou.A04(c30631Ou.A00(abstractC38141kxA0H));
                            return;
                        }
                        if (iA022 == 491 && strA0L != null && !TextUtils.isEmpty(strA0L)) {
                            AbstractC38141kx abstractC38141kxA004 = c30631Ou.A00(abstractC38141kxA0H);
                            String strA01 = null;
                            if (abstractC38141kxA004 != null && abstractC38141kxA004.A0d("sso_work_user_id")) {
                                strA01 = A01(abstractC38141kxA004, "sso_work_user_id");
                            }
                            c30631Ou.A05(strA0L, strA01);
                        }
                    }
                    throw new C32L(apiErrorResult);
                }
                if (abstractC38141kxA0H.A0d("message")) {
                    boolean z = false;
                    int iA023 = abstractC38141kxA0H.A0d("code") ? C0FA.A02(abstractC38141kxA0H.A0H("code"), 0) : 0;
                    int iA024 = abstractC38141kxA0H.A0d("error_subcode") ? C0FA.A02(abstractC38141kxA0H.A0H("error_subcode"), 0) : 0;
                    String strA00 = AbstractC44809L6o.A00(404);
                    String strA012 = abstractC38141kxA0H.A0d(strA00) ? A01(abstractC38141kxA0H, strA00) : null;
                    String strA013 = abstractC38141kxA0H.A0d("error_user_msg") ? A01(abstractC38141kxA0H, "error_user_msg") : null;
                    String strA014 = abstractC38141kxA0H.A0d("www_request_id") ? A01(abstractC38141kxA0H, "www_request_id") : null;
                    String strA015 = abstractC38141kxA0H.A0d("type") ? A01(abstractC38141kxA0H, "type") : null;
                    AbstractC38141kx abstractC38141kxA005 = c30631Ou.A00(abstractC38141kxA0H);
                    String strA0L2 = (abstractC38141kxA005 == null || abstractC38141kxA005.A0G("sso_request_id") == null) ? null : abstractC38141kxA005.A0G("sso_request_id").A0L();
                    if (iA023 == 190) {
                        c30631Ou.A02(iA023);
                        if (iA024 == 490) {
                            c30631Ou.A04(c30631Ou.A00(abstractC38141kxA0H));
                        } else if (iA024 != 491) {
                            if (iA024 == 496) {
                            }
                            if (C1XO.A00() && z) {
                                return;
                            }
                            abstractC38141kxA00 = c30631Ou.A00(abstractC38141kxA0H);
                            if (abstractC38141kxA00 != null) {
                                AbstractC38141kx abstractC38141kxA0G = abstractC38141kxA00.A0G("fb-svr-classification");
                                AbstractC38141kx abstractC38141kxA0G2 = abstractC38141kxA00.A0G("fb-wr-daily-threshold");
                                c30631Ou.A08(abstractC38141kxA0G != null ? abstractC38141kxA0G.toString().replace("\"", "") : null, abstractC38141kxA0G2 != null ? abstractC38141kxA0G2.toString().replace("\"", "") : null);
                            } else {
                                c30631Ou.A08(null, null);
                            }
                            if (z) {
                                return;
                            }
                        } else {
                            if (strA0L2 != null && !TextUtils.isEmpty(strA0L2)) {
                                AbstractC38141kx abstractC38141kxA006 = c30631Ou.A00(abstractC38141kxA0H);
                                String strA016 = null;
                                if (abstractC38141kxA006 != null && abstractC38141kxA006.A0d("sso_work_user_id")) {
                                    strA016 = A01(abstractC38141kxA006, "sso_work_user_id");
                                }
                                c30631Ou.A05(strA0L2, strA016);
                            }
                            if (C1XO.A00()) {
                            }
                            abstractC38141kxA00 = c30631Ou.A00(abstractC38141kxA0H);
                            if (abstractC38141kxA00 != null) {
                            }
                            if (z) {
                            }
                        }
                        z = true;
                        if (C1XO.A00()) {
                        }
                        abstractC38141kxA00 = c30631Ou.A00(abstractC38141kxA0H);
                        if (abstractC38141kxA00 != null) {
                        }
                        if (z) {
                        }
                    } else if (iA023 == 102) {
                        c30631Ou.A02(iA023);
                    }
                    AbstractC38141kx abstractC38141kxA0H2 = abstractC38141kxA0H.A0H("error_data");
                    if (iA023 == 3116) {
                        string = C0FA.A0J(abstractC38141kxA0H2, null);
                        if (string == null) {
                            string = "";
                        }
                    } else {
                        string = abstractC38141kxA0H2.toString();
                    }
                    throw new C79183m8(new ApiErrorResult(EnumC125885wC.API_EC_DOMAIN, A01(abstractC38141kxA0H, "message"), string, strA012, strA013, abstractC38141kx.toString(), strA014, strA015, iA023, iA024, true));
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A04(AbstractC38141kx abstractC38141kx) {
        boolean z;
        String strA0J = abstractC38141kx == null ? "" : C0FA.A0J(abstractC38141kx.A0H("checkpoint_flow_id"), null);
        String strA0J2 = abstractC38141kx != null ? C0FA.A0J(abstractC38141kx.A0H("checkpoint_content_id"), null) : "";
        if (abstractC38141kx != null) {
            z = C0FA.A0L(abstractC38141kx.A0H("show_native_checkpoints"), false);
        }
        C0M4 c0m4 = this.A01;
        Preconditions.checkNotNull(c0m4);
        ((C34187GBo) c0m4.get()).A00(strA0J);
        this.A00.Cur(new Intent().setAction("com.facebook.http.protocol.CHECKPOINT_API_EXCEPTION").putExtra("checkpoint_flow_id", strA0J).putExtra("checkpoint_content_id", strA0J2).putExtra("show_native_checkpoints", z));
    }

    private void A05(String str, String str2) {
        C272118f.A01(HucClient.BODY_UPLOAD_TIMEOUT_SECONDS);
        if (str2 != null) {
            C3IG c3ig = (C3IG) this.A05.get();
            String str3 = c3ig.A01 ? "com.facebook.BLOKS_REAUTH_WORK_USER" : "com.facebook.REAUTH_WORK_USER";
            C49Y c49y = (C49Y) C273418w.A0D(c3ig.A00);
            Intent intent = new Intent();
            intent.setAction(str3);
            intent.putExtra(AbstractC36434HSp.A00(278), str);
            intent.putExtra("arg_work_user_id", str2);
            c49y.Cur(intent);
        }
    }

    public void A06(AbstractC78133k5 abstractC78133k5, int i) throws C79183m8, HttpResponseException {
        if (i >= 300) {
            String strA0T = ((C47P) this.A02.get()).A0T(abstractC78133k5.A1G(AbstractC38141kx.class));
            if (i >= 400) {
                A07(strA0T);
            }
            StringBuilder sbA0n = AnonymousClass001.A0n(null);
            if (strA0T != null) {
                sbA0n.append('\n');
                sbA0n.append(strA0T);
            }
            throw new HttpResponseException(i, sbA0n.toString());
        }
    }

    @NeverInline
    public void A07(String str) throws C79183m8 {
        if (AbstractC29281Ij.A0A(str)) {
            return;
        }
        try {
            A03(this, ((C47P) this.A02.get()).A0F(str));
        } catch (C79183m8 e) {
            throw e;
        } catch (AbstractC79203mA | IOException unused) {
        }
    }

    public void A08(String str, String str2) {
        ViewerContext viewerContextAx1 = ((InterfaceC89084Dk) this.A03.get()).Ax1();
        if (viewerContextAx1 != ViewerContext.A01) {
            this.A00.Cur(new Intent().putExtra("arg_uid", viewerContextAx1.mUserId).setAction("com.facebook.http.protocol.AUTH_TOKEN_EXCEPTION").putExtra("SVR_RESULT", str).putExtra("waiting_room_daily_limit", str2));
        }
    }

    public void A09(HttpResponse httpResponse) throws C79183m8, HttpResponseException {
        StatusLine statusLine = httpResponse.getStatusLine();
        HttpEntity entity = httpResponse.getEntity();
        int statusCode = statusLine.getStatusCode();
        String reasonPhrase = statusLine.getReasonPhrase();
        if (statusCode >= 300) {
            String string = entity != null ? EntityUtils.toString(entity) : null;
            if (statusCode >= 400) {
                A07(string);
            }
            StringBuilder sbA0n = AnonymousClass001.A0n(reasonPhrase);
            if (string != null) {
                sbA0n.append('\n');
                sbA0n.append(string);
            }
            throw new HttpResponseException(statusCode, sbA0n.toString());
        }
    }
}
