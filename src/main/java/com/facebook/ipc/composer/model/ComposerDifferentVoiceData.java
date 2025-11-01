package com.facebook.ipc.composer.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.auth.viewercontext.ViewerContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C58577TWh;
import p000X.ECG;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes9.dex */
public final class ComposerDifferentVoiceData implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C58577TWh(44);
    public ViewerContext A00;
    public String A01;
    public String A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0019 A[Catch: Exception -> 0x007e, TryCatch #0 {Exception -> 0x007e, blocks: (B:3:0x0006, B:5:0x000e, B:6:0x0016, B:7:0x0019, B:11:0x0025, B:13:0x002d, B:14:0x0032, B:16:0x003a, B:17:0x003f, B:19:0x0047, B:20:0x004c, B:22:0x0055, B:23:0x005e, B:25:0x0066, B:26:0x006b, B:28:0x0073, B:8:0x001c), top: B:34:0x0006 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            boolean zA1S = false;
            boolean zA1S2 = false;
            boolean zA1S3 = false;
            String strA04 = null;
            String strA042 = null;
            ViewerContext viewerContext = null;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -664339485:
                                if (!strA1q.equals("is_nickname")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                            case -428442845:
                                if (strA1q.equals("is_static")) {
                                    zA1S3 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 3373707:
                                if (strA1q.equals("name")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1545067650:
                                if (strA1q.equals("viewer_context")) {
                                    viewerContext = (ViewerContext) AbstractC39481nm.A03(abstractC78133k5, c4mv, ViewerContext.class);
                                    break;
                                }
                                break;
                            case 1556005450:
                                if (strA1q.equals("is_one_off_anon")) {
                                    zA1S2 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1782139044:
                                if (strA1q.equals("profile_pic_url")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ComposerDifferentVoiceData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new ComposerDifferentVoiceData(viewerContext, strA04, strA042, zA1S, zA1S2, zA1S3);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ComposerDifferentVoiceData composerDifferentVoiceData = (ComposerDifferentVoiceData) obj;
            c4mk.A0m();
            boolean z = composerDifferentVoiceData.A03;
            c4mk.A16("is_nickname");
            c4mk.A1D(z);
            boolean z2 = composerDifferentVoiceData.A04;
            c4mk.A16("is_one_off_anon");
            c4mk.A1D(z2);
            boolean z3 = composerDifferentVoiceData.A05;
            c4mk.A16("is_static");
            c4mk.A1D(z3);
            AbstractC39481nm.A0E(c4mk, "name", composerDifferentVoiceData.A01);
            AbstractC39481nm.A0E(c4mk, "profile_pic_url", composerDifferentVoiceData.A02);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerDifferentVoiceData.A00, "viewer_context");
            c4mk.A0j();
        }
    }

    public ComposerDifferentVoiceData(ViewerContext viewerContext, String str, String str2, boolean z, boolean z2, boolean z3) {
        this.A03 = z;
        this.A04 = z2;
        this.A05 = z3;
        this.A01 = str;
        this.A02 = str2;
        this.A00 = viewerContext;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ComposerDifferentVoiceData) {
                ComposerDifferentVoiceData composerDifferentVoiceData = (ComposerDifferentVoiceData) obj;
                if (this.A03 != composerDifferentVoiceData.A03 || this.A04 != composerDifferentVoiceData.A04 || this.A05 != composerDifferentVoiceData.A05 || !C24750yX.areEqual(this.A01, composerDifferentVoiceData.A01) || !C24750yX.areEqual(this.A02, composerDifferentVoiceData.A02) || !C24750yX.areEqual(this.A00, composerDifferentVoiceData.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A00, C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A02(C2N6.A02(C2N6.A05(this.A03), this.A04), this.A05))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A03 ? 1 : 0);
        parcel.writeInt(this.A04 ? 1 : 0);
        parcel.writeInt(this.A05 ? 1 : 0);
        C18P.A10(parcel, this.A01);
        C18P.A10(parcel, this.A02);
        ViewerContext viewerContext = this.A00;
        if (viewerContext == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            viewerContext.writeToParcel(parcel, i);
        }
    }
}
