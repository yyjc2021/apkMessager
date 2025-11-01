package com.instagram.common.clips.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC22351AkC;
import p000X.AbstractC22360AkL;
import p000X.AbstractC22364AkP;
import p000X.AbstractC50862Ofx;
import p000X.AbstractC50866Og1;
import p000X.AbstractC56782gY;
import p000X.AbstractC93734aB;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.NRw;

/* loaded from: classes11.dex */
public abstract class ClipSegment implements Parcelable {

    public final class PhotoSegment extends ClipSegment {
        public static final Parcelable.Creator CREATOR = new NRw(91);
        public final int A00;
        public final int A01;
        public final int A02;
        public final int A03;
        public final int A04;
        public final ImmutableList A05;
        public final ImmutableList A06;
        public final ImmutableList A07;
        public final ImmutableList A08;
        public final ClipsMask A09;
        public final CropTransform A0A;
        public final LayoutTransform A0B;
        public final Boolean A0C;
        public final Boolean A0D;
        public final Integer A0E;
        public final Integer A0F;
        public final Integer A0G;
        public final Integer A0H;
        public final Integer A0I;
        public final Integer A0J;
        public final String A0K;
        public final String A0L;
        public final String A0M;
        public final String A0N;
        public final boolean A0O;
        public final boolean A0P;
        public final boolean A0Q;
        public final boolean A0R;
        public final float A0S;
        public final float A0T;
        public final float A0U;
        public final ColorAdjustments A0V;
        public final HSLColorAdjustments A0W;
        public final RetouchFilterParams A0X;
        public final Float A0Y;

        public PhotoSegment(ImmutableList immutableList, ImmutableList immutableList2, ImmutableList immutableList3, ImmutableList immutableList4, ClipsMask clipsMask, ColorAdjustments colorAdjustments, CropTransform cropTransform, HSLColorAdjustments hSLColorAdjustments, LayoutTransform layoutTransform, RetouchFilterParams retouchFilterParams, Boolean bool, Boolean bool2, Float f, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, String str, String str2, String str3, String str4, float f2, float f3, float f4, int i, int i2, int i3, int i4, int i5, boolean z, boolean z2, boolean z3, boolean z4) {
            C24750yX.A0G(str, 1);
            this.A0K = str;
            this.A04 = i;
            this.A02 = i2;
            this.A03 = i3;
            this.A01 = i4;
            this.A0B = layoutTransform;
            this.A0A = cropTransform;
            this.A0V = colorAdjustments;
            this.A0W = hSLColorAdjustments;
            this.A0T = f2;
            this.A0L = str2;
            this.A0M = str3;
            this.A0H = num;
            this.A0I = num2;
            this.A0O = z;
            this.A00 = i5;
            this.A0E = num3;
            this.A0Y = f;
            this.A0X = retouchFilterParams;
            this.A0J = num4;
            this.A0U = f3;
            this.A0R = z2;
            this.A0Q = z3;
            this.A0G = num5;
            this.A0F = num6;
            this.A0P = z4;
            this.A08 = immutableList;
            this.A07 = immutableList2;
            this.A05 = immutableList3;
            this.A06 = immutableList4;
            this.A0S = f4;
            this.A09 = clipsMask;
            this.A0D = bool;
            this.A0N = str4;
            this.A0C = bool2;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                if (obj instanceof PhotoSegment) {
                    PhotoSegment photoSegment = (PhotoSegment) obj;
                    if (!C24750yX.areEqual(this.A0K, photoSegment.A0K) || this.A04 != photoSegment.A04 || this.A02 != photoSegment.A02 || this.A03 != photoSegment.A03 || this.A01 != photoSegment.A01 || !C24750yX.areEqual(this.A0B, photoSegment.A0B) || !C24750yX.areEqual(this.A0A, photoSegment.A0A) || !C24750yX.areEqual(this.A0V, photoSegment.A0V) || !C24750yX.areEqual(this.A0W, photoSegment.A0W) || Float.compare(this.A0T, photoSegment.A0T) != 0 || !C24750yX.areEqual(this.A0L, photoSegment.A0L) || !C24750yX.areEqual(this.A0M, photoSegment.A0M) || !C24750yX.areEqual(this.A0H, photoSegment.A0H) || !C24750yX.areEqual(this.A0I, photoSegment.A0I) || this.A0O != photoSegment.A0O || this.A00 != photoSegment.A00 || !C24750yX.areEqual(this.A0E, photoSegment.A0E) || !C24750yX.areEqual(this.A0Y, photoSegment.A0Y) || !C24750yX.areEqual(this.A0X, photoSegment.A0X) || !C24750yX.areEqual(this.A0J, photoSegment.A0J) || Float.compare(this.A0U, photoSegment.A0U) != 0 || this.A0R != photoSegment.A0R || this.A0Q != photoSegment.A0Q || !C24750yX.areEqual(this.A0G, photoSegment.A0G) || !C24750yX.areEqual(this.A0F, photoSegment.A0F) || this.A0P != photoSegment.A0P || !C24750yX.areEqual(this.A08, photoSegment.A08) || !C24750yX.areEqual(this.A07, photoSegment.A07) || !C24750yX.areEqual(this.A05, photoSegment.A05) || !C24750yX.areEqual(this.A06, photoSegment.A06) || Float.compare(this.A0S, photoSegment.A0S) != 0 || !C24750yX.areEqual(this.A09, photoSegment.A09) || !C24750yX.areEqual(this.A0D, photoSegment.A0D) || !C24750yX.areEqual(this.A0N, photoSegment.A0N) || !C24750yX.areEqual(this.A0C, photoSegment.A0C)) {
                    }
                }
                return false;
            }
            return true;
        }

