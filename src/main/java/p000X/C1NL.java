package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.google.common.base.MoreObjects;
import com.google.common.base.Objects;
import java.util.Arrays;

/* renamed from: X.1NL */
/* loaded from: classes2.dex */
public final class C1NL {
    public final Bundle A00;
    public final FbUserSession A01;
    public final CallerContext A02;
    public final C30281Mz A03;
    public final C30261Mx A04;
    public final String A05;
    public final String A06;

    public C1NL(Bundle bundle, FbUserSession fbUserSession, CallerContext callerContext, C30281Mz c30281Mz, C30261Mx c30261Mx, String str, String str2) {
        this(str2, bundle, str, c30261Mx, callerContext, fbUserSession, c30281Mz);
    }

    public C1NL(Bundle bundle, FbUserSession fbUserSession, String str) {
        this(str, bundle, (String) null, (C30261Mx) null, (CallerContext) null, fbUserSession, (C30281Mz) null);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C1NL)) {
            return false;
        }
        C1NL c1nl = (C1NL) obj;
        return c1nl.A06.equals(this.A06) && c1nl.A00.equals(this.A00) && Objects.equal(this.A01, c1nl.A01);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A06, this.A00, this.A01});
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("id", this.A05);
        stringHelper.add("type", this.A06);
        stringHelper.add("bundle", this.A00);
        stringHelper.add("caller_context", this.A02);
        stringHelper.add("fb_user_session", this.A01);
        return stringHelper.toString();
    }

    public C1NL(String str, Bundle bundle, String str2, C30261Mx c30261Mx, CallerContext callerContext, FbUserSession fbUserSession, C30281Mz c30281Mz) {
        this.A06 = str;
        this.A00 = bundle;
        this.A04 = c30261Mx;
        this.A02 = callerContext;
        this.A01 = fbUserSession;
        this.A03 = c30281Mz;
        this.A05 = str2;
    }
}
