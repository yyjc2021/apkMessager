package p000X;

import android.content.Context;

/* renamed from: X.1Zy */
/* loaded from: classes2.dex */
public final class C32451Zy {
    public final Context A00;
    public final C056302e A01;
    public final C32421Zv A02;
    public final C32401Zt A03;

    public C32451Zy(Context context, C056302e c056302e, C32401Zt c32401Zt) {
        C24750yX.A0G(c32401Zt, 2);
        C24750yX.A0G(c056302e, 3);
        this.A03 = c32401Zt;
        this.A01 = c056302e;
        Context applicationContext = context.getApplicationContext();
        this.A00 = applicationContext;
        C24750yX.A0C(applicationContext);
        this.A02 = new C32421Zv(applicationContext);
    }

    public InterfaceC056402f A00(int i) {
        return A01(this.A03.A02.A02(), i);
    }

    public InterfaceC056402f A01(C32471a2 c32471a2, int i) {
        String strA01 = AbstractC32431Zw.A01(i);
        C24750yX.A0C(strA01);
        C1S3 c1s3A00 = AbstractC32431Zw.A00(i);
        if (c1s3A00 != null && c1s3A00.A02 && c1s3A00.A00) {
            C32471a2 c32471a2A02 = C47D.A02(c32471a2, c1s3A00);
            String str = c32471a2A02.A00;
            if (str == null) {
                str = "__out_of_scope__";
            }
            String str2 = c32471a2A02.A01;
            StringBuilder sb = new StringBuilder();
            sb.append("lsp.");
            sb.append(str);
            sb.append('.');
            sb.append(str2);
            sb.append('.');
            sb.append(strA01);
            strA01 = sb.toString();
        }
        return this.A01.A00(strA01);
    }
}
