package p000X;

import com.facebook.cameracore.ardelivery.model.ARRequestAsset;
import com.facebook.cameracore.ardelivery.xplat.async.XplatAsyncMetadataCompletionCallback;
import com.facebook.cameracore.ardelivery.xplat.async.XplatAsyncMetadataResponse;

/* renamed from: X.Mxn, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48244Mxn {
    public final /* synthetic */ XplatAsyncMetadataCompletionCallback A00;

    public C48244Mxn(XplatAsyncMetadataCompletionCallback xplatAsyncMetadataCompletionCallback) {
        this.A00 = xplatAsyncMetadataCompletionCallback;
    }

    public void A00(MTR mtr) {
        C24750yX.A0G(mtr, 0);
        String str = mtr.A02;
        String str2 = mtr.A00;
        String str3 = mtr.A03;
        MH7 xplatCompressionType = ARRequestAsset.CompressionMethod.toXplatCompressionType(ARRequestAsset.CompressionMethod.fromString(mtr.A01));
        C24750yX.A0C(xplatCompressionType);
        this.A00.onSuccess(new XplatAsyncMetadataResponse(str, str2, str3, xplatCompressionType));
    }
}
