package p000X;

import com.facebook.rsys.call.gen.CallModel;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* renamed from: X.8wE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C189478wE extends C0RQ implements Function3 {
    public static final C189478wE A00 = new C189478wE();

    public C189478wE() {
        super(3);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0084  */
    @Override // kotlin.jvm.functions.Function3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        InterfaceC44594KzE interfaceC44594KzE = (InterfaceC44594KzE) obj;
        Function1 function1 = (Function1) obj2;
        C24750yX.A0G(interfaceC44594KzE, 0);
        C24750yX.A0G(function1, 1);
        C24750yX.A0G(obj3, 2);
        function1.invoke(obj3);
        if ((obj3 instanceof AbstractC186988qx) || (((obj3 instanceof C185218nQ) || obj3.equals(C185398nj.A00) || obj3.equals(C185378nh.A00) || obj3.equals(C185408nk.A00) || obj3.equals(C185388ni.A00)) && ((C80023nd) interfaceC44594KzE.getState()).A00 != null)) {
            C80113nm c80113nm = (C80113nm) interfaceC44594KzE;
            CallModel callModel = (CallModel) ((C80023nd) c80113nm.AqB().invoke()).A00(CallModel.class);
            int i = callModel != null ? callModel.inCallState : 0;
            if (C8CO.A01((C80023nd) c80113nm.AqB().invoke()).A01) {
                boolean z = C8CO.A01((C80023nd) c80113nm.AqB().invoke()).A02 ? false : true;
                if (i == 7 && C18N.A1X((InterfaceC88924Cq) C273418w.A0D(C273518x.A00(131091)), 36325158352476336L)) {
                    boolean zA1X = C18N.A1X((InterfaceC88924Cq) C273418w.A0D(C273518x.A00(131091)), 36325158352541873L);
                    CallModel callModel2 = (CallModel) AbstractC165607oQ.A0u(c80113nm).A00(CallModel.class);
                    if (callModel2 != null && callModel2.connectionQuality == 1 && z) {
                        AbstractC210079zC.A00(c80113nm, true);
                        if (zA1X) {
                            AbstractC210079zC.A01(c80113nm, true);
                        }
                    } else {
                        AbstractC210079zC.A00(c80113nm, false);
                        if (zA1X) {
                            AbstractC210079zC.A01(c80113nm, false);
                        }
                    }
                }
            }
        }
        return C0Es.A00;
    }
}
