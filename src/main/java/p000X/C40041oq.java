package p000X;

import com.meta.common.appcontext.AppContext;
import kotlin.jvm.functions.Function0;

/* renamed from: X.1oq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C40041oq extends C0RQ implements Function0 {
    public static final C40041oq A00 = new C40041oq();

    public C40041oq() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        Object systemService = AppContext.A01().getApplicationContext().getSystemService("wifi");
        C24750yX.A0K(systemService, "null cannot be cast to non-null type android.net.wifi.WifiManager");
        return systemService;
    }
}
