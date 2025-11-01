package p000X;

import android.accounts.Account;
import android.app.PendingIntent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.GetServiceRequest;
import fxcache.model.FxCalAccountInternalOnlyDONOTUSE;
import fxcache.model.FxCalAccountLinkageInfo;
import libraries.fxcache.model.switcher.FxCalAccountLinkageInfoForSwitcher;
import libraries.fxcache.model.switcher.FxCalAccountWithSwitcherInfo;

/* renamed from: X.2qp */
/* loaded from: classes2.dex */
public final class C61602qp implements Parcelable.Creator {

    /* renamed from: $t */
    public final int f91$t;

    public C61602qp(int i) {
        this.f91$t = i;
    }

    public static void A00(Parcel parcel, GetServiceRequest getServiceRequest, int i) {
        int iA01 = AbstractC48712Cu.A01(parcel, 20293);
        AbstractC48712Cu.A06(parcel, 1, getServiceRequest.A08);
        AbstractC48712Cu.A06(parcel, 2, getServiceRequest.A09);
        AbstractC48712Cu.A06(parcel, 3, getServiceRequest.A0A);
        AbstractC48712Cu.A0A(parcel, getServiceRequest.A03, 4);
        IBinder iBinder = getServiceRequest.A02;
        if (iBinder != null) {
            AbstractC48712Cu.A03(iBinder, parcel, 5);
        }
        AbstractC48712Cu.A0E(parcel, getServiceRequest.A07, 6, i);
        AbstractC48712Cu.A02(getServiceRequest.A01, parcel, 7);
        AbstractC48712Cu.A09(parcel, getServiceRequest.A00, 8, i);
        AbstractC48712Cu.A0E(parcel, getServiceRequest.A05, 10, i);
        AbstractC48712Cu.A0E(parcel, getServiceRequest.A06, 11, i);
        AbstractC48712Cu.A08(parcel, 12, getServiceRequest.A0D);
        AbstractC48712Cu.A06(parcel, 13, getServiceRequest.A0B);
        AbstractC48712Cu.A08(parcel, 14, getServiceRequest.A04);
        AbstractC48712Cu.A0A(parcel, getServiceRequest.A0C, 15);
        AbstractC48712Cu.A05(parcel, iA01);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        Object getServiceRequest;
        switch (this.f91$t) {
            case 0:
                int iA00 = C2HF.A00(parcel);
                Scope[] scopeArr = GetServiceRequest.A0F;
                Bundle bundleA0G = C18N.A0G();
                Feature[] featureArr = GetServiceRequest.A0E;
                String strA05 = null;
                Feature[] featureArr2 = featureArr;
                IBinder iBinderA03 = null;
                Account account = null;
                String strA052 = null;
                int i = 0;
                int i2 = 0;
                int i3 = 0;
                boolean zA0E = false;
                int i4 = 0;
                boolean zA0E2 = false;
                while (parcel.dataPosition() < iA00) {
                    int i5 = parcel.readInt();
                    switch ((char) i5) {
                        case 1:
                            C2HF.A0A(parcel, i5);
                            i = parcel.readInt();
                            break;
                        case 2:
                            C2HF.A0A(parcel, i5);
                            i2 = parcel.readInt();
                            break;
                        case 3:
                            C2HF.A0A(parcel, i5);
                            i3 = parcel.readInt();
                            break;
                        case 4:
                            strA05 = C2HF.A05(parcel, i5);
                            break;
                        case 5:
                            iBinderA03 = C2HF.A03(parcel, i5);
                            break;
                        case 6:
                            scopeArr = (Scope[]) C2HF.A0G(parcel, Scope.CREATOR, i5);
                            break;
                        case 7:
                            bundleA0G = C2HF.A02(parcel, i5);
                            break;
                        case '\b':
                            account = (Account) C2HF.A04(parcel, Account.CREATOR, i5);
                            break;
                        case '\t':
                        default:
                            C2HF.A09(parcel, i5);
                            break;
                        case '\n':
                            featureArr = (Feature[]) C2HF.A0G(parcel, Feature.CREATOR, i5);
                            break;
                        case 11:
                            featureArr2 = (Feature[]) C2HF.A0G(parcel, Feature.CREATOR, i5);
                            break;
                        case '\f':
                            zA0E = C2HF.A0E(parcel, i5);
                            break;
                        case '\r':
                            C2HF.A0A(parcel, i5);
                            i4 = parcel.readInt();
                            break;
                        case 14:
                            zA0E2 = C2HF.A0E(parcel, i5);
                            break;
                        case 15:
                            strA052 = C2HF.A05(parcel, i5);
                            break;
                    }
                }
                C2HF.A08(parcel, iA00);
                getServiceRequest = new GetServiceRequest(account, bundleA0G, iBinderA03, strA05, strA052, featureArr, featureArr2, scopeArr, i, i2, i3, i4, zA0E, zA0E2);
                break;
            case 1:
                int iA002 = C2HF.A00(parcel);
                PendingIntent pendingIntent = null;
                String strA053 = null;
                int i6 = 0;
                int i7 = 0;
                while (parcel.dataPosition() < iA002) {
                    int i8 = parcel.readInt();
                    char c = (char) i8;
                    if (c == 1) {
                        C2HF.A0A(parcel, i8);
                        i6 = parcel.readInt();
                    } else if (c == 2) {
                        C2HF.A0A(parcel, i8);
                        i7 = parcel.readInt();
                    } else if (c == 3) {
                        pendingIntent = (PendingIntent) C2HF.A04(parcel, PendingIntent.CREATOR, i8);
                    } else if (c != 4) {
                        C2HF.A09(parcel, i8);
                    } else {
                        strA053 = C2HF.A05(parcel, i8);
                    }
                }
                C2HF.A08(parcel, iA002);
                getServiceRequest = new ConnectionResult(pendingIntent, strA053, i6, i7);
                break;
            case 2:
                int iA003 = C2HF.A00(parcel);
                long j = -1;
                int i9 = 0;
                String strA054 = null;
                while (parcel.dataPosition() < iA003) {
                    int i10 = parcel.readInt();
                    char c2 = (char) i10;
                    if (c2 == 1) {
                        strA054 = C2HF.A05(parcel, i10);
                    } else if (c2 == 2) {
                        C2HF.A0A(parcel, i10);
                        i9 = parcel.readInt();
                    } else if (c2 != 3) {
                        C2HF.A09(parcel, i10);
                    } else {
                        C2HF.A0B(parcel, i10);
                        j = parcel.readLong();
                    }
                }
                C2HF.A08(parcel, iA003);
                getServiceRequest = new Feature(strA054, i9, j);
                break;
            case 3:
                C24750yX.A0G(parcel, 0);
                String string = parcel.readString();
                if (string == null) {
                    string = "";
                }
                String string2 = parcel.readString();
                if (string2 == null) {
                    string2 = "";
                }
                String string3 = parcel.readString();
                if (string3 == null) {
                    string3 = "";
                }
                String string4 = parcel.readString();
                if (string4 == null) {
                    string4 = "";
                }
                String string5 = parcel.readString();
                if (string5 == null) {
                    string5 = "";
                }
                String string6 = parcel.readString();
                if (string6 == null) {
                    string6 = "";
                }
                String string7 = parcel.readString();
                if (string7 == null) {
                    string7 = "";
                }
                getServiceRequest = new FxCalAccountInternalOnlyDONOTUSE(string, string2, string3, string4, string5, string6, string7);
                break;
            case 4:
                C24750yX.A0G(parcel, 0);
                C17700kr c17700kr = C17700kr.A00;
                parcel.readParcelableArray(FxCalAccountInternalOnlyDONOTUSE.class.getClassLoader());
                long j2 = parcel.readLong();
                String string8 = parcel.readString();
                if (string8 == null) {
                    string8 = "UNSET";
                }
                getServiceRequest = new FxCalAccountLinkageInfo(c17700kr, C2WR.valueOf(string8), j2);
                break;
            case 5:
                C24750yX.A0G(parcel, 0);
                C17700kr c17700kr2 = C17700kr.A00;
                parcel.readParcelableArray(FxCalAccountWithSwitcherInfo.class.getClassLoader());
                long j3 = parcel.readLong();
                String string9 = parcel.readString();
                if (string9 == null) {
                    string9 = "UNSET";
                }
                getServiceRequest = new FxCalAccountLinkageInfoForSwitcher(c17700kr2, C2WR.valueOf(string9), j3);
                break;
            default:
                return null;
        }
        synchronized (AnonymousClass085.A00) {
        }
        return getServiceRequest;
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.f91$t) {
            case 0:
                return new GetServiceRequest[i];
            case 1:
                return new ConnectionResult[i];
            case 2:
                return new Feature[i];
            case 3:
                return new FxCalAccountInternalOnlyDONOTUSE[i];
            case 4:
                return new FxCalAccountLinkageInfo[i];
            case 5:
                return new FxCalAccountLinkageInfoForSwitcher[i];
            default:
                return new Object[0];
        }
    }
}
