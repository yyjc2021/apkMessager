package p000X;

import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.prefs.shared.FbSharedPreferences;
import java.util.Arrays;

/* renamed from: X.1K9 */
/* loaded from: classes2.dex */
public final class C1K9 extends C4I6 implements C4GU {
    public static final int[] A04 = {5505027, 5505076, 5505032, 5520807, 5505060, 5510978, 936456339, 936451488};
    public final C273418w A00;
    public final C273418w A01 = C273518x.A00(67640);
    public final C273418w A02 = C273518x.A00(66007);
    public final C273418w A03;

    public C1K9() {
        C273418w c273418wA00 = C273518x.A00(65663);
        this.A00 = c273418wA00;
        this.A03 = C273518x.A00(16494);
        ((FbSharedPreferences) c273418wA00.A00.get()).CmX(this, C1KA.A00);
    }

    @Override // p000X.InterfaceC09520Lc
    public AnonymousClass055 getListenerMarkers() {
        return ((C30941Qn) this.A02.A00.get()).A00(((C19p) C272118f.A01(66011)).A02()) ? new AnonymousClass055(Arrays.copyOf(A04, 8), null) : AnonymousClass055.A03;
    }

    @Override // p000X.InterfaceC09520Lc
    public String getName() {
        return "messenger_perf_overlay_listener";
    }

    @Override // p000X.InterfaceC09520Lc
    public void onMarkerStop(InterfaceC09780Mr interfaceC09780Mr) {
        C23943BRu c23943BRu;
        C24750yX.A0G(interfaceC09780Mr, 0);
        switch (interfaceC09780Mr.getMarkerId()) {
            case 5505027:
                c23943BRu = C3LF.A00;
                break;
            case 5505032:
                c23943BRu = C3LF.A04;
                break;
            case 5505060:
            case 5510978:
                c23943BRu = C3LF.A05;
                break;
            case 5505076:
            case 5520807:
                c23943BRu = C3LF.A01;
                break;
            case 936451488:
                c23943BRu = C3LF.A03;
                break;
            case 936456339:
                c23943BRu = C3LF.A02;
                break;
            default:
                return;
        }
        FbUserSession fbUserSessionA0K = C18P.A0K();
        C104954w8 c104954w8 = (C104954w8) C273418w.A0D(this.A01);
        String strA00 = AbstractC70323Km.A00(interfaceC09780Mr.Akm());
        C24750yX.A0C(strA00);
        C24750yX.A0G(fbUserSessionA0K, 0);
        C30941Qn c30941Qn = (C30941Qn) C273418w.A0D(c104954w8.A04);
        if (c30941Qn.A00(fbUserSessionA0K) && C18N.A0Q(c30941Qn.A00).Ac7(C1KA.A00(c23943BRu), false)) {
            c104954w8.A07.put(c23943BRu.A02, strA00);
            ((Handler) C273418w.A0D(c104954w8.A03)).post(new ODK(c104954w8, c23943BRu, strA00));
        }
    }

    @Override // p000X.C4GU
    public void onSharedPreferenceChanged(FbSharedPreferences fbSharedPreferences, C28051Cd c28051Cd) {
        C273418w.A0C(this.A03).updateListenerMarkers();
    }
}
