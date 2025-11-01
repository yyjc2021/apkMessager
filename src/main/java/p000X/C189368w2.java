package p000X;

import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.8w2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C189368w2 extends C0RQ implements Function1 {
    public final /* synthetic */ boolean $isNewActiveStore;
    public final /* synthetic */ String $localCallId;
    public final /* synthetic */ AnonymousClass473 $userSession;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C189368w2(AnonymousClass473 anonymousClass473, String str, boolean z) {
        super(1);
        this.$localCallId = str;
        this.$isNewActiveStore = z;
        this.$userSession = anonymousClass473;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Object hv9;
        String str = this.$localCallId;
        boolean z = this.$isNewActiveStore;
        Object objA0K = this.$userSession;
        C80113nm c80113nm = AbstractC79973nY.A02;
        C78333kU c78333kU = C78333kU.A00;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Creating store for ");
        sbA0k.append(str);
        sbA0k.append(", isActive: ");
        sbA0k.append(z);
        c78333kU.A04("RpStores", sbA0k.toString(), null);
        C189498wG c189498wG = C189498wG.A00;
        C79993na c79993na = AbstractC79973nY.A01;
        C24750yX.A0G(c79993na, 0);
        C36488HVg c36488HVg = new C36488HVg(new Function2[]{c189498wG, new C22461Am1(c79993na, 17)}, 24);
        C80023nd c80023nd = z ? new C80023nd(null, C18O.A0x(AbstractC191508zu.class, C93A.A00)) : new C80023nd(null, C05A.A0E());
        if (objA0K == null) {
            C24750yX.A0G(str, 0);
            c78333kU.A06("RpsmConfigProvider", "Using provided fallback user session.", null);
            AbstractC78323kT.A00(EnumC78313kS.A0b, null, str, null, null);
            objA0K = C18P.A0K();
            C24750yX.A0G(objA0K, 0);
        }
        int[] iArr = {0, 1, 2};
        ArrayList arrayListA0u = AnonymousClass001.A0u(3);
        int i = 0;
        do {
            int i2 = iArr[i];
            if (i2 == 0) {
                hv9 = C93F.A00;
            } else if (i2 == 1) {
                C189478wE c189478wE = C189478wE.A00;
                C24750yX.A0G(c189478wE, 0);
                hv9 = new HV9(c189478wE, 17);
            } else {
                if (i2 != 2) {
                    throw C18O.A0T("No implementation bound to key: %s", AnonymousClass001.A1Z(i2));
                }
                hv9 = C93G.A00;
            }
            arrayListA0u.add(hv9);
            i++;
        } while (i < 3);
        int[] iArr2 = {0, 1, 2, 3, 4, 5, 6};
        ArrayList arrayListA0u2 = AnonymousClass001.A0u(7);
        int i3 = 0;
        do {
            C22691Apr c22691Apr = new C22691Apr(iArr2[i3], 19, c79993na);
            C07260Aa.A04(c22691Apr, 1);
            arrayListA0u2.add(c22691Apr);
            i3++;
        } while (i3 < 7);
        ArrayList arrayListA0e = AbstractC12100Xa.A0e(arrayListA0u2, arrayListA0u);
        boolean zA01 = c79993na.A01();
        C80003nb c80003nb = AbstractC79973nY.A03;
        C24750yX.A0G(str, 0);
        InterfaceC44594KzE interfaceC44594KzEA00 = AbstractC80033ne.A00(c80023nd, new C30382EKp(objA0K, arrayListA0e, c80003nb, str, 3, zA01), c36488HVg);
        if (interfaceC44594KzEA00 != null) {
            return interfaceC44594KzEA00;
        }
        C24750yX.A0K(interfaceC44594KzEA00, "null cannot be cast to non-null type com.facebook.rp.platform.statemanagement.RpStore");
        throw C0RU.createAndThrow();
    }
}
