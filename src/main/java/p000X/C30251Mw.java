package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;

/* renamed from: X.1Mw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C30251Mw {
    public boolean A00 = false;
    public final Bundle A01;
    public final FbUserSession A02;
    public final CallerContext A03;
    public final String A04;
    public final String A05;
    public final boolean A06;

    public C30251Mw(Bundle bundle, FbUserSession fbUserSession, CallerContext callerContext, String str, String str2, boolean z) {
        this.A04 = str;
        this.A05 = str2;
        this.A01 = bundle;
        this.A06 = z;
        this.A03 = callerContext;
        this.A02 = fbUserSession;
    }
}
