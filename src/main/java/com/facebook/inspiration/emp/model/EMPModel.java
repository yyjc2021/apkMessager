package com.facebook.inspiration.emp.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.inspiration.model.InspirationEffect;
import com.facebook.inspiration.model.fonts.InspirationFont;
import com.facebook.photos.creativeediting.model.MusicTrackParams;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44815L6u;
import p000X.AbstractC50866Og1;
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
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54144QqG;
import p000X.ECK;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class EMPModel implements Parcelable {
    public static volatile EMPOverlayModel A06;
    public static final Parcelable.Creator CREATOR = C54144QqG.A02(45);
    public EMPMediaModel A00;
    public EMPOverlayModel A01;
    public InspirationEffect A02;
    public MusicTrackParams A03;
    public ImmutableList A04;
    public Set A05;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001c A[Catch: Exception -> 0x009a, TryCatch #0 {Exception -> 0x009a, blocks: (B:3:0x0009, B:5:0x0011, B:6:0x0019, B:7:0x001c, B:11:0x0028, B:13:0x0030, B:14:0x0037, B:16:0x003f, B:17:0x0048, B:19:0x0050, B:20:0x005f, B:22:0x0067, B:23:0x0070, B:25:0x0078, B:8:0x001f), top: B:31:0x0009 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            InspirationEffect inspirationEffect = null;
            ImmutableList immutableListA01 = null;
            EMPMediaModel eMPMediaModel = null;
            MusicTrackParams musicTrackParams = null;
            EMPOverlayModel eMPOverlayModel = null;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1682108282:
                                if (!strA0q.equals("inspiration_effect")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    inspirationEffect = (InspirationEffect) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationEffect.class);
                                    break;
                                }
                            case -175346:
                                if (strA0q.equals("media_model")) {
                                    eMPMediaModel = (EMPMediaModel) AbstractC39481nm.A03(abstractC78133k5, c4mv, EMPMediaModel.class);
                                    break;
                                }
                                break;
                            case 267658874:
                                if (strA0q.equals("overlay_model")) {
                                    eMPOverlayModel = (EMPOverlayModel) AbstractC39481nm.A03(abstractC78133k5, c4mv, EMPOverlayModel.class);
                                    hashSetA0x = AbstractC44815L6u.A0p(eMPOverlayModel, "overlayModel", hashSetA0x);
                                    break;
                                }
                                break;
                            case 478374612:
                                if (strA0q.equals("music_track_params")) {
                                    musicTrackParams = (MusicTrackParams) AbstractC39481nm.A03(abstractC78133k5, c4mv, MusicTrackParams.class);
                                    break;
                                }
                                break;
                            case 1919221625:
                                if (strA0q.equals("inspiration_font_list")) {
                                    immutableListA01 = AbstractC39481nm.A01(abstractC78133k5, c4mv, InspirationFont.class);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, EMPModel.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            EMPModel eMPModel = new EMPModel();
            eMPModel.A02 = inspirationEffect;
            eMPModel.A04 = immutableListA01;
            eMPModel.A00 = eMPMediaModel;
            eMPModel.A03 = musicTrackParams;
            eMPModel.A01 = eMPOverlayModel;
            eMPModel.A05 = Collections.unmodifiableSet(hashSetA0x);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return eMPModel;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            EMPModel eMPModel = (EMPModel) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, eMPModel.A02, "inspiration_effect");
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "inspiration_font_list", eMPModel.A04);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, eMPModel.A00, "media_model");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, eMPModel.A03, "music_track_params");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, eMPModel.A00(), "overlay_model");
            c4mk.A0j();
        }
    }

    public EMPOverlayModel A00() {
        if (this.A05.contains("overlayModel")) {
            return this.A01;
        }
        if (A06 == null) {
            synchronized (this) {
                if (A06 == null) {
                    ImmutableList immutableListM410of = ImmutableList.m410of();
                    EMPOverlayModel eMPOverlayModel = new EMPOverlayModel();
                    C2N6.A07(immutableListM410of, "overlays");
                    eMPOverlayModel.A00 = immutableListM410of;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    A06 = eMPOverlayModel;
                }
            }
        }
        return A06;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof EMPModel) {
                EMPModel eMPModel = (EMPModel) obj;
                if (!C24750yX.areEqual(this.A02, eMPModel.A02) || !C24750yX.areEqual(this.A04, eMPModel.A04) || !C24750yX.areEqual(this.A00, eMPModel.A00) || !C24750yX.areEqual(this.A03, eMPModel.A03) || !C24750yX.areEqual(A00(), eMPModel.A00())) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(A00(), C2N6.A04(this.A03, C2N6.A04(this.A00, C2N6.A04(this.A04, C2N6.A03(this.A02)))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        InspirationEffect inspirationEffect = this.A02;
        if (inspirationEffect == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            inspirationEffect.writeToParcel(parcel, i);
        }
        ImmutableList immutableList = this.A04;
        if (immutableList == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA16 = ECK.A16(parcel, immutableList);
            while (c4ggA16.hasNext()) {
                ((InspirationFont) c4ggA16.next()).writeToParcel(parcel, i);
            }
        }
        C18P.A0w(parcel, this.A00, i);
        AbstractC50866Og1.A10(parcel, this.A03, i);
        C18P.A0w(parcel, this.A01, i);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A05);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
