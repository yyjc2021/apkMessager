package com.facebook.cameracore.ardelivery.xplat.models;

import com.facebook.cameracore.ardelivery.model.ARAssetType;
import com.facebook.cameracore.ardelivery.model.ARRequestAsset;
import p000X.AbstractC22360AkL;
import p000X.AnonymousClass001;
import p000X.C18O;
import p000X.C18P;
import p000X.C18Q;
import p000X.C48168MvA;
import p000X.LBB;

/* loaded from: classes9.dex */
public final class XplatEffectLoggingInfo {
    public int arEffectDownloadQPLInstanceKey;
    public final String effectId;
    public final String effectInstanceID;
    public final String effectSessionID;
    public final boolean isPrefetch;
    public final String oneCameraActiveSessionID;
    public final String operationUniqueID;
    public final String productName;
    public final String productSessionID;
    public final String requestSource;

    public XplatEffectLoggingInfo(boolean z) {
        this("", C18P.A0i(), C18P.A0i(), "", z, "", "", "", C18O.A0e(), 0);
    }

    public final int getArEffectDownloadQPLInstanceKey() {
        return this.arEffectDownloadQPLInstanceKey;
    }

    public final String getEffectId() {
        return this.effectId;
    }

    public final String getEffectInstanceID() {
        return this.effectInstanceID;
    }

    public final String getEffectSessionID() {
        return this.effectSessionID;
    }

    public final String getOneCameraActiveSessionID() {
        return this.oneCameraActiveSessionID;
    }

    public final String getOperationUniqueID() {
        return this.operationUniqueID;
    }

    public final String getProductName() {
        return this.productName;
    }

    public final String getProductSessionID() {
        return this.productSessionID;
    }

    public final String getRequestSource() {
        return this.requestSource;
    }

    public final boolean isPrefetch() {
        return this.isPrefetch;
    }

    public final void setArEffectDownloadQPLInstanceKey(int i) {
        this.arEffectDownloadQPLInstanceKey = i;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public XplatEffectLoggingInfo(C48168MvA c48168MvA, ARRequestAsset aRRequestAsset) {
        C18P.A1I(c48168MvA, aRRequestAsset);
        LBB lbb = aRRequestAsset.A02;
        String str = lbb.A09;
        str = str == null ? "" : str;
        String strA0i = c48168MvA.A01;
        strA0i = strA0i == null ? C18P.A0i() : strA0i;
        String strA0i2 = c48168MvA.A00;
        strA0i2 = strA0i2 == null ? C18P.A0i() : strA0i2;
        String str2 = lbb.A0A;
        str2 = str2 == null ? "" : str2;
        boolean z = c48168MvA.A04;
        String str3 = c48168MvA.A03;
        str3 = str3 == null ? "" : str3;
        String str4 = c48168MvA.A02;
        this(str, strA0i, strA0i2, str2, z, str3, str4 == null ? "" : str4, "", C18P.A0i(), 0);
        if (lbb.A02 == ARAssetType.EFFECT) {
        } else {
            throw AnonymousClass001.A0P("This adapter is only for effect asset");
        }
    }

    public XplatEffectLoggingInfo(String str, String str2, String str3, String str4, boolean z, String str5, String str6, String str7, String str8, int i) {
        C18Q.A0W(str, str2, str3);
        AbstractC22360AkL.A1P(str5, str6);
        this.effectId = str;
        this.operationUniqueID = str2;
        this.effectSessionID = str3;
        this.effectInstanceID = str4;
        this.isPrefetch = z;
        this.productSessionID = str5;
        this.productName = str6;
        this.requestSource = str7;
        this.oneCameraActiveSessionID = str8;
        this.arEffectDownloadQPLInstanceKey = i;
    }
}
