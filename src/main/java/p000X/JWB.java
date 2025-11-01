package p000X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.montage.model.art.ArtPickerSection;
import com.facebook.messaging.montage.model.art.BaseItem;
import com.facebook.messaging.montage.model.art.CompositionInfo;
import com.google.common.base.Preconditions;
import java.lang.ref.WeakReference;

/* loaded from: classes8.dex */
public final class JWB {
    public J29 A00;
    public String A01 = "";

    public final CompositionInfo A00(ArtPickerSection artPickerSection, BaseItem baseItem) {
        Integer numA0W = C0RG.A0u;
        Integer num = C0RG.A0N;
        J29 j29 = this.A00;
        if (j29 != null) {
            WeakReference weakReference = j29.A00;
            if (weakReference.get() != null) {
                C42349K4c c42349K4c = (C42349K4c) weakReference.get();
                CallerContext callerContext = C42349K4c.A1j;
                numA0W = c42349K4c.A11.A0W();
            }
            J29 j292 = this.A00;
            C24750yX.A0F(j292);
            WeakReference weakReference2 = j292.A00;
            if (weakReference2.get() != null) {
                C42349K4c c42349K4c2 = (C42349K4c) weakReference2.get();
                CallerContext callerContext2 = C42349K4c.A1j;
                num = KDC.A00(c42349K4c2) ? C0RG.A01 : C0RG.A00;
            }
        }
        int iIndexOf = artPickerSection.A01.indexOf(baseItem);
        String str = artPickerSection.A00.A02;
        C24750yX.A0C(str);
        String str2 = baseItem.A09;
        Preconditions.checkArgument(C18O.A1S(iIndexOf));
        return new CompositionInfo(numA0W, num, str2, null, null, null, null, str, null, null, iIndexOf, 0, 0, 0, 0, 0, -1, -1, -1, 0, -1);
    }
}
