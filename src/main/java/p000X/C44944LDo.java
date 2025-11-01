package p000X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;

/* renamed from: X.LDo */
/* loaded from: classes9.dex */
public final class C44944LDo implements OXK {
    public Fragment A00;
    public LDX A01;
    public C48180MvQ A02;
    public Function0 A03;
    public /* synthetic */ C49954O5r A04;

    public static void A00(C44944LDo c44944LDo, C44945LDp c44945LDp, InterfaceC50568OZd interfaceC50568OZd, C44935LDd c44935LDd) {
        Fragment fragment = c44944LDo.A00;
        Context contextRequireContext = fragment.requireContext();
        LDX.A00(contextRequireContext, c44944LDo.A01, c44945LDp, interfaceC50568OZd, c44935LDd);
        if (C18P.A1Z(AnonymousClass016.A00(C0RG.A0C, C50364OOa.A00))) {
            C47870Mpf c47870MpfA01 = AbstractC48464N6e.A01(contextRequireContext);
            AbstractC22359AkK.A1T(c44944LDo, c47870MpfA01.A00);
            fragment.getLifecycle().addObserver(new C48877NcY(c44944LDo, c47870MpfA01, 1));
        }
    }

    public void A01(InterfaceC50568OZd interfaceC50568OZd, C44933LDb c44933LDb) {
        Fragment fragment = this.A00;
        Context contextRequireContext = fragment.requireContext();
        LDX.A00(contextRequireContext, this.A01, c44933LDb.A00, interfaceC50568OZd, c44933LDb.A01);
        if (C18P.A1Z(AnonymousClass016.A00(C0RG.A0C, C50364OOa.A00))) {
            C47870Mpf c47870MpfA01 = AbstractC48464N6e.A01(contextRequireContext);
            AbstractC22359AkK.A1T(this, c47870MpfA01.A00);
            fragment.getLifecycle().addObserver(new C48877NcY(this, c47870MpfA01, 1));
        }
    }

    public void A02(InterfaceC50568OZd interfaceC50568OZd, C44933LDb c44933LDb) {
        C49954O5r c49954O5r = this.A04;
        c49954O5r.A00.A0A((Context) c49954O5r.A02.invoke(), interfaceC50568OZd, c44933LDb);
    }

    public void A03(String str) {
        Iterator it = this.A01.A0O.iterator();
        C24750yX.A0C(it);
        while (it.hasNext() && !C24750yX.areEqual(((C44937LDf) it.next()).A03.Abw(), str)) {
        }
    }

    public boolean A04(String str) {
        Iterator it = this.A01.A0O.iterator();
        C24750yX.A0C(it);
        while (it.hasNext()) {
            if (C44937LDf.A00((C44937LDf) it.next(), str)) {
                return true;
            }
        }
        return false;
    }

    @Override // p000X.OXK
    public void AOr(MEY mey, Runnable runnable) {
        LDX ldx = this.A01;
        if (ldx.A08.A0G instanceof LE0) {
            this.A03.invoke();
        }
        ldx.A0H = runnable;
        if (ldx.A08.A0G instanceof LE0) {
            ldx.A0K = true;
            ldx.A00 = 1;
            return;
        }
        LEK lek = ldx.A07;
        if (lek != null) {
            ldx.A0K = true;
            ldx.A00 = 1;
            if (mey.A00 == EnumC36980HgU.A04) {
                lek.A04();
            } else {
                lek.dismiss();
            }
        }
    }

    @Override // p000X.OXK
    public boolean Chg(MEZ mez, String str, boolean z) {
        return this.A04.Chg(mez, str, z);
    }
}
