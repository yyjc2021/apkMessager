package p000X;

import kotlin.jvm.functions.Function0;

/* renamed from: X.TZm, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58613TZm implements UA7, U62 {
    public U7Y A00;
    public UAR A01;
    public U9A A02;
    public Object A03;
    public String A04;
    public Function0 A05;
    public Object[] A06;

    /* JADX WARN: Removed duplicated region for block: B:20:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(C58613TZm c58613TZm) {
        String strA0e;
        UAR uar = c58613TZm.A01;
        U7Y u7y = c58613TZm.A00;
        if (u7y != null) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("entry(");
            sbA0k.append(u7y);
            throw AnonymousClass001.A0M(") is not null", sbA0k);
        }
        if (uar != null) {
            Function0 function0 = c58613TZm.A05;
            Object objInvoke = function0.invoke();
            if (objInvoke == null || uar.ADP(objInvoke)) {
                c58613TZm.A00 = uar.Cmc(c58613TZm.A04, function0);
                return;
            }
            if (objInvoke instanceof InterfaceC60166UBw) {
                InterfaceC60166UBw interfaceC60166UBw = (InterfaceC60166UBw) objInvoke;
                U7U u7uB6W = interfaceC60166UBw.B6W();
                C58614TZn c58614TZn = C58614TZn.A00;
                C24750yX.A0K(c58614TZn, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutationPolicy<T of androidx.compose.runtime.SnapshotStateKt__SnapshotMutationPolicyKt.neverEqualPolicy>");
                if (u7uB6W != c58614TZn) {
                    U7U u7uB6W2 = interfaceC60166UBw.B6W();
                    C58616TZp c58616TZp = C58616TZp.A00;
                    C24750yX.A0K(c58616TZp, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutationPolicy<T of androidx.compose.runtime.SnapshotStateKt__SnapshotMutationPolicyKt.structuralEqualityPolicy>");
                    if (u7uB6W2 != c58616TZp) {
                        U7U u7uB6W3 = interfaceC60166UBw.B6W();
                        C58615TZo c58615TZo = C58615TZo.A00;
                        C24750yX.A0K(c58615TZo, AnonymousClass000.A00(30));
                        if (u7uB6W3 != c58615TZo) {
                            strA0e = "If you use a custom SnapshotMutationPolicy for your MutableState you have to write a custom Saver";
                        } else {
                            StringBuilder sbA0k2 = AnonymousClass001.A0k();
                            sbA0k2.append("MutableState containing ");
                            sbA0k2.append(interfaceC60166UBw.getValue());
                            strA0e = AnonymousClass001.A0e(" cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it as a stateSaver parameter to rememberSaveable().", sbA0k2);
                        }
                    }
                }
            } else {
                strA0e = AnonymousClass001.A0e(" cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it to rememberSaveable().", AbstractC44811L6q.A0o(objInvoke));
            }
            throw AnonymousClass001.A0L(strA0e);
        }
    }

    @Override // p000X.UA7
    public void onAbandoned() {
        U7Y u7y = this.A00;
        if (u7y != null) {
            u7y.DGl();
        }
    }

    @Override // p000X.UA7
    public void onForgotten() {
        U7Y u7y = this.A00;
        if (u7y != null) {
            u7y.DGl();
        }
    }

    @Override // p000X.UA7
    public void onRemembered() {
        A00(this);
    }
}
