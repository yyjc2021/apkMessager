package p000X;

import android.content.res.Resources;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.nativepagereply.plugins.filters.filtersegmentedcontrolitemsupplier.FilterSegmentedControlItemSupplierImplementation;
import com.facebook.messaging.settings.plugins.iadrawer.drawerheader.MeSettingsDrawerHeaderImplementation;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.zero.messenger.plugins.messenger.threadviewprefsdata.ThreadViewPrefsData;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DUF implements C4GU, InterfaceC75403cz {

    /* renamed from: $t */
    public final int f1359$t;
    public final Object A00;

    @NeverInline
    public DUF(Object obj, int i) {
        this.f1359$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C4GU
    public final void onSharedPreferenceChanged(FbSharedPreferences fbSharedPreferences, C28051Cd c28051Cd) throws Resources.NotFoundException {
        Object objValueOf;
        C0WC c0wc;
        switch (this.f1359$t) {
            case 0:
                C24750yX.A0G(c28051Cd, 1);
                if (c28051Cd.equals(D3B.A03)) {
                    Set setKeySet = ((D3B) this.A00).A01.keySet();
                    C24750yX.A0C(setKeySet);
                    Iterator it = setKeySet.iterator();
                    while (it.hasNext()) {
                        C27560CxZ c27560CxZ = ((C26762Cj9) it.next()).A00;
                        c27560CxZ.A0A = null;
                        c27560CxZ.A08.DJE();
                    }
                    return;
                }
                return;
            case 1:
                FilterSegmentedControlItemSupplierImplementation filterSegmentedControlItemSupplierImplementation = (FilterSegmentedControlItemSupplierImplementation) this.A00;
                FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(((C27502CwF) C273418w.A0D(filterSegmentedControlItemSupplierImplementation.A04)).A00);
                C28051Cd c28051Cd2 = C23A.A0S;
                C24750yX.A0D(c28051Cd2);
                if (C18N.A1W(fbSharedPreferencesA0B, c28051Cd2)) {
                    filterSegmentedControlItemSupplierImplementation.A05.A00(C18M.A00(281), "Rerender Segmented Control for Follow Up Filter QP.");
                    return;
                }
                return;
            case 2:
                ((AbstractC25831CFz) this.A00).A1d();
                return;
            case 3:
                C27637Cz4 c27637Cz4 = (C27637Cz4) this.A00;
                C0WC c0wc2 = c27637Cz4.A07;
                BRH brh = (BRH) c0wc2.getValue();
                boolean zContains = AbstractC23750vr.A07(EnumC122555pn.A05, EnumC122555pn.A02).contains(((C122545pm) C273418w.A0D(c27637Cz4.A05)).A03());
                C27798D4t c27798D4t = (C27798D4t) C273418w.A0D(c27637Cz4.A02);
                long jA06 = C18O.A06(C273418w.A0B(c27798D4t.A00), C28061Ce.A01.A03(C27798D4t.A01, ((FbUserSessionImpl) c27637Cz4.A00).A00));
                boolean z = brh.A05;
                int i = brh.A02;
                boolean z2 = brh.A04;
                int i2 = brh.A01;
                int i3 = brh.A00;
                BRH brh2 = new BRH();
                brh2.A05 = z;
                brh2.A02 = i;
                brh2.A04 = z2;
                brh2.A06 = zContains;
                brh2.A01 = i2;
                brh2.A03 = jA06;
                brh2.A00 = i3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c0wc = c0wc2;
                objValueOf = brh2;
                break;
            case 4:
                C124915uM c124915uM = (C124915uM) this.A00;
                c0wc = c124915uM.A08;
                objValueOf = Boolean.valueOf(((C124935uO) C273418w.A0D(c124915uM.A02)).A01());
                break;
            case 5:
                MeSettingsDrawerHeaderImplementation meSettingsDrawerHeaderImplementation = (MeSettingsDrawerHeaderImplementation) this.A00;
                meSettingsDrawerHeaderImplementation.A0C = Boolean.valueOf(((C31951Xi) C273418w.A0D(meSettingsDrawerHeaderImplementation.A06)).A07());
                ((AbstractC140106h3) meSettingsDrawerHeaderImplementation.A0B.A00).A1a();
                return;
            case 6:
                B42 b42 = ((C27767D3c) this.A00).A08;
                if (b42 != null) {
                    b42.A1X();
                    return;
                }
                return;
            case 7:
                C36481HUy c36481HUy = (C36481HUy) this.A00;
                synchronized (c36481HUy) {
                    HVR hvr = (HVR) C273418w.A0D(c36481HUy.A09);
                    FbSharedPreferences fbSharedPreferencesA0B2 = C273418w.A0B(c36481HUy.A0E);
                    C24750yX.A0F(fbSharedPreferencesA0B2);
                    c36481HUy.A04 = HVR.valueOf(HVV.A01(fbSharedPreferencesA0B2, (HVT) C273418w.A0D(c36481HUy.A0G), hvr));
                }
                return;
            default:
                ThreadViewPrefsData.A00((ThreadViewPrefsData) this.A00);
                return;
        }
        c0wc.DG3(objValueOf);
    }
}
