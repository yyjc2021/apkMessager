package p000X;

import android.graphics.Bitmap;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class O6G implements Cloneable {
    public Bitmap A00;
    public String A01;
    public String A02;
    public String A03;

    public /* bridge */ /* synthetic */ Object clone() {
        String str = this.A03;
        String str2 = this.A01;
        String str3 = this.A02;
        Bitmap bitmap = this.A00;
        C18Q.A0W(str, str2, str3);
        O6G o6g = new O6G();
        o6g.A03 = str;
        o6g.A01 = str2;
        o6g.A02 = str3;
        o6g.A00 = bitmap;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return o6g;
    }
}
