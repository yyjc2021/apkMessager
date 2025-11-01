package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.search.repository.SearchPersistentStoreSync;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.5qJ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5qJ implements InterfaceC30531Og {
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A02 = C273518x.A00(66086);
    public final C273418w A05 = C273518x.A00(98539);

    public C5qJ(FbUserSession fbUserSession, Context context) {
        this.A00 = context;
        this.A01 = fbUserSession;
        this.A04 = AbstractC29061Hl.A02(fbUserSession, 98538);
        this.A03 = AbstractC29061Hl.A02(fbUserSession, 98537);
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C24750yX.A0G(str, 1);
        if (!str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnVisible")) {
            throw C18P.A0c(str);
        }
        C0M4 c0m4 = this.A02.A00;
        C41321rL c41321rL = (C41321rL) c0m4.get();
        FbUserSession fbUserSession = this.A01;
        if (c41321rL.A04()) {
            ((SearchPersistentStoreSync) C273418w.A0D(this.A03)).A07(new C22605AoO(this, 11));
        }
        c0m4.get();
        if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72341976708030538L)) {
            ((GAI) C273418w.A0D(this.A05)).A00(fbUserSession);
        }
        if (((C41321rL) c0m4.get()).A04()) {
            return;
        }
        c0m4.get();
        if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72341444132936609L)) {
            ((C122815qK) this.A04.A00.get()).A00();
        }
    }
}
