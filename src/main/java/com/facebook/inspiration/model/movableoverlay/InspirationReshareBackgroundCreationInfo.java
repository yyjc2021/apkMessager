package com.facebook.inspiration.model.movableoverlay;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC165647oU;
import p000X.AbstractC36440HSv;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44815L6u;
import p000X.AbstractC50865Og0;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93724aA;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18M;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54145QqH;
import p000X.ECK;
import p000X.EnumC39391nP;
import p000X.PeQ;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InspirationReshareBackgroundCreationInfo implements Parcelable {
    public static volatile PeQ A06;
    public static volatile ImmutableList A07;
    public static final Parcelable.Creator CREATOR = C54145QqH.A04(67);
    public float A00;
    public int A01;
    public PeQ A02;
    public ImmutableList A03;
    public String A04;
    public Set A05;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:42:0x001d A[Catch: Exception -> 0x0088, TryCatch #0 {Exception -> 0x0088, blocks: (B:38:0x000a, B:40:0x0012, B:41:0x001a, B:42:0x001d, B:46:0x0029, B:48:0x0031, B:49:0x0036, B:51:0x003e, B:52:0x0043, B:54:0x004b, B:55:0x005a, B:57:0x0062, B:58:0x0067, B:60:0x0073, B:43:0x0020), top: B:66:0x000a }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            PeQ peQ = null;
            ImmutableList immutableListA0X = null;
            String strA04 = null;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            float fA1e = -1.0f;
            int iA1y = -1;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1024402354:
                                if (!strA0q.equals(AbstractC93724aA.A00(126))) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    immutableListA0X = AbstractC50865Og0.A0X(abstractC78133k5, c4mv);
                                    hashSetA0x = AbstractC44815L6u.A0p(immutableListA0X, C18M.A00(328), hashSetA0x);
                                    break;
                                }
                            case -168253769:
                                if (strA0q.equals("background_image_uri")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 180647346:
                                if (strA0q.equals("background_creation_mode")) {
                                    peQ = (PeQ) AbstractC39481nm.A03(abstractC78133k5, c4mv, PeQ.class);
                                    hashSetA0x = AbstractC44815L6u.A0p(peQ, "backgroundCreationMode", hashSetA0x);
                                    break;
                                }
                                break;
                            case 414906604:
                                if (strA0q.equals("sticker_image_index")) {
                                    iA1y = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 1170092479:
                                if (strA0q.equals("background_photo_alignment_y")) {
                                    fA1e = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationReshareBackgroundCreationInfo.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InspirationReshareBackgroundCreationInfo(peQ, immutableListA0X, strA04, hashSetA0x, fA1e, iA1y);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationReshareBackgroundCreationInfo inspirationReshareBackgroundCreationInfo = (InspirationReshareBackgroundCreationInfo) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationReshareBackgroundCreationInfo.A00(), "background_creation_mode");
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, AbstractC93724aA.A00(126), inspirationReshareBackgroundCreationInfo.A01());
            AbstractC39481nm.A0E(c4mk, "background_image_uri", inspirationReshareBackgroundCreationInfo.A04);
            float f = inspirationReshareBackgroundCreationInfo.A00;
            c4mk.A16("background_photo_alignment_y");
            c4mk.A0p(f);
            ECK.A1W(c4mk, "sticker_image_index", inspirationReshareBackgroundCreationInfo.A01);
        }
    }

    public InspirationReshareBackgroundCreationInfo(PeQ peQ, ImmutableList immutableList, String str, Set set, float f, int i) {
        this.A02 = peQ;
        this.A03 = immutableList;
        this.A04 = str;
        this.A00 = f;
        this.A01 = i;
        this.A05 = Collections.unmodifiableSet(set);
        PeQ peQA00 = A00();
        C24750yX.A0C(peQA00);
        if (peQA00 == PeQ.A05 && this.A01 == -1) {
            throw AnonymousClass001.A0P("Image index needed for that background mode.");
        }
        if (peQA00 == PeQ.A03) {
            if (this.A00 == -1.0f) {
                throw AnonymousClass001.A0P("Alignment percentage needed for photo rendering");
            }
            if (this.A04 == null) {
                throw AnonymousClass001.A0P("Background image URI needed.");
            }
        }
        if (A01().size() < 2) {
            throw AnonymousClass001.A0P("2+ Colors are needed for the background gradient, even if identical.");
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public PeQ A00() {
        if (this.A05.contains("backgroundCreationMode")) {
            return this.A02;
        }
        if (A06 == null) {
            synchronized (this) {
                if (A06 == null) {
                    A06 = PeQ.A04;
                }
            }
        }
        return A06;
    }

    public ImmutableList A01() {
        if (this.A05.contains(C18M.A00(328))) {
            return this.A03;
        }
        if (A07 == null) {
            synchronized (this) {
                if (A07 == null) {
                    ImmutableList immutableListM412of = ImmutableList.m412of((Object) "#FFA8BBC3", (Object) "#FFA8BBC3");
                    C24750yX.A0C(immutableListM412of);
                    A07 = immutableListM412of;
                }
            }
        }
        return A07;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationReshareBackgroundCreationInfo) {
                InspirationReshareBackgroundCreationInfo inspirationReshareBackgroundCreationInfo = (InspirationReshareBackgroundCreationInfo) obj;
                if (A00() != inspirationReshareBackgroundCreationInfo.A00() || !C24750yX.areEqual(A01(), inspirationReshareBackgroundCreationInfo.A01()) || !C24750yX.areEqual(this.A04, inspirationReshareBackgroundCreationInfo.A04) || this.A00 != inspirationReshareBackgroundCreationInfo.A00 || this.A01 != inspirationReshareBackgroundCreationInfo.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (AbstractC36440HSv.A05(C2N6.A04(this.A04, C2N6.A04(A01(), AbstractC165647oU.A08(A00()) + 31)), this.A00) * 31) + this.A01;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A0x(parcel, this.A02);
        ImmutableList immutableList = this.A03;
        if (immutableList == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA16 = ECK.A16(parcel, immutableList);
            while (c4ggA16.hasNext()) {
                C18O.A0z(parcel, c4ggA16);
            }
        }
        C18P.A10(parcel, this.A04);
        parcel.writeFloat(this.A00);
        parcel.writeInt(this.A01);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A05);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
