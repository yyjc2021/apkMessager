package com.facebook.inspiration.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ipc.inspiration.config.platform.PlatformCameraShareConfiguration;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC165647oU;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC50865Og0;
import p000X.AbstractC50866Og1;
import p000X.AbstractC53796QbS;
import p000X.AbstractC53819Qgi;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93754aD;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C53930Qj9;
import p000X.C54144QqG;
import p000X.EnumC39391nP;
import p000X.EnumC40006IyV;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InspirationEffectsModel implements Parcelable {
    public static volatile InspirationEffectWithSource A0G;
    public static volatile InspirationEffectWithSource A0H;
    public static volatile InspirationInlineEffectsTrayState A0I;
    public static final Parcelable.Creator CREATOR = C54144QqG.A02(66);
    public int A00;
    public EnumC40006IyV A01;
    public InspirationEffectWithSource A02;
    public InspirationEffectWithSource A03;
    public InspirationEffectWithSource A04;
    public InspirationInlineEffectsTrayState A05;
    public PlatformCameraShareConfiguration A06;
    public ImmutableList A07;
    public ImmutableList A08;
    public ImmutableList A09;
    public ImmutableList A0A;
    public ImmutableList A0B;
    public ImmutableList A0C;
    public String A0D;
    public Set A0E;
    public boolean A0F;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0018 A[Catch: Exception -> 0x0147, TryCatch #0 {Exception -> 0x0147, blocks: (B:3:0x0005, B:5:0x000d, B:6:0x0015, B:7:0x0018, B:11:0x0025, B:13:0x002d, B:14:0x0035, B:16:0x003e, B:17:0x004b, B:19:0x0053, B:20:0x005a, B:22:0x0062, B:23:0x006e, B:25:0x0076, B:26:0x007e, B:28:0x0086, B:29:0x0094, B:31:0x009c, B:32:0x00a8, B:34:0x00b0, B:35:0x00bd, B:37:0x00c5, B:38:0x00cd, B:40:0x00d5, B:41:0x00dd, B:43:0x00e5, B:44:0x00f2, B:46:0x00fa, B:47:0x0103, B:49:0x010b, B:50:0x0118, B:52:0x0120, B:53:0x012d, B:55:0x0135, B:8:0x001b), top: B:61:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            C53930Qj9 c53930Qj9 = new C53930Qj9();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1717596118:
                                if (!strA0q.equals("selected_effect_with_source")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    c53930Qj9.A01(AbstractC50866Og1.A0M(abstractC78133k5, c4mv));
                                    break;
                                }
                            case -1710085685:
                                if (strA0q.equals("top_category_model_ids")) {
                                    ImmutableList immutableListA0X = AbstractC50865Og0.A0X(abstractC78133k5, c4mv);
                                    c53930Qj9.A0C = immutableListA0X;
                                    C2N6.A07(immutableListA0X, "topCategoryModelIds");
                                    break;
                                }
                                break;
                            case -1230411306:
                                if (strA0q.equals("is_from_tray")) {
                                    c53930Qj9.A0F = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1023037497:
                                if (strA0q.equals("future_top_category_model_ids")) {
                                    ImmutableList immutableListA0X2 = AbstractC50865Og0.A0X(abstractC78133k5, c4mv);
                                    c53930Qj9.A07 = immutableListA0X2;
                                    C2N6.A07(immutableListA0X2, "futureTopCategoryModelIds");
                                    break;
                                }
                                break;
                            case -496765462:
                                if (strA0q.equals("selected_pre_capture_effect")) {
                                    c53930Qj9.A02(AbstractC50866Og1.A0M(abstractC78133k5, c4mv));
                                    break;
                                }
                                break;
                            case -462272363:
                                if (strA0q.equals("recently_used_models")) {
                                    ImmutableList immutableListA01 = AbstractC39481nm.A01(abstractC78133k5, c4mv, InspirationEffect.class);
                                    c53930Qj9.A09 = immutableListA01;
                                    C2N6.A07(immutableListA01, "recentlyUsedModels");
                                    break;
                                }
                                break;
                            case -59551800:
                                if (strA0q.equals("platform_camera_share_configuration")) {
                                    c53930Qj9.A06 = (PlatformCameraShareConfiguration) AbstractC39481nm.A03(abstractC78133k5, c4mv, PlatformCameraShareConfiguration.class);
                                    break;
                                }
                                break;
                            case -44702453:
                                if (strA0q.equals("inline_effects_tray_state")) {
                                    c53930Qj9.A03((InspirationInlineEffectsTrayState) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationInlineEffectsTrayState.class));
                                    break;
                                }
                                break;
                            case 544010353:
                                if (strA0q.equals("backed_up_effect_with_source")) {
                                    c53930Qj9.A02 = AbstractC50866Og1.A0M(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 572701722:
                                if (strA0q.equals("displayed_section_index")) {
                                    c53930Qj9.A00 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 827033672:
                                if (strA0q.equals("backed_up_effect_gallery_selected_category_tab")) {
                                    String strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    c53930Qj9.A0D = strA04;
                                    C2N6.A07(strA04, "backedUpEffectGallerySelectedCategoryTab");
                                    break;
                                }
                                break;
                            case 1059302338:
                                if (strA0q.equals("saved_effect_ids")) {
                                    c53930Qj9.A04(AbstractC50865Og0.A0X(abstractC78133k5, c4mv));
                                    break;
                                }
                                break;
                            case 1219266751:
                                if (strA0q.equals("pre_capture_effect_ids")) {
                                    ImmutableList immutableListA0X3 = AbstractC50865Og0.A0X(abstractC78133k5, c4mv);
                                    c53930Qj9.A08 = immutableListA0X3;
                                    C2N6.A07(immutableListA0X3, "preCaptureEffectIds");
                                    break;
                                }
                                break;
                            case 1794191693:
                                if (strA0q.equals("seen_new_effect_ids")) {
                                    ImmutableList immutableListA0X4 = AbstractC50865Og0.A0X(abstractC78133k5, c4mv);
                                    c53930Qj9.A0B = immutableListA0X4;
                                    C2N6.A07(immutableListA0X4, "seenNewEffectIds");
                                    break;
                                }
                                break;
                            case 1839336020:
                                if (strA0q.equals("flm_consent_state")) {
                                    c53930Qj9.A01 = (EnumC40006IyV) AbstractC39481nm.A03(abstractC78133k5, c4mv, EnumC40006IyV.class);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationEffectsModel.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InspirationEffectsModel(c53930Qj9);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationEffectsModel inspirationEffectsModel = (InspirationEffectsModel) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "backed_up_effect_gallery_selected_category_tab", inspirationEffectsModel.A0D);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationEffectsModel.A02, "backed_up_effect_with_source");
            int i = inspirationEffectsModel.A00;
            c4mk.A16("displayed_section_index");
            c4mk.A0q(i);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationEffectsModel.A01, "flm_consent_state");
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "future_top_category_model_ids", inspirationEffectsModel.A07);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationEffectsModel.A02(), "inline_effects_tray_state");
            boolean z = inspirationEffectsModel.A0F;
            c4mk.A16("is_from_tray");
            c4mk.A1D(z);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationEffectsModel.A06, "platform_camera_share_configuration");
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "pre_capture_effect_ids", inspirationEffectsModel.A08);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "recently_used_models", inspirationEffectsModel.A09);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "saved_effect_ids", inspirationEffectsModel.A0A);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "seen_new_effect_ids", inspirationEffectsModel.A0B);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationEffectsModel.A00(), "selected_effect_with_source");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationEffectsModel.A01(), "selected_pre_capture_effect");
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "top_category_model_ids", inspirationEffectsModel.A0C);
            c4mk.A0j();
        }
    }

    public InspirationEffectsModel(C53930Qj9 c53930Qj9) {
        String str = c53930Qj9.A0D;
        C2N6.A07(str, "backedUpEffectGallerySelectedCategoryTab");
        this.A0D = str;
        this.A02 = c53930Qj9.A02;
        this.A00 = c53930Qj9.A00;
        this.A01 = c53930Qj9.A01;
        ImmutableList immutableList = c53930Qj9.A07;
        C2N6.A07(immutableList, "futureTopCategoryModelIds");
        this.A07 = immutableList;
        this.A05 = c53930Qj9.A05;
        this.A0F = c53930Qj9.A0F;
        this.A06 = c53930Qj9.A06;
        ImmutableList immutableList2 = c53930Qj9.A08;
        C2N6.A07(immutableList2, "preCaptureEffectIds");
        this.A08 = immutableList2;
        ImmutableList immutableList3 = c53930Qj9.A09;
        C2N6.A07(immutableList3, "recentlyUsedModels");
        this.A09 = immutableList3;
        ImmutableList immutableList4 = c53930Qj9.A0A;
        C2N6.A07(immutableList4, "savedEffectIds");
        this.A0A = immutableList4;
        ImmutableList immutableList5 = c53930Qj9.A0B;
        C2N6.A07(immutableList5, "seenNewEffectIds");
        this.A0B = immutableList5;
        this.A03 = c53930Qj9.A03;
        this.A04 = c53930Qj9.A04;
        ImmutableList immutableList6 = c53930Qj9.A0C;
        C2N6.A07(immutableList6, "topCategoryModelIds");
        this.A0C = immutableList6;
        this.A0E = Collections.unmodifiableSet(c53930Qj9.A0E);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public InspirationEffectWithSource A00() {
        if (this.A0E.contains("selectedEffectWithSource")) {
            return this.A03;
        }
        if (A0G == null) {
            synchronized (this) {
                if (A0G == null) {
                    A0G = AbstractC53819Qgi.A00;
                }
            }
        }
        return A0G;
    }

    public InspirationEffectWithSource A01() {
        if (this.A0E.contains("selectedPreCaptureEffect")) {
            return this.A04;
        }
        if (A0H == null) {
            synchronized (this) {
                if (A0H == null) {
                    A0H = AbstractC53819Qgi.A00;
                }
            }
        }
        return A0H;
    }

    public InspirationInlineEffectsTrayState A02() {
        if (this.A0E.contains("inlineEffectsTrayState")) {
            return this.A05;
        }
        if (A0I == null) {
            synchronized (this) {
                if (A0I == null) {
                    A0I = new InspirationInlineEffectsTrayState(null, ImmutableList.m410of(), 0, true);
                }
            }
        }
        return A0I;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationEffectsModel) {
                InspirationEffectsModel inspirationEffectsModel = (InspirationEffectsModel) obj;
                if (!C24750yX.areEqual(this.A0D, inspirationEffectsModel.A0D) || !C24750yX.areEqual(this.A02, inspirationEffectsModel.A02) || this.A00 != inspirationEffectsModel.A00 || this.A01 != inspirationEffectsModel.A01 || !C24750yX.areEqual(this.A07, inspirationEffectsModel.A07) || !C24750yX.areEqual(A02(), inspirationEffectsModel.A02()) || this.A0F != inspirationEffectsModel.A0F || !C24750yX.areEqual(this.A06, inspirationEffectsModel.A06) || !C24750yX.areEqual(this.A08, inspirationEffectsModel.A08) || !C24750yX.areEqual(this.A09, inspirationEffectsModel.A09) || !C24750yX.areEqual(this.A0A, inspirationEffectsModel.A0A) || !C24750yX.areEqual(this.A0B, inspirationEffectsModel.A0B) || !C24750yX.areEqual(A00(), inspirationEffectsModel.A00()) || !C24750yX.areEqual(A01(), inspirationEffectsModel.A01()) || !C24750yX.areEqual(this.A0C, inspirationEffectsModel.A0C)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A0C, C2N6.A04(A01(), C2N6.A04(A00(), C2N6.A04(this.A0B, C2N6.A04(this.A0A, C2N6.A04(this.A09, C2N6.A04(this.A08, C2N6.A04(this.A06, C2N6.A02(C2N6.A04(A02(), C2N6.A04(this.A07, (((C2N6.A04(this.A02, C2N6.A03(this.A0D)) * 31) + this.A00) * 31) + AbstractC165647oU.A08(this.A01))), this.A0F)))))))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A0D);
        C18P.A0w(parcel, this.A02, i);
        parcel.writeInt(this.A00);
        C18P.A0x(parcel, this.A01);
        C4GG c4ggA0a = C18P.A0a(parcel, this.A07);
        while (c4ggA0a.hasNext()) {
            C18O.A0z(parcel, c4ggA0a);
        }
        C18P.A0w(parcel, this.A05, i);
        parcel.writeInt(this.A0F ? 1 : 0);
        PlatformCameraShareConfiguration platformCameraShareConfiguration = this.A06;
        if (platformCameraShareConfiguration == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            platformCameraShareConfiguration.writeToParcel(parcel, i);
        }
        C4GG c4ggA0a2 = C18P.A0a(parcel, this.A08);
        while (c4ggA0a2.hasNext()) {
            C18O.A0z(parcel, c4ggA0a2);
        }
        C4GG c4ggA0a3 = C18P.A0a(parcel, this.A09);
        while (c4ggA0a3.hasNext()) {
            parcel.writeParcelable((InspirationEffect) c4ggA0a3.next(), i);
        }
        C4GG c4ggA0a4 = C18P.A0a(parcel, this.A0A);
        while (c4ggA0a4.hasNext()) {
            C18O.A0z(parcel, c4ggA0a4);
        }
        C4GG c4ggA0a5 = C18P.A0a(parcel, this.A0B);
        while (c4ggA0a5.hasNext()) {
            C18O.A0z(parcel, c4ggA0a5);
        }
        C18P.A0w(parcel, this.A03, i);
        C18P.A0w(parcel, this.A04, i);
        C4GG c4ggA0a6 = C18P.A0a(parcel, this.A0C);
        while (c4ggA0a6.hasNext()) {
            C18O.A0z(parcel, c4ggA0a6);
        }
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A0E);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