        public int hashCode() {
            return ((((((C18N.A01((((((((AbstractC56782gY.A01((((AbstractC56782gY.A01(AbstractC56782gY.A01(C18N.A01((((((((((AbstractC56782gY.A01((((((((C18N.A01((((((((((((((((AbstractC93734aB.A03(this.A0K) + this.A04) * 31) + this.A02) * 31) + this.A03) * 31) + this.A01) * 31) + AnonymousClass001.A00(this.A0B)) * 31) + AnonymousClass001.A00(this.A0A)) * 31) + AnonymousClass001.A00(this.A0V)) * 31) + AnonymousClass001.A00(this.A0W)) * 31, this.A0T) + C18P.A05(this.A0L)) * 31) + C18P.A05(this.A0M)) * 31) + AnonymousClass001.A00(this.A0H)) * 31) + AnonymousClass001.A00(this.A0I)) * 31, this.A0O) + this.A00) * 31) + AnonymousClass001.A00(this.A0E)) * 31) + AnonymousClass001.A00(this.A0Y)) * 31) + AnonymousClass001.A00(this.A0X)) * 31) + AnonymousClass001.A00(this.A0J)) * 31, this.A0U), this.A0R), this.A0Q) + AnonymousClass001.A00(this.A0G)) * 31) + AnonymousClass001.A00(this.A0F)) * 31, this.A0P) + AnonymousClass001.A00(this.A08)) * 31) + AnonymousClass001.A00(this.A07)) * 31) + AnonymousClass001.A00(this.A05)) * 31) + AnonymousClass001.A00(this.A06)) * 31, this.A0S) + AnonymousClass001.A00(this.A09)) * 31) + AnonymousClass001.A00(this.A0D)) * 31) + C18P.A05(this.A0N)) * 31) + AbstractC93734aB.A02(this.A0C);
        }

