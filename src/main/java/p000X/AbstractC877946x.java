package p000X;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.inbox.units.InboxTrackableItem;
import com.facebook.messaging.inbox.units.StaticUnitConfig;
import com.mapbox.mapboxsdk.C0424R;

/* renamed from: X.46x */
/* loaded from: classes3.dex */
public abstract class AbstractC877946x implements InterfaceC877646s {
    public static final L7E A02 = new C35761gY(AbstractC877946x.class.hashCode());
    public final EnumC477528g A00;
    public final C0K4 A01;

    public AbstractC877946x(Parcel parcel) {
        this.A00 = (EnumC477528g) parcel.readSerializable();
        Parcelable parcelableA07 = C18O.A07(parcel, InboxTrackableItem.class);
        if (parcelableA07 == null) {
            throw AnonymousClass001.A0L("Required value was null.");
        }
        C03b c03bA01 = AnonymousClass016.A01(new C21742AZd(parcelableA07, 4));
        this.A01 = c03bA01;
        c03bA01.getValue();
    }

    public abstract long A00();

    public abstract String A01();

    public void A02(C29I c29i) {
        String str;
        c29i.A05 = Long.valueOf(A00());
        StaticUnitConfig staticUnitConfig = ((C48U) this).A00;
        String str2 = staticUnitConfig.A03;
        C24750yX.A0C(str2);
        c29i.A08 = str2;
        Integer num = staticUnitConfig.A00;
        C24750yX.A0C(num);
        switch (num.intValue()) {
            case 1:
                str = "ALL_REMAINING_THREADS";
                break;
            case 2:
                str = "CONVERSATION_REQUESTS";
                break;
            case 3:
                str = "MESSENGER_ADS";
                break;
            case 4:
                str = "MONTAGE_AND_ACTIVE_NOW";
                break;
            case 5:
                str = "MOST_RECENT_THREADS";
                break;
            case 6:
                str = "PINNED_THREADS";
                break;
            case 7:
                str = "WORKCHAT_GROUP_THREADS";
                break;
            case 8:
                str = "WORKCHAT_INVITE";
                break;
            case 9:
                str = "MOST_CALLED_CONNECTION";
                break;
            case 10:
                str = "FAVORITED_THREADS";
                break;
            case 11:
                str = "BUMPED_COMMUNITY_THREADS";
                break;
            case 12:
                str = "UNREAD_THREADS";
                break;
            case 13:
                str = "READ_BUT_UNANSWERED_THREADS";
                break;
            case 14:
                str = "REENGAGEMENT_THREADS";
                break;
            case 15:
                str = "INBOX_SUBTABS";
                break;
            case 16:
                str = "FROM_ADS_THREADS";
                break;
            case 17:
                str = "BIIM_PRIORITY_THREADS";
                break;
            case 18:
                str = "BIIM_HIGH_INTENT_THREADS";
                break;
            case 19:
                str = "BIIM_OUTBOUND_THREADS";
                break;
            case 20:
                str = "NEARBY_COMMUNITY_CHATS_HEADER";
                break;
            case 21:
                str = "NEARBY_COMMUNITY_CHATS";
                break;
            case 22:
                str = "SUGGESTED_COMMUNITY_CHATS_HEADER";
                break;
            case 23:
                str = "SUGGESTED_COMMUNITY_CHATS";
                break;
            case 24:
                str = "PUBLIC_CHANNEL_INVITES_NULL_STATE";
                break;
            case 25:
                str = "SUGGESTED_PUBLIC_CHANNELS_HEADER";
                break;
            case 26:
                str = "SUGGESTED_PUBLIC_CHANNELS";
                break;
            case 27:
                str = "SEE_ALL_ACTIVE";
                break;
            case 28:
                str = "INBOX_SUBTABS_NULL_STATE";
                break;
            case 29:
                str = "COMMUNITY_FOLDER";
                break;
            case 30:
                str = "PEOPLE_YOU_MAY_KNOW";
                break;
            case 31:
                str = "PEOPLE_YOU_MAY_KNOW_HSCROLL";
                break;
            case 32:
                str = "MSPLIT_CONVERSATION_STARTERS";
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                str = "MSPLIT_CONVERSATION_STARTERS_HEADER";
                break;
            case 34:
                str = "FRIEND_REQUEST";
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                str = "FRIEND_REQUEST_HSCROLL";
                break;
            case 36:
                str = "FRIEND_REQUEST_VLIST";
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                str = "FRIEND_REQUEST_DIVIDER";
                break;
            default:
                str = "UNSET_OR_UNRECOGNIZED_ENUM_VALUE";
                break;
        }
        c29i.A0A = str;
        c29i.A07 = A01();
        c29i.A01 = Auj();
    }

    @Override // p000X.InterfaceC877646s
    public final InboxTrackableItem AxD() {
        return (InboxTrackableItem) this.A01.getValue();
    }

    @Override // p000X.InterfaceC877646s
    public boolean BRH() {
        return true;
    }

    @Override // p000X.InterfaceC877646s
    public void BTk(int i) {
        AxD().A01 = i;
    }

    @Override // p000X.InterfaceC877646s
    public void BTp(int i) {
        AxD().A03 = i;
    }

    public AbstractC877946x(EnumC477528g enumC477528g) {
        this.A00 = enumC477528g;
        this.A01 = AnonymousClass016.A01(new C4MB(this, 14));
    }
}
