package p000X;

import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LZI extends C63012tB {
    public final C48037MsX A00;

    @NeverInline
    public LZI(C48037MsX c48037MsX) {
        C49809Nzm c49809Nzm = new C49809Nzm();
        c49809Nzm.A00 = c48037MsX;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        super(c49809Nzm, "com.google.android.gms.auth.api.phone.SMS_RETRIEVED");
        this.A00 = c48037MsX;
    }
}
