package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.p116ui.media.attachments.source.MediaResourceSendSource;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.Jlw */
/* loaded from: classes8.dex */
public final class C41695Jlw {
    public Context A00;
    public C1Ae A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public String A05;
    public String A06;

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r18v0 X.Jlw) */
    public static final synchronized void A00(FbUserSession fbUserSession, InterfaceC44579Kyz interfaceC44579Kyz, C41695Jlw c41695Jlw, String str) {
        String str2;
        synchronized (c41695Jlw) {
            if (!ECH.A0d(c41695Jlw.A03).A07() && (str2 = c41695Jlw.A05) != null && str2.length() != 0) {
                C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str, "invoice_id");
                C06T.A00(c06tA0Q, c41695Jlw.A05, AbstractC50862Ofx.A00(39));
                String str3 = c41695Jlw.A06;
                if (str3 != null && str3.length() != 0) {
                    C06T.A00(c06tA0Q, str3, "qr_code");
                }
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0U, "input");
                C1E6.A0E(KJX.A01(interfaceC44579Kyz, 16), C1O9.A02(fbUserSession).A04(C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C38051I5s.class, "MCOMAttachReceiptMutation", null, "input", "fbandroid", 304493306, 384, 3663170245L, 3663170245L, false, true))), ECH.A18(c41695Jlw.A04));
            }
        }
    }

    public static final void A01(InterfaceC44579Kyz interfaceC44579Kyz, C41695Jlw c41695Jlw) {
        ECH.A0d(c41695Jlw.A03).A02();
        interfaceC44579Kyz.Ccc();
    }

    public final void A02(Context context, Uri uri, FbUserSession fbUserSession, InterfaceC44579Kyz interfaceC44579Kyz, String str) {
        C24750yX.A0J(uri, str);
        interfaceC44579Kyz.Cch();
        C5LB c5lbA0d = ECH.A0d(this.A03);
        ListenableFuture listenableFutureA00 = Kb3.A00(ECH.A0p(this.A02), context, uri, 10);
        C24750yX.A0C(listenableFutureA00);
        c5lbA0d.A04(new C45194LWp(fbUserSession, interfaceC44579Kyz, this, str, 8), listenableFutureA00, "qr_scanning_task_key");
        C5LB c5lbA0d2 = ECH.A0d(this.A03);
        HRG hrg = (HRG) C1C7.A03(this.A01.A00.A00, fbUserSession, 132652);
        C5VS c5vsA00 = C5VS.A00();
        c5vsA00.A0G = uri;
        c5vsA00.A09(MediaResourceSendSource.A03);
        c5vsA00.A0x = "image/png";
        c5vsA00.A07(C5VO.A08);
        ListenableFuture listenableFutureDCr = hrg.DCr(AbstractC93734aB.A0p(c5vsA00));
        C24750yX.A0C(listenableFutureDCr);
        c5lbA0d2.A04(new C45194LWp(fbUserSession, interfaceC44579Kyz, this, str, 7), listenableFutureDCr, "photo_upload_task_key");
    }
}
