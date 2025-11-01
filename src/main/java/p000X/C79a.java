package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;

/* renamed from: X.79a, reason: invalid class name */
/* loaded from: classes4.dex */
public interface C79a {
    public static final String A00 = AbstractC10760Rg.A0Z(C79a.class.getCanonicalName(), "REQUEST_REFRESH_CONNECTION");

    void ARp(FbUserSession fbUserSession, EnumC96604fl enumC96604fl, String str);

    void ARq(FbUserSession fbUserSession, EnumC96604fl enumC96604fl);

    String B9A();

    ImmutableList BHV();

    void Cls(FbUserSession fbUserSession, String str);

    boolean isEnabled();
}
