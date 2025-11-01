package p000X;

import android.graphics.Typeface;
import com.google.common.base.Preconditions;
import redex.C$StoreFenceHelper;

/* renamed from: X.Msj */
/* loaded from: classes9.dex */
public final class C48049Msj {
    public Typeface A00;
    public EnumC46560MFn A01;
    public String A02;

    public C48049Msj(C48050Msk c48050Msk) {
        Preconditions.checkNotNull(c48050Msk.A00);
        Preconditions.checkNotNull(c48050Msk.A01);
        Preconditions.checkNotNull(c48050Msk.A02);
        this.A00 = c48050Msk.A00;
        this.A01 = c48050Msk.A01;
        this.A02 = c48050Msk.A02;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
