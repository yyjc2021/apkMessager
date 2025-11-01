package p000X;

import android.content.Context;
import com.facebook.rsys.call.gen.CallModel;
import dalvik.annotation.optimization.NeverInline;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function0;

/* loaded from: classes5.dex */
public final class A1D {
    public AbstractC186988qx A00;
    public Function0 A01;
    public InterfaceC880948m A02;
    public final Context A03;
    public final C185608o7 A04;
    public final InterfaceC22261Aih A05;
    public final AnonymousClass988 A06;

    @NeverInline
    public A1D(Context context, C185608o7 c185608o7, InterfaceC22261Aih interfaceC22261Aih, AnonymousClass988 anonymousClass988) {
        C24750yX.A0G(c185608o7, 4);
        this.A03 = context;
        this.A05 = interfaceC22261Aih;
        this.A06 = anonymousClass988;
        this.A04 = c185608o7;
    }

    public static final void A00(CallModel callModel, A1D a1d, String str, String str2) {
        Function0 function0 = a1d.A01;
        if (function0 == null) {
            C78333kU.A00.A03("MultiCallNotificationController", AbstractC10760Rg.A0k("Multi-call ", str, " already removed."));
            return;
        }
        function0.invoke();
        a1d.A01 = null;
        InterfaceC880948m interfaceC880948m = a1d.A02;
        if (interfaceC880948m != null) {
            interfaceC880948m.ADv(null);
        }
        a1d.A02 = null;
        if (a1d.A05.B1D() == null) {
            throw AnonymousClass001.A0O();
        }
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        if (str2 != null) {
            linkedHashMapA10.put("ongoing_call_local_call_id", str2);
        }
        AbstractC78323kT.A00(EnumC78313kS.A1J, null, str, callModel != null ? callModel.sharedCallId : null, linkedHashMapA10);
        new C55322dd(a1d.A03).A00.cancel(null, 20037);
        a1d.A00 = null;
    }
}
