package p000X;

import com.facebook.cameracore.ardelivery.effectasyncassetfetcher.listener.OnAsyncAssetFetchCompletedListener;
import com.facebook.cameracore.ardelivery.xplat.models.XplatARLocalAsset;
import java.io.IOException;
import java.util.List;

/* loaded from: classes9.dex */
public final class NiM implements OW7 {
    public OnAsyncAssetFetchCompletedListener A00;

    @Override // p000X.OW7
    public void C4T(MMH mmh) {
        C24750yX.A0G(mmh, 0);
        this.A00.onAsyncAssetFetchCompleted(null, mmh.A00());
    }

    @Override // p000X.OW7
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        String strA0b;
        List list = (List) obj;
        if (list == null || list.isEmpty()) {
            strA0b = "empty asset downloaded";
        } else if (list.size() > 1) {
            strA0b = "should not fetch more than 1 asset for at a time for async assets";
        } else {
            XplatARLocalAsset xplatARLocalAsset = (XplatARLocalAsset) C18N.A0p(list);
            if (Ni9.A01.contains(xplatARLocalAsset.getARAssetType())) {
                try {
                    this.A00.onAsyncAssetFetchCompleted(xplatARLocalAsset.filePath, null);
                    return;
                } catch (IOException | SecurityException unused) {
                    C48338MzY c48338MzY = new C48338MzY();
                    c48338MzY.A00 = EnumC46609MHr.ASYNC_ASSET_FAILURE;
                    c48338MzY.A01 = "bad async asset file path";
                    C4T(c48338MzY.A00());
                    return;
                }
            }
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Unsupported asset type used in Async Asset request : ");
            strA0b = AnonymousClass001.A0b(xplatARLocalAsset.getARAssetType(), sbA0k);
        }
        C48338MzY c48338MzY2 = new C48338MzY();
        c48338MzY2.A00 = EnumC46609MHr.ASYNC_ASSET_FAILURE;
        c48338MzY2.A01 = strA0b;
        C4T(c48338MzY2.A00());
    }
}
