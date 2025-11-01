package p000X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messenger.neue.settings.namojieditflow.plugins.mesettings.profilesubheading.NamojiProfileSubheadingImplementation;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class EWZ extends C4J4 {
    public Context A00;
    public Fragment A01;
    public Observer A02;
    public FbUserSession A03;
    public InterfaceC875145m A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public FTA A0A;
    public InterfaceC36308HNj A0B;
    public C34141G8s A0C;
    public G5O A0D;
    public C4GU A0E;
    public String A0F;

    public EWZ() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.C4J4
    public void A06() {
        G5T g5t = this.A0A.A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = g5t.A05;
        c1ye.A05("messaging.settings.mesettings.profilesubheading.MeSettingsProfileSubheadingInterfaceSpec", "dispose");
        try {
            if (G5T.A00(g5t)) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messenger.neue.settings.namojieditflow.mesettings.profilesubheading.NamojiProfileSubheadingImplementation", "dispose");
                try {
                    try {
                        NamojiProfileSubheadingImplementation namojiProfileSubheadingImplementation = g5t.A07;
                        G5O g5o = (G5O) C273418w.A0D(namojiProfileSubheadingImplementation.A04);
                        G5O.A00(g5o);
                        g5o.A01.removeObserver(namojiProfileSubheadingImplementation.A02);
                        G5O g5o2 = (G5O) C273418w.A0D(namojiProfileSubheadingImplementation.A04);
                        C4GJ c4gjA0Z = AbstractC22356AkH.A0Z(g5o2.A06);
                        InterfaceC76223ei interfaceC76223ei = g5o2.A07;
                        C24750yX.A0K(interfaceC76223ei, AbstractC22351AkC.A00(73));
                        AbstractC45281yp.A01(interfaceC76223ei, c4gjA0Z);
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                } catch (Throwable th) {
                    C18P.A18(c1ye);
                    throw th;
                }
            }
            c1ye.A00();
            ((C31951Xi) C273418w.A0D(this.A07)).A05(this.A0E);
            G5O g5o3 = this.A0D;
            if (g5o3 != null) {
                G5O.A00(g5o3);
                g5o3.A01.removeObserver(this.A02);
                C4GJ c4gjA0Z2 = AbstractC22356AkH.A0Z(g5o3.A06);
                InterfaceC76223ei interfaceC76223ei2 = g5o3.A07;
                C24750yX.A0K(interfaceC76223ei2, AbstractC22351AkC.A00(73));
                AbstractC45281yp.A01(interfaceC76223ei2, c4gjA0Z2);
            }
        } catch (Throwable th2) {
            c1ye.A00();
            throw th2;
        }
    }
}
