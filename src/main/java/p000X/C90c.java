package p000X;

import com.facebook.rsys.callmanager.gen.Call;
import kotlin.jvm.functions.Function1;

/* renamed from: X.90c, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C90c extends C0RQ implements Function1 {
    public static final C90c A00 = new C90c();

    public C90c() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Call call = (Call) obj;
        C24750yX.A0G(call, 0);
        return new C8PV(call.getApis().getApis());
    }
}
