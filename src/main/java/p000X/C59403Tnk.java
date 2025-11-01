package p000X;

import android.content.Context;
import redex.C$StoreFenceHelper;

/* renamed from: X.Tnk */
/* loaded from: classes11.dex */
public final /* synthetic */ class C59403Tnk implements InterfaceC89484Fk {
    public static final /* synthetic */ C59403Tnk A00 = new C59403Tnk();

    @Override // p000X.InterfaceC89484Fk
    public final Object AJE(C49Z c49z) {
        C32541aD c32541aD = C58415TEf.A01;
        Context context = (Context) c49z.A02(Context.class);
        C58415TEf c58415TEf = new C58415TEf();
        c58415TEf.A00 = context;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c58415TEf;
    }
}
