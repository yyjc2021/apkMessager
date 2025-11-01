package com.facebook.composer.mediaeffect.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ipc.media.data.MediaData;
import com.facebook.videocodec.effects.model.MotionEffectGLConfig;
import com.facebook.videocodec.effects.persistence.common.PersistedGLRenderer;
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
import p000X.C45542Lfe;
import p000X.C4MK;
import p000X.C4MV;
import p000X.EnumC39391nP;
import p000X.NQ3;
import p000X.PgZ;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class CreativeFactoryEditingData implements Parcelable {
    public static volatile PgZ A0A;
    public static final Parcelable.Creator CREATOR = AbstractC44810L6p.A0S(20);
    public PgZ A00;
    public MediaData A01;
    public MotionEffectGLConfig A02;
    public PersistedGLRenderer A03;
    public ImmutableList A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public Set A09;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0024 A[Catch: Exception -> 0x00f4, TryCatch #0 {Exception -> 0x00f4, blocks: (B:3:0x0011, B:5:0x0019, B:6:0x0021, B:7:0x0024, B:11:0x0031, B:13:0x0039, B:14:0x003e, B:16:0x0046, B:17:0x004b, B:19:0x0053, B:20:0x005f, B:22:0x0067, B:23:0x0070, B:25:0x0078, B:26:0x007d, B:28:0x0085, B:29:0x008a, B:31:0x0092, B:32:0x009b, B:34:0x00a4, B:35:0x00b0, B:37:0x00b8, B:8:0x0027), top: B:43:0x0011 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            PgZ pgZ = null;
            String strA04 = null;
            String strA042 = null;
            String strA043 = null;
            MotionEffectGLConfig motionEffectGLConfig = null;
            MediaData mediaDataA0U = null;
            PersistedGLRenderer persistedGLRenderer = null;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            ImmutableList immutableListM410of = ImmutableList.m410of();
            String strA044 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1042774089:
                                if (!strA0q.equals("applied_effect_name")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                            case -930302381:
                                if (strA0q.equals("original_media_data")) {
                                    mediaDataA0U = AbstractC50866Og1.A0U(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case -258179881:
                                if (strA0q.equals("ar_effect_params_list")) {
                                    immutableListM410of = AbstractC39481nm.A01(abstractC78133k5, c4mv, C45542Lfe.class);
                                    C2N6.A07(immutableListM410of, "arEffectParamsList");
                                    break;
                                }
                                break;
                            case 260043648:
                                if (strA0q.equals("persisted_g_l_renderer_spec")) {
                                    persistedGLRenderer = (PersistedGLRenderer) AbstractC39481nm.A03(abstractC78133k5, c4mv, PersistedGLRenderer.class);
                                    break;
                                }
                                break;
                            case 503037917:
                                if (strA0q.equals("media_output_type")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 798913863:
                                if (strA0q.equals("applied_effect_id")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1639854706:
                                if (strA0q.equals("motion_effect_g_l_config")) {
                                    motionEffectGLConfig = (MotionEffectGLConfig) AbstractC39481nm.A03(abstractC78133k5, c4mv, MotionEffectGLConfig.class);
                                    break;
                                }
                                break;
                            case 1769642752:
                                if (strA0q.equals("template_id")) {
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA044, "templateId");
                                    break;
                                }
                                break;
                            case 2027785939:
                                if (strA0q.equals("applied_effect_group")) {
                                    pgZ = (PgZ) AbstractC39481nm.A03(abstractC78133k5, c4mv, PgZ.class);
                                    hashSetA0x = AbstractC44815L6u.A0p(pgZ, "appliedEffectGroup", hashSetA0x);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, CreativeFactoryEditingData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            CreativeFactoryEditingData creativeFactoryEditingData = new CreativeFactoryEditingData();
            creativeFactoryEditingData.A00 = pgZ;
            creativeFactoryEditingData.A05 = strA04;
            creativeFactoryEditingData.A06 = strA042;
            C2N6.A07(immutableListM410of, "arEffectParamsList");
            creativeFactoryEditingData.A04 = immutableListM410of;
            creativeFactoryEditingData.A07 = strA043;
            creativeFactoryEditingData.A02 = motionEffectGLConfig;
            creativeFactoryEditingData.A01 = mediaDataA0U;
            creativeFactoryEditingData.A03 = persistedGLRenderer;
            C2N6.A07(strA044, "templateId");
            creativeFactoryEditingData.A08 = strA044;
            creativeFactoryEditingData.A09 = Collections.unmodifiableSet(hashSetA0x);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return creativeFactoryEditingData;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            CreativeFactoryEditingData creativeFactoryEditingData = (CreativeFactoryEditingData) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, creativeFactoryEditingData.A00(), "applied_effect_group");
            AbstractC39481nm.A0E(c4mk, "applied_effect_id", creativeFactoryEditingData.A05);
            AbstractC39481nm.A0E(c4mk, "applied_effect_name", creativeFactoryEditingData.A06);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "ar_effect_params_list", creativeFactoryEditingData.A04);
            AbstractC39481nm.A0E(c4mk, "media_output_type", creativeFactoryEditingData.A07);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, creativeFactoryEditingData.A02, "motion_effect_g_l_config");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, creativeFactoryEditingData.A01, "original_media_data");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, creativeFactoryEditingData.A03, "persisted_g_l_renderer_spec");
            AbstractC39481nm.A0E(c4mk, "template_id", creativeFactoryEditingData.A08);
            c4mk.A0j();
        }
    }

    public PgZ A00() {
        if (this.A09.contains("appliedEffectGroup")) {
            return this.A00;
        }
        if (A0A == null) {
            synchronized (this) {
                if (A0A == null) {
                    A0A = PgZ.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
                }
            }
        }
        return A0A;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CreativeFactoryEditingData) {
                CreativeFactoryEditingData creativeFactoryEditingData = (CreativeFactoryEditingData) obj;
                if (A00() != creativeFactoryEditingData.A00() || !C24750yX.areEqual(this.A05, creativeFactoryEditingData.A05) || !C24750yX.areEqual(this.A06, creativeFactoryEditingData.A06) || !C24750yX.areEqual(this.A04, creativeFactoryEditingData.A04) || !C24750yX.areEqual(this.A07, creativeFactoryEditingData.A07) || !C24750yX.areEqual(this.A02, creativeFactoryEditingData.A02) || !C24750yX.areEqual(this.A01, creativeFactoryEditingData.A01) || !C24750yX.areEqual(this.A03, creativeFactoryEditingData.A03) || !C24750yX.areEqual(this.A08, creativeFactoryEditingData.A08)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A08, C2N6.A04(this.A03, C2N6.A04(this.A01, C2N6.A04(this.A02, C2N6.A04(this.A07, C2N6.A04(this.A04, C2N6.A04(this.A06, C2N6.A04(this.A05, AbstractC165647oU.A08(A00()) + 31))))))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A0x(parcel, this.A00);
        C18P.A10(parcel, this.A05);
        C18P.A10(parcel, this.A06);
        NQ3.A0A(parcel, this.A04);
        C18P.A10(parcel, this.A07);
        MotionEffectGLConfig motionEffectGLConfig = this.A02;
        if (motionEffectGLConfig == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            motionEffectGLConfig.writeToParcel(parcel, i);
        }
        AbstractC50866Og1.A0z(parcel, this.A01, i);
        PersistedGLRenderer persistedGLRenderer = this.A03;
        if (persistedGLRenderer == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            persistedGLRenderer.writeToParcel(parcel, i);
        }
        parcel.writeString(this.A08);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A09);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
