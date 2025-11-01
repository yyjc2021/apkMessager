package com.facebook.messaging.business.inboxads.common;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.business.common.calltoaction.model.AdCallToAction;
import com.facebook.user.model.User;
import com.google.common.base.Objects;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import p000X.C0RU;
import p000X.C29L;
import p000X.C2N6;
import p000X.C48U;
import p000X.C61592qo;
import p000X.InterfaceC877646s;

/* loaded from: classes2.dex */
public final class InboxAdsItem extends C48U implements Parcelable {
    public static final ImmutableList A01 = ImmutableList.m410of();
    public static final Parcelable.Creator CREATOR = new C61592qo(14);
    public InboxAdsData A00;

    @Override // p000X.InterfaceC877646s
    public C29L Auj() {
        return C29L.A0j;
    }

    @Override // p000X.InterfaceC877646s
    public String BO4() {
        return "MESSENGER_ADS_ITEM";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC877946x, p000X.InterfaceC877646s
    public void BTk(int i) {
        super.BTk(i);
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (true) {
            if (i2 < this.A00.A07().size()) {
                InboxAdsMediaInfo inboxAdsMediaInfo = (InboxAdsMediaInfo) this.A00.A07().get(i2);
                if (inboxAdsMediaInfo == null) {
                    C2N6.A06(inboxAdsMediaInfo);
                    break;
                }
                ImmutableList immutableList = inboxAdsMediaInfo.A07;
                String str = inboxAdsMediaInfo.A09;
                String str2 = inboxAdsMediaInfo.A0A;
                String str3 = inboxAdsMediaInfo.A0B;
                String str4 = inboxAdsMediaInfo.A0C;
                long j = inboxAdsMediaInfo.A03;
                ImmutableList immutableList2 = inboxAdsMediaInfo.A08;
                double d = inboxAdsMediaInfo.A00;
                AdCallToAction adCallToAction = inboxAdsMediaInfo.A04;
                String str5 = inboxAdsMediaInfo.A0D;
                String str6 = inboxAdsMediaInfo.A0E;
                InboxAdsImage inboxAdsImage = inboxAdsMediaInfo.A05;
                boolean z = inboxAdsMediaInfo.A0J;
                arrayList.add(i2, new InboxAdsMediaInfo(adCallToAction, inboxAdsImage, inboxAdsMediaInfo.A06, immutableList, immutableList2, str, str2, str3, str4, str5, str6, inboxAdsMediaInfo.A0F, inboxAdsMediaInfo.A0G, inboxAdsMediaInfo.A0H, new HashSet(inboxAdsMediaInfo.A0I), d, i, inboxAdsMediaInfo.A02, j, z));
                i2++;
            } else {
                InboxAdsData inboxAdsData = this.A00;
                if (inboxAdsData != null) {
                    Uri uri = inboxAdsData.A00;
                    Uri uri2 = inboxAdsData.A01;
                    Uri uri3 = inboxAdsData.A02;
                    String str7 = inboxAdsData.A0E;
                    Uri uri4 = inboxAdsData.A03;
                    Uri uri5 = inboxAdsData.A04;
                    ImmutableList immutableList3 = inboxAdsData.A08;
                    String str8 = inboxAdsData.A0F;
                    String str9 = inboxAdsData.A0G;
                    Boolean bool = inboxAdsData.A0A;
                    Boolean bool2 = inboxAdsData.A0B;
                    Boolean bool3 = inboxAdsData.A0C;
                    User user = inboxAdsData.A06;
                    String str10 = inboxAdsData.A0H;
                    ImmutableList immutableList4 = inboxAdsData.A09;
                    Boolean bool4 = inboxAdsData.A0D;
                    InboxAdsImage inboxAdsImage2 = inboxAdsData.A05;
                    String str11 = inboxAdsData.A0I;
                    String str12 = inboxAdsData.A0J;
                    HashSet hashSet = new HashSet(inboxAdsData.A0K);
                    ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) arrayList);
                    if (immutableListCopyOf != null) {
                        if (!hashSet.contains("adMediaInfos")) {
                            HashSet hashSet2 = new HashSet(hashSet);
                            hashSet = hashSet2;
                            hashSet2.add("adMediaInfos");
                        }
                        this.A00 = new InboxAdsData(uri, uri2, uri3, uri4, uri5, inboxAdsImage2, user, immutableListCopyOf, immutableList3, immutableList4, bool, bool2, bool3, bool4, str7, str8, str9, str10, str11, str12, hashSet);
                        return;
                    }
                    C2N6.A07(immutableListCopyOf, "adMediaInfos");
                } else {
                    C2N6.A06(inboxAdsData);
                }
            }
        }
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC877646s
    public boolean Baq(InterfaceC877646s interfaceC877646s) {
        if (interfaceC877646s.getClass() != InboxAdsItem.class) {
            return false;
        }
        return Objects.equal(this.A00.A0E, ((InboxAdsItem) interfaceC877646s).A00.A0E);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // p000X.C48U, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.A00, i);
    }
}
