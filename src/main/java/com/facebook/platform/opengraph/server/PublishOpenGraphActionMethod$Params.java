package com.facebook.platform.opengraph.server;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.facebook.platform.server.protocol.ProxiedAppMethodParams;
import com.facebook.profilo.provider.qpl.QplEventsProvider;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.apache.http.message.BasicNameValuePair;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C44888LAh;

/* loaded from: classes7.dex */
public final class PublishOpenGraphActionMethod$Params extends ProxiedAppMethodParams {
    public static final Parcelable.Creator CREATOR = new C44888LAh(85);
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public HashMap A05;
    public HashSet A06;
    public boolean A07;
    public boolean A08;

    @Override // com.facebook.platform.server.protocol.ProxiedAppMethodParams
    public void A00(List list) {
        super.A00(list);
        list.add(new BasicNameValuePair("user_selected_tags", String.valueOf(this.A08)));
        list.add(new BasicNameValuePair("user_selected_place", String.valueOf(this.A07)));
        HashMap map = this.A05;
        Iterator itA0t = C18O.A0t(map);
        while (itA0t.hasNext()) {
            String strA0h = AnonymousClass001.A0h(itA0t);
            list.add(new BasicNameValuePair(strA0h, AbstractC93734aB.A17(strA0h, map)));
        }
        String str = this.A02;
        if (str != null) {
            list.add(new BasicNameValuePair("message", str));
        }
        HashSet hashSet = this.A06;
        if (!hashSet.isEmpty()) {
            list.add(new BasicNameValuePair(QplEventsProvider.TAG_IDENTIFIER, TextUtils.join(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, hashSet)));
        }
        String str2 = this.A04;
        if (str2 != null) {
            list.add(new BasicNameValuePair("place", str2));
        }
        String str3 = this.A03;
        if (str3 != null) {
            list.add(new BasicNameValuePair("privacy", str3));
        }
        list.add(new BasicNameValuePair("fb:channel", this.A01));
    }

    @Override // com.facebook.platform.server.protocol.ProxiedAppMethodParams, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        super.writeToParcel(parcel, i);
        parcel.writeString(this.A00);
        parcel.writeSerializable(this.A05);
        parcel.writeSerializable(this.A06);
        parcel.writeString(this.A04);
        parcel.writeString(this.A03);
        parcel.writeString(this.A02);
        parcel.writeInt(this.A08 ? 1 : 0);
        parcel.writeInt(this.A07 ? 1 : 0);
        parcel.writeString(this.A01);
    }
}
