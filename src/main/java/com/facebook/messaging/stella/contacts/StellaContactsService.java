package com.facebook.messaging.stella.contacts;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableMap;
import org.json.JSONException;
import p000X.AbstractC30385EKs;
import p000X.AbstractC33480FqJ;
import p000X.AbstractC33533FrC;
import p000X.C061604x;
import p000X.C061704y;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C16U;
import p000X.C18960nH;
import p000X.C18O;
import p000X.C271918d;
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
public class StellaContactsService extends C16U {
    public FbUserSession A00;
    public C32868Fdg A01;
    public C061704y A02;
    public final C0M4 A03 = C271918d.A00(100747);
    public final BinderC01781 A04 = new BinderC01781();

    @Override // p000X.AbstractServiceC267716m
    public IBinder A01() {
        return this.A04;
    }

    @Override // p000X.AbstractServiceC267716m
    public void A02() {
        super.A02();
        this.A00 = C18O.A0C().A02();
        ImmutableMap.Builder builderA15 = ECF.A15();
        ECJ.A1D(builderA15, FLG.A09, 99758);
        ECJ.A1D(builderA15, FLG.A0A, 99757);
        ImmutableMap immutableMapBuild = builderA15.build();
        C28471Ev c28471Ev = AbstractC33533FrC.A00;
        C32868Fdg c32868Fdg = new C32868Fdg();
        c32868Fdg.A00 = c28471Ev;
        c32868Fdg.A01 = immutableMapBuild;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = c32868Fdg;
        C061604x c061604x = new C061604x();
        c061604x.A05("com.facebook.orca.fbpermission.MANAGE_CONTACTS");
        this.A02 = c061604x.A00();
    }

    @Override // p000X.C16U
    public final String A05() {
        return "com.facebook.orca.fbpermission.MANAGE_CONTACTS";
    }

    /* renamed from: com.facebook.messaging.stella.contacts.StellaContactsService$1 */
    public final class BinderC01781 extends Binder implements IInterface {
        public BinderC01781() {
            this();
            C0DX.A09(-1676729495, C0DX.A03(-1845023742));
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            C0DX.A09(721715510, C0DX.A03(-982626396));
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws JSONException, RemoteException {
            int i3;
            String strError;
            int iA03 = C0DX.A03(-1459812641);
            if (i >= 1) {
                if (i <= 16777215) {
                    parcel.enforceInterface("com.facebook.messaging.stella.contacts.api.StellaContactsInterface");
                    if (i == 1) {
                        String string = parcel.readString();
                        int iA032 = C0DX.A03(1355083117);
                        StellaContactsService stellaContactsService = StellaContactsService.this;
                        C30384EKr c30384EKr = new C30384EKr(AbstractC33480FqJ.A00(stellaContactsService, string), "ContactsService");
                        c30384EKr.A02();
                        try {
                            stellaContactsService.A03.get();
                            GG1.A00(stellaContactsService, null, stellaContactsService.A00, stellaContactsService.A02);
                            strError = stellaContactsService.A01.A00(stellaContactsService, stellaContactsService.A00, c30384EKr, string);
                            AbstractC30385EKs.A01(c30384EKr, ((AbstractC30385EKs) c30384EKr).A00);
                            C0DX.A09(-1332477415, iA032);
                        } catch (FQH e) {
                            FN3 fn3 = e.errorResult;
                            C18960nH.A0O("StellaContactsService", "Request not allowed %s", fn3);
                            c30384EKr.A05(C0RG.A0R, fn3.message, true);
                            AbstractC30385EKs.A01(c30384EKr, ((AbstractC30385EKs) c30384EKr).A00);
                            strError = GSH.error(fn3);
                            C0DX.A09(1181659252, iA032);
                        }
                        parcel2.writeNoException();
                        parcel2.writeString(strError);
                        i3 = -800489325;
                        C0DX.A09(i3, iA03);
                        return true;
                    }
                } else if (i == 1598968902) {
                    parcel2.writeString("com.facebook.messaging.stella.contacts.api.StellaContactsInterface");
                    i3 = -395177632;
                    C0DX.A09(i3, iA03);
                    return true;
                }
            }
            boolean zOnTransact = super.onTransact(i, parcel, parcel2, i2);
            C0DX.A09(-980529245, iA03);
            return zOnTransact;
        }

        public BinderC01781() {
            int iA03 = C0DX.A03(-422344728);
            attachInterface(this, "com.facebook.messaging.stella.contacts.api.StellaContactsInterface");
            C0DX.A09(1312464310, iA03);
        }
    }
}
