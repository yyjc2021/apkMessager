package com.facebook.iabeventlogging.model;

import android.os.Parcel;
import p000X.AbstractC44809L6o;
import p000X.AbstractC44814L6t;
import p000X.AnonymousClass001;

/* loaded from: classes10.dex */
public final class IABHistoryInteractionEvent extends IABEvent {
    public Integer A00;
    public String A01;

    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "SETTINGS_CLEAR_CANCEL_CLICKED";
            case 2:
                return "SETTINGS_CLEAR_CLICKED";
            case 3:
                return "SETTINGS_CLEAR_CONFIRM_CLICKED";
            case 4:
                return "SETTINGS_DATA_POLICY_CLICKED";
            case 5:
                return "SETTINGS_LINK_HISTORY_SWITCH_TOGGLED_OFF_CLICKED";
            case 6:
                return "SETTINGS_LINK_HISTORY_SWITCH_TOGGLED_ON_CLICKED";
            case 7:
                return "VIEW_LINK_HISTORY_OVERFLOW_ITEM_CLICKED";
            case 8:
                return "VIEW_LINK_HISTORY_FOOTER_ICON_CLICKED";
            case 9:
                return "OPT_IN_UI_SHOW";
            case 10:
                return "OPT_IN_NUX_UI_SKIP";
            case 11:
                return "TOOLTIP_SHOWN";
            case 12:
                return "TOOLTIP_DISMISSED";
            case 13:
                return "OPT_IN_UI_STATUS_READ_STARTED";
            case 14:
                return "OPT_IN_UI_STATUS_READ_FINISHED";
            case 15:
                return "OPT_IN_UI_STATUS_READ_ERROR";
            case 16:
                return "HISTORY_WRITE_STARTED";
            case 17:
                return "HISTORY_WRITE_FINISHED";
            case 18:
                return "HISTORY_WRITE_ERROR";
            case 19:
                return "INCORRECT_TYPE";
            default:
                return "SETTINGS_CLEAR_ERROR";
        }
    }

    public String toString() {
        StringBuilder sbA0o = AnonymousClass001.A0o("IABHistoryInteractionEvent{");
        sbA0o.append("interaction='");
        IABEvent.A03(this, sbA0o, AbstractC44814L6t.A00(A00(this.A00), sbA0o));
        sbA0o.append(super.A00);
        sbA0o.append(AbstractC44809L6o.A00(171));
        sbA0o.append(this.A01);
        return AnonymousClass001.A0f(sbA0o);
    }

    @Override // com.facebook.iabeventlogging.model.IABEvent, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(A00(this.A00));
        parcel.writeString(this.A01);
    }
}
