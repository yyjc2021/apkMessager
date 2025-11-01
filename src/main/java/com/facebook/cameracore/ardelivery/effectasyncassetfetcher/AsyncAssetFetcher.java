package com.facebook.cameracore.ardelivery.effectasyncassetfetcher;

import android.os.Build;
import android.text.TextUtils;
import com.facebook.cameracore.ardelivery.effectasyncassetfetcher.listener.OnAsyncAssetFetchCompletedListener;
import com.facebook.cameracore.ardelivery.listener.CancelableToken;
import com.facebook.cameracore.ardelivery.model.ARAssetType;
import com.facebook.cameracore.ardelivery.model.ARRequestAsset;
import com.facebook.jni.HybridData;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import p000X.AbstractC22358AkJ;
import p000X.AnonymousClass001;
import p000X.AnonymousClass066;
import p000X.C0RG;
import p000X.C18960nH;
import p000X.C20050pB;
import p000X.InterfaceC50530OXb;
import p000X.MHO;
import p000X.OTU;

/* loaded from: classes9.dex */
public class AsyncAssetFetcher {
    public static final String TAG = "AsyncAssetFetcher";
    public final List mAsyncAssets;
    public final String mEffectId;
    public final String mEffectInstanceId;
    public final InterfaceC50530OXb mFetchCallback;
    public HybridData mHybridData;
    public final boolean mIsLoggingDisabled;

    public AsyncAssetFetcher(String str, String str2, List list, InterfaceC50530OXb interfaceC50530OXb, boolean z) {
        HybridData hybridDataInitHybrid;
        this.mEffectId = str;
        this.mEffectInstanceId = str2;
        this.mAsyncAssets = list;
        this.mFetchCallback = interfaceC50530OXb;
        this.mIsLoggingDisabled = z;
        if ("robolectric".equals(Build.FINGERPRINT)) {
            hybridDataInitHybrid = null;
        } else {
            C20050pB.loadLibrary("ard-android-async-asset-fetcher");
            hybridDataInitHybrid = initHybrid();
        }
        this.mHybridData = hybridDataInitHybrid;
    }

    public static ARAssetType fromAsyncAssetType(MHO mho) {
        if (mho == MHO.Remote) {
            return ARAssetType.REMOTE;
        }
        if (mho == MHO.Block || mho == MHO.ShareableBlock || mho == MHO.ExternalBlock) {
            return ARAssetType.ASYNC;
        }
        return null;
    }

    private native HybridData initHybrid();

    public CancelableToken fetchAsyncAsset(String str, String str2, String str3, int i, int i2, int i3, OnAsyncAssetFetchCompletedListener onAsyncAssetFetchCompletedListener) {
        OTU otuBpb;
        StringBuilder sbA0k;
        String string;
        String strJoin = str;
        OTU otuC55 = null;
        if (this.mFetchCallback == null) {
            C18960nH.A0G(TAG, "fetch asset async but AsyncAssetFetchCallback is null.");
            string = "No AsyncAssetFetchCallback. Abort.";
        } else {
            if (i == MHO.Block.mCppValue || i == MHO.Remote.mCppValue || i == MHO.ShareableBlock.mCppValue || i == MHO.ExternalBlock.mCppValue) {
                boolean zA1Z = AbstractC22358AkJ.A1Z(C0RG.A00.intValue());
                if (i2 == zA1Z || i2 == AbstractC22358AkJ.A1Z(C0RG.A01.intValue())) {
                    MHO mho = MHO.values()[i];
                    ARAssetType aRAssetTypeFromAsyncAssetType = fromAsyncAssetType(mho);
                    AnonymousClass066.A00(aRAssetTypeFromAsyncAssetType);
                    int i4 = MHO.ExternalBlock.mCppValue;
                    if (i == i4 && i2 == zA1Z) {
                        otuC55 = this.mFetchCallback.C55(onAsyncAssetFetchCompletedListener, strJoin, this.mEffectId);
                        return new CancelableLoadToken(otuC55);
                    }
                    if (i == MHO.ShareableBlock.mCppValue || (i == i4 && i2 == AbstractC22358AkJ.A1Z(C0RG.A01.intValue()))) {
                        otuBpb = this.mFetchCallback.Bpb(onAsyncAssetFetchCompletedListener, aRAssetTypeFromAsyncAssetType, mho, strJoin, this.mEffectId, this.mEffectInstanceId);
                    } else {
                        if (i == MHO.Remote.mCppValue) {
                            strJoin = TextUtils.join("_", Arrays.asList(this.mEffectId, str3));
                        }
                        otuBpb = this.mFetchCallback.Bpa(onAsyncAssetFetchCompletedListener, new ARRequestAsset(aRAssetTypeFromAsyncAssetType, ARRequestAsset.CompressionMethod.fromCompressionTypeCppValue(i3), null, mho, null, null, null, null, strJoin, this.mEffectInstanceId, null, str3, str2, null, null, str3, null, null, null, -1, -1L, -1L, this.mIsLoggingDisabled, false, false));
                    }
                    return new CancelableLoadToken(otuBpb);
                }
                sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Unsupported AsyncAssetRequestType: ");
                sbA0k.append(i2);
            } else {
                sbA0k = AnonymousClass001.A0k();
                sbA0k.append("unsupported async asset type: ");
                sbA0k.append(i);
            }
            string = sbA0k.toString();
        }
        onAsyncAssetFetchCompletedListener.onAsyncAssetFetchCompleted(null, string);
        return new CancelableLoadToken(otuC55);
    }

    public List getAsyncAssets() {
        List list = this.mAsyncAssets;
        return list == null ? Collections.emptyList() : Collections.unmodifiableList(list);
    }
}
