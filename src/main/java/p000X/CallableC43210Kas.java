package p000X;

import android.content.Context;
import android.widget.EditText;
import com.airbnb.lottie.LottieAnimationView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.pages.common.requesttime.shared.cancelappointment.RejectAppointmentActivity;
import com.google.common.base.Preconditions;
import java.io.InputStream;
import java.util.concurrent.Callable;

/* renamed from: X.Kas */
/* loaded from: classes8.dex */
public final class CallableC43210Kas implements Callable {

    /* renamed from: $t */
    public final int f2463$t;
    public final Object A00;
    public final String A01;

    public CallableC43210Kas(String str, Object obj, int i) {
        this.f2463$t = i;
        this.A00 = obj;
        this.A01 = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.concurrent.Callable
    public final Object call() {
        C84793wt c84793wtA00;
        FbUserSession fbUserSession;
        String strA0t;
        IY8 iy8;
        IY9 iy9;
        switch (this.f2463$t) {
            case 0:
                LottieAnimationView lottieAnimationView = (LottieAnimationView) this.A00;
                String str = this.A01;
                boolean z = lottieAnimationView.A03;
                Context context = lottieAnimationView.getContext();
                return z ? AbstractC54061QnR.A01(context, str, AbstractC10760Rg.A0Z("asset_", str)) : AbstractC54061QnR.A01(context, str, null);
            case 1:
                return AbstractC54061QnR.A03((InputStream) this.A00, this.A01);
            case 2:
                C64352vo c64352voA00 = C64352vo.A00(22);
                c64352voA00.A0A(this.A01, "order_receipt_id");
                c64352voA00.A07("item_count", 5);
                c84793wtA00 = C84793wt.A00(c64352voA00);
                c84793wtA00.A0C(600L);
                c84793wtA00.A0B(600L);
                IY9 iy92 = (IY9) this.A00;
                CallerContext callerContext = IY9.A0Z;
                iy9 = iy92;
                fbUserSession = iy9.A04;
                iy8 = iy9;
                Preconditions.checkNotNull(fbUserSession);
                iy8.requireContext();
                return ECG.A0A(fbUserSession, c84793wtA00);
            case 3:
                C64352vo c64352voA002 = C64352vo.A00(22);
                c64352voA002.A0A(this.A01, "order_receipt_id");
                c64352voA002.A07("item_count", 10);
                IY9 iy93 = (IY9) this.A00;
                CallerContext callerContext2 = IY9.A0Z;
                C58462jc c58462jc = iy93.A07;
                if (c58462jc != null && (strA0t = c58462jc.A0t(-77796550)) != null) {
                    c64352voA002.A08("item_after_cursor", strA0t);
                }
                c84793wtA00 = C84793wt.A00(c64352voA002);
                c84793wtA00.A0C(600L);
                c84793wtA00.A0B(600L);
                iy9 = iy93;
                fbUserSession = iy9.A04;
                iy8 = iy9;
                Preconditions.checkNotNull(fbUserSession);
                iy8.requireContext();
                return ECG.A0A(fbUserSession, c84793wtA00);
            case 4:
                C64352vo c64352voA003 = C64352vo.A00(24);
                c64352voA003.A0A(this.A01, "shipment_id");
                c64352voA003.A07("item_count", 20);
                c64352voA003.A07("event_count", 20);
                c84793wtA00 = C84793wt.A00(c64352voA003);
                c84793wtA00.A0C(600L);
                c84793wtA00.A0B(600L);
                IY8 iy82 = (IY8) this.A00;
                CallerContext callerContext3 = IY8.A0c;
                fbUserSession = iy82.A08;
                iy8 = iy82;
                Preconditions.checkNotNull(fbUserSession);
                iy8.requireContext();
                return ECG.A0A(fbUserSession, c84793wtA00);
            default:
                RejectAppointmentActivity rejectAppointmentActivity = (RejectAppointmentActivity) this.A00;
                C178148Ze c178148Ze = rejectAppointmentActivity.A0D;
                if (rejectAppointmentActivity.A02 != null) {
                    C178148Ze.A00(c178148Ze, "profservices_booking_admin_decline_request", rejectAppointmentActivity.A03, rejectAppointmentActivity.A04, rejectAppointmentActivity.A06);
                    C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, rejectAppointmentActivity.A06, "appointment_id");
                    C06T.A00(c06tA0Q, rejectAppointmentActivity.A03, "page_id");
                    EditText editText = rejectAppointmentActivity.A00;
                    C06T.A00(c06tA0Q, String.valueOf(editText != null ? editText.getText() : null), AbstractC93724aA.A00(171));
                    GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, this.A01, "recurrence_cancellation_type");
                    GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "input");
                    FbUserSession fbUserSession2 = rejectAppointmentActivity.A02;
                    if (fbUserSession2 != null) {
                        C1OB c1ob = (C1OB) C1C7.A02(null, fbUserSession2, 16586);
                        C99824lL c99824lLA0C = ECJ.A0C(graphQlQueryParamSetA0E, new C84803wu(C38041I5i.class, "RecurringAppointmentCancelMutation", null, "input", "fbandroid", -826320920, 384, 2136848324L, 2136848324L, false, true));
                        AbstractC93734aB.A1N(c99824lLA0C, 719088512172496L);
                        return c1ob.A04(c99824lLA0C);
                    }
                }
                C24750yX.A0O("fbUserSession");
                throw C0RU.createAndThrow();
        }
    }
}
