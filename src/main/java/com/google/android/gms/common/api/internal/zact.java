package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.internal.zact;
import com.google.android.gms.common.internal.AccountAccessor;
import com.google.android.gms.common.internal.IAccountAccessor;
import com.google.android.gms.common.internal.zav;
import com.google.android.gms.signin.internal.zac;
import com.google.android.gms.signin.internal.zak;
import java.util.Set;
import p000X.AbstractC47626MlV;
import p000X.C0DX;
import p000X.C1d6;
import p000X.C34951f2;
import p000X.C35071fH;
import p000X.C4C4;
import p000X.C4H9;
import p000X.InterfaceC50850OfM;
import p000X.InterfaceC881648u;
import p000X.L7I;

/* loaded from: classes3.dex */
public final class zact extends zac implements C4H9, InterfaceC881648u {
    public static final L7I A07 = AbstractC47626MlV.A00;
    public Context A00;
    public Handler A01;
    public L7I A02;
    public C4C4 A03;
    public C34951f2 A04;
    public InterfaceC50850OfM A05;
    public Set A06;

    @Override // p000X.C44r
    public final void BxP(Bundle bundle) {
        int iA03 = C0DX.A03(1516191761);
        this.A05.DMw(this);
        C0DX.A09(395332081, iA03);
    }

    @Override // p000X.C4F5
    public final void Bxa(ConnectionResult connectionResult) {
        int iA03 = C0DX.A03(1024919413);
        this.A03.DMy(connectionResult);
        C0DX.A09(1631099790, iA03);
    }

    @Override // p000X.C44r
    public final void Bxf(int i) {
        int iA03 = C0DX.A03(1807558776);
        C35071fH c35071fH = (C35071fH) this.A03;
        C1d6 c1d6 = (C1d6) c35071fH.A05.A09.get(c35071fH.A04);
        if (c1d6 != null) {
            if (c1d6.A02) {
                c1d6.A0C(new ConnectionResult(17));
            } else {
                c1d6.Bxf(i);
            }
        }
        C0DX.A09(1839042446, iA03);
    }

    @Override // com.google.android.gms.signin.internal.zae
    public final void DMt(final zak zakVar) {
        int iA03 = C0DX.A03(1139740329);
        this.A01.post(new Runnable() { // from class: X.3Yh
            public static final String __redex_internal_original_name = "zacr";

            @Override // java.lang.Runnable
            public final void run() {
                zact zactVar = this.A00;
                zak zakVar2 = zakVar;
                ConnectionResult connectionResult = zakVar2.A01;
                if (connectionResult.A01 == 0) {
                    zav zavVar = zakVar2.A02;
                    C1ZW.A02(zavVar);
                    connectionResult = zavVar.A02;
                    if (connectionResult.A01 == 0) {
                        C4C4 c4c4 = zactVar.A03;
                        IBinder iBinder = zavVar.A01;
                        IAccountAccessor iAccountAccessorA00 = iBinder == null ? null : AccountAccessor.A00(iBinder);
                        Set set = zactVar.A06;
                        C35071fH c35071fH = (C35071fH) c4c4;
                        if (iAccountAccessorA00 == null || set == null) {
                            Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
                            c35071fH.DMy(new ConnectionResult(4));
                        } else {
                            c35071fH.A00 = iAccountAccessorA00;
                            c35071fH.A01 = set;
                            if (c35071fH.A02) {
                                c35071fH.A03.B9V(iAccountAccessorA00, set);
                            }
                        }
                    } else {
                        Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(String.valueOf(connectionResult))), new Exception());
                        zactVar.A03.DMy(connectionResult);
                    }
                } else {
                    zactVar.A03.DMy(connectionResult);
                }
                zactVar.A05.disconnect();
            }
        });
        C0DX.A09(111042279, iA03);
    }
}
