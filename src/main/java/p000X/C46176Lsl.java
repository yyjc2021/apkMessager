package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.inject.FbInjector;
import com.facebook.locationsharing.core.models.Location;
import com.facebook.messaging.livelocation.bindings.LiveLocationForegroundService;
import java.util.concurrent.ExecutorService;
import redex.C$StoreFenceHelper;

/* renamed from: X.Lsl, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46176Lsl extends AbstractC40987JaH {
    public final Context A00;
    public final C0M4 A01;
    public final C0M4 A02;
    public final C0M4 A03;

    public C46176Lsl() {
        super.A00 = AnonymousClass001.A0x();
        super.A01 = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = FbInjector.A00();
        this.A03 = C271818c.A00(132848);
        this.A01 = AbstractC93744aC.A0I(131512);
        this.A02 = C271818c.A00(115531);
    }

    @Override // p000X.AbstractC40987JaH
    public Location A00(String str) {
        try {
            return AbstractC47206MeF.A00(((NNS) this.A03.get()).A04(AbstractC10760Rg.A0Z("MessengerLocationFacade:", str), MJh.A0l, 600000L));
        } catch (J00 e) {
            AbstractC19000nL.A04("MessengerLocationFacade", "Failed to map location data", e);
            return null;
        }
    }

    @Override // p000X.AbstractC40987JaH
    public void A01() {
        Context context = this.A00;
        Intent intentA0E = C18N.A0E(context, LiveLocationForegroundService.class);
        intentA0E.putExtra(AbstractC36434HSp.A00(30), AbstractC93724aA.A00(231));
        intentA0E.putExtra(AbstractC36434HSp.A00(37), AbstractC47205MeE.A00(C0RG.A0Y));
        ((C4UV) this.A02.get()).A00(context, intentA0E, C1BN.A01());
    }

    @Override // p000X.AbstractC40987JaH
    public void A02() {
        C1BN.A0B();
        Nj5 nj5 = (Nj5) this.A01.get();
        C49546NqN c49546NqN = new C49546NqN(this);
        C0M4 c0m4 = nj5.A01;
        ((NPn) c0m4.get()).A0F((ExecutorService) nj5.A00.get());
        C41593Jk9 c41593Jk9 = (C41593Jk9) AbstractC272018e.A09(nj5.A02, 82532);
        NPn nPn = (NPn) c0m4.get();
        Integer num = C0RG.A0C;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        nPn.A0C(c49546NqN, new C48202Mvr(null, num, null, Long.valueOf(C18N.A0B(C41593Jk9.A00(c41593Jk9), 36594564472047927L)), C18N.A0B(C41593Jk9.A00(c41593Jk9), 36594564471916853L), 0.6666667f, 0, C18N.A0B(C41593Jk9.A00(c41593Jk9), 36594564471982390L), true, false, true, false, false), Nj5.A03.A0G(), MJh.A0o);
    }

    @Override // p000X.AbstractC40987JaH
    public void A03() {
        Context context = this.A00;
        Intent intentA0E = C18N.A0E(context, LiveLocationForegroundService.class);
        intentA0E.putExtra(AbstractC36434HSp.A00(30), AbstractC36434HSp.A00(175));
        intentA0E.putExtra(AbstractC36434HSp.A00(37), AbstractC47205MeE.A00(C0RG.A0Y));
        ((C4UV) this.A02.get()).A00(context, intentA0E, C1BN.A01());
    }

    @Override // p000X.AbstractC40987JaH
    public void A04() {
        C1BN.A0B();
        ((NPn) ((Nj5) this.A01.get()).A01.get()).A0B();
    }
}
