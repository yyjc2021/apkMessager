package libraries.fxcache.model.switcher;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Map;
import kotlinx.serialization.Serializable;
import p000X.AbstractC12100Xa;
import p000X.AbstractC36440HSv;
import p000X.AnonymousClass001;
import p000X.C05A;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C42123Jvq;
import p000X.C47R;
import p000X.OJJ;
import redex.C$StoreFenceHelper;

@Serializable
/* loaded from: classes9.dex */
public final class SwitcherCategorizedNotifMap implements Parcelable {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public int A09;
    public static final Companion Companion = new Companion();
    public static final Parcelable.Creator CREATOR = new C42123Jvq(91);

    public final class Companion {
        public final C47R serializer() {
            return OJJ.A01;
        }
    }

    public SwitcherCategorizedNotifMap(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        this.A01 = i;
        this.A05 = i2;
        this.A06 = i3;
        this.A08 = i4;
        this.A04 = i5;
        this.A02 = i6;
        this.A03 = i7;
        this.A07 = i8;
        this.A00 = i9;
        this.A09 = AbstractC12100Xa.A0F(A00(this).values());
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static final Map A00(SwitcherCategorizedNotifMap switcherCategorizedNotifMap) {
        return C05A.A0D(C18N.A17("chats", Integer.valueOf(switcherCategorizedNotifMap.A01)), C18N.A17("friend_updates", Integer.valueOf(switcherCategorizedNotifMap.A05)), C18N.A17("group_updates", Integer.valueOf(switcherCategorizedNotifMap.A06)), C18N.A17("reactions", Integer.valueOf(switcherCategorizedNotifMap.A08)), C18N.A17("friend_requests", Integer.valueOf(switcherCategorizedNotifMap.A04)), C18N.A17("comments", Integer.valueOf(switcherCategorizedNotifMap.A02)), C18N.A17("follows", Integer.valueOf(switcherCategorizedNotifMap.A03)), C18N.A17("likes", Integer.valueOf(switcherCategorizedNotifMap.A07)), C18N.A17("birthday_reminders", Integer.valueOf(switcherCategorizedNotifMap.A00)));
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof SwitcherCategorizedNotifMap) {
                SwitcherCategorizedNotifMap switcherCategorizedNotifMap = (SwitcherCategorizedNotifMap) obj;
                if (this.A01 != switcherCategorizedNotifMap.A01 || this.A05 != switcherCategorizedNotifMap.A05 || this.A06 != switcherCategorizedNotifMap.A06 || this.A08 != switcherCategorizedNotifMap.A08 || this.A04 != switcherCategorizedNotifMap.A04 || this.A02 != switcherCategorizedNotifMap.A02 || this.A03 != switcherCategorizedNotifMap.A03 || this.A07 != switcherCategorizedNotifMap.A07 || this.A00 != switcherCategorizedNotifMap.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((((((((((((this.A01 * 31) + this.A05) * 31) + this.A06) * 31) + this.A08) * 31) + this.A04) * 31) + this.A02) * 31) + this.A03) * 31) + this.A07) * 31) + this.A00;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("SwitcherCategorizedNotifMap(chats=");
        sbA0k.append(this.A01);
        sbA0k.append(", friendUpdates=");
        sbA0k.append(this.A05);
        sbA0k.append(", groupUpdates=");
        sbA0k.append(this.A06);
        sbA0k.append(", reactions=");
        sbA0k.append(this.A08);
        sbA0k.append(", friendRequests=");
        sbA0k.append(this.A04);
        sbA0k.append(", comments=");
        sbA0k.append(this.A02);
        sbA0k.append(", follows=");
        sbA0k.append(this.A03);
        sbA0k.append(", likes=");
        sbA0k.append(this.A07);
        sbA0k.append(", birthdayReminders=");
        return AbstractC36440HSv.A0h(sbA0k, this.A00);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeInt(this.A01);
        parcel.writeInt(this.A05);
        parcel.writeInt(this.A06);
        parcel.writeInt(this.A08);
        parcel.writeInt(this.A04);
        parcel.writeInt(this.A02);
        parcel.writeInt(this.A03);
        parcel.writeInt(this.A07);
        parcel.writeInt(this.A00);
    }

    public SwitcherCategorizedNotifMap() {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
