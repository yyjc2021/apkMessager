package p000X;

import android.content.Context;
import android.content.DialogInterface;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelStoreOwner;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebookpay.logging.FBPayLoggerData;
import java.util.HashSet;

/* renamed from: X.Mg0, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47313Mg0 {
    public static void A00(Context context, DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2, LifecycleOwner lifecycleOwner, C46754MOi c46754MOi, PaymentsLoggingSessionData paymentsLoggingSessionData) {
        FBPayLoggerData fBPayLoggerData;
        C45046LLo c45046LLo = (C45046LLo) N3L.A00((ViewModelStoreOwner) lifecycleOwner).get(C45046LLo.class);
        if (paymentsLoggingSessionData != null) {
            fBPayLoggerData = AbstractC47315Mg3.A00(paymentsLoggingSessionData);
        } else {
            HashSet hashSetA0x = AnonymousClass001.A0x();
            fBPayLoggerData = new FBPayLoggerData(null, c46754MOi.A00.getString("BUNDLE_KEY_PAYMENT_TYPE"), AbstractC104534v3.A01(), null, AbstractC93764aE.A0e("sessionId", hashSetA0x, hashSetA0x));
        }
        C24750yX.A0G(fBPayLoggerData, 0);
        c45046LLo.A01 = fBPayLoggerData;
        LiveData liveDataA00 = c45046LLo.A00(c46754MOi);
        DialogC37024HhJ dialogC37024HhJA00 = AbstractC44810L6p.A0T(context).A00();
        liveDataA00.observe(lifecycleOwner, new C48886Nci(4, liveDataA00, onClickListener2, onClickListener, dialogC37024HhJA00));
        dialogC37024HhJA00.setOnCancelListener(new GTI(onClickListener2, 10));
    }
}
