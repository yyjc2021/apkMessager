package com.google.android.gms.internal.p136authapi;

import android.app.PendingIntent;
import android.content.Context;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.identity.AuthorizationResult;
import com.google.android.gms.auth.api.identity.BeginSignInResult;
import com.google.android.gms.auth.api.identity.SavePasswordResult;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.internal.zbh;
import com.google.android.gms.auth.api.signin.internal.zbj;
import com.google.android.gms.auth.api.signin.internal.zbq;
import com.google.android.gms.auth.api.signin.internal.zbt;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import p000X.AbstractC44810L6p;
import p000X.AbstractC47420Mhp;
import p000X.AbstractC47529Mjr;
import p000X.AbstractC47624MlT;
import p000X.AnonymousClass001;
import p000X.AnonymousClass415;
import p000X.C0DX;
import p000X.C1ZW;
import p000X.C33511cA;
import p000X.C33561cF;
import p000X.C33571cG;
import p000X.C46468M7d;
import p000X.C46469M7e;
import p000X.C48358Mzw;
import p000X.C48737NPs;
import p000X.C49889O2q;
import p000X.C4JL;
import p000X.L7H;
import p000X.LGJ;
import p000X.M85;
import p000X.M8O;
import p000X.M8P;
import p000X.NF5;
import p000X.NKI;
import p000X.NNr;
import p000X.NOG;
import p000X.O2K;
import p000X.RunnableC50105OCr;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public abstract class zbb extends Binder implements IInterface {
    public zbb(String str) {
        int iA03 = C0DX.A03(-288759801);
        attachInterface(this, str);
        C0DX.A09(-1964760975, iA03);
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        C0DX.A09(1375053497, C0DX.A03(1901617163));
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:171:0x01b0  */
    @Override // android.os.Binder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        int iA03;
        int iA032;
        UnsupportedOperationException unsupportedOperationExceptionA0p;
        int i3;
        int iA033;
        int i4;
        boolean z;
        int i5;
        int iA034;
        int i6;
        BasePendingResult basePendingResultA06;
        int i7;
        BasePendingResult basePendingResultA062;
        int iA035;
        int i8;
        int i9;
        int i10;
        int iA036 = C0DX.A03(-1821738767);
        if (i <= 16777215) {
            AbstractC44810L6p.A16(this, parcel);
        } else if (super.onTransact(i, parcel, parcel2, i2)) {
            C0DX.A09(-1380969112, iA036);
            return true;
        }
        if (this instanceof zbal) {
            zbal zbalVar = (zbal) this;
            iA035 = C0DX.A03(2002618991);
            z = true;
            if (i == 1) {
                Status status = (Status) NNr.A00(parcel, Status.CREATOR);
                Parcelable parcelableA00 = NNr.A00(parcel, BeginSignInResult.CREATOR);
                NNr.A01(parcel);
                int iA037 = C0DX.A03(-1079694785);
                LGJ.A00(status, zbalVar.A00, parcelableA00);
                C0DX.A09(-1063151621, iA037);
                i9 = -1364021340;
                C0DX.A09(i9, iA035);
            } else {
                i8 = 375317160;
                C0DX.A09(i8, iA035);
                z = false;
            }
        } else if (this instanceof zbae) {
            zbae zbaeVar = (zbae) this;
            iA035 = C0DX.A03(2121260181);
            z = true;
            if (i == 1) {
                Status status2 = (Status) NNr.A00(parcel, Status.CREATOR);
                Parcelable parcelableA002 = NNr.A00(parcel, SavePasswordResult.CREATOR);
                NNr.A01(parcel);
                int iA038 = C0DX.A03(512255099);
                LGJ.A00(status2, zbaeVar.A00, parcelableA002);
                C0DX.A09(1630584718, iA038);
                i9 = 504495550;
                C0DX.A09(i9, iA035);
            } else {
                i8 = 1415680718;
                C0DX.A09(i8, iA035);
                z = false;
            }
        } else if (this instanceof zby) {
            zby zbyVar = (zby) this;
            iA035 = C0DX.A03(-28246904);
            z = true;
            if (i == 1) {
                Status status3 = (Status) NNr.A00(parcel, Status.CREATOR);
                Parcelable parcelableA003 = NNr.A00(parcel, AuthorizationResult.CREATOR);
                NNr.A01(parcel);
                int iA039 = C0DX.A03(325108610);
                if (status3.A00 <= 0) {
                    zbyVar.A00.A02(parcelableA003);
                    i10 = -812010017;
                } else {
                    zbyVar.A00.A01(AbstractC47420Mhp.A00(status3));
                    i10 = 1661057560;
                }
                C0DX.A09(i10, iA039);
                i9 = 1863990908;
                C0DX.A09(i9, iA035);
            } else {
                i8 = 914351497;
                C0DX.A09(i8, iA035);
                z = false;
            }
        } else if (this instanceof zban) {
            zban zbanVar = (zban) this;
            iA035 = C0DX.A03(1215893838);
            z = true;
            if (i == 1) {
                Status status4 = (Status) NNr.A00(parcel, Status.CREATOR);
                Parcelable parcelableA004 = NNr.A00(parcel, PendingIntent.CREATOR);
                NNr.A01(parcel);
                int iA0310 = C0DX.A03(-2033400598);
                LGJ.A00(status4, zbanVar.A00, parcelableA004);
                C0DX.A09(-1790588718, iA0310);
                i9 = 1624185551;
                C0DX.A09(i9, iA035);
            } else {
                i8 = 743869111;
                C0DX.A09(i8, iA035);
                z = false;
            }
        } else {
            if (!(this instanceof zbt)) {
                zbq zbqVar = (zbq) this;
                iA03 = C0DX.A03(1245419149);
                switch (i) {
                    case 101:
                        NNr.A00(parcel, GoogleSignInAccount.CREATOR);
                        NNr.A00(parcel, Status.CREATOR);
                        NNr.A01(parcel);
                        iA032 = C0DX.A03(2092295690);
                        unsupportedOperationExceptionA0p = AnonymousClass001.A0p();
                        i3 = -997480892;
                        C0DX.A09(i3, iA032);
                        throw unsupportedOperationExceptionA0p;
                    case 102:
                        Status status5 = (Status) NNr.A00(parcel, Status.CREATOR);
                        NNr.A01(parcel);
                        if (!(zbqVar instanceof zbh)) {
                            iA032 = C0DX.A03(1701392226);
                            unsupportedOperationExceptionA0p = AnonymousClass001.A0p();
                            i3 = 779169576;
                            C0DX.A09(i3, iA032);
                            throw unsupportedOperationExceptionA0p;
                        }
                        iA033 = C0DX.A03(-503809526);
                        ((zbh) zbqVar).A00.A09(status5);
                        i4 = -1113135254;
                        C0DX.A09(i4, iA033);
                        parcel2.writeNoException();
                        C0DX.A09(1282656160, iA03);
                        z = true;
                        break;
                    case 103:
                        Status status6 = (Status) NNr.A00(parcel, Status.CREATOR);
                        NNr.A01(parcel);
                        if (!(zbqVar instanceof zbj)) {
                            iA032 = C0DX.A03(420049894);
                            unsupportedOperationExceptionA0p = AnonymousClass001.A0p();
                            i3 = 981600391;
                            C0DX.A09(i3, iA032);
                            throw unsupportedOperationExceptionA0p;
                        }
                        iA033 = C0DX.A03(1723800271);
                        ((zbj) zbqVar).A00.A09(status6);
                        i4 = 2001136544;
                        C0DX.A09(i4, iA033);
                        parcel2.writeNoException();
                        C0DX.A09(1282656160, iA03);
                        z = true;
                        break;
                    default:
                        i5 = 69625722;
                        C0DX.A09(i5, iA03);
                        break;
                }
            } else {
                zbt zbtVar = (zbt) this;
                iA03 = C0DX.A03(972203475);
                z = true;
                if (i == 1) {
                    iA034 = C0DX.A03(-1908095713);
                    zbt.A00(zbtVar);
                    Context context = zbtVar.A00;
                    NOG nogA00 = NOG.A00(context);
                    GoogleSignInAccount googleSignInAccountA04 = nogA00.A04();
                    GoogleSignInOptions googleSignInOptionsA05 = GoogleSignInOptions.A0C;
                    if (googleSignInAccountA04 != null) {
                        googleSignInOptionsA05 = nogA00.A05();
                    }
                    C1ZW.A02(googleSignInOptionsA05);
                    C33511cA c33511cA = AbstractC47624MlT.A02;
                    M85 m85 = new M85(context, googleSignInOptionsA05, c33511cA, new C33561cF(Looper.getMainLooper(), new C33571cG()));
                    L7H l7h = m85.A05;
                    Context context2 = m85.A01;
                    synchronized (m85) {
                        i6 = M85.A00;
                        if (i6 == 1) {
                            GoogleApiAvailability googleApiAvailability = GoogleApiAvailability.A00;
                            int iA00 = AbstractC44810L6p.A00(context2, googleApiAvailability);
                            if (iA00 == 0) {
                                i6 = 4;
                            } else if (googleApiAvailability.A06(context2, null, iA00) == null) {
                                i6 = 3;
                                if (C48737NPs.A00(context2, "com.google.android.gms.auth.api.fallback") == 0) {
                                    i6 = 2;
                                }
                            }
                            M85.A00 = i6;
                        }
                    }
                    boolean zA1P = AnonymousClass001.A1P(i6, 3);
                    if (googleSignInAccountA04 != null) {
                        C48358Mzw c48358Mzw = NKI.A00;
                        String strA01 = NOG.A01(NOG.A00(context2), "refreshToken");
                        NKI.A01(context2);
                        if (zA1P) {
                            String str = RunnableC50105OCr.__redex_internal_original_name;
                            if (strA01 == null) {
                                Status status7 = new Status(4, null);
                                M8P m8p = new M8P(null);
                                m8p.A00 = status7;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                m8p.A09(status7);
                                basePendingResultA062 = m8p;
                            } else {
                                RunnableC50105OCr runnableC50105OCr = new RunnableC50105OCr();
                                C1ZW.A04(strA01);
                                runnableC50105OCr.A01 = strA01;
                                runnableC50105OCr.A00 = new M8O(null);
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                new Thread(runnableC50105OCr).start();
                                basePendingResultA062 = runnableC50105OCr.A00;
                            }
                        } else {
                            basePendingResultA062 = l7h.A06(new C46469M7e(c33511cA, l7h));
                        }
                        basePendingResultA062.A04(new O2K(basePendingResultA062, new C49889O2q(), AbstractC47529Mjr.A00, new AnonymousClass415()));
                        i7 = 659214002;
                    } else {
                        NKI.A01(context2);
                        if (zA1P) {
                            C4JL c4jl = Status.A08;
                            C1ZW.A03(c4jl, "Result must not be null");
                            basePendingResultA06 = new M8O(l7h);
                            basePendingResultA06.A09(c4jl);
                        } else {
                            basePendingResultA06 = l7h.A06(new C46468M7d(c33511cA, l7h));
                        }
                        basePendingResultA06.A04(new O2K(basePendingResultA06, new C49889O2q(), AbstractC47529Mjr.A00, new AnonymousClass415()));
                        i7 = 1456626855;
                    }
                } else if (i != 2) {
                    i5 = 1103574563;
                    C0DX.A09(i5, iA03);
                } else {
                    iA034 = C0DX.A03(-1912087391);
                    zbt.A00(zbtVar);
                    NF5.A00(zbtVar.A00).A02();
                    i7 = -387719590;
                }
                C0DX.A09(i7, iA034);
                C0DX.A09(-711435128, iA03);
            }
            z = false;
        }
        C0DX.A09(1020434458, iA036);
        return z;
    }
}
