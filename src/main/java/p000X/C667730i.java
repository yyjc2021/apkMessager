package p000X;

import android.content.Context;
import com.facebook.resources.impl.loading.downloader.voltron.VoltronResourcePreloader;
import redex.C$StoreFenceHelper;

/* renamed from: X.30i */
/* loaded from: classes2.dex */
public final class C667730i extends LAU {
    public C0M4 A00;
    public C0M4 A01;
    public InterfaceC76673fl A02;

    public static final C667730i A00(C45U c45u) {
        C667730i c667730i = new C667730i();
        c667730i.A00 = C271818c.A00(68428);
        c667730i.A02 = c45u.BBz();
        c667730i.A01 = new C27801Bb((Context) new C271918d(AbstractC272018e.A00(), 66026).get(), 49494);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c667730i;
    }

    @Override // p000X.LAU
    public /* bridge */ /* synthetic */ Object A02(Object[] objArr) {
        C1BN.A0G(AbstractC272018e.A08(null, this.A02, 65552));
        C55132dK c55132dK = (C55132dK) C273418w.A0D(((C55122dJ) ((C4DS) this.A00.get())).A00);
        C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A05(65552));
        return Boolean.valueOf(((VoltronResourcePreloader) c55132dK.A04.get()).A00());
    }

    @Override // p000X.LAU
    public void A03() {
        ((C133746Pz) this.A01.get()).A02(new C152387Av("Updating translations ..."));
    }

    @Override // p000X.LAU
    public /* bridge */ /* synthetic */ void A04(Object obj) {
        boolean zA1U = AnonymousClass001.A1U(obj);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(zA1U ? "Updated " : "Could not update ");
        C273418w.A0G(((C55122dJ) ((C4DS) this.A00.get())).A00);
        ((C133746Pz) this.A01.get()).A02(new C152387Av(C18P.A0n("VOLTRON", " translations", sbA0k)));
    }
}
