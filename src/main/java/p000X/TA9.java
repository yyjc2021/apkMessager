package p000X;

import android.content.Context;
import android.widget.EditText;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TA9 {
    public final TV0 A00;

    public TA9(Context context, EditText editText, C0X0 c0x0, LifecycleOwner lifecycleOwner, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, TFW tfw, String str, Function0 function0) {
        if (!AbstractC22352AkD.A1Z(str)) {
            throw C18P.A0h(str);
        }
        TV0 tv0 = new TV0();
        tv0.A06 = C1Y9.A02;
        tv0.A00 = -1;
        tv0.A08 = C1YE.A01;
        tv0.A01 = context;
        tv0.A05 = fbUserSession;
        tv0.A09 = tfw;
        tv0.A0H = function0;
        tv0.A03 = c0x0;
        tv0.A04 = lifecycleOwner;
        tv0.A07 = abstractC90674Kz;
        tv0.A02 = editText;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = tv0;
    }
}
