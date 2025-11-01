package com.facebook.tigon;

import com.facebook.tigon.iface.TigonErrorCode;
import p000X.C24750yX;
import p000X.C61212q4;

/* loaded from: classes2.dex */
public final class TigonError {
    public static final C61212q4 Companion = new C61212q4();
    public static final TigonError None = new TigonError(TigonErrorCode.NONE, "", 0, "");
    public final String analyticsDetail;
    public final TigonErrorCode category;
    public final int domainErrorCode;
    public final String errorDomain;

    public TigonError(TigonErrorCode tigonErrorCode, String str, int i, String str2) {
        C24750yX.A0G(str2, 4);
        this.category = tigonErrorCode;
        this.errorDomain = str;
        this.domainErrorCode = i;
        this.analyticsDetail = str2;
    }
}
