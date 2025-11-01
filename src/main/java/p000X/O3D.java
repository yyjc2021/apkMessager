package p000X;

import android.graphics.Rect;
import com.google.android.gms.internal.mlkit_vision_text_common.zzl;
import java.util.Arrays;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final /* synthetic */ class O3D implements OVR {
    @Override // p000X.OVR
    public final Object DNY(Object obj) {
        zzl zzlVar = (zzl) obj;
        List listA01 = AbstractC48462N6c.A01(zzlVar.A04);
        String str = zzlVar.A07;
        if (str == null || str.isEmpty()) {
            str = "";
        }
        Rect rectA00 = AbstractC48462N6c.A00(listA01);
        String str2 = zzlVar.A08;
        if (str2 == null || str2.isEmpty()) {
            str2 = "und";
        }
        List listAsList = Arrays.asList(zzlVar.A0A);
        O3E o3e = new O3E();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        List listA00 = AbstractC47430Mi0.A00(o3e, listAsList);
        MEI mei = new MEI(rectA00, str, str2, listA01);
        mei.A00 = listA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return mei;
    }
}
