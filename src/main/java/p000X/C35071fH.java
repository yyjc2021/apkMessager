package p000X;

import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.IAccountAccessor;
import java.util.Collections;
import java.util.Set;

/* renamed from: X.1fH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C35071fH implements C4ES, C4C4 {
    public IAccountAccessor A00 = null;
    public Set A01 = null;
    public boolean A02 = false;
    public final InterfaceC880048b A03;
    public final C33591cI A04;
    public final /* synthetic */ C33631cM A05;

    public C35071fH(InterfaceC880048b interfaceC880048b, C33591cI c33591cI, C33631cM c33631cM) {
        this.A05 = c33631cM;
        this.A03 = interfaceC880048b;
        this.A04 = c33591cI;
    }

    @Override // p000X.C4ES
    public final void CPU(final ConnectionResult connectionResult) {
        this.A05.A06.post(new Runnable() { // from class: X.2Cj
            public static final String __redex_internal_original_name = "zabt";

            @Override // java.lang.Runnable
            public final void run() {
                IAccountAccessor iAccountAccessor;
                C35071fH c35071fH = this;
                C1d6 c1d6 = (C1d6) c35071fH.A05.A09.get(c35071fH.A04);
                if (c1d6 != null) {
                    ConnectionResult connectionResult2 = connectionResult;
                    if (!(connectionResult2.A01 == 0)) {
                        c1d6.A0D(connectionResult2, null);
                        return;
                    }
                    c35071fH.A02 = true;
                    InterfaceC880048b interfaceC880048b = c35071fH.A03;
                    if (interfaceC880048b.Crm()) {
                        if (!c35071fH.A02 || (iAccountAccessor = c35071fH.A00) == null) {
                            return;
                        }
                        interfaceC880048b.B9V(iAccountAccessor, c35071fH.A01);
                        return;
                    }
                    try {
                        AbstractC63342tl abstractC63342tl = (AbstractC63342tl) interfaceC880048b;
                        interfaceC880048b.B9V(null, abstractC63342tl.Crm() ? abstractC63342tl.A01 : Collections.emptySet());
                    } catch (SecurityException e) {
                        Log.e("GoogleApiManager", "Failed to get service from broker. ", e);
                        interfaceC880048b.AOc("Failed to get service from broker.");
                        c1d6.A0D(new ConnectionResult(10), null);
                    }
                }
            }
        });
    }

    @Override // p000X.C4C4
    public final void DMy(ConnectionResult connectionResult) {
        C1d6 c1d6 = (C1d6) this.A05.A09.get(this.A04);
        if (c1d6 != null) {
            c1d6.A0C(connectionResult);
        }
    }
}
