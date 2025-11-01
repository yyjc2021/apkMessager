package p000X;

import android.os.Build;
import android.view.MotionEvent;
import android.view.Window;
import com.facebook.common.dextricks.Constants;
import kotlin.jvm.functions.Function0;

/* renamed from: X.HoZ, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class DialogC37351HoZ extends C0RW {
    public S82 A00;
    public C58441TFw A01;
    public Function0 A02;

    public final void A05(EnumC56738STv enumC56738STv, Function0 function0) {
        boolean zA0Q = C24750yX.A0Q(0, function0, enumC56738STv);
        this.A02 = function0;
        Window window = getWindow();
        C24750yX.A0F(window);
        window.setFlags(-8193, Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED);
        S82 s82 = this.A00;
        int iOrdinal = enumC56738STv.ordinal();
        int i = 1;
        if (iOrdinal == 0) {
            i = 0;
        } else if (iOrdinal != zA0Q) {
            throw C18N.A16();
        }
        s82.setLayoutDirection(i);
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setLayout(-1, -1);
        }
        Window window3 = getWindow();
        if (window3 != null) {
            window3.setSoftInputMode(Build.VERSION.SDK_INT >= 30 ? 48 : 16);
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
    }

    @Override // android.app.Dialog
    public boolean onTouchEvent(MotionEvent motionEvent) {
        C24750yX.A0G(motionEvent, 0);
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        if (zOnTouchEvent) {
            this.A02.invoke();
        }
        return zOnTouchEvent;
    }
}
