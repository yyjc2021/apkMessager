package com.facebook.composer.mediaeffect.model;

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
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44815L6u;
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
import p000X.ECK;
import p000X.EnumC39391nP;
import p000X.PgZ;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class ComposerMediaTemplateGroup implements Parcelable {
    public static volatile PgZ A05;
    public static final Parcelable.Creator CREATOR = AbstractC44810L6p.A0S(18);
    public PgZ A00;
    public ImmutableList A01;
    public String A02;
    public String A03;
    public Set A04;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001f A[Catch: Exception -> 0x00a0, TryCatch #0 {Exception -> 0x00a0, blocks: (B:3:0x000c, B:5:0x0014, B:6:0x001c, B:7:0x001f, B:11:0x002b, B:13:0x0033, B:14:0x003f, B:16:0x0047, B:17:0x0051, B:19:0x0059, B:20:0x0063, B:22:0x006b, B:8:0x0022), top: B:28:0x000c }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            PgZ pgZ = null;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            ImmutableList immutableListM410of = ImmutableList.m410of();
            String strA04 = "";
            String strA042 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1526630529:
                                if (!strA0q.equals("composer_media_templates")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    immutableListM410of = AbstractC39481nm.A01(abstractC78133k5, c4mv, ComposerMediaTemplate.class);
                                    C2N6.A07(immutableListM410of, "composerMediaTemplates");
                                    break;
                                }
                            case -124149278:
                                if (strA0q.equals("group_accessibility_string")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA04, "groupAccessibilityString");
                                    break;
                                }
                                break;
                            case 1102602392:
                                if (strA0q.equals("group_title")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA042, "groupTitle");
                                    break;
                                }
                                break;
                            case 1638586046:
                                if (strA0q.equals("group_category")) {
                                    pgZ = (PgZ) AbstractC39481nm.A03(abstractC78133k5, c4mv, PgZ.class);
                                    hashSetA0x = AbstractC44815L6u.A0p(pgZ, "groupCategory", hashSetA0x);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ComposerMediaTemplateGroup.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            ComposerMediaTemplateGroup composerMediaTemplateGroup = new ComposerMediaTemplateGroup();
            C2N6.A07(immutableListM410of, "composerMediaTemplates");
            composerMediaTemplateGroup.A01 = immutableListM410of;
            C2N6.A07(strA04, "groupAccessibilityString");
            composerMediaTemplateGroup.A02 = strA04;
            composerMediaTemplateGroup.A00 = pgZ;
            C2N6.A07(strA042, "groupTitle");
            composerMediaTemplateGroup.A03 = strA042;
            composerMediaTemplateGroup.A04 = Collections.unmodifiableSet(hashSetA0x);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return composerMediaTemplateGroup;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ComposerMediaTemplateGroup composerMediaTemplateGroup = (ComposerMediaTemplateGroup) obj;
            c4mk.A0m();
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "composer_media_templates", composerMediaTemplateGroup.A01);
            AbstractC39481nm.A0E(c4mk, "group_accessibility_string", composerMediaTemplateGroup.A02);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerMediaTemplateGroup.A00(), "group_category");
            AbstractC39481nm.A0E(c4mk, "group_title", composerMediaTemplateGroup.A03);
            c4mk.A0j();
        }
    }

    public PgZ A00() {
        if (this.A04.contains("groupCategory")) {
            return this.A00;
        }
        if (A05 == null) {
            synchronized (this) {
                if (A05 == null) {
                    A05 = PgZ.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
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
            if (obj instanceof ComposerMediaTemplateGroup) {
                ComposerMediaTemplateGroup composerMediaTemplateGroup = (ComposerMediaTemplateGroup) obj;
                if (!C24750yX.areEqual(this.A01, composerMediaTemplateGroup.A01) || !C24750yX.areEqual(this.A02, composerMediaTemplateGroup.A02) || A00() != composerMediaTemplateGroup.A00() || !C24750yX.areEqual(this.A03, composerMediaTemplateGroup.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A03, (C2N6.A04(this.A02, C2N6.A03(this.A01)) * 31) + AbstractC165647oU.A08(A00()));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C4GG c4ggA0a = C18P.A0a(parcel, this.A01);
        while (c4ggA0a.hasNext()) {
            parcel.writeParcelable((ComposerMediaTemplate) c4ggA0a.next(), i);
        }
        parcel.writeString(this.A02);
        parcel.writeInt(ECK.A02(parcel, this.A00));
        parcel.writeString(this.A03);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A04);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
