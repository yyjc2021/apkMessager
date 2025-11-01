package p000X;

import android.content.Context;
import com.facebook.auth.credentials.DBLFacebookCredentials;
import com.facebook.inject.FbInjector;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.4tI */
/* loaded from: classes4.dex */
public final class C103794tI implements InterfaceC76423fI {
    public final Context A00;
    public final C0M4 A03 = new C271818c(65663);
    public final C0M4 A01 = new C271918d(98711);
    public final C0M4 A04 = new C271818c(98421);
    public final C0M4 A02 = new C271818c(65727);
    public final C0M4 A05 = new C271918d(49398);

    public C103794tI() {
        this.A00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
    }

    private ArrayList A00(C28051Cd c28051Cd) {
        String strA0i;
        ArrayList arrayList = new ArrayList();
        Iterator it = ((FbSharedPreferences) this.A03.get()).AmS(c28051Cd).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(it);
            if (entryA13 != null && entryA13.getValue() != null) {
                try {
                    strA0i = AnonymousClass001.A0i(entryA13);
                } catch (ClassCastException e) {
                    C18N.A0I(this.A02).softReport("FB4ADBLStoreManager", AbstractC10760Rg.A0k("retrieveCredentials: Error encountered in casting credential value from Object of type ", AnonymousClass001.A0Y(entryA13.getValue()), " to String"), e);
                    strA0i = null;
                }
                if (strA0i != null) {
                    try {
                        arrayList.add(((C47P) this.A04.get()).A0S(strA0i, DBLFacebookCredentials.class));
                    } catch (IOException e2) {
                        C18N.A0I(this.A02).softReport("FB4ADBLStoreManager", AbstractC93744aC.A0u("Error encountered in reading the credentials from FbSharedPreferences, prefKey is ", c28051Cd), e2);
                    }
                }
            }
        }
        Collections.sort(arrayList, new C187428rm(this.A05.get(), 2));
        return arrayList;
    }

    public static void A01(C103794tI c103794tI, String str) {
        C28051Cd c28051CdA0S = C18N.A0S(C1YC.A0O, str);
        C48c c48cA0V = C18P.A0V(c103794tI.A03);
        c48cA0V.Co4(c28051CdA0S);
        C28051Cd c28051Cd = AbstractC103834tM.A0Y;
        C24750yX.A0G(str, 0);
        c48cA0V.Co4(C18O.A0K(AbstractC103834tM.A0F, str));
        c48cA0V.commit();
    }

    public ArrayList A02() {
        Context context = this.A00;
        ((C103804tJ) C28231Dh.A01(context, 131477)).A00("retrieve_one_tap_login_accounts_start");
        ArrayList arrayListA00 = A00(C1YC.A04);
        C103804tJ c103804tJ = (C103804tJ) C28231Dh.A01(context, 131477);
        ((QuickPerformanceLogger) c103804tJ.A00.get()).markerAnnotate(2298603, "retrieve_one_tap_login_accounts_number_of_accounts_retrieved", arrayListA00.size());
        ((C103804tJ) C28231Dh.A01(context, 131477)).A00("retrieve_one_tap_login_accounts_done");
        return arrayListA00;
    }

    public ArrayList A03() {
        Context context = this.A00;
        ((C103804tJ) C28231Dh.A01(context, 131477)).A00("retrieve_password_accounts_start");
        ArrayList arrayListA00 = A00(C1YC.A0O);
        C103804tJ c103804tJ = (C103804tJ) C28231Dh.A01(context, 131477);
        ((QuickPerformanceLogger) c103804tJ.A00.get()).markerAnnotate(2298603, "retrieve_password_accounts_number_of_accounts_retrieved", arrayListA00.size());
        ((C103804tJ) C28231Dh.A01(context, 131477)).A00("retrieve_password_accounts_done");
        return arrayListA00;
    }

    @Override // p000X.InterfaceC76423fI
    public void ANV(String str) {
        AbstractC93744aC.A17(this.A00);
        if (BZq(str)) {
            A01(this, str);
        }
        if (BWz(str)) {
            C28051Cd c28051CdA0S = C18N.A0S(C1YC.A04, str);
            C48c c48cA0V = C18P.A0V(this.A03);
            c48cA0V.Co4(c28051CdA0S);
            c48cA0V.commit();
        }
    }

    @Override // p000X.InterfaceC76423fI
    public boolean BWz(String str) {
        if (str == null) {
            return false;
        }
        return C18N.A0Q(this.A03).BRj(C18N.A0S(C1YC.A04, str));
    }

    @Override // p000X.InterfaceC76423fI
    public boolean BZq(String str) {
        if (str == null || str.equals(ConstantsKt.CAMERA_ID_FRONT)) {
            return false;
        }
        return C18N.A0Q(this.A03).BRj(C18N.A0S(C1YC.A0O, str));
    }

    @Override // p000X.InterfaceC76423fI
    public boolean BZz(String str) {
        DBLFacebookCredentials dBLFacebookCredentialsCsg;
        return BWz(str) && (dBLFacebookCredentialsCsg = Csg(str)) != null && "".equals(dBLFacebookCredentialsCsg.mNonce);
    }

    @Override // p000X.InterfaceC76423fI
    public DBLFacebookCredentials Csg(String str) {
        if (str == null) {
            return null;
        }
        C28051Cd c28051CdA0S = C18N.A0S(BZq(str) ? C1YC.A0O : C1YC.A04, str);
        AbstractC93744aC.A17(this.A00);
        String strBGI = C18N.A0Q(this.A03).BGI(c28051CdA0S, null);
        if (strBGI == null) {
            return null;
        }
        try {
            return (DBLFacebookCredentials) ((C47P) this.A04.get()).A0S(strBGI, DBLFacebookCredentials.class);
        } catch (IOException e) {
            C18N.A0I(this.A02).softReport("FB4ADBLStoreManager", "Error encountered in reading the DBLcredentials from FbSharedPreferences", e);
            return null;
        }
    }

    @Override // p000X.InterfaceC76423fI
    public ArrayList Csh() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(A02());
        arrayList.addAll(A03());
        Collections.sort(arrayList, new C187428rm(this.A05.get(), 2));
        return arrayList;
    }
}
