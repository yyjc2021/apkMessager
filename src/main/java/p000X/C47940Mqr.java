package p000X;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.payments.auth.dynamicdescriptor.DynamicDescriptorMainActivity;

/* renamed from: X.Mqr, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C47940Mqr {
    public InterfaceC76673fl A00;
    public InterfaceC12750aj A01;

    public static Intent A00(Context context, C47940Mqr c47940Mqr, String str, String str2) {
        if (str == null) {
            return null;
        }
        Intent intentA0E = C18N.A0E(context, DynamicDescriptorMainActivity.class);
        intentA0E.putExtra("dynamic_descriptor_params", ((C48145Mue) c47940Mqr.A01.get()).A02);
        if (TextUtils.isEmpty(str2)) {
            str2 = XplatRemoteAsset.UNKNOWN;
        }
        intentA0E.putExtra("dynamic_descriptor_entry_point", str2);
        intentA0E.putExtra("dynamic_descriptor_step", str);
        return intentA0E;
    }
}
