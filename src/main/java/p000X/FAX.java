package p000X;

import android.graphics.Bitmap;
import android.os.Bundle;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.common.util.TriState;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.platform.opengraph.server.UploadStagingResourcePhotosOperation$Params;
import com.facebook.platform.server.protocol.UploadStagingResourcePhotoMethod$Params;
import com.google.common.collect.ImmutableMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class FAX extends AbstractC46914MWc implements CallerContextable {
    public static final String __redex_internal_original_name = "UploadStagingResourcePhotosOperation";
    public final C273418w A00;

    public FAX() {
        super.A00 = C18M.A00(2008);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = C273318u.A00(101034);
    }

    @Override // p000X.AbstractC46914MWc
    public OperationResult A00(C1NL c1nl) {
        if (!C24750yX.areEqual(super.A00, c1nl.A06)) {
            throw C18N.A0k();
        }
        UploadStagingResourcePhotosOperation$Params uploadStagingResourcePhotosOperation$Params = (UploadStagingResourcePhotosOperation$Params) c1nl.A00.getParcelable("platform_upload_staging_resource_photos_params");
        if (uploadStagingResourcePhotosOperation$Params == null) {
            throw AnonymousClass001.A0O();
        }
        C43O c43o = new C43O(((C5RA) C272118f.A01(65736)).A00);
        ImmutableMap immutableMap = uploadStagingResourcePhotosOperation$Params.A00;
        if (immutableMap == null) {
            throw AnonymousClass001.A0O();
        }
        HashMap mapA0w = AnonymousClass001.A0w();
        Iterator itA15 = ECH.A15(immutableMap);
        int i = 0;
        while (itA15.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA15);
            Object key = entryA13.getKey();
            Bitmap bitmap = (Bitmap) entryA13.getValue();
            String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("uploadStagingResourcePhoto%d", Integer.valueOf(i));
            C24750yX.A0F(strLocaleSafe);
            C24750yX.A0F(bitmap);
            C24750yX.A0H(strLocaleSafe, 1, bitmap);
            UploadStagingResourcePhotoMethod$Params uploadStagingResourcePhotoMethod$Params = new UploadStagingResourcePhotoMethod$Params();
            uploadStagingResourcePhotoMethod$Params.A01 = strLocaleSafe;
            uploadStagingResourcePhotoMethod$Params.A00 = bitmap;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            mapA0w.put(key, strLocaleSafe);
            c43o.A02(new C43S(TriState.UNSET, (C34913GhS) C273418w.A0D(this.A00), uploadStagingResourcePhotoMethod$Params, null, strLocaleSafe));
            i++;
        }
        c43o.A01(AbstractC93744aC.A0C(this), "uploadStagingResources");
        Bundle bundleA0G = C18N.A0G();
        Iterator itA10 = AnonymousClass001.A10(mapA0w);
        while (itA10.hasNext()) {
            Map.Entry entryA132 = AnonymousClass001.A13(itA10);
            Object key2 = entryA132.getKey();
            Object value = entryA132.getValue();
            String string = key2.toString();
            Object obj = c43o.A06.get(value);
            C24750yX.A0K(obj, "null cannot be cast to non-null type kotlin.String");
            bundleA0G.putString(string, (String) obj);
        }
        return OperationResult.A01(bundleA0G);
    }
}
