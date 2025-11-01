package p000X;

import android.text.Editable;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import redex.C$StoreFenceHelper;

/* renamed from: X.Iov, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public class C39431Iov extends AbstractC39426Ioq {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C39431Iov(Editable editable, DisplayMetrics displayMetrics, int i, int i2, int i3, int i4) {
        super(displayMetrics, i + 1);
        String strA0u = AbstractC22356AkH.A0u(editable, i2, i3);
        int length = strA0u.length();
        String strA0M = "";
        for (int i5 = 0; i5 < length; i5++) {
            char cCharAt = strA0u.charAt(i5);
            if (!Character.isDigit(cCharAt)) {
                if (cCharAt != ' ') {
                    break;
                }
            } else {
                strA0M = AbstractC10760Rg.A0M(strA0M, cCharAt);
            }
        }
        int i6 = (strA0M.length() == 0 || strA0M.equals(ConstantsKt.CAMERA_ID_FRONT)) ? 1 : Integer.parseInt(strA0M);
        ((AbstractC39426Ioq) this).A02 = 4;
        ((AbstractC39426Ioq) this).A01 = i6;
        ((AbstractC42158Jyd) this).A01 = i4;
        ((AbstractC39426Ioq) this).A00 = TypedValue.applyDimension(2, 23.0f, displayMetrics);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
