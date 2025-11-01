package com.facebook.inspiration.emp.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.composer.media.ComposerMedia;
import com.facebook.ipc.media.data.MediaData;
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
import p000X.AbstractC44810L6p;
import p000X.AbstractC44815L6u;
import p000X.AbstractC50866Og1;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93754aD;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54144QqG;
import p000X.EnumC39391nP;
import p000X.PhT;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class EMPMediaModel implements Parcelable {
    public static volatile PhT A06;
    public static final Parcelable.Creator CREATOR = C54144QqG.A02(44);
    public ComposerMedia A00;
    public PhT A01;
    public MediaData A02;
    public Boolean A03;
    public String A04;
    public Set A05;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:42:0x001c A[Catch: Exception -> 0x0093, TryCatch #0 {Exception -> 0x0093, blocks: (B:38:0x0009, B:40:0x0011, B:41:0x0019, B:42:0x001c, B:46:0x0028, B:48:0x0030, B:49:0x0039, B:51:0x0041, B:52:0x004c, B:54:0x0054, B:55:0x0059, B:57:0x0062, B:58:0x0067, B:60:0x006f, B:43:0x001f), top: B:66:0x0009 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            ComposerMedia composerMedia = null;
            Boolean boolA0h = null;
            MediaData mediaDataA0U = null;
            PhT phTA0O = null;
            String strA04 = null;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -410698747:
                                if (!strA0q.equals("composer_media")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    composerMedia = (ComposerMedia) AbstractC39481nm.A03(abstractC78133k5, c4mv, ComposerMedia.class);
                                    break;
                                }
                            case 166857942:
                                if (strA0q.equals("media_source")) {
                                    phTA0O = AbstractC50866Og1.A0O(abstractC78133k5, c4mv);
                                    hashSetA0x = AbstractC44815L6u.A0p(phTA0O, "mediaSource", hashSetA0x);
                                    break;
                                }
                                break;
                            case 317639598:
                                if (strA0q.equals("enable_inline_sound_toggle")) {
                                    boolA0h = AbstractC50866Og1.A0h(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 562553557:
                                if (strA0q.equals("video_thumbnail_uri")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1939375909:
                                if (strA0q.equals("media_data")) {
                                    mediaDataA0U = AbstractC50866Og1.A0U(abstractC78133k5, c4mv);
                                    hashSetA0x = AbstractC44815L6u.A0p(mediaDataA0U, "mediaData", hashSetA0x);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, EMPMediaModel.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            EMPMediaModel eMPMediaModel = new EMPMediaModel();
            eMPMediaModel.A00 = composerMedia;
            eMPMediaModel.A03 = boolA0h;
            eMPMediaModel.A02 = mediaDataA0U;
            eMPMediaModel.A01 = phTA0O;
            eMPMediaModel.A04 = strA04;
            eMPMediaModel.A05 = Collections.unmodifiableSet(hashSetA0x);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return eMPMediaModel;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            EMPMediaModel eMPMediaModel = (EMPMediaModel) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, eMPMediaModel.A00, "composer_media");
            AbstractC39481nm.A09(c4mk, eMPMediaModel.A03, "enable_inline_sound_toggle");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, eMPMediaModel.A01(), "media_data");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, eMPMediaModel.A00(), "media_source");
            AbstractC39481nm.A0E(c4mk, "video_thumbnail_uri", eMPMediaModel.A04);
            c4mk.A0j();
        }
    }

    public PhT A00() {
        if (this.A05.contains("mediaSource")) {
            return this.A01;
        }
        if (A06 == null) {
            synchronized (this) {
                if (A06 == null) {
                    A06 = PhT.A0a;
                }
            }
        }
        return A06;
    }

    public MediaData A01() {
        if (this.A05.contains("mediaData")) {
            return this.A02;
        }
        synchronized (this) {
            throw AnonymousClass001.A0R("Media data should not be null");
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof EMPMediaModel) {
                EMPMediaModel eMPMediaModel = (EMPMediaModel) obj;
                if (!C24750yX.areEqual(this.A00, eMPMediaModel.A00) || !C24750yX.areEqual(this.A03, eMPMediaModel.A03) || !C24750yX.areEqual(A01(), eMPMediaModel.A01()) || A00() != eMPMediaModel.A00() || !C24750yX.areEqual(this.A04, eMPMediaModel.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A04, (C2N6.A04(A01(), C2N6.A04(this.A03, C2N6.A03(this.A00))) * 31) + AbstractC165647oU.A08(A00()));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        ComposerMedia composerMedia = this.A00;
        if (composerMedia == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            composerMedia.writeToParcel(parcel, i);
        }
        AbstractC93764aE.A0o(parcel, this.A03);
        AbstractC50866Og1.A0z(parcel, this.A02, i);
        C18P.A0x(parcel, this.A01);
        C18P.A10(parcel, this.A04);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A05);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
