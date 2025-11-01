package com.facebook.ipc.composer.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ipc.media.data.MediaData;
import com.facebook.timeline.majorlifeevent.creation.media.model.DefaultContent;
import com.facebook.timeline.majorlifeevent.creation.model.ComposerDateInfo;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC165647oU;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC50865Og0;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.ECK;
import p000X.EnumC39391nP;
import p000X.EnumC56821SXj;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes11.dex */
public final class ComposerMajorLifeEventData implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC50865Og0.A0U(77);
    public EnumC56821SXj A00;
    public LifeEventAttachmentData A01;
    public DefaultContent A02;
    public ComposerDateInfo A03;
    public ImmutableList A04;
    public ImmutableList A05;
    public ImmutableList A06;
    public ImmutableList A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x002b A[Catch: Exception -> 0x0148, TryCatch #0 {Exception -> 0x0148, blocks: (B:3:0x0014, B:5:0x001e, B:6:0x0028, B:7:0x002b, B:11:0x0038, B:13:0x0040, B:14:0x0049, B:16:0x0051, B:17:0x0056, B:19:0x005e, B:20:0x0065, B:22:0x006d, B:23:0x0076, B:25:0x007e, B:26:0x0087, B:28:0x008f, B:29:0x0096, B:31:0x009e, B:32:0x00a3, B:34:0x00ab, B:35:0x00b6, B:37:0x00be, B:38:0x00c4, B:40:0x00cc, B:41:0x00d6, B:43:0x00de, B:44:0x00e4, B:46:0x00ec, B:47:0x00f2, B:49:0x00fa, B:50:0x0107, B:52:0x010f, B:8:0x002e), top: B:58:0x0014 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            ComposerDateInfo composerDateInfo = null;
            ImmutableList immutableListA01 = null;
            String strA042 = null;
            DefaultContent defaultContent = null;
            String strA043 = null;
            String strA044 = null;
            LifeEventAttachmentData lifeEventAttachmentData = null;
            EnumC56821SXj enumC56821SXj = null;
            String strA045 = null;
            ImmutableList immutableListA012 = null;
            ImmutableList immutableListA0X = null;
            String strA046 = "";
            ImmutableList immutableListM410of = ImmutableList.m410of();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -1571841774:
                                if (!strA1q.equals("entity_photo_default_content")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    defaultContent = (DefaultContent) AbstractC39481nm.A03(abstractC78133k5, c4mv, DefaultContent.class);
                                    break;
                                }
                            case -737588055:
                                if (strA1q.equals("icon_url")) {
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -669569192:
                                if (strA1q.equals("default_contents")) {
                                    immutableListA01 = AbstractC39481nm.A01(abstractC78133k5, c4mv, DefaultContent.class);
                                    break;
                                }
                                break;
                            case -249181537:
                                if (strA1q.equals("date_info")) {
                                    composerDateInfo = (ComposerDateInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, ComposerDateInfo.class);
                                    break;
                                }
                                break;
                            case 187990731:
                                if (strA1q.equals("life_event_attachment")) {
                                    lifeEventAttachmentData = (LifeEventAttachmentData) AbstractC39481nm.A03(abstractC78133k5, c4mv, LifeEventAttachmentData.class);
                                    break;
                                }
                                break;
                            case 292617899:
                                if (strA1q.equals("remote_media")) {
                                    immutableListA012 = AbstractC39481nm.A01(abstractC78133k5, c4mv, MediaData.class);
                                    break;
                                }
                                break;
                            case 295488761:
                                if (strA1q.equals("remote_photo")) {
                                    immutableListA0X = AbstractC50865Og0.A0X(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 338683180:
                                if (strA1q.equals("category_name")) {
                                    strA046 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA046, "categoryName");
                                    break;
                                }
                                break;
                            case 1281508711:
                                if (strA1q.equals("entity_name")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1358520170:
                                if (strA1q.equals("mle_entry_point")) {
                                    enumC56821SXj = (EnumC56821SXj) AbstractC39481nm.A03(abstractC78133k5, c4mv, EnumC56821SXj.class);
                                    break;
                                }
                                break;
                            case 1422641524:
                                if (strA1q.equals("fallback_icon_name")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1677032389:
                                if (strA1q.equals("animated_icon_url")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1939621913:
                                if (strA1q.equals("media_list")) {
                                    immutableListM410of = AbstractC39481nm.A01(abstractC78133k5, c4mv, MediaData.class);
                                    C2N6.A07(immutableListM410of, "mediaList");
                                    break;
                                }
                                break;
                            case 2008550045:
                                if (strA1q.equals("mle_session_id")) {
                                    strA045 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ComposerMajorLifeEventData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            ComposerMajorLifeEventData composerMajorLifeEventData = new ComposerMajorLifeEventData();
            composerMajorLifeEventData.A08 = strA04;
            C2N6.A07(strA046, "categoryName");
            composerMajorLifeEventData.A09 = strA046;
            composerMajorLifeEventData.A03 = composerDateInfo;
            composerMajorLifeEventData.A04 = immutableListA01;
            composerMajorLifeEventData.A0A = strA042;
            composerMajorLifeEventData.A02 = defaultContent;
            composerMajorLifeEventData.A0B = strA043;
            composerMajorLifeEventData.A0C = strA044;
            composerMajorLifeEventData.A01 = lifeEventAttachmentData;
            C2N6.A07(immutableListM410of, "mediaList");
            composerMajorLifeEventData.A05 = immutableListM410of;
            composerMajorLifeEventData.A00 = enumC56821SXj;
            composerMajorLifeEventData.A0D = strA045;
            composerMajorLifeEventData.A06 = immutableListA012;
            composerMajorLifeEventData.A07 = immutableListA0X;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return composerMajorLifeEventData;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ComposerMajorLifeEventData composerMajorLifeEventData = (ComposerMajorLifeEventData) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "animated_icon_url", composerMajorLifeEventData.A08);
            AbstractC39481nm.A0E(c4mk, "category_name", composerMajorLifeEventData.A09);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerMajorLifeEventData.A03, "date_info");
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "default_contents", composerMajorLifeEventData.A04);
            AbstractC39481nm.A0E(c4mk, "entity_name", composerMajorLifeEventData.A0A);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerMajorLifeEventData.A02, "entity_photo_default_content");
            AbstractC39481nm.A0E(c4mk, "fallback_icon_name", composerMajorLifeEventData.A0B);
            AbstractC39481nm.A0E(c4mk, "icon_url", composerMajorLifeEventData.A0C);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerMajorLifeEventData.A01, "life_event_attachment");
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "media_list", composerMajorLifeEventData.A05);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerMajorLifeEventData.A00, "mle_entry_point");
            AbstractC39481nm.A0E(c4mk, "mle_session_id", composerMajorLifeEventData.A0D);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "remote_media", composerMajorLifeEventData.A06);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "remote_photo", composerMajorLifeEventData.A07);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ComposerMajorLifeEventData) {
                ComposerMajorLifeEventData composerMajorLifeEventData = (ComposerMajorLifeEventData) obj;
                if (!C24750yX.areEqual(this.A08, composerMajorLifeEventData.A08) || !C24750yX.areEqual(this.A09, composerMajorLifeEventData.A09) || !C24750yX.areEqual(this.A03, composerMajorLifeEventData.A03) || !C24750yX.areEqual(this.A04, composerMajorLifeEventData.A04) || !C24750yX.areEqual(this.A0A, composerMajorLifeEventData.A0A) || !C24750yX.areEqual(this.A02, composerMajorLifeEventData.A02) || !C24750yX.areEqual(this.A0B, composerMajorLifeEventData.A0B) || !C24750yX.areEqual(this.A0C, composerMajorLifeEventData.A0C) || !C24750yX.areEqual(this.A01, composerMajorLifeEventData.A01) || !C24750yX.areEqual(this.A05, composerMajorLifeEventData.A05) || this.A00 != composerMajorLifeEventData.A00 || !C24750yX.areEqual(this.A0D, composerMajorLifeEventData.A0D) || !C24750yX.areEqual(this.A06, composerMajorLifeEventData.A06) || !C24750yX.areEqual(this.A07, composerMajorLifeEventData.A07)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A07, C2N6.A04(this.A06, C2N6.A04(this.A0D, (C2N6.A04(this.A05, C2N6.A04(this.A01, C2N6.A04(this.A0C, C2N6.A04(this.A0B, C2N6.A04(this.A02, C2N6.A04(this.A0A, C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A09, C2N6.A03(this.A08)))))))))) * 31) + AbstractC165647oU.A08(this.A00))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A08);
        parcel.writeString(this.A09);
        ComposerDateInfo composerDateInfo = this.A03;
        if (composerDateInfo == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            composerDateInfo.writeToParcel(parcel, i);
        }
        ImmutableList immutableList = this.A04;
        if (immutableList == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA16 = ECK.A16(parcel, immutableList);
            while (c4ggA16.hasNext()) {
                ((DefaultContent) c4ggA16.next()).writeToParcel(parcel, i);
            }
        }
        C18P.A10(parcel, this.A0A);
        DefaultContent defaultContent = this.A02;
        if (defaultContent == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            defaultContent.writeToParcel(parcel, i);
        }
        C18P.A10(parcel, this.A0B);
        C18P.A10(parcel, this.A0C);
        C18P.A0w(parcel, this.A01, i);
        C4GG c4ggA0a = C18P.A0a(parcel, this.A05);
        while (c4ggA0a.hasNext()) {
            ((MediaData) c4ggA0a.next()).writeToParcel(parcel, i);
        }
        C18P.A0x(parcel, this.A00);
        C18P.A10(parcel, this.A0D);
        ImmutableList immutableList2 = this.A06;
        if (immutableList2 == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA162 = ECK.A16(parcel, immutableList2);
            while (c4ggA162.hasNext()) {
                ((MediaData) c4ggA162.next()).writeToParcel(parcel, i);
            }
        }
        ImmutableList immutableList3 = this.A07;
        if (immutableList3 == null) {
            parcel.writeInt(0);
            return;
        }
        C4GG c4ggA163 = ECK.A16(parcel, immutableList3);
        while (c4ggA163.hasNext()) {
            C18O.A0z(parcel, c4ggA163);
        }
    }
}
