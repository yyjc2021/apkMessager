package com.facebook.inspiration.model.movableoverlay;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.photos.creativeediting.model.rect.PersistableRect;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC165637oT;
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
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54145QqH;
import p000X.ECF;
import p000X.ECH;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InspirationDoodleParams implements Parcelable {
    public static volatile PersistableRect A05;
    public static final Parcelable.Creator CREATOR = C54145QqH.A04(28);
    public PersistableRect A00;
    public String A01;
    public String A02;
    public String A03;
    public Set A04;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:29:0x006f A[Catch: Exception -> 0x0079, TRY_LEAVE, TryCatch #0 {Exception -> 0x0079, blocks: (B:3:0x0009, B:5:0x0011, B:23:0x005a, B:25:0x0062, B:29:0x006f, B:14:0x002d, B:16:0x0035, B:17:0x0040, B:19:0x0048, B:20:0x004d, B:22:0x0055, B:26:0x0066), top: B:35:0x0009 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            String strA042 = null;
            PersistableRect persistableRectA0X = null;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            String strA0z = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        int iHashCode = strA0q.hashCode();
                        if (iHashCode != 3355) {
                            if (iHashCode != 18341001) {
                                if (iHashCode != 1939796319) {
                                    if (iHashCode == 1957248286 && strA0q.equals("canvas_doodle_overlay_uri")) {
                                        strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    } else {
                                        abstractC78133k5.A2B();
                                    }
                                } else if (strA0q.equals("media_rect")) {
                                    persistableRectA0X = AbstractC50866Og1.A0X(abstractC78133k5, c4mv);
                                    hashSetA0x = AbstractC44815L6u.A0p(persistableRectA0X, "mediaRect", hashSetA0x);
                                }
                            } else if (strA0q.equals("canvas_doodle_strokes_uri")) {
                                strA042 = AbstractC39481nm.A04(abstractC78133k5);
                            }
                        } else if (strA0q.equals("id")) {
                            strA0z = ECH.A0z(abstractC78133k5, "id");
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationDoodleParams.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InspirationDoodleParams(persistableRectA0X, strA04, strA042, strA0z, hashSetA0x);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationDoodleParams inspirationDoodleParams = (InspirationDoodleParams) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "canvas_doodle_overlay_uri", inspirationDoodleParams.A01);
            AbstractC39481nm.A0E(c4mk, "canvas_doodle_strokes_uri", inspirationDoodleParams.A02);
            AbstractC39481nm.A0E(c4mk, "id", inspirationDoodleParams.A03);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationDoodleParams.A00(), "media_rect");
            c4mk.A0j();
        }
    }

    public InspirationDoodleParams(PersistableRect persistableRect, String str, String str2, String str3, Set set) {
        this.A01 = str;
        this.A02 = str2;
        ECF.A1W(str3);
        this.A03 = str3;
        this.A00 = persistableRect;
        this.A04 = Collections.unmodifiableSet(set);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public PersistableRect A00() {
        if (this.A04.contains("mediaRect")) {
            return this.A00;
        }
        if (A05 == null) {
            synchronized (this) {
                if (A05 == null) {
                    A05 = AbstractC50866Og1.A0W();
                }
            }
        }
        return A05;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationDoodleParams) {
                InspirationDoodleParams inspirationDoodleParams = (InspirationDoodleParams) obj;
                if (!C24750yX.areEqual(this.A01, inspirationDoodleParams.A01) || !C24750yX.areEqual(this.A02, inspirationDoodleParams.A02) || !C24750yX.areEqual(this.A03, inspirationDoodleParams.A03) || !C24750yX.areEqual(A00(), inspirationDoodleParams.A00())) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(A00(), C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A03(this.A01))));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("InspirationDoodleParams{canvasDoodleOverlayUri=");
        sbA0k.append(this.A01);
        sbA0k.append(", canvasDoodleStrokesUri=");
        sbA0k.append(this.A02);
        sbA0k.append(", id=");
        sbA0k.append(this.A03);
        sbA0k.append(", mediaRect=");
        return AbstractC165637oT.A0v(A00(), sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A01);
        C18P.A10(parcel, this.A02);
        parcel.writeString(this.A03);
        AbstractC50866Og1.A12(parcel, this.A00, i);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A04);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
