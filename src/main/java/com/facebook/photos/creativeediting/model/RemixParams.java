package com.facebook.photos.creativeediting.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ipc.media.data.MediaData;
import com.facebook.photos.creativeediting.model.rect.PersistableRect;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC165647oU;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44815L6u;
import p000X.AbstractC50862Ofx;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C44888LAh;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.EnumC39391nP;
import p000X.Pg8;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes9.dex */
public final class RemixParams implements Parcelable {
    public static volatile Pg8 A0B;
    public static final Parcelable.Creator CREATOR = C44888LAh.A00(68);
    public int A00;
    public Pg8 A01;
    public MediaData A02;
    public PersistableRect A03;
    public PersistableRect A04;
    public PersistableRect A05;
    public PersistableRect A06;
    public String A07;
    public String A08;
    public String A09;
    public Set A0A;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:57:0x0022 A[Catch: Exception -> 0x00e6, TryCatch #0 {Exception -> 0x00e6, blocks: (B:53:0x000f, B:55:0x0017, B:56:0x001f, B:57:0x0022, B:61:0x002f, B:63:0x0037, B:64:0x0040, B:66:0x0048, B:67:0x0051, B:69:0x0059, B:70:0x0062, B:72:0x006a, B:73:0x0073, B:75:0x007f, B:76:0x0092, B:78:0x009a, B:79:0x00a4, B:81:0x00ac, B:82:0x00b2, B:84:0x00ba, B:85:0x00c4, B:87:0x00cc, B:88:0x00d2, B:90:0x00da, B:58:0x0025), top: B:96:0x000f }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            int iA1y = 0;
            String strA042 = null;
            PersistableRect persistableRect = null;
            MediaData mediaData = null;
            PersistableRect persistableRect2 = null;
            PersistableRect persistableRect3 = null;
            PersistableRect persistableRect4 = null;
            Pg8 pg8 = null;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            String strA043 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -1842259870:
                                if (!strA1q.equals("original_video_src_bounds")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    persistableRect2 = (PersistableRect) AbstractC39481nm.A03(abstractC78133k5, c4mv, PersistableRect.class);
                                    break;
                                }
                            case -1486541248:
                                if (strA1q.equals("original_video_dest_bounds")) {
                                    persistableRect = (PersistableRect) AbstractC39481nm.A03(abstractC78133k5, c4mv, PersistableRect.class);
                                    break;
                                }
                                break;
                            case -952085993:
                                if (strA1q.equals("original_video_media_data")) {
                                    mediaData = (MediaData) AbstractC39481nm.A03(abstractC78133k5, c4mv, MediaData.class);
                                    break;
                                }
                                break;
                            case -839978145:
                                if (strA1q.equals("recorded_video_dest_bounds")) {
                                    persistableRect3 = (PersistableRect) AbstractC39481nm.A03(abstractC78133k5, c4mv, PersistableRect.class);
                                    break;
                                }
                                break;
                            case -464988219:
                                if (strA1q.equals(AbstractC50862Ofx.A00(119))) {
                                    pg8 = (Pg8) AbstractC39481nm.A03(abstractC78133k5, c4mv, Pg8.class);
                                    hashSetA0x = AbstractC44815L6u.A0p(pg8, AbstractC50862Ofx.A00(118), hashSetA0x);
                                    break;
                                }
                                break;
                            case -254576839:
                                if (strA1q.equals("remix_layout_type")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA043, "remixLayoutType");
                                    break;
                                }
                                break;
                            case 786700730:
                                if (strA1q.equals("initial_audio_source_type")) {
                                    iA1y = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 1088090979:
                                if (strA1q.equals("recorded_video_src_bounds")) {
                                    persistableRect4 = (PersistableRect) AbstractC39481nm.A03(abstractC78133k5, c4mv, PersistableRect.class);
                                    break;
                                }
                                break;
                            case 1224465036:
                                if (strA1q.equals("final_video_thumbnail_uri")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1985487929:
                                if (strA1q.equals("music_video_id")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, RemixParams.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new RemixParams(pg8, mediaData, persistableRect, persistableRect2, persistableRect3, persistableRect4, strA04, strA042, strA043, hashSetA0x, iA1y);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            RemixParams remixParams = (RemixParams) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "final_video_thumbnail_uri", remixParams.A07);
            int i = remixParams.A00;
            c4mk.A16("initial_audio_source_type");
            c4mk.A0q(i);
            AbstractC39481nm.A0E(c4mk, "music_video_id", remixParams.A08);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, remixParams.A03, "original_video_dest_bounds");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, remixParams.A02, "original_video_media_data");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, remixParams.A04, "original_video_src_bounds");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, remixParams.A05, "recorded_video_dest_bounds");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, remixParams.A06, "recorded_video_src_bounds");
            AbstractC39481nm.A0E(c4mk, "remix_layout_type", remixParams.A09);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, remixParams.A00(), AbstractC50862Ofx.A00(119));
            c4mk.A0j();
        }
    }

    public RemixParams(Pg8 pg8, MediaData mediaData, PersistableRect persistableRect, PersistableRect persistableRect2, PersistableRect persistableRect3, PersistableRect persistableRect4, String str, String str2, String str3, Set set, int i) {
        this.A07 = str;
        this.A00 = i;
        this.A08 = str2;
        this.A03 = persistableRect;
        this.A02 = mediaData;
        this.A04 = persistableRect2;
        this.A05 = persistableRect3;
        this.A06 = persistableRect4;
        C2N6.A07(str3, "remixLayoutType");
        this.A09 = str3;
        this.A01 = pg8;
        this.A0A = Collections.unmodifiableSet(set);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public Pg8 A00() {
        if (this.A0A.contains(AbstractC50862Ofx.A00(118))) {
            return this.A01;
        }
        if (A0B == null) {
            synchronized (this) {
                if (A0B == null) {
                    A0B = Pg8.A0B;
                }
            }
        }
        return A0B;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof RemixParams) {
                RemixParams remixParams = (RemixParams) obj;
                if (!C24750yX.areEqual(this.A07, remixParams.A07) || this.A00 != remixParams.A00 || !C24750yX.areEqual(this.A08, remixParams.A08) || !C24750yX.areEqual(this.A03, remixParams.A03) || !C24750yX.areEqual(this.A02, remixParams.A02) || !C24750yX.areEqual(this.A04, remixParams.A04) || !C24750yX.areEqual(this.A05, remixParams.A05) || !C24750yX.areEqual(this.A06, remixParams.A06) || !C24750yX.areEqual(this.A09, remixParams.A09) || A00() != remixParams.A00()) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = C2N6.A04(this.A09, C2N6.A04(this.A06, C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A02, C2N6.A04(this.A03, C2N6.A04(this.A08, (C2N6.A03(this.A07) * 31) + this.A00)))))));
        return (iA04 * 31) + AbstractC165647oU.A08(A00());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A07);
        parcel.writeInt(this.A00);
        C18P.A10(parcel, this.A08);
        PersistableRect persistableRect = this.A03;
        if (persistableRect == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            persistableRect.writeToParcel(parcel, i);
        }
        MediaData mediaData = this.A02;
        if (mediaData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            mediaData.writeToParcel(parcel, i);
        }
        PersistableRect persistableRect2 = this.A04;
        if (persistableRect2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            persistableRect2.writeToParcel(parcel, i);
        }
        PersistableRect persistableRect3 = this.A05;
        if (persistableRect3 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            persistableRect3.writeToParcel(parcel, i);
        }
        PersistableRect persistableRect4 = this.A06;
        if (persistableRect4 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            persistableRect4.writeToParcel(parcel, i);
        }
        parcel.writeString(this.A09);
        C18P.A0x(parcel, this.A01);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A0A);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
