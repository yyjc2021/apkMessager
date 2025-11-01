package p000X;

import com.facebook.common.callercontext.CallerContextable;
import com.google.common.base.Function;
import redex.C$StoreFenceHelper;

/* renamed from: X.4Vx */
/* loaded from: classes3.dex */
public final class C92724Vx implements CallerContextable {
    public static final Function A04 = new H75(16);
    public static final String __redex_internal_original_name = "PaymentNetworkOperationHelper";
    public C1CI A00;
    public C0M4 A01;
    public C0M4 A02;
    public InterfaceC76673fl A03;

    static {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static final C92724Vx A00(C45U c45u) {
        C92724Vx c92724Vx = new C92724Vx();
        c92724Vx.A02 = new C271918d((InterfaceC76673fl) null, 65947);
        c92724Vx.A01 = C271818c.A00(16397);
        c92724Vx.A00 = (C1CI) C272118f.A01(16424);
        c92724Vx.A03 = c45u.BBz();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c92724Vx;
    }
}
