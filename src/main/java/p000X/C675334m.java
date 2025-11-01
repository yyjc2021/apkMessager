package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.base.Platform;
import com.google.common.base.Preconditions;

/* renamed from: X.34m */
/* loaded from: classes2.dex */
public final class C675334m extends AbstractC1081355v {
    public FbUserSession A00;
    public C1081455w A01;
    public final Bundle A02;
    public final String A03;

    public C675334m(Bundle bundle, FbUserSession fbUserSession, String str, String str2, String str3, int i, int i2, long j, long j2) {
        super(str, str2, i, i2, j, j2);
        Preconditions.checkArgument(!Platform.stringIsNullOrEmpty(str3));
        this.A03 = str3;
        this.A02 = bundle;
        this.A00 = fbUserSession;
    }

    @Override // p000X.AbstractC1081355v
    public String A00() {
        return this.A03;
    }
}
