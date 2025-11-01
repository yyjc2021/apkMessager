package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.common.stringformat.StringFormatUtil;

/* renamed from: X.HUx */
/* loaded from: classes8.dex */
public final class C36480HUx {
    public final Context A00;

    public C36480HUx() {
        Context contextA0H = C18P.A0H();
        C24750yX.A0C(contextA0H);
        this.A00 = contextA0H;
    }

    public final String A00(long j) throws Resources.NotFoundException {
        int i;
        Object[] objArr;
        long jRound = Math.round(AbstractC36437HSs.A00(j));
        int i2 = (int) (jRound / 3600);
        long j2 = jRound % 3600;
        int i3 = (int) (j2 / 60);
        int i4 = (int) (j2 % 60);
        Resources resources = this.A00.getResources();
        if (i2 > 0) {
            i = 2132035221;
            objArr = new Object[]{StringFormatUtil.formatStrLocaleSafe("%d", AnonymousClass001.A1Z(i2)), StringFormatUtil.formatStrLocaleSafe("%02d", AnonymousClass001.A1Z(i3)), StringFormatUtil.formatStrLocaleSafe("%02d", AnonymousClass001.A1Z(i4))};
        } else {
            i = 2132035222;
            objArr = new Object[]{StringFormatUtil.formatStrLocaleSafe("%d", AnonymousClass001.A1Z(i3)), StringFormatUtil.formatStrLocaleSafe("%02d", AnonymousClass001.A1Z(i4))};
        }
        String string = resources.getString(i, objArr);
        C24750yX.A0C(string);
        return string;
    }
}
