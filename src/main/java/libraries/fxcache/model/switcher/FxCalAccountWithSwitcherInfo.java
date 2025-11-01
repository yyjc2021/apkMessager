package libraries.fxcache.model.switcher;

import android.os.Parcel;
import android.os.Parcelable;
import kotlinx.serialization.Serializable;
import p000X.AbstractC22351AkC;
import p000X.AbstractC36440HSv;
import p000X.AbstractC56782gY;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C47R;
import p000X.C52622Wb;
import p000X.ECE;

@Serializable
/* loaded from: classes9.dex */
public final class FxCalAccountWithSwitcherInfo implements Parcelable {
    public static final Companion Companion = new Companion();
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public SwitcherCategorizedNotifMap A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;

    /* loaded from: classes2.dex */
    public final class Companion {
        public final C47R serializer() {
            return C52622Wb.A01;
        }
    }

    public FxCalAccountWithSwitcherInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, SwitcherCategorizedNotifMap switcherCategorizedNotifMap, int i, int i2, int i3, int i4, int i5, boolean z, boolean z2, boolean z3) {
        C24750yX.A0G(str, 1);
        C24750yX.A0G(switcherCategorizedNotifMap, 13);
        this.A05 = str;
        this.A07 = str2;
        this.A09 = str3;
        this.A0D = str4;
        this.A08 = str5;
        this.A00 = i;
        this.A04 = i2;
        this.A02 = i3;
        this.A0C = str6;
        this.A0F = z;
        this.A0A = str7;
        this.A03 = i4;
        this.A0E = switcherCategorizedNotifMap;
        this.A0B = str8;
        this.A0G = z2;
        this.A0H = z3;
        this.A06 = str9;
        this.A01 = i5;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof FxCalAccountWithSwitcherInfo) {
                FxCalAccountWithSwitcherInfo fxCalAccountWithSwitcherInfo = (FxCalAccountWithSwitcherInfo) obj;
                if (!C24750yX.areEqual(this.A05, fxCalAccountWithSwitcherInfo.A05) || !C24750yX.areEqual(this.A07, fxCalAccountWithSwitcherInfo.A07) || !C24750yX.areEqual(this.A09, fxCalAccountWithSwitcherInfo.A09) || !C24750yX.areEqual(this.A0D, fxCalAccountWithSwitcherInfo.A0D) || !C24750yX.areEqual(this.A08, fxCalAccountWithSwitcherInfo.A08) || this.A00 != fxCalAccountWithSwitcherInfo.A00 || this.A04 != fxCalAccountWithSwitcherInfo.A04 || this.A02 != fxCalAccountWithSwitcherInfo.A02 || !C24750yX.areEqual(this.A0C, fxCalAccountWithSwitcherInfo.A0C) || this.A0F != fxCalAccountWithSwitcherInfo.A0F || !C24750yX.areEqual(this.A0A, fxCalAccountWithSwitcherInfo.A0A) || this.A03 != fxCalAccountWithSwitcherInfo.A03 || !C24750yX.areEqual(this.A0E, fxCalAccountWithSwitcherInfo.A0E) || !C24750yX.areEqual(this.A0B, fxCalAccountWithSwitcherInfo.A0B) || this.A0G != fxCalAccountWithSwitcherInfo.A0G || this.A0H != fxCalAccountWithSwitcherInfo.A0H || !C24750yX.areEqual(this.A06, fxCalAccountWithSwitcherInfo.A06) || this.A01 != fxCalAccountWithSwitcherInfo.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AbstractC56782gY.A01(AbstractC56782gY.A01((AnonymousClass002.A03(this.A0E, (((AbstractC56782gY.A01((((((((((((((((AbstractC93734aB.A03(this.A05) + C18P.A05(this.A07)) * 31) + C18P.A05(this.A09)) * 31) + C18P.A05(this.A0D)) * 31) + C18P.A05(this.A08)) * 31) + this.A00) * 31) + this.A04) * 31) + this.A02) * 31) + C18P.A05(this.A0C)) * 31, this.A0F) + C18P.A05(this.A0A)) * 31) + this.A03) * 31) + C18P.A05(this.A0B)) * 31, this.A0G), this.A0H) + AbstractC93734aB.A04(this.A06)) * 31) + this.A01;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("FxCalAccountWithSwitcherInfo(accountType=");
        sbA0k.append(this.A05);
        sbA0k.append(", name=");
        sbA0k.append(this.A07);
        sbA0k.append(AbstractC22351AkC.A00(16));
        sbA0k.append(this.A09);
        sbA0k.append(ECE.A00(21));
        sbA0k.append(this.A0D);
        sbA0k.append(", obfuscatedId=");
        sbA0k.append(this.A08);
        sbA0k.append(AbstractC22351AkC.A00(201));
        sbA0k.append(this.A00);
        sbA0k.append(", unfilteredBadgeCount=");
        sbA0k.append(this.A04);
        sbA0k.append(", igL28=");
        sbA0k.append(this.A02);
        sbA0k.append(", unpackedNotifications=");
        sbA0k.append(this.A0C);
        sbA0k.append(", hasThreadsAccount=");
        sbA0k.append(this.A0F);
        sbA0k.append(", threadsProfilePictureUrl=");
        sbA0k.append(this.A0A);
        sbA0k.append(", threadsBadgeCount=");
        sbA0k.append(this.A03);
        sbA0k.append(", switcherCategoryNotifData=");
        sbA0k.append(this.A0E);
        sbA0k.append(", threadsUserIgid=");
        sbA0k.append(this.A0B);
        sbA0k.append(", isExcludedFromSharedFiltering=");
        sbA0k.append(this.A0G);
        sbA0k.append(", isIGAIProfile=");
        sbA0k.append(this.A0H);
        sbA0k.append(", currentAccountStatus=");
        sbA0k.append(this.A06);
        sbA0k.append(", daysSinceLastActive=");
        return AbstractC36440HSv.A0h(sbA0k, this.A01);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A05);
        parcel.writeString(this.A07);
        parcel.writeString(this.A09);
        parcel.writeString(this.A0D);
        parcel.writeString(this.A08);
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A04);
        parcel.writeInt(this.A02);
        parcel.writeString(this.A0C);
        parcel.writeInt(this.A0F ? 1 : 0);
        parcel.writeString(this.A0A);
        parcel.writeString(this.A0B);
        parcel.writeInt(this.A0G ? 1 : 0);
        parcel.writeInt(this.A0H ? 1 : 0);
        parcel.writeInt(this.A03);
        this.A0E.writeToParcel(parcel, 0);
        parcel.writeString(this.A06);
        parcel.writeInt(this.A01);
    }

    public FxCalAccountWithSwitcherInfo() {
        this("", "", "", "", "", "", "", "", "", new SwitcherCategorizedNotifMap(0, 0, 0, 0, 0, 0, 0, 0, 0), 0, 0, 0, 0, 0, false, false, false);
    }
}
