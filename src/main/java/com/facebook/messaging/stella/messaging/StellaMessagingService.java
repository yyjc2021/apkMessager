package com.facebook.messaging.stella.messaging;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableMap;
import org.json.JSONException;
import p000X.AbstractC272018e;
import p000X.AbstractC30385EKs;
import p000X.AbstractC33480FqJ;
import p000X.AbstractC33534FrD;
import p000X.C061604x;
import p000X.C061704y;
import p000X.C0DX;
import p000X.C0RG;
import p000X.C16U;
import p000X.C18960nH;
import p000X.C18O;
import p000X.C28471Ev;
import p000X.C30384EKr;
import p000X.C32868Fdg;
import p000X.ECF;
import p000X.ECJ;
import p000X.FLG;
import p000X.FN3;
import p000X.FQH;
import p000X.GG1;
import p000X.GSH;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public class StellaMessagingService extends C16U {
    public FbUserSession A00;
    public C32868Fdg A01;
    public final C061704y A02;
    public final GG1 A03;
    public final BinderC01791 A04;

    public StellaMessagingService() {
        C061604x c061604x = new C061604x();
        c061604x.A05("com.facebook.orca.fbpermission.MANAGE_MESSAGING");
        this.A02 = c061604x.A00();
        this.A03 = (GG1) AbstractC272018e.A05(100747);
        this.A04 = new BinderC01791();
    }

    @Override // p000X.AbstractServiceC267716m
    public IBinder A01() {
        return this.A04;
    }

    @Override // p000X.AbstractServiceC267716m
    public void A02() {
        super.A02();
        this.A00 = C18O.A0C().A02();
        ImmutableMap.Builder builderA15 = ECF.A15();
        ECJ.A1D(builderA15, FLG.A0N, 100069);
        ECJ.A1D(builderA15, FLG.A0K, 99943);
        ECJ.A1D(builderA15, FLG.A0E, 99940);
        ECJ.A1D(builderA15, FLG.A0I, 99324);
        ECJ.A1D(builderA15, FLG.A0H, 100346);
        ECJ.A1D(builderA15, FLG.A0C, 100999);
        ECJ.A1D(builderA15, FLG.A0D, 101000);
        ECJ.A1D(builderA15, FLG.A0F, 99759);
        ECJ.A1D(builderA15, FLG.A0B, 131963);
        ECJ.A1D(builderA15, FLG.A0M, 100070);
        ECJ.A1D(builderA15, FLG.A0P, 163897);
        ECJ.A1D(builderA15, FLG.A0O, 99942);
        ImmutableMap immutableMapBuild = builderA15.build();
        C28471Ev c28471Ev = AbstractC33534FrD.A00;
        C32868Fdg c32868Fdg = new C32868Fdg();
        c32868Fdg.A00 = c28471Ev;
        c32868Fdg.A01 = immutableMapBuild;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = c32868Fdg;
    }

    @Override // p000X.C16U
    public final String A05() {
        return "com.facebook.orca.fbpermission.MANAGE_MESSAGING";
    }

    /* renamed from: com.facebook.messaging.stella.messaging.StellaMessagingService$1 */
    public final class BinderC01791 extends Binder implements IInterface {
        public BinderC01791() {
            this();
            C0DX.A09(-1001829877, C0DX.A03(-663066960));
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            C0DX.A09(-2083926391, C0DX.A03(1266686909));
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws JSONException, RemoteException {
            int i3;
            String strError;
            int iA03 = C0DX.A03(108380635);
            if (i >= 1) {
                if (i <= 16777215) {
                    parcel.enforceInterface("com.facebook.messaging.stella.messaging.api.StellaMessagingInterface");
                    if (i == 1) {
                        String string = parcel.readString();
                        int iA032 = C0DX.A03(-1580344350);
                        StellaMessagingService stellaMessagingService = StellaMessagingService.this;
                        C30384EKr c30384EKr = new C30384EKr(AbstractC33480FqJ.A00(stellaMessagingService, string), "MessagingService");
                        c30384EKr.A02();
                        try {
                            GG1.A00(stellaMessagingService, null, stellaMessagingService.A00, stellaMessagingService.A02);
                            Binder.clearCallingIdentity();
                            strError = stellaMessagingService.A01.A00(stellaMessagingService, stellaMessagingService.A00, c30384EKr, string);
                            AbstractC30385EKs.A01(c30384EKr, ((AbstractC30385EKs) c30384EKr).A00);
                            C0DX.A09(-324637460, iA032);
                        } catch (FQH e) {
                            FN3 fn3 = e.errorResult;
                            C18960nH.A0F("StellaMessagingService", "Request not allowed");
                            c30384EKr.A05(C0RG.A0R, fn3.message, true);
                            AbstractC30385EKs.A01(c30384EKr, ((AbstractC30385EKs) c30384EKr).A00);
                            strError = GSH.error(fn3);
                            C0DX.A09(1634797589, iA032);
                        }
                        parcel2.writeNoException();
                        parcel2.writeString(strError);
                        i3 = 1725701352;
                        C0DX.A09(i3, iA03);
                        return true;
                    }
                } else if (i == 1598968902) {
                    parcel2.writeString("com.facebook.messaging.stella.messaging.api.StellaMessagingInterface");
                    i3 = -1233218522;
                    C0DX.A09(i3, iA03);
                    return true;
                }
            }
            boolean zOnTransact = super.onTransact(i, parcel, parcel2, i2);
            C0DX.A09(1534919511, iA03);
            return zOnTransact;
        }

        public BinderC01791() {
            int iA03 = C0DX.A03(-1996661785);
            attachInterface(this, "com.facebook.messaging.stella.messaging.api.StellaMessagingInterface");
            C0DX.A09(2020058675, iA03);
        }
    }
}
