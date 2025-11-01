package p000X;

import android.graphics.Rect;
import com.google.android.gms.internal.mlkit_vision_text_common.zzr;
import java.util.List;

/* loaded from: classes9.dex */
public final /* synthetic */ class O3E implements OVR {
    @Override // p000X.OVR
    public final Object DNY(Object obj) {
        zzr zzrVar = (zzr) obj;
        List listA01 = AbstractC48462N6c.A01(zzrVar.A01);
        String str = zzrVar.A03;
        if (str == null || str.isEmpty()) {
            str = "";
        }
        Rect rectA00 = AbstractC48462N6c.A00(listA01);
        String str2 = zzrVar.A04;
        if (str2 == null || str2.isEmpty()) {
            str2 = "und";
        }
        return new MEH(rectA00, str, str2, listA01);
    }
}
