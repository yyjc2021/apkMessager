package com.meta.metaai.imagine.video.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.File;
import java.util.List;
import p000X.AbstractC22360AkL;
import p000X.AbstractC36439HSu;
import p000X.AbstractC36440HSv;
import p000X.AbstractC41140Jcp;
import p000X.AbstractC56782gY;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C18P;
import p000X.C18Q;
import p000X.C24750yX;
import p000X.C42123Jvq;

/* loaded from: classes8.dex */
public interface ImagineVideoResponse extends Parcelable {

    public final class OptimisticGenerate implements ImagineVideoResponse {
        public static final Parcelable.Creator CREATOR = C42123Jvq.A00(63);
        public int A00;
        public int A01;
        public Integer A02;
        public Integer A03;
        public Integer A04;
        public String A05;
        public String A06;
        public String A07;
        public String A08;
        public String A09;
        public String A0A;
        public String A0B;
        public String A0C;
        public String A0D;
        public String A0E;
        public String A0F;
        public String A0G;
        public List A0H;
        public List A0I;
        public boolean A0J;
        public boolean A0K;
        public boolean A0L;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                if (obj instanceof OptimisticGenerate) {
                    OptimisticGenerate optimisticGenerate = (OptimisticGenerate) obj;
                    if (!C24750yX.areEqual(this.A07, optimisticGenerate.A07) || !C24750yX.areEqual(this.A06, optimisticGenerate.A06) || !C24750yX.areEqual(this.A08, optimisticGenerate.A08) || this.A0K != optimisticGenerate.A0K || !C24750yX.areEqual(this.A0C, optimisticGenerate.A0C) || !C24750yX.areEqual(this.A0H, optimisticGenerate.A0H) || !C24750yX.areEqual(this.A0G, optimisticGenerate.A0G) || !C24750yX.areEqual(this.A05, optimisticGenerate.A05) || !C24750yX.areEqual(this.A0E, optimisticGenerate.A0E) || this.A0J != optimisticGenerate.A0J || !C24750yX.areEqual(this.A0B, optimisticGenerate.A0B) || !C24750yX.areEqual(this.A09, optimisticGenerate.A09) || !C24750yX.areEqual(this.A0A, optimisticGenerate.A0A) || this.A01 != optimisticGenerate.A01 || this.A00 != optimisticGenerate.A00 || this.A0L != optimisticGenerate.A0L || !C24750yX.areEqual(this.A0D, optimisticGenerate.A0D) || !C24750yX.areEqual(this.A03, optimisticGenerate.A03) || !C24750yX.areEqual(this.A02, optimisticGenerate.A02) || !C24750yX.areEqual(this.A0F, optimisticGenerate.A0F) || !C24750yX.areEqual(this.A0I, optimisticGenerate.A0I) || this.A04 != optimisticGenerate.A04) {
                    }
                }
                return false;
            }
            return true;
        }

        public int hashCode() {
            int iA01 = (((((((((AbstractC56782gY.A01((((((AnonymousClass001.A04(this.A09, AnonymousClass001.A04(this.A0B, AbstractC56782gY.A01((AnonymousClass001.A04(this.A05, AnonymousClass001.A04(this.A0G, AnonymousClass002.A03(this.A0H, (AbstractC56782gY.A01(AnonymousClass001.A04(this.A08, (AbstractC93734aB.A03(this.A07) + C18P.A05(this.A06)) * 31), this.A0K) + C18P.A05(this.A0C)) * 31))) + C18P.A05(this.A0E)) * 31, this.A0J))) + C18P.A05(this.A0A)) * 31) + this.A01) * 31) + this.A00) * 31, this.A0L) + C18P.A05(this.A0D)) * 31) + AnonymousClass001.A00(this.A03)) * 31) + AnonymousClass001.A00(this.A02)) * 31) + C18P.A05(this.A0F)) * 31) + AbstractC93734aB.A02(this.A0I)) * 31;
            Integer num = this.A04;
            return iA01 + C18Q.A03(num, AbstractC41140Jcp.A01(num));
        }

        public String toString() {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("OptimisticGenerate(externalConversationId=");
            sbA0k.append(this.A07);
            sbA0k.append(", conversationId=");
            sbA0k.append(this.A06);
            sbA0k.append(", inputMediaUri=");
            sbA0k.append(this.A08);
            sbA0k.append(", isInputMediaVideo=");
            sbA0k.append(this.A0K);
            sbA0k.append(", prompt=");
            sbA0k.append(this.A0C);
            sbA0k.append(", promptPieceIds=");
            sbA0k.append(this.A0H);
            sbA0k.append(", uploadId=");
            sbA0k.append(this.A0G);
            sbA0k.append(", clientMutationId=");
            sbA0k.append(this.A05);
            sbA0k.append(", sourceRemixPostId=");
            sbA0k.append(this.A0E);
            sbA0k.append(", isAudioPassthrough=");
            sbA0k.append(this.A0J);
            sbA0k.append(", projectTitle=");
            sbA0k.append(this.A0B);
            sbA0k.append(", optimisticPresetText=");
            sbA0k.append(this.A09);
            sbA0k.append(", overlayAudioId=");
            sbA0k.append(this.A0A);
            sbA0k.append(", audioTrimStartMillis=");
            sbA0k.append(this.A01);
            sbA0k.append(", audioTrimEndMillis=");
            sbA0k.append(this.A00);
            sbA0k.append(", isSourceVideoI2VResult=");
            sbA0k.append(this.A0L);
            sbA0k.append(", sourceOverlayAudioId=");
            sbA0k.append(this.A0D);
            sbA0k.append(", sourceAudioTrimStartMillis=");
            sbA0k.append(this.A03);
            sbA0k.append(", sourceAudioTrimEndMillis=");
            sbA0k.append(this.A02);
            sbA0k.append(", textOverlayHandle=");
            sbA0k.append(this.A0F);
            sbA0k.append(", textOverlayIntegrityItems=");
            sbA0k.append(this.A0I);
            sbA0k.append(", videoGenerationRequestType=");
            return AbstractC22360AkL.A0t(AbstractC41140Jcp.A01(this.A04), sbA0k);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            C24750yX.A0G(parcel, 0);
            parcel.writeString(this.A07);
            parcel.writeString(this.A06);
            parcel.writeString(this.A08);
            parcel.writeInt(this.A0K ? 1 : 0);
            parcel.writeString(this.A0C);
            parcel.writeStringList(this.A0H);
            parcel.writeString(this.A0G);
            parcel.writeString(this.A05);
            parcel.writeString(this.A0E);
            parcel.writeInt(this.A0J ? 1 : 0);
            parcel.writeString(this.A0B);
            parcel.writeString(this.A09);
            parcel.writeString(this.A0A);
            parcel.writeInt(this.A01);
            parcel.writeInt(this.A00);
            parcel.writeInt(this.A0L ? 1 : 0);
            parcel.writeString(this.A0D);
            C18P.A0y(parcel, this.A03);
            C18P.A0y(parcel, this.A02);
            parcel.writeString(this.A0F);
            parcel.writeStringList(this.A0I);
            parcel.writeString(AbstractC41140Jcp.A01(this.A04));
        }
    }

    public final class OptimisticReEdit implements ImagineVideoResponse {
        public static final Parcelable.Creator CREATOR = C42123Jvq.A00(64);
        public int A00;
        public int A01;
        public Integer A02;
        public String A03;
        public String A04;
        public String A05;
        public String A06;
        public String A07;
        public String A08;
        public String A09;
        public String A0A;
        public String A0B;
        public List A0C;
        public List A0D;
        public boolean A0E;
        public boolean A0F;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                if (obj instanceof OptimisticReEdit) {
                    OptimisticReEdit optimisticReEdit = (OptimisticReEdit) obj;
                    if (!C24750yX.areEqual(this.A05, optimisticReEdit.A05) || !C24750yX.areEqual(this.A04, optimisticReEdit.A04) || !C24750yX.areEqual(this.A08, optimisticReEdit.A08) || !C24750yX.areEqual(this.A0C, optimisticReEdit.A0C) || !C24750yX.areEqual(this.A0B, optimisticReEdit.A0B) || !C24750yX.areEqual(this.A09, optimisticReEdit.A09) || !C24750yX.areEqual(this.A03, optimisticReEdit.A03) || this.A0E != optimisticReEdit.A0E || !C24750yX.areEqual(this.A06, optimisticReEdit.A06) || this.A0F != optimisticReEdit.A0F || this.A02 != optimisticReEdit.A02 || !C24750yX.areEqual(this.A07, optimisticReEdit.A07) || this.A01 != optimisticReEdit.A01 || this.A00 != optimisticReEdit.A00 || !C24750yX.areEqual(this.A0A, optimisticReEdit.A0A) || !C24750yX.areEqual(this.A0D, optimisticReEdit.A0D)) {
                    }
                }
                return false;
            }
            return true;
        }

        public int hashCode() {
            int iA01 = AbstractC56782gY.A01(AnonymousClass001.A04(this.A06, AbstractC56782gY.A01(AnonymousClass001.A04(this.A03, AnonymousClass001.A04(this.A09, (AnonymousClass002.A03(this.A0C, AnonymousClass001.A04(this.A08, AnonymousClass001.A04(this.A04, AbstractC93734aB.A03(this.A05)))) + C18P.A05(this.A0B)) * 31)), this.A0E)), this.A0F);
            Integer num = this.A02;
            return ((((((((AbstractC36440HSv.A0A(num, AbstractC41140Jcp.A01(num), iA01) + C18P.A05(this.A07)) * 31) + this.A01) * 31) + this.A00) * 31) + C18P.A05(this.A0A)) * 31) + AbstractC93734aB.A02(this.A0D);
        }

        public String toString() {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("OptimisticReEdit(externalConversationId=");
            sbA0k.append(this.A05);
            sbA0k.append(", conversationId=");
            AbstractC36440HSv.A1H(sbA0k, this.A04);
            sbA0k.append(this.A08);
            sbA0k.append(", promptPieceIds=");
            sbA0k.append(this.A0C);
            sbA0k.append(", videoId=");
            sbA0k.append(this.A0B);
            sbA0k.append(", sceneId=");
            sbA0k.append(this.A09);
            sbA0k.append(", clientMutationId=");
            sbA0k.append(this.A03);
            sbA0k.append(", isAudioPassthrough=");
            sbA0k.append(this.A0E);
            sbA0k.append(", optimisticPresetText=");
            sbA0k.append(this.A06);
            sbA0k.append(", isSourceVideoI2VResult=");
            sbA0k.append(this.A0F);
            sbA0k.append(", videoGenerationRequestType=");
            sbA0k.append(AbstractC41140Jcp.A01(this.A02));
            sbA0k.append(", overlayAudioId=");
            sbA0k.append(this.A07);
            sbA0k.append(", audioTrimStartMillis=");
            sbA0k.append(this.A01);
            sbA0k.append(", audioTrimEndMillis=");
            sbA0k.append(this.A00);
            sbA0k.append(", textOverlayHandle=");
            sbA0k.append(this.A0A);
            sbA0k.append(", textOverlayItems=");
            return AnonymousClass001.A0a(this.A0D, sbA0k);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            C24750yX.A0G(parcel, 0);
            parcel.writeString(this.A05);
            parcel.writeString(this.A04);
            parcel.writeString(this.A08);
            parcel.writeStringList(this.A0C);
            parcel.writeString(this.A0B);
            parcel.writeString(this.A09);
            parcel.writeString(this.A03);
            parcel.writeInt(this.A0E ? 1 : 0);
            parcel.writeString(this.A06);
            parcel.writeInt(this.A0F ? 1 : 0);
            parcel.writeString(AbstractC41140Jcp.A01(this.A02));
            parcel.writeString(this.A07);
            parcel.writeInt(this.A01);
            parcel.writeInt(this.A00);
            parcel.writeString(this.A0A);
            parcel.writeStringList(this.A0D);
        }
    }

    public final class SelectPromptPieceResult implements ImagineVideoResponse {
        public static final Parcelable.Creator CREATOR = C42123Jvq.A00(65);
        public String A00;
        public String A01;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                if (obj instanceof SelectPromptPieceResult) {
                    SelectPromptPieceResult selectPromptPieceResult = (SelectPromptPieceResult) obj;
                    if (!C24750yX.areEqual(this.A01, selectPromptPieceResult.A01) || !C24750yX.areEqual(this.A00, selectPromptPieceResult.A00)) {
                    }
                }
                return false;
            }
            return true;
        }

        public int hashCode() {
            return AbstractC93734aB.A05(this.A00, AbstractC93734aB.A03(this.A01));
        }

        public String toString() {
            return AbstractC36439HSu.A0s("SelectPromptPieceResult(promptPieceId=", this.A01, ", promptPieceDisplayName=", this.A00);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            C24750yX.A0G(parcel, 0);
            parcel.writeString(this.A01);
            parcel.writeString(this.A00);
        }
    }

    public final class Success implements ImagineVideoResponse {
        public static final Parcelable.Creator CREATOR = C42123Jvq.A00(66);
        public ImagineVideoGeneration A00;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            return this == obj || ((obj instanceof Success) && C24750yX.areEqual(this.A00, ((Success) obj).A00));
        }

        public int hashCode() {
            return this.A00.hashCode();
        }

        public String toString() {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Success(imagineVideoGeneration=");
            return AnonymousClass001.A0a(this.A00, sbA0k);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            C24750yX.A0G(parcel, 0);
            this.A00.writeToParcel(parcel, i);
        }
    }

    public final class TrimResult implements ImagineVideoResponse {
        public static final Parcelable.Creator CREATOR = C42123Jvq.A00(67);
        public File A00;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            return this == obj || ((obj instanceof TrimResult) && C24750yX.areEqual(this.A00, ((TrimResult) obj).A00));
        }

        public int hashCode() {
            return this.A00.hashCode();
        }

        public String toString() {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("TrimResult(trimmedVideo=");
            return AnonymousClass001.A0a(this.A00, sbA0k);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            C24750yX.A0G(parcel, 0);
            parcel.writeSerializable(this.A00);
        }
    }
}
