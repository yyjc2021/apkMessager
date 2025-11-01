package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class ANT implements InterfaceC165467o1 {
    public final C273418w A00;
    public final InterfaceC21901AcL A01;
    public final C167217ru A02;
    public final C4H5 A03;
    public final InterfaceC22182AhB A04;

    @NeverInline
    public ANT(ThreadKey threadKey, C4H5 c4h5, HeterogeneousMap heterogeneousMap, InterfaceC22182AhB interfaceC22182AhB) {
        C18Q.A0J(1, threadKey, heterogeneousMap, interfaceC22182AhB, c4h5);
        this.A04 = interfaceC22182AhB;
        this.A03 = c4h5;
        this.A02 = new C167217ru(threadKey, heterogeneousMap);
        this.A01 = EnumC149266xR.A0M;
        this.A00 = C18N.A0L();
    }

    @Override // p000X.InterfaceC165467o1
    public C1GB ANG(C1GB c1gb, C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        C24750yX.A0G(c44101wk, 0);
        AbstractC93764aE.A0j(1, c6ba, c1gb, interfaceC21908AcS);
        C24750yX.A0G(list, 5);
        if (!this.A02.BZY(interfaceC21908AcS, i)) {
            return c1gb;
        }
        InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
        boolean z = ((AbstractC187088rA) interfaceC164647mX).A0F;
        Context contextA00 = C41681s6.A00(c44101wk);
        C4H5 c4h5 = this.A03;
        C21385AKl c21385AKl = new C21385AKl();
        c21385AKl.A00 = contextA00;
        c21385AKl.A02 = false;
        c21385AKl.A01 = c4h5;
        c21385AKl.A03 = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C21385AKl c21385AKl2 = new C21385AKl();
        c21385AKl2.A00 = contextA00;
        c21385AKl2.A02 = true;
        c21385AKl2.A01 = c4h5;
        c21385AKl2.A03 = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C28u c28u = z ? C28u.FLEX_END : C28u.FLEX_START;
        FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(contextA00);
        InterfaceC22182AhB interfaceC22182AhB = this.A04;
        FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(this.A00);
        C18O.A1Q(fbUserSessionA08, 1, fbSharedPreferencesA0B);
        C196369Nf c196369Nf = new C196369Nf();
        c196369Nf.A00 = fbUserSessionA08;
        c196369Nf.A08 = c28u;
        c196369Nf.A06 = interfaceC164647mX;
        c196369Nf.A01 = c1gb;
        c196369Nf.A07 = interfaceC21908AcS;
        c196369Nf.A03 = c21385AKl;
        c196369Nf.A04 = c21385AKl2;
        c196369Nf.A05 = interfaceC22182AhB;
        c196369Nf.A02 = fbSharedPreferencesA0B;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c196369Nf;
    }

    @Override // p000X.InterfaceC163077jr
    public /* bridge */ /* synthetic */ Object AoT() {
        return this.A01;
    }
}
