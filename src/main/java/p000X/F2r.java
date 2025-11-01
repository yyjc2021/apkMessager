package p000X;

import android.view.View;
import kotlin.Deprecated;

/* loaded from: classes7.dex */
public final class F2r extends FSz {
    public final View.OnClickListener A00;
    public final InterfaceC36423HSd A01;
    public final String A02;
    public final String A03;

    @Deprecated(message = "")
    public F2r(InterfaceC36423HSd interfaceC36423HSd, String str) {
        this.A03 = str;
        this.A01 = interfaceC36423HSd;
        this.A02 = null;
        this.A00 = null;
    }

    public F2r(View.OnClickListener onClickListener, String str, String str2) {
        this.A03 = str2;
        this.A01 = null;
        this.A02 = str;
        this.A00 = onClickListener;
    }
}
