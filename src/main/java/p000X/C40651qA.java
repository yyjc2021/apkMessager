package p000X;

import com.facebook.rsys.state.gen.State;
import kotlin.jvm.functions.Function0;

/* renamed from: X.1qA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C40651qA implements C4BO {
    public final /* synthetic */ C1q9 A00;

    public C40651qA(C1q9 c1q9) {
        this.A00 = c1q9;
    }

    @Override // p000X.C4BO
    public String BKa() {
        return "RpStoreWrapperForMigration";
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003b  */
    @Override // p000X.C4BO
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CFc(AbstractC186988qx abstractC186988qx) {
        Function0 function0A01;
        C24750yX.A0G(abstractC186988qx, 0);
        InterfaceC881448s interfaceC881448s = State.CONVERTER;
        C24750yX.A0D(interfaceC881448s);
        State state = (State) abstractC186988qx.A05(interfaceC881448s);
        C1q9 c1q9 = this.A00;
        String str = state != null ? state.localCallId : null;
        if (C24750yX.areEqual(c1q9.A01, str)) {
            return;
        }
        Function0 function0 = c1q9.A02;
        boolean z = false;
        if (function0 != null) {
            z = true;
            function0.invoke();
        }
        if (str != null) {
            c1q9.A01 = str;
            C460920r c460920r = c1q9.A00;
            if (c460920r != null) {
                C80113nm c80113nmA00 = c1q9.A00();
                if (c80113nmA00 == null) {
                    function0A01 = null;
                } else if (!z) {
                    boolean z2 = c460920r.A01;
                    function0A01 = c80113nmA00.A01(c460920r.A00, z2);
                }
                c1q9.A02 = function0A01;
            }
        }
    }
}
