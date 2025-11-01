package com.facebook.messaging.stella.calling;

import android.app.NotificationManager;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$drawable.C01892;
import org.json.JSONException;
import p000X.AbstractC07770Ce;
import p000X.AbstractC30385EKs;
import p000X.AbstractC33480FqJ;
import p000X.C061704y;
import p000X.C0DX;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C1518078k;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C30384EKr;
import p000X.C32868Fdg;
import p000X.C40341pU;
import p000X.ECJ;
import p000X.FN3;
import p000X.FQH;
import p000X.GG1;
import p000X.GSH;

/* loaded from: classes7.dex */
public final class StellaCallingService$binder$1 extends Binder implements IInterface {
    public final /* synthetic */ StellaCallingService A00;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StellaCallingService$binder$1(StellaCallingService stellaCallingService) {
        this();
        this.A00 = stellaCallingService;
        C0DX.A09(1107592010, C0DX.A03(-1099203395));
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        C0DX.A09(-877105042, C0DX.A03(-907732846));
        return this;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws JSONException, RemoteException {
        int i3;
        String strError;
        C061704y c061704y;
        FbUserSession fbUserSession;
        String str;
        int iA03 = C0DX.A03(-599555116);
        if (i >= 1) {
            if (i <= 16777215) {
                parcel.enforceInterface("com.facebook.messaging.stella.calling.api.StellaCallingInterface");
                if (i == 1) {
                    String string = parcel.readString();
                    int iA032 = C0DX.A03(-911421107);
                    C24750yX.A0G(string, 0);
                    StellaCallingService stellaCallingService = this.A00;
                    C30384EKr c30384EKr = new C30384EKr(AbstractC33480FqJ.A00(stellaCallingService, string), "CallingService");
                    c30384EKr.A02();
                    try {
                        C273418w.A0G(stellaCallingService.A04);
                        c061704y = stellaCallingService.A05;
                        fbUserSession = stellaCallingService.A00;
                        str = "fbUserSession";
                    } catch (FQH e) {
                        FN3 fn3 = e.errorResult;
                        C18960nH.A0F("StellaCallingService", "Request not allowed");
                        c30384EKr.A05(C0RG.A0R, fn3.message, true);
                        AbstractC30385EKs.A01(c30384EKr, (short) 3376);
                        strError = GSH.error(fn3);
                        C24750yX.A0C(strError);
                        C0DX.A09(634652739, iA032);
                    }
                    if (fbUserSession != null) {
                        GG1.A00(stellaCallingService, null, fbUserSession, c061704y);
                        Binder.clearCallingIdentity();
                        if (stellaCallingService.A00 != null) {
                            if (C18N.A1X(C1CO.A08(), 36312857566386135L)) {
                                try {
                                    if (C24750yX.areEqual(C18N.A18(string).getString("action"), "CALL_ACTION")) {
                                        Object systemService = stellaCallingService.getSystemService("notification");
                                        if ((systemService instanceof NotificationManager) && systemService != null) {
                                            C1518078k c1518078k = new C1518078k(stellaCallingService, (String) null);
                                            c1518078k.A0K("Ray-Ban Stories");
                                            c1518078k.A0J("Call initiated from Ray-Ban");
                                            c1518078k.A03 = -2;
                                            c1518078k.A08(C01892.voip_titlebar_button_white_icon);
                                            c1518078k.A0h = true;
                                            String strA0H = ((C40341pU) C273418w.A0D(stellaCallingService.A02)).A0H();
                                            if (ECJ.A1Q(stellaCallingService.A03) && strA0H != null) {
                                                c1518078k.A0S = strA0H;
                                            }
                                            AbstractC07770Ce.A04(c1518078k.A06(), stellaCallingService, 20027);
                                        }
                                    }
                                } catch (JSONException e2) {
                                    C18960nH.A0H("StellaCallingService", "Operation failed", e2);
                                }
                            }
                            C32868Fdg c32868Fdg = stellaCallingService.A01;
                            if (c32868Fdg == null) {
                                str = "requestDispatcher";
                            } else {
                                FbUserSession fbUserSession2 = stellaCallingService.A00;
                                if (fbUserSession2 != null) {
                                    strError = c32868Fdg.A00(stellaCallingService, fbUserSession2, c30384EKr, string);
                                    C24750yX.A0C(strError);
                                    AbstractC30385EKs.A01(c30384EKr, ((AbstractC30385EKs) c30384EKr).A00);
                                    C0DX.A09(-543632466, iA032);
                                    parcel2.writeNoException();
                                    parcel2.writeString(strError);
                                    i3 = 1790451145;
                                    C0DX.A09(i3, iA03);
                                    return true;
                                }
                            }
                        }
                    }
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
            } else if (i == 1598968902) {
                parcel2.writeString("com.facebook.messaging.stella.calling.api.StellaCallingInterface");
                i3 = 1857990045;
                C0DX.A09(i3, iA03);
                return true;
            }
        }
        boolean zOnTransact = super.onTransact(i, parcel, parcel2, i2);
        C0DX.A09(-1853052624, iA03);
        return zOnTransact;
    }

    public StellaCallingService$binder$1() {
        int iA03 = C0DX.A03(582118658);
        attachInterface(this, "com.facebook.messaging.stella.calling.api.StellaCallingInterface");
        C0DX.A09(-957368123, iA03);
    }
}
