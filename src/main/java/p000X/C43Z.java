package p000X;

import com.facebook.auth.credentials.SessionCookie;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import java.io.IOException;

/* renamed from: X.43Z */
/* loaded from: classes3.dex */
public final class C43Z {
    public static final ImmutableSet A03 = ImmutableSet.A05("xs", "c_user", "datr", "fr");
    public final C870943i A00;
    public final C47P A01;
    public final boolean A02;

    public C43Z() {
        C47P c47p = (C47P) C272118f.A01(98421);
        C870943i c870943i = (C870943i) C272118f.A01(32931);
        Boolean bool = (Boolean) C272118f.A01(131142);
        this.A01 = c47p;
        this.A00 = c870943i;
        this.A02 = bool.booleanValue();
    }

    public ImmutableList A00(String str) {
        String str2;
        String str3;
        ImmutableList immutableListBuild = null;
        if (str != null) {
            try {
                try {
                    AbstractC78133k5 abstractC78133k5A05 = this.A01.A09().A05(str);
                    try {
                        if (abstractC78133k5A05.A22() == EnumC39391nP.A05) {
                            ImmutableList.Builder builder = ImmutableList.builder();
                            while (abstractC78133k5A05.A22() != EnumC39391nP.A01) {
                                SessionCookie sessionCookieA00 = AbstractC871043j.A00(abstractC78133k5A05);
                                if (sessionCookieA00 != null) {
                                    sessionCookieA00.mHttpOnly = sessionCookieA00.mHttpOnly || ((str3 = sessionCookieA00.mName) != null && this.A00.A00.contains(str3));
                                    sessionCookieA00.mSecure = sessionCookieA00.mSecure || ((str2 = sessionCookieA00.mName) != null && A03.contains(str2));
                                    builder.add((Object) sessionCookieA00);
                                    if (this.A02) {
                                        SessionCookie sessionCookie = new SessionCookie();
                                        sessionCookie.mPath = sessionCookieA00.mPath;
                                        sessionCookie.mName = sessionCookieA00.mName;
                                        sessionCookie.mValue = sessionCookieA00.mValue;
                                        sessionCookie.mSecure = sessionCookieA00.mSecure;
                                        String str4 = sessionCookieA00.mDomain;
                                        sessionCookie.mDomain = str4;
                                        sessionCookie.mExpires = sessionCookieA00.mExpires;
                                        sessionCookie.mHttpOnly = sessionCookieA00.mHttpOnly;
                                        sessionCookie.mSameSite = sessionCookieA00.mSameSite;
                                        sessionCookie.mDomain = str4.replace("facebook.com", AnonymousClass000.A00(268));
                                        builder.add((Object) sessionCookie);
                                    }
                                }
                            }
                            immutableListBuild = builder.build();
                        }
                    } catch (IOException unused) {
                    } catch (Throwable th) {
                        try {
                            abstractC78133k5A05.close();
                            throw th;
                        } catch (IOException unused2) {
                            throw th;
                        }
                    }
                    abstractC78133k5A05.close();
                    return immutableListBuild;
                } catch (IOException unused3) {
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return immutableListBuild;
    }
}
