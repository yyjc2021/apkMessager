package com.facebook.composer.stories.camerarollinspiration.tryit.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC165647oU;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC50866Og1;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.EnumC39391nP;
import p000X.EnumC52249Pib;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class TryItSurfaceContext implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC44810L6p.A0S(33);
    public EnumC52249Pib A00;
    public Integer A01;
    public Integer A02;
    public String A03;
    public String A04;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0018 A[Catch: Exception -> 0x0081, TryCatch #0 {Exception -> 0x0081, blocks: (B:3:0x0005, B:5:0x000d, B:6:0x0015, B:7:0x0018, B:11:0x0024, B:13:0x002d, B:14:0x0032, B:16:0x003b, B:17:0x0040, B:19:0x0049, B:20:0x004e, B:22:0x0057, B:23:0x005c, B:25:0x0065, B:8:0x001b), top: B:31:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            Integer numA0l = null;
            EnumC52249Pib enumC52249Pib = null;
            String strA04 = null;
            Integer numA0l2 = null;
            String strA042 = null;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1840656357:
                                if (!strA0q.equals("try_it_tile_type")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                            case -1236270063:
                                if (strA0q.equals("try_it_tile_index")) {
                                    numA0l2 = AbstractC50866Og1.A0l(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 572748008:
                                if (strA0q.equals("try_it_section_index")) {
                                    numA0l = AbstractC50866Og1.A0l(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 1041842036:
                                if (strA0q.equals("try_it_session_id")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1819929700:
                                if (strA0q.equals("try_it_section_type")) {
                                    enumC52249Pib = (EnumC52249Pib) AbstractC39481nm.A03(abstractC78133k5, c4mv, EnumC52249Pib.class);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, TryItSurfaceContext.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            TryItSurfaceContext tryItSurfaceContext = new TryItSurfaceContext();
            tryItSurfaceContext.A01 = numA0l;
            tryItSurfaceContext.A00 = enumC52249Pib;
            tryItSurfaceContext.A03 = strA04;
            tryItSurfaceContext.A02 = numA0l2;
            tryItSurfaceContext.A04 = strA042;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return tryItSurfaceContext;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            TryItSurfaceContext tryItSurfaceContext = (TryItSurfaceContext) obj;
            c4mk.A0m();
            AbstractC39481nm.A0C(c4mk, tryItSurfaceContext.A01, "try_it_section_index");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, tryItSurfaceContext.A00, "try_it_section_type");
            AbstractC39481nm.A0E(c4mk, "try_it_session_id", tryItSurfaceContext.A03);
            AbstractC39481nm.A0C(c4mk, tryItSurfaceContext.A02, "try_it_tile_index");
            AbstractC39481nm.A0E(c4mk, "try_it_tile_type", tryItSurfaceContext.A04);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof TryItSurfaceContext) {
                TryItSurfaceContext tryItSurfaceContext = (TryItSurfaceContext) obj;
                if (!C24750yX.areEqual(this.A01, tryItSurfaceContext.A01) || this.A00 != tryItSurfaceContext.A00 || !C24750yX.areEqual(this.A03, tryItSurfaceContext.A03) || !C24750yX.areEqual(this.A02, tryItSurfaceContext.A02) || !C24750yX.areEqual(this.A04, tryItSurfaceContext.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A04, C2N6.A04(this.A02, C2N6.A04(this.A03, (C2N6.A03(this.A01) * 31) + AbstractC165647oU.A08(this.A00))));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("TryItSurfaceContext{tryItSectionIndex=");
        sbA0k.append(this.A01);
        sbA0k.append(", tryItSectionType=");
        sbA0k.append(this.A00);
        sbA0k.append(", tryItSessionId=");
        sbA0k.append(this.A03);
        sbA0k.append(", tryItTileIndex=");
        sbA0k.append(this.A02);
        sbA0k.append(", tryItTileType=");
        return AbstractC165647oU.A0b(this.A04, sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A0y(parcel, this.A01);
        C18P.A0x(parcel, this.A00);
        C18P.A10(parcel, this.A03);
        C18P.A0y(parcel, this.A02);
        String str = this.A04;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