        public String toString() {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("PhotoSegment(filePath=");
            sbA0k.append(this.A0K);
            sbA0k.append(", width=");
            sbA0k.append(this.A04);
            sbA0k.append(", height=");
            sbA0k.append(this.A02);
            sbA0k.append(AbstractC50862Ofx.A00(2));
            sbA0k.append(this.A03);
            sbA0k.append(", durationInMs=");
            sbA0k.append(this.A01);
            sbA0k.append(", layoutTransform=");
            sbA0k.append(this.A0B);
            sbA0k.append(", cropTransform=");
            sbA0k.append(this.A0A);
            sbA0k.append(", colorAdjustments=");
            sbA0k.append(this.A0V);
            sbA0k.append(", hslColorAdjustments=");
            sbA0k.append(this.A0W);
            sbA0k.append(", transitionEffectSpeed=");
            sbA0k.append(this.A0T);
            sbA0k.append(", transitionInEffect=");
            sbA0k.append(this.A0L);
            sbA0k.append(", transitionOutEffect=");
            sbA0k.append(this.A0M);
            sbA0k.append(", transitionInDurationInMs=");
            sbA0k.append(this.A0H);
            sbA0k.append(", transitionOutDurationInMs=");
            sbA0k.append(this.A0I);
            sbA0k.append(", isAutoEnhanceApplied=");
            sbA0k.append(this.A0O);
            sbA0k.append(", autoEnhanceStrength=");
            sbA0k.append(this.A00);
            sbA0k.append(", colorFilterId=");
            sbA0k.append(this.A0E);
            sbA0k.append(", colorFilterStrength=");
            sbA0k.append(this.A0Y);
            sbA0k.append(", retouchFilterParams=");
            sbA0k.append(this.A0X);
            sbA0k.append(", videoEffectFilterId=");
            sbA0k.append(this.A0J);
            sbA0k.append(", videoEffectFilterSpeed=");
            sbA0k.append(this.A0U);
            sbA0k.append(", isRemoteUrl=");
            sbA0k.append(this.A0R);
            sbA0k.append(", isReelsOverlay=");
            sbA0k.append(this.A0Q);
            sbA0k.append(", reelsOverlayStartTimeInMainVideoMs=");
            sbA0k.append(this.A0G);
            sbA0k.append(", reelsOverlayEndTimeInMainVideoMs=");
            sbA0k.append(this.A0F);
            sbA0k.append(", isOverlappingTransitionSegment=");
            sbA0k.append(this.A0P);
            sbA0k.append(", clipsTransformKeyframes=");
            sbA0k.append(this.A08);
            sbA0k.append(", clipsOpacityKeyframes=");
            sbA0k.append(this.A07);
            sbA0k.append(", clipsCropKeyframes=");
            sbA0k.append(this.A05);
            sbA0k.append(", clipsMaskKeyframes=");
            sbA0k.append(this.A06);
            sbA0k.append(", opacityLevel=");
            sbA0k.append(this.A0S);
            sbA0k.append(", mask=");
            sbA0k.append(this.A09);
            sbA0k.append(AbstractC22351AkC.A00(33));
            sbA0k.append(this.A0D);
            sbA0k.append(", uuid=");
            sbA0k.append(this.A0N);
            sbA0k.append(", isGhostTrack=");
            return AnonymousClass001.A0a(this.A0C, sbA0k);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            C24750yX.A0G(parcel, 0);
            parcel.writeString(this.A0K);
            parcel.writeInt(this.A04);
            parcel.writeInt(this.A02);
            parcel.writeInt(this.A03);
            parcel.writeInt(this.A01);
            LayoutTransform layoutTransform = this.A0B;
            if (layoutTransform == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                layoutTransform.writeToParcel(parcel, i);
            }
            CropTransform cropTransform = this.A0A;
            if (cropTransform == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                cropTransform.writeToParcel(parcel, i);
            }
            ColorAdjustments colorAdjustments = this.A0V;
            if (colorAdjustments == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                colorAdjustments.writeToParcel(parcel, i);
            }
            HSLColorAdjustments hSLColorAdjustments = this.A0W;
            if (hSLColorAdjustments == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                hSLColorAdjustments.writeToParcel(parcel, i);
            }
            parcel.writeFloat(this.A0T);
            parcel.writeString(this.A0L);
            parcel.writeString(this.A0M);
            C18P.A0y(parcel, this.A0H);
            C18P.A0y(parcel, this.A0I);
            parcel.writeInt(this.A0O ? 1 : 0);
            parcel.writeInt(this.A00);
            C18P.A0y(parcel, this.A0E);
            AbstractC50866Og1.A13(parcel, this.A0Y);
            RetouchFilterParams retouchFilterParams = this.A0X;
            if (retouchFilterParams == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                retouchFilterParams.writeToParcel(parcel, i);
            }
            C18P.A0y(parcel, this.A0J);
            parcel.writeFloat(this.A0U);
            parcel.writeInt(this.A0R ? 1 : 0);
            parcel.writeInt(this.A0Q ? 1 : 0);
            C18P.A0y(parcel, this.A0G);
            C18P.A0y(parcel, this.A0F);
            parcel.writeInt(this.A0P ? 1 : 0);
            parcel.writeSerializable(this.A08);
            parcel.writeSerializable(this.A07);
            parcel.writeSerializable(this.A05);
            parcel.writeSerializable(this.A06);
            parcel.writeFloat(this.A0S);
            ClipsMask clipsMask = this.A09;
            if (clipsMask == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                clipsMask.writeToParcel(parcel, i);
            }
            AbstractC93764aE.A0o(parcel, this.A0D);
            parcel.writeString(this.A0N);
            Boolean bool = this.A0C;
            if (bool == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcel.writeInt(bool.booleanValue() ? 1 : 0);
            }
        }
    }

    public final class VideoSegment extends ClipSegment {
        public static final Parcelable.Creator CREATOR = new NRw(92);
        public final float A00;
        public final int A01;
        public final int A02;
        public final int A03;
        public final int A04;
        public final int A05;
        public final int A06;
        public final int A07;
        public final long A08;
        public final ImmutableList A09;
        public final ImmutableList A0A;
        public final ImmutableList A0B;
        public final ImmutableList A0C;
        public final ImmutableList A0D;
        public final ClipsMask A0E;
        public final CropTransform A0F;
        public final LayoutTransform A0G;
        public final SubjectEffectData A0H;
        public final VoiceEnhanceParams A0I;
        public final Boolean A0J;
        public final Float A0K;
        public final Integer A0L;
        public final Integer A0M;
        public final Integer A0N;
        public final Integer A0O;
        public final Integer A0P;
        public final Integer A0Q;
        public final String A0R;
        public final String A0S;
        public final String A0T;
        public final String A0U;
        public final String A0V;
        public final String A0W;
        public final String A0X;
        public final String A0Y;
        public final String A0Z;
        public final boolean A0a;
        public final boolean A0b;
        public final boolean A0c;
        public final boolean A0d;
        public final boolean A0e;
        public final float A0f;
        public final float A0g;
        public final float A0h;
        public final float A0i;
        public final ColorAdjustments A0j;
        public final HSLColorAdjustments A0k;
        public final RetouchFilterParams A0l;
        public final Float A0m;

        public VideoSegment(ImmutableList immutableList, ImmutableList immutableList2, ImmutableList immutableList3, ImmutableList immutableList4, ImmutableList immutableList5, ClipsMask clipsMask, ColorAdjustments colorAdjustments, CropTransform cropTransform, HSLColorAdjustments hSLColorAdjustments, LayoutTransform layoutTransform, RetouchFilterParams retouchFilterParams, SubjectEffectData subjectEffectData, VoiceEnhanceParams voiceEnhanceParams, Boolean bool, Float f, Float f2, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, float f3, float f4, float f5, float f6, float f7, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
            C24750yX.A0G(str, 1);
            C24750yX.A0G(immutableList, 9);
            this.A0S = str;
            this.A07 = i;
            this.A02 = i2;
            this.A04 = i3;
            this.A0G = layoutTransform;
            this.A0F = cropTransform;
            this.A0j = colorAdjustments;
            this.A0k = hSLColorAdjustments;
            this.A0D = immutableList;
            this.A0l = retouchFilterParams;
            this.A08 = j;
            this.A03 = i4;
            this.A06 = i5;
            this.A05 = i6;
            this.A00 = f3;
            this.A0i = f4;
            this.A0a = z;
            this.A0d = z2;
            this.A0g = f5;
            this.A0U = str2;
            this.A0V = str3;
            this.A0O = num;
            this.A0P = num2;
            this.A0b = z3;
            this.A01 = i7;
            this.A0L = num3;
            this.A0m = f;
            this.A0Q = num4;
            this.A0h = f6;
            this.A0Y = str4;
            this.A0R = str5;
            this.A0I = voiceEnhanceParams;
            this.A0N = num5;
            this.A0M = num6;
            this.A0X = str6;
            this.A0T = str7;
            this.A0H = subjectEffectData;
            this.A0Z = str8;
            this.A0K = f2;
            this.A0J = bool;
            this.A0e = z4;
            this.A0c = z5;
            this.A0C = immutableList2;
            this.A0B = immutableList3;
            this.A09 = immutableList4;
            this.A0A = immutableList5;
            this.A0f = f7;
            this.A0E = clipsMask;
            this.A0W = str9;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                if (obj instanceof VideoSegment) {
                    VideoSegment videoSegment = (VideoSegment) obj;
                    if (!C24750yX.areEqual(this.A0S, videoSegment.A0S) || this.A07 != videoSegment.A07 || this.A02 != videoSegment.A02 || this.A04 != videoSegment.A04 || !C24750yX.areEqual(this.A0G, videoSegment.A0G) || !C24750yX.areEqual(this.A0F, videoSegment.A0F) || !C24750yX.areEqual(this.A0j, videoSegment.A0j) || !C24750yX.areEqual(this.A0k, videoSegment.A0k) || !C24750yX.areEqual(this.A0D, videoSegment.A0D) || !C24750yX.areEqual(this.A0l, videoSegment.A0l) || this.A08 != videoSegment.A08 || this.A03 != videoSegment.A03 || this.A06 != videoSegment.A06 || this.A05 != videoSegment.A05 || Float.compare(this.A00, videoSegment.A00) != 0 || Float.compare(this.A0i, videoSegment.A0i) != 0 || this.A0a != videoSegment.A0a || this.A0d != videoSegment.A0d || Float.compare(this.A0g, videoSegment.A0g) != 0 || !C24750yX.areEqual(this.A0U, videoSegment.A0U) || !C24750yX.areEqual(this.A0V, videoSegment.A0V) || !C24750yX.areEqual(this.A0O, videoSegment.A0O) || !C24750yX.areEqual(this.A0P, videoSegment.A0P) || this.A0b != videoSegment.A0b || this.A01 != videoSegment.A01 || !C24750yX.areEqual(this.A0L, videoSegment.A0L) || !C24750yX.areEqual(this.A0m, videoSegment.A0m) || !C24750yX.areEqual(this.A0Q, videoSegment.A0Q) || Float.compare(this.A0h, videoSegment.A0h) != 0 || !C24750yX.areEqual(this.A0Y, videoSegment.A0Y) || !C24750yX.areEqual(this.A0R, videoSegment.A0R) || !C24750yX.areEqual(this.A0I, videoSegment.A0I) || !C24750yX.areEqual(this.A0N, videoSegment.A0N) || !C24750yX.areEqual(this.A0M, videoSegment.A0M) || !C24750yX.areEqual(this.A0X, videoSegment.A0X) || !C24750yX.areEqual(this.A0T, videoSegment.A0T) || !C24750yX.areEqual(this.A0H, videoSegment.A0H) || !C24750yX.areEqual(this.A0Z, videoSegment.A0Z) || !C24750yX.areEqual(this.A0K, videoSegment.A0K) || !C24750yX.areEqual(this.A0J, videoSegment.A0J) || this.A0e != videoSegment.A0e || this.A0c != videoSegment.A0c || !C24750yX.areEqual(this.A0C, videoSegment.A0C) || !C24750yX.areEqual(this.A0B, videoSegment.A0B) || !C24750yX.areEqual(this.A09, videoSegment.A09) || !C24750yX.areEqual(this.A0A, videoSegment.A0A) || Float.compare(this.A0f, videoSegment.A0f) != 0 || !C24750yX.areEqual(this.A0E, videoSegment.A0E) || !C24750yX.areEqual(this.A0W, videoSegment.A0W)) {
                    }
                }
                return false;
            }
            return true;
        }

        public int hashCode() {
            return ((C18N.A01((((((((AbstractC56782gY.A01(AbstractC56782gY.A01((((((((((((((((((((((C18N.A01((((((((AbstractC56782gY.A01((((((((C18N.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(C18N.A01(C18N.A01((((((AbstractC22364AkP.A00(this.A08, (AnonymousClass002.A03(this.A0D, (((((((((((((AbstractC93734aB.A03(this.A0S) + this.A07) * 31) + this.A02) * 31) + this.A04) * 31) + AnonymousClass001.A00(this.A0G)) * 31) + AnonymousClass001.A00(this.A0F)) * 31) + AnonymousClass001.A00(this.A0j)) * 31) + AnonymousClass001.A00(this.A0k)) * 31) + AnonymousClass001.A00(this.A0l)) * 31) + this.A03) * 31) + this.A06) * 31) + this.A05) * 31, this.A00), this.A0i), this.A0a), this.A0d), this.A0g) + C18P.A05(this.A0U)) * 31) + C18P.A05(this.A0V)) * 31) + AnonymousClass001.A00(this.A0O)) * 31) + AnonymousClass001.A00(this.A0P)) * 31, this.A0b) + this.A01) * 31) + AnonymousClass001.A00(this.A0L)) * 31) + AnonymousClass001.A00(this.A0m)) * 31) + AnonymousClass001.A00(this.A0Q)) * 31, this.A0h) + C18P.A05(this.A0Y)) * 31) + C18P.A05(this.A0R)) * 31) + AnonymousClass001.A00(this.A0I)) * 31) + AnonymousClass001.A00(this.A0N)) * 31) + AnonymousClass001.A00(this.A0M)) * 31) + C18P.A05(this.A0X)) * 31) + C18P.A05(this.A0T)) * 31) + AnonymousClass001.A00(this.A0H)) * 31) + C18P.A05(this.A0Z)) * 31) + AnonymousClass001.A00(this.A0K)) * 31) + AnonymousClass001.A00(this.A0J)) * 31, this.A0e), this.A0c) + AnonymousClass001.A00(this.A0C)) * 31) + AnonymousClass001.A00(this.A0B)) * 31) + AnonymousClass001.A00(this.A09)) * 31) + AnonymousClass001.A00(this.A0A)) * 31, this.A0f) + AnonymousClass001.A00(this.A0E)) * 31) + AbstractC93734aB.A04(this.A0W);
        }

        public String toString() {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("VideoSegment(filePath=");
            sbA0k.append(this.A0S);
            sbA0k.append(", width=");
            sbA0k.append(this.A07);
            sbA0k.append(", height=");
            sbA0k.append(this.A02);
            sbA0k.append(AbstractC50862Ofx.A00(2));
            sbA0k.append(this.A04);
            sbA0k.append(", layoutTransform=");
            sbA0k.append(this.A0G);
            sbA0k.append(", cropTransform=");
            sbA0k.append(this.A0F);
            sbA0k.append(", colorAdjustments=");
            sbA0k.append(this.A0j);
            sbA0k.append(", hslColorAdjustments=");
            sbA0k.append(this.A0k);
            sbA0k.append(", videoCropParams=");
            sbA0k.append(this.A0D);
            sbA0k.append(", retouchFilterParams=");
            sbA0k.append(this.A0l);
            sbA0k.append(", dateTakenMs=");
            sbA0k.append(this.A08);
            sbA0k.append(", originalDurationInMs=");
            sbA0k.append(this.A03);
            sbA0k.append(", trimmedStartTimeInMs=");
            sbA0k.append(this.A06);
            sbA0k.append(", trimmedEndTimeInMs=");
            sbA0k.append(this.A05);
            sbA0k.append(", recordingSpeed=");
            sbA0k.append(this.A00);
            sbA0k.append(", volume=");
            sbA0k.append(this.A0i);
            sbA0k.append(", hasAudioTrack=");
            sbA0k.append(this.A0a);
            sbA0k.append(", isReelsOverlay=");
            sbA0k.append(this.A0d);
            sbA0k.append(", transitionEffectSpeed=");
            sbA0k.append(this.A0g);
            sbA0k.append(", transitionInEffect=");
            sbA0k.append(this.A0U);
            sbA0k.append(", transitionOutEffect=");
            sbA0k.append(this.A0V);
            sbA0k.append(", transitionInDurationInMs=");
            sbA0k.append(this.A0O);
            sbA0k.append(", transitionOutDurationInMs=");
            sbA0k.append(this.A0P);
            sbA0k.append(", isAutoEnhanceApplied=");
            sbA0k.append(this.A0b);
            sbA0k.append(", autoEnhanceStrength=");
            sbA0k.append(this.A01);
            sbA0k.append(", colorFilterId=");
            sbA0k.append(this.A0L);
            sbA0k.append(", colorFilterStrength=");
            sbA0k.append(this.A0m);
            sbA0k.append(", videoEffectFilterId=");
            sbA0k.append(this.A0Q);
            sbA0k.append(", videoEffectFilterSpeed=");
            sbA0k.append(this.A0h);
            sbA0k.append(", voiceEffectId=");
            sbA0k.append(this.A0Y);
            sbA0k.append(", audioEffectId=");
            sbA0k.append(this.A0R);
            sbA0k.append(", voiceEnhanceParams=");
            sbA0k.append(this.A0I);
            sbA0k.append(", reelsOverlayStartTimeInMainVideoMs=");
            sbA0k.append(this.A0N);
            sbA0k.append(", reelsOverlayEndTimeInMainVideoMs=");
            sbA0k.append(this.A0M);
            sbA0k.append(", videoOverlayMaskFilePath=");
            sbA0k.append(this.A0X);
            sbA0k.append(", subjectEffectMaskFilePath=");
            sbA0k.append(this.A0T);
            sbA0k.append(", subjectEffectData=");
            sbA0k.append(this.A0H);
            sbA0k.append(", voiceNoiseReductionFilePath=");
            sbA0k.append(this.A0Z);
            sbA0k.append(", voiceNoiseReductionLevel=");
            sbA0k.append(this.A0K);
            sbA0k.append(AbstractC22351AkC.A00(33));
            sbA0k.append(this.A0J);
            sbA0k.append(", isRemoteUrl=");
            sbA0k.append(this.A0e);
            sbA0k.append(", isOverlappingTransitionSegment=");
            sbA0k.append(this.A0c);
            sbA0k.append(", clipsTransformKeyframes=");
            sbA0k.append(this.A0C);
            sbA0k.append(", clipsOpacityKeyframes=");
            sbA0k.append(this.A0B);
            sbA0k.append(", clipsCropKeyframes=");
            sbA0k.append(this.A09);
            sbA0k.append(", clipsMaskKeyframes=");
            sbA0k.append(this.A0A);
            sbA0k.append(", opacityLevel=");
            sbA0k.append(this.A0f);
            sbA0k.append(", mask=");
            sbA0k.append(this.A0E);
            sbA0k.append(", uuid=");
            return AbstractC22360AkL.A0t(this.A0W, sbA0k);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            C24750yX.A0G(parcel, 0);
            parcel.writeString(this.A0S);
            parcel.writeInt(this.A07);
            parcel.writeInt(this.A02);
            parcel.writeInt(this.A04);
            LayoutTransform layoutTransform = this.A0G;
            if (layoutTransform == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                layoutTransform.writeToParcel(parcel, i);
            }
            CropTransform cropTransform = this.A0F;
            if (cropTransform == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                cropTransform.writeToParcel(parcel, i);
            }
            ColorAdjustments colorAdjustments = this.A0j;
            if (colorAdjustments == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                colorAdjustments.writeToParcel(parcel, i);
            }
            HSLColorAdjustments hSLColorAdjustments = this.A0k;
            if (hSLColorAdjustments == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                hSLColorAdjustments.writeToParcel(parcel, i);
            }
            parcel.writeSerializable(this.A0D);
            RetouchFilterParams retouchFilterParams = this.A0l;
            if (retouchFilterParams == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                retouchFilterParams.writeToParcel(parcel, i);
            }
            parcel.writeLong(this.A08);
            parcel.writeInt(this.A03);
            parcel.writeInt(this.A06);
            parcel.writeInt(this.A05);
            parcel.writeFloat(this.A00);
            parcel.writeFloat(this.A0i);
            parcel.writeInt(this.A0a ? 1 : 0);
            parcel.writeInt(this.A0d ? 1 : 0);
            parcel.writeFloat(this.A0g);
            parcel.writeString(this.A0U);
            parcel.writeString(this.A0V);
            C18P.A0y(parcel, this.A0O);
            C18P.A0y(parcel, this.A0P);
            parcel.writeInt(this.A0b ? 1 : 0);
            parcel.writeInt(this.A01);
            C18P.A0y(parcel, this.A0L);
            AbstractC50866Og1.A13(parcel, this.A0m);
            C18P.A0y(parcel, this.A0Q);
            parcel.writeFloat(this.A0h);
            parcel.writeString(this.A0Y);
            parcel.writeString(this.A0R);
            VoiceEnhanceParams voiceEnhanceParams = this.A0I;
            if (voiceEnhanceParams == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                voiceEnhanceParams.writeToParcel(parcel, i);
            }
            C18P.A0y(parcel, this.A0N);
            C18P.A0y(parcel, this.A0M);
            parcel.writeString(this.A0X);
            parcel.writeString(this.A0T);
            SubjectEffectData subjectEffectData = this.A0H;
            if (subjectEffectData == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                subjectEffectData.writeToParcel(parcel, i);
            }
            parcel.writeString(this.A0Z);
            AbstractC50866Og1.A13(parcel, this.A0K);
            AbstractC93764aE.A0o(parcel, this.A0J);
            parcel.writeInt(this.A0e ? 1 : 0);
            parcel.writeInt(this.A0c ? 1 : 0);
            parcel.writeSerializable(this.A0C);
            parcel.writeSerializable(this.A0B);
            parcel.writeSerializable(this.A09);
            parcel.writeSerializable(this.A0A);
            parcel.writeFloat(this.A0f);
            ClipsMask clipsMask = this.A0E;
            if (clipsMask == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                clipsMask.writeToParcel(parcel, i);
            }
            parcel.writeString(this.A0W);
        }
    }

    public int A00() {
        return this instanceof VideoSegment ? ((VideoSegment) this).A01 : ((PhotoSegment) this).A00;
    }

    public int A01() {
        if (!(this instanceof VideoSegment)) {
            return ((PhotoSegment) this).A01;
        }
        VideoSegment videoSegment = (VideoSegment) this;
        return videoSegment.A05 - videoSegment.A06;
    }

    public int A02() {
        return this instanceof VideoSegment ? ((VideoSegment) this).A02 : ((PhotoSegment) this).A02;
    }

    public int A03() {
        return this instanceof VideoSegment ? ((VideoSegment) this).A04 : ((PhotoSegment) this).A03;
    }

    public int A04() {
        return this instanceof VideoSegment ? ((VideoSegment) this).A07 : ((PhotoSegment) this).A04;
    }

    public LayoutTransform A05() {
        return this instanceof VideoSegment ? ((VideoSegment) this).A0G : ((PhotoSegment) this).A0B;
    }

    public String A06() {
        return this instanceof VideoSegment ? ((VideoSegment) this).A0U : ((PhotoSegment) this).A0L;
    }

    public String A07() {
        return this instanceof VideoSegment ? ((VideoSegment) this).A0V : ((PhotoSegment) this).A0M;
    }

    public boolean A08() {
        return this instanceof VideoSegment ? ((VideoSegment) this).A0b : ((PhotoSegment) this).A0O;
    }

    public boolean A09() {
        return this instanceof VideoSegment ? ((VideoSegment) this).A0e : ((PhotoSegment) this).A0R;
    }
}
