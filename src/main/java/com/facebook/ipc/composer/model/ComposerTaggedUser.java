package com.facebook.ipc.composer.model;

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
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54143QqF;
import p000X.ECE;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class ComposerTaggedUser implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54143QqF.A00(7);
    public long A00;
    public Boolean A01;
    public String A02;
    public String A03;
    public String A04;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:42:0x0019 A[Catch: Exception -> 0x006a, TryCatch #0 {Exception -> 0x006a, blocks: (B:38:0x0006, B:40:0x000e, B:41:0x0016, B:42:0x0019, B:46:0x0025, B:48:0x002d, B:49:0x0032, B:51:0x0038, B:52:0x003d, B:54:0x0045, B:55:0x004a, B:57:0x0052, B:58:0x0057, B:60:0x005f, B:43:0x001c), top: B:66:0x0006 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            long jA16 = 0;
            String strA04 = null;
            Boolean boolA0h = null;
            String strA042 = null;
            String strA043 = null;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -877823861:
                                if (!strA0q.equals("image_url")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                            case 3355:
                                if (AbstractC44810L6p.A1V(strA0q)) {
                                    jA16 = abstractC78133k5.A16();
                                    break;
                                }
                                break;
                            case 3373707:
                                if (strA0q.equals("name")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1418733243:
                                if (strA0q.equals("is_read_only_tag")) {
                                    boolA0h = AbstractC50866Og1.A0h(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 1565793390:
                                if (strA0q.equals("short_name")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ComposerTaggedUser.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new ComposerTaggedUser(boolA0h, strA04, strA042, strA043, jA16);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ComposerTaggedUser composerTaggedUser = (ComposerTaggedUser) obj;
            c4mk.A0m();
            long j = composerTaggedUser.A00;
            c4mk.A16("id");
            c4mk.A0u(j);
            AbstractC39481nm.A0E(c4mk, "image_url", composerTaggedUser.A02);
            AbstractC39481nm.A09(c4mk, composerTaggedUser.A01, "is_read_only_tag");
            AbstractC39481nm.A0E(c4mk, "name", composerTaggedUser.A03);
            AbstractC39481nm.A0E(c4mk, "short_name", composerTaggedUser.A04);
            c4mk.A0j();
        }
    }

    public ComposerTaggedUser(Boolean bool, String str, String str2, String str3, long j) {
        this.A00 = j;
        this.A02 = str;
        this.A01 = bool;
        this.A03 = str2;
        this.A04 = str3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ComposerTaggedUser) {
                ComposerTaggedUser composerTaggedUser = (ComposerTaggedUser) obj;
                if (this.A00 != composerTaggedUser.A00 || !C24750yX.areEqual(this.A02, composerTaggedUser.A02) || !C24750yX.areEqual(this.A01, composerTaggedUser.A01) || !C24750yX.areEqual(this.A03, composerTaggedUser.A03) || !C24750yX.areEqual(this.A04, composerTaggedUser.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A01, C2N6.A04(this.A02, C18O.A00(this.A00) + 31))));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ComposerTaggedUser{id=");
        sbA0k.append(this.A00);
        sbA0k.append(", imageUrl=");
        sbA0k.append(this.A02);
        sbA0k.append(", isReadOnlyTag=");
        sbA0k.append(this.A01);
        sbA0k.append(", name=");
        sbA0k.append(this.A03);
        sbA0k.append(ECE.A00(230));
        return AbstractC165647oU.A0b(this.A04, sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.A00);
        C18P.A10(parcel, this.A02);
        AbstractC93764aE.A0o(parcel, this.A01);
        C18P.A10(parcel, this.A03);
        String str = this.A04;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
