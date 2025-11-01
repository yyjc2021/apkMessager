package p000X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.messaging.service.model.FetchMoreThreadsParams;
import java.util.concurrent.Executor;

/* renamed from: X.Gcy */
/* loaded from: classes7.dex */
public final class C34646Gcy implements CallerContextable {
    public static final CallerContext A03;
    public static final FetchMoreThreadsParams A04;
    public static final String __redex_internal_original_name = "ActiveNowGroupsFetcher";
    public BlueServiceOperationFactory A00;
    public InterfaceC76673fl A01;
    public Executor A02;

    static {
        EnumC28011By enumC28011By = EnumC28011By.A0M;
        int iA08 = C18N.A08(C1CO.A08(), 36595213011192474L);
        EnumC57382hd enumC57382hd = EnumC57382hd.A09;
        A04 = new FetchMoreThreadsParams(EnumC28211Dd.A02, enumC28011By, EnumC28201Db.A02, null, enumC57382hd, -1, iA08, 0L, -1L);
        A03 = CallerContext.A06(C34646Gcy.class);
    }
}
