package p000X;

import android.text.TextUtils;
import redex.C$StoreFenceHelper;

/* renamed from: X.MzY, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48338MzY {
    public EnumC46609MHr A00;
    public String A01;
    public Throwable A02;

    public MMH A00() {
        if (this.A00 == null) {
            throw AnonymousClass001.A0L("Must set load exception type");
        }
        String strJoin = TextUtils.isEmpty(this.A01) ? this.A00.mMessage : this.A01;
        Throwable th = this.A02;
        if (th != null) {
            strJoin = TextUtils.join(";", new String[]{strJoin, th.getMessage()});
        }
        EnumC46609MHr enumC46609MHr = this.A00;
        MMH mmh = new MMH(strJoin, this.A02);
        mmh.mType = enumC46609MHr;
        mmh.mStatusCode = null;
        mmh.mAdditionalAnnotations = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return mmh;
    }
}
