package p000X;

import com.facebook.ixt.enrollmenttrigger.IXTEnrollmentActivity;

/* loaded from: classes9.dex */
public final class OBC implements Runnable {
    public static final String __redex_internal_original_name = "IXTEnrollmentActivity$1";
    public final /* synthetic */ IXTEnrollmentActivity A00;
    public final /* synthetic */ MXy A01;

    public OBC(IXTEnrollmentActivity iXTEnrollmentActivity, MXy mXy) {
        this.A00 = iXTEnrollmentActivity;
        this.A01 = mXy;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A01.A00();
    }
}
