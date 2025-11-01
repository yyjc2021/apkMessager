package p000X;

import android.content.Context;
import com.facebook.stickers.model.Sticker;

/* renamed from: X.5vH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C125385vH {
    public final Context A00;

    public C125385vH(Context context) {
        C24750yX.A0G(context, 1);
        this.A00 = context;
    }

    public final String A00(Integer num, Integer num2, String str) {
        String string;
        Context context;
        int i;
        Object[] objArr;
        if (num == null || num2 == null) {
            if (str == null || str.length() == 0) {
                string = this.A00.getString(2132023216);
                C24750yX.A0F(string);
                return string;
            }
            context = this.A00;
            i = 2132033521;
            objArr = new Object[]{str};
        } else if (str == null || str.length() == 0) {
            context = this.A00;
            i = 2132023218;
            objArr = new Object[]{num, num2};
        } else {
            context = this.A00;
            i = 2132033449;
            objArr = new Object[]{str, num, num2};
        }
        string = context.getString(i, objArr);
        C24750yX.A0F(string);
        return string;
    }

    public final boolean A01(Sticker sticker) {
        C24750yX.A0G(sticker, 0);
        String str = sticker.A0E;
        return (str == null || str.length() == 0) && AbstractC879047q.A01(this.A00, true);
    }
}
