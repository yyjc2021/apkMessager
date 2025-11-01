package com.facebook.ipc.composer.model;

import android.os.Parcel;
import android.os.Parcelable;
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
import p000X.AbstractC50865Og0;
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
import p000X.EnumC39391nP;
import p000X.EnumC56740STx;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class ComposerMemorialPostData implements Parcelable {
    public static volatile EnumC56740STx A03;
    public static final Parcelable.Creator CREATOR = AbstractC50865Og0.A0U(81);
    public EnumC56740STx A00;
    public String A01;
    public Set A02;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:19:0x004d A[Catch: Exception -> 0x0064, TRY_LEAVE, TryCatch #0 {Exception -> 0x0064, blocks: (B:3:0x0006, B:5:0x000e, B:13:0x0038, B:15:0x0040, B:19:0x004d, B:10:0x0021, B:12:0x0029, B:16:0x0044), top: B:25:0x0006 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            EnumC56740STx enumC56740STx = null;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        int iHashCode = strA0q.hashCode();
                        if (iHashCode != -934216746) {
                            if (iHashCode == -160985414 && strA0q.equals("first_name")) {
                                strA04 = AbstractC39481nm.A04(abstractC78133k5);
                            } else {
                                abstractC78133k5.A2B();
                            }
                        } else if (strA0q.equals("memorial_post_type")) {
                            enumC56740STx = (EnumC56740STx) AbstractC39481nm.A03(abstractC78133k5, c4mv, EnumC56740STx.class);
                            hashSetA0x = AbstractC44815L6u.A0p(enumC56740STx, "memorialPostType", hashSetA0x);
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ComposerMemorialPostData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            ComposerMemorialPostData composerMemorialPostData = new ComposerMemorialPostData();
            composerMemorialPostData.A01 = strA04;
            composerMemorialPostData.A00 = enumC56740STx;
            composerMemorialPostData.A02 = Collections.unmodifiableSet(hashSetA0x);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return composerMemorialPostData;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ComposerMemorialPostData composerMemorialPostData = (ComposerMemorialPostData) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "first_name", composerMemorialPostData.A01);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerMemorialPostData.A00(), "memorial_post_type");
            c4mk.A0j();
        }
    }

    public EnumC56740STx A00() {
        if (this.A02.contains("memorialPostType")) {
            return this.A00;
        }
        if (A03 == null) {
            synchronized (this) {
                if (A03 == null) {
                    A03 = EnumC56740STx.A03;
                }
            }
        }
        return A03;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ComposerMemorialPostData) {
                ComposerMemorialPostData composerMemorialPostData = (ComposerMemorialPostData) obj;
                if (!C24750yX.areEqual(this.A01, composerMemorialPostData.A01) || A00() != composerMemorialPostData.A00()) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = C2N6.A03(this.A01);
        return (iA03 * 31) + AbstractC165647oU.A08(A00());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A01);
        C18P.A0x(parcel, this.A00);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A02);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
