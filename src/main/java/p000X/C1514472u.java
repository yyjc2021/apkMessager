package p000X;

import android.content.Context;
import com.facebook.orca.R$color.C01872;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;

/* renamed from: X.72u */
/* loaded from: classes4.dex */
public final class C1514472u implements InterfaceC22189AhI {
    @Override // p000X.InterfaceC22189AhI
    public C1282862g B3z(Context context, Integer num) {
        return null;
    }

    @Override // p000X.InterfaceC22189AhI
    public /* synthetic */ C1282862g B59(Context context, Photo photo) {
        return null;
    }

    @Override // p000X.InterfaceC22189AhI
    public C1282862g BAz(Context context, Integer num, Integer num2) {
        int i;
        int i2;
        C18P.A1I(num, num2);
        C480229l c480229l = num2 == C0RG.A00 ? new C480229l(context.getColor(C01872._name_removed__res_0x7f180258)) : null;
        int iIntValue = num.intValue();
        int iIntValue2 = num2.intValue();
        if (iIntValue == 0) {
            i = 2132025905;
            if (iIntValue2 == 0) {
                i = 2132025903;
            }
        } else {
            i = 2132025927;
            if (iIntValue2 == 0) {
                i = 2132025925;
            }
        }
        String string = context.getString(i);
        if (iIntValue == 0) {
            i2 = 2132025906;
            if (iIntValue2 == 0) {
                i2 = 2132025904;
            }
        } else {
            i2 = 2132025928;
            if (iIntValue2 == 0) {
                i2 = 2132025926;
            }
        }
        return new C1282862g(c480229l, null, null, null, string, context.getString(i2), null, false);
    }
}
