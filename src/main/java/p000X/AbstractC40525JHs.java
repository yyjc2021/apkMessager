package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.facebook.inject.FbInjector;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import redex.C$StoreFenceHelper;

/* renamed from: X.JHs, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC40525JHs {
    public static final C40306J9b A00(Integer num) {
        Integer num2;
        Drawable drawable;
        C24750yX.A0G(num, 0);
        Context contextA00 = FbInjector.A00();
        C7p6 c7p6 = new C7p6();
        C24750yX.A0F(contextA00);
        String str = num.intValue() != 0 ? "REELS_PREVIEW" : "PHOTO";
        if (str.equals("PHOTO")) {
            num2 = C0RG.A00;
        } else if (str.equals("GIF")) {
            num2 = C0RG.A01;
        } else if (str.equals("VIDEO")) {
            num2 = C0RG.A0C;
        } else if (str.equals("STICKER")) {
            num2 = C0RG.A0N;
        } else if (str.equals("REELS_PREVIEW")) {
            num2 = C0RG.A0Y;
        } else {
            if (!str.equals(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID)) {
                throw AnonymousClass001.A0L(str);
            }
            num2 = C0RG.A0j;
        }
        C1282862g c1282862gB3z = c7p6.B3z(contextA00, num2);
        Integer num3 = null;
        if (c1282862gB3z != null) {
            drawable = c1282862gB3z.A00;
            num3 = c1282862gB3z.A06;
        } else {
            drawable = null;
        }
        C40306J9b c40306J9b = new C40306J9b();
        c40306J9b.A00 = drawable;
        c40306J9b.A01 = num3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c40306J9b;
    }
}
