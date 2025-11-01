package com.facebook.messaging.montage.composer.model;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.highlightstab.moments.HighlightsMomentData;
import com.facebook.messaging.media.mediapicker.mediapickerenvironment.MediaPickerEnvironment;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.model.cards.MontageFeedbackOverlay;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.RegularImmutableMap;
import com.google.common.collect.RegularImmutableSet;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC16250gj;
import p000X.AbstractC56782gY;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C0JW;
import p000X.C0RU;
import p000X.C142426lR;
import p000X.C17700kr;
import p000X.C186178pZ;
import p000X.C18P;
import p000X.C1C4;
import p000X.C24750yX;
import p000X.C51T;
import p000X.C6HU;
import p000X.C6HV;
import p000X.C6HY;
import p000X.C6HZ;
import p000X.EnumC131556Ha;
import p000X.EnumC131566Hd;

/* loaded from: classes4.dex */
public final class MontageComposerFragmentParams extends C0JW implements Parcelable {
    public static final C186178pZ CREATOR = new C186178pZ(40);
    public Uri A00;
    public HighlightsMomentData A01;
    public MediaPickerEnvironment A02;
    public Message A03;
    public Message A04;
    public ThreadKey A05;
    public ThreadSummary A06;
    public EnumC131556Ha A07;
    public CameraPreviewConfig A08;
    public EnumC131566Hd A09;
    public C6HZ A0A;
    public C6HU A0B;
    public MentionReshareModel A0C;
    public C6HY A0D;
    public C6HV A0E;
    public MontageFeedbackOverlay A0F;
    public MediaResource A0G;
    public ImmutableList A0H;
    public ImmutableList A0I;
    public ImmutableList A0J;
    public ImmutableMap A0K;
    public ImmutableSet A0L;
    public Integer A0M;
    public Integer A0N;
    public Integer A0O;
    public Integer A0P;
    public String A0Q;
    public String A0R;
    public Function0 A0S;
    public Function2 A0T;
    public boolean A0U;
    public boolean A0V;
    public boolean A0W;
    public boolean A0X;
    public boolean A0Y;
    public boolean A0Z;
    public boolean A0a;
    public boolean A0b;
    public boolean A0c;

    public final class Builder implements Parcelable {
        public static final Parcelable.Creator CREATOR = new C186178pZ(39);
        public Uri A00;
        public HighlightsMomentData A01;
        public MediaPickerEnvironment A02;
        public Message A03;
        public Message A04;
        public ThreadKey A05;
        public ThreadSummary A06;
        public EnumC131556Ha A07;
        public CameraPreviewConfig A08;
        public EnumC131566Hd A09;
        public MentionReshareModel A0C;
        public C6HY A0D;
        public C6HV A0E;
        public MontageFeedbackOverlay A0F;
        public MediaResource A0G;
        public ImmutableList A0H;
        public ImmutableMap A0I;
        public ImmutableSet A0J;
        public Integer A0K;
        public Integer A0L;
        public Integer A0M;
        public Integer A0N;
        public String A0O;
        public String A0P;
        public List A0Q;
        public Function0 A0S;
        public Function2 A0T;
        public boolean A0U;
        public boolean A0V;
        public boolean A0W;
        public boolean A0X;
        public boolean A0Y;
        public boolean A0Z;
        public boolean A0b;
        public boolean A0c;
        public boolean A0a = true;
        public C6HZ A0A = C6HZ.A05;
        public C6HU A0B = C6HU.A04;
        public List A0R = C17700kr.A00;

        public Builder() {
            EnumC131556Ha enumC131556Ha = EnumC131556Ha.A05;
            this.A07 = enumC131556Ha;
            this.A0Q = AbstractC16250gj.A1H(enumC131556Ha, EnumC131556Ha.A09);
            this.A0D = C6HY.A02;
            this.A02 = MediaPickerEnvironment.A0Q;
            RegularImmutableSet regularImmutableSet = RegularImmutableSet.A05;
            C24750yX.A0C(regularImmutableSet);
            this.A0J = regularImmutableSet;
            this.A09 = EnumC131566Hd.A03;
            this.A0U = true;
            ImmutableList immutableListM410of = ImmutableList.m410of();
            C24750yX.A0C(immutableListM410of);
            this.A0H = immutableListM410of;
            this.A0S = C142426lR.A00;
            ImmutableMap immutableMap = RegularImmutableMap.A03;
            C24750yX.A0C(immutableMap);
            this.A0I = immutableMap;
        }

        public final MontageComposerFragmentParams A00() {
            boolean z = this.A0Y;
            boolean z2 = this.A0Z;
            boolean z3 = this.A0a;
            boolean z4 = this.A0b;
            C6HZ c6hz = this.A0A;
            ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) this.A0R);
            C24750yX.A0C(immutableListCopyOf);
            EnumC131556Ha enumC131556Ha = this.A07;
            ImmutableList immutableListCopyOf2 = ImmutableList.copyOf((Collection) this.A0Q);
            C24750yX.A0C(immutableListCopyOf2);
            C6HU c6hu = this.A0B;
            C6HY c6hy = this.A0D;
            MediaPickerEnvironment mediaPickerEnvironment = this.A02;
            MediaResource mediaResource = this.A0G;
            Message message = this.A04;
            C6HV c6hv = this.A0E;
            if (c6hv == null) {
                throw AnonymousClass001.A0O();
            }
            ThreadKey threadKey = this.A05;
            String str = this.A0P;
            boolean z5 = this.A0W;
            Uri uri = this.A00;
            MentionReshareModel mentionReshareModel = this.A0C;
            boolean z6 = this.A0V;
            ThreadSummary threadSummary = this.A06;
            String str2 = this.A0O;
            Message message2 = this.A03;
            ImmutableSet immutableSet = this.A0J;
            EnumC131566Hd enumC131566Hd = this.A09;
            CameraPreviewConfig cameraPreviewConfig = this.A08;
            Integer num = this.A0L;
            Integer num2 = this.A0N;
            Integer num3 = this.A0M;
            Integer num4 = this.A0K;
            boolean z7 = this.A0U;
            ImmutableList immutableList = this.A0H;
            boolean z8 = this.A0X;
            Function0 function0 = this.A0S;
            Function2 function2 = this.A0T;
            HighlightsMomentData highlightsMomentData = this.A01;
            ImmutableMap immutableMap = this.A0I;
            MontageFeedbackOverlay montageFeedbackOverlay = this.A0F;
            boolean z9 = this.A0c;
            C24750yX.A0G(c6hz, 5);
            C24750yX.A0G(enumC131556Ha, 7);
            C24750yX.A0G(c6hu, 9);
            C24750yX.A0G(c6hy, 10);
            C24750yX.A0G(mediaPickerEnvironment, 11);
            C24750yX.A0G(immutableSet, 24);
            C24750yX.A0G(enumC131566Hd, 25);
            C24750yX.A0G(immutableList, 32);
            C24750yX.A0G(function0, 34);
            C24750yX.A0G(immutableMap, 37);
            MontageComposerFragmentParams montageComposerFragmentParams = new MontageComposerFragmentParams();
            montageComposerFragmentParams.A0Y = z;
            montageComposerFragmentParams.A0Z = z2;
            montageComposerFragmentParams.A0a = z3;
            montageComposerFragmentParams.A0b = z4;
            montageComposerFragmentParams.A0A = c6hz;
            montageComposerFragmentParams.A0I = immutableListCopyOf;
            montageComposerFragmentParams.A07 = enumC131556Ha;
            montageComposerFragmentParams.A0H = immutableListCopyOf2;
            montageComposerFragmentParams.A0B = c6hu;
            montageComposerFragmentParams.A0D = c6hy;
            montageComposerFragmentParams.A02 = mediaPickerEnvironment;
            montageComposerFragmentParams.A0G = mediaResource;
            montageComposerFragmentParams.A04 = message;
            montageComposerFragmentParams.A0E = c6hv;
            montageComposerFragmentParams.A05 = threadKey;
            montageComposerFragmentParams.A0R = str;
            montageComposerFragmentParams.A0W = z5;
            montageComposerFragmentParams.A00 = uri;
            montageComposerFragmentParams.A0C = mentionReshareModel;
            montageComposerFragmentParams.A0V = z6;
            montageComposerFragmentParams.A06 = threadSummary;
            montageComposerFragmentParams.A0Q = str2;
            montageComposerFragmentParams.A03 = message2;
            montageComposerFragmentParams.A0L = immutableSet;
            montageComposerFragmentParams.A09 = enumC131566Hd;
            montageComposerFragmentParams.A08 = cameraPreviewConfig;
            montageComposerFragmentParams.A0N = num;
            montageComposerFragmentParams.A0P = num2;
            montageComposerFragmentParams.A0O = num3;
            montageComposerFragmentParams.A0M = num4;
            montageComposerFragmentParams.A0U = z7;
            montageComposerFragmentParams.A0J = immutableList;
            montageComposerFragmentParams.A0X = z8;
            montageComposerFragmentParams.A0S = function0;
            montageComposerFragmentParams.A0T = function2;
            montageComposerFragmentParams.A01 = highlightsMomentData;
            montageComposerFragmentParams.A0K = immutableMap;
            montageComposerFragmentParams.A0F = montageFeedbackOverlay;
            montageComposerFragmentParams.A0c = z9;
            return montageComposerFragmentParams;
        }

        public final void A01(MontageComposerFragmentParams montageComposerFragmentParams) {
            C24750yX.A0G(montageComposerFragmentParams, 0);
            this.A0D = montageComposerFragmentParams.A0D;
            this.A0E = montageComposerFragmentParams.A0E;
            this.A0Y = montageComposerFragmentParams.A0Y;
            this.A0Z = montageComposerFragmentParams.A0Z;
            this.A0a = montageComposerFragmentParams.A0a;
            this.A0b = montageComposerFragmentParams.A0b;
            this.A0A = montageComposerFragmentParams.A0A;
            this.A0R = ImmutableList.copyOf((Collection) montageComposerFragmentParams.A0I);
            this.A07 = montageComposerFragmentParams.A07;
            this.A0Q = ImmutableList.copyOf((Collection) montageComposerFragmentParams.A0H);
            this.A02 = montageComposerFragmentParams.A02;
            this.A0G = montageComposerFragmentParams.A0G;
            this.A04 = montageComposerFragmentParams.A04;
            this.A05 = montageComposerFragmentParams.A05;
            this.A0P = montageComposerFragmentParams.A0R;
            this.A0W = montageComposerFragmentParams.A0W;
            this.A0B = montageComposerFragmentParams.A0B;
            this.A00 = montageComposerFragmentParams.A00;
            this.A0C = montageComposerFragmentParams.A0C;
            this.A0V = montageComposerFragmentParams.A0V;
            this.A06 = montageComposerFragmentParams.A06;
            this.A0O = montageComposerFragmentParams.A0Q;
            this.A03 = montageComposerFragmentParams.A03;
            this.A0J = montageComposerFragmentParams.A0L;
            this.A09 = montageComposerFragmentParams.A09;
            this.A08 = montageComposerFragmentParams.A08;
            this.A01 = montageComposerFragmentParams.A01;
            this.A0I = montageComposerFragmentParams.A0K;
            this.A0F = montageComposerFragmentParams.A0F;
            this.A0c = montageComposerFragmentParams.A0c;
        }

        public final void A02(ImmutableSet immutableSet) {
            if (immutableSet == null) {
                immutableSet = RegularImmutableSet.A05;
                C24750yX.A0C(immutableSet);
            }
            this.A0J = immutableSet;
        }

        public final void A03(List list) {
            C24750yX.A0G(list, 0);
            this.A0Q = list;
        }

        public final void A04(List list) {
            C24750yX.A0G(list, 0);
            this.A0R = list;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            C24750yX.A0G(parcel, 0);
            C51T.A0F(parcel, this.A0D);
            C51T.A0F(parcel, this.A0E);
            parcel.writeInt(this.A0Y ? 1 : 0);
            parcel.writeInt(this.A0Z ? 1 : 0);
            parcel.writeInt(this.A0a ? 1 : 0);
            parcel.writeInt(this.A0b ? 1 : 0);
            C51T.A0F(parcel, this.A0A);
            C51T.A09(parcel, C1C4.A02(AbstractC93734aB.A0x(), this.A0R));
            C51T.A0F(parcel, this.A07);
            C51T.A09(parcel, C1C4.A02(AbstractC93734aB.A0x(), this.A0Q));
            parcel.writeParcelable(this.A02, i);
            parcel.writeParcelable(this.A0G, i);
            parcel.writeParcelable(this.A04, i);
            parcel.writeParcelable(this.A05, i);
            parcel.writeString(this.A0P);
            parcel.writeInt(this.A0W ? 1 : 0);
            C51T.A0F(parcel, this.A0B);
            parcel.writeParcelable(this.A00, i);
            parcel.writeParcelable(this.A0C, i);
            parcel.writeInt(this.A0V ? 1 : 0);
            parcel.writeParcelable(this.A06, i);
            parcel.writeString(this.A0O);
            parcel.writeParcelable(this.A03, i);
            C51T.A09(parcel, this.A0J.asList());
            C51T.A0F(parcel, this.A09);
            parcel.writeParcelable(this.A08, i);
            parcel.writeInt(this.A0U ? 1 : 0);
            parcel.writeList(this.A0H);
            parcel.writeInt(this.A0X ? 1 : 0);
            parcel.writeParcelable(this.A01, i);
            ImmutableMap immutableMap = this.A0I;
            if (immutableMap == null) {
                Preconditions.checkNotNull(immutableMap);
                throw C0RU.createAndThrow();
            }
            parcel.writeMap(immutableMap);
            parcel.writeParcelable(this.A0F, i);
            parcel.writeInt(this.A0c ? 1 : 0);
        }
    }

    public final Builder A00() {
        Builder builder = new Builder();
        C6HY c6hy = this.A0D;
        if (c6hy == null) {
            c6hy = C6HY.A02;
        }
        builder.A0D = c6hy;
        builder.A0E = this.A0E;
        builder.A0Y = this.A0Y;
        builder.A0Z = this.A0Z;
        builder.A0a = this.A0a;
        C6HZ c6hz = this.A0A;
        if (c6hz == null) {
            c6hz = C6HZ.A05;
        }
        builder.A0A = c6hz;
        builder.A04(this.A0I);
        EnumC131556Ha enumC131556Ha = this.A07;
        if (enumC131556Ha == null) {
            enumC131556Ha = EnumC131556Ha.A04;
        }
        builder.A07 = enumC131556Ha;
        builder.A03(this.A0H);
        MediaPickerEnvironment mediaPickerEnvironment = this.A02;
        if (mediaPickerEnvironment == null) {
            mediaPickerEnvironment = MediaPickerEnvironment.A0Q;
        }
        builder.A02 = mediaPickerEnvironment;
        builder.A0G = this.A0G;
        builder.A04 = this.A04;
        builder.A05 = this.A05;
        builder.A0P = this.A0R;
        builder.A0W = this.A0W;
        C6HU c6hu = this.A0B;
        if (c6hu == null) {
            c6hu = C6HU.A04;
        }
        builder.A0B = c6hu;
        builder.A00 = this.A00;
        builder.A0C = this.A0C;
        builder.A0V = this.A0V;
        builder.A06 = this.A06;
        builder.A0O = this.A0Q;
        builder.A03 = this.A03;
        builder.A02(this.A0L);
        EnumC131566Hd enumC131566Hd = this.A09;
        C24750yX.A0G(enumC131566Hd, 0);
        builder.A09 = enumC131566Hd;
        builder.A08 = this.A08;
        builder.A0L = this.A0N;
        builder.A0N = this.A0P;
        builder.A0M = this.A0O;
        builder.A0K = this.A0M;
        builder.A0U = this.A0U;
        ImmutableList immutableList = this.A0J;
        C24750yX.A0G(immutableList, 0);
        builder.A0H = immutableList;
        builder.A0X = this.A0X;
        Function0 function0 = this.A0S;
        C24750yX.A0G(function0, 0);
        builder.A0S = function0;
        builder.A0T = this.A0T;
        builder.A01 = this.A01;
        ImmutableMap immutableMap = this.A0K;
        C24750yX.A0G(immutableMap, 0);
        builder.A0I = immutableMap;
        builder.A0F = this.A0F;
        return builder;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MontageComposerFragmentParams) {
                MontageComposerFragmentParams montageComposerFragmentParams = (MontageComposerFragmentParams) obj;
                if (this.A0Y != montageComposerFragmentParams.A0Y || this.A0Z != montageComposerFragmentParams.A0Z || this.A0a != montageComposerFragmentParams.A0a || this.A0b != montageComposerFragmentParams.A0b || this.A0A != montageComposerFragmentParams.A0A || !C24750yX.areEqual(this.A0I, montageComposerFragmentParams.A0I) || this.A07 != montageComposerFragmentParams.A07 || !C24750yX.areEqual(this.A0H, montageComposerFragmentParams.A0H) || this.A0B != montageComposerFragmentParams.A0B || this.A0D != montageComposerFragmentParams.A0D || !C24750yX.areEqual(this.A02, montageComposerFragmentParams.A02) || !C24750yX.areEqual(this.A0G, montageComposerFragmentParams.A0G) || !C24750yX.areEqual(this.A04, montageComposerFragmentParams.A04) || this.A0E != montageComposerFragmentParams.A0E || !C24750yX.areEqual(this.A05, montageComposerFragmentParams.A05) || !C24750yX.areEqual(this.A0R, montageComposerFragmentParams.A0R) || this.A0W != montageComposerFragmentParams.A0W || !C24750yX.areEqual(this.A00, montageComposerFragmentParams.A00) || !C24750yX.areEqual(this.A0C, montageComposerFragmentParams.A0C) || this.A0V != montageComposerFragmentParams.A0V || !C24750yX.areEqual(this.A06, montageComposerFragmentParams.A06) || !C24750yX.areEqual(this.A0Q, montageComposerFragmentParams.A0Q) || !C24750yX.areEqual(this.A03, montageComposerFragmentParams.A03) || !C24750yX.areEqual(this.A0L, montageComposerFragmentParams.A0L) || this.A09 != montageComposerFragmentParams.A09 || !C24750yX.areEqual(this.A08, montageComposerFragmentParams.A08) || !C24750yX.areEqual(this.A0N, montageComposerFragmentParams.A0N) || !C24750yX.areEqual(this.A0P, montageComposerFragmentParams.A0P) || !C24750yX.areEqual(this.A0O, montageComposerFragmentParams.A0O) || !C24750yX.areEqual(this.A0M, montageComposerFragmentParams.A0M) || this.A0U != montageComposerFragmentParams.A0U || !C24750yX.areEqual(this.A0J, montageComposerFragmentParams.A0J) || this.A0X != montageComposerFragmentParams.A0X || !C24750yX.areEqual(this.A0S, montageComposerFragmentParams.A0S) || !C24750yX.areEqual(this.A0T, montageComposerFragmentParams.A0T) || !C24750yX.areEqual(this.A01, montageComposerFragmentParams.A01) || !C24750yX.areEqual(this.A0K, montageComposerFragmentParams.A0K) || !C24750yX.areEqual(this.A0F, montageComposerFragmentParams.A0F) || this.A0c != montageComposerFragmentParams.A0c) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00((AnonymousClass002.A03(this.A0K, (((AnonymousClass002.A03(this.A0S, AbstractC56782gY.A01(AnonymousClass002.A03(this.A0J, AbstractC56782gY.A01((((((((((AnonymousClass002.A03(this.A09, AnonymousClass002.A03(this.A0L, (((((AbstractC56782gY.A01((((AbstractC56782gY.A01((((AnonymousClass002.A03(this.A0E, (((AnonymousClass002.A03(this.A02, AnonymousClass002.A03(this.A0D, AnonymousClass002.A03(this.A0B, AnonymousClass002.A03(this.A0H, AnonymousClass002.A03(this.A07, AnonymousClass002.A03(this.A0I, AnonymousClass002.A03(this.A0A, AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC93734aB.A06(this.A0Y), this.A0Z), this.A0a), this.A0b)))))))) + AnonymousClass001.A00(this.A0G)) * 31) + AnonymousClass001.A00(this.A04)) * 31) + AnonymousClass001.A00(this.A05)) * 31) + C18P.A05(this.A0R)) * 31, this.A0W) + AnonymousClass001.A00(this.A00)) * 31) + AnonymousClass001.A00(this.A0C)) * 31, this.A0V) + AnonymousClass001.A00(this.A06)) * 31) + C18P.A05(this.A0Q)) * 31) + AnonymousClass001.A00(this.A03)) * 31)) + AnonymousClass001.A00(this.A08)) * 31) + AnonymousClass001.A00(this.A0N)) * 31) + AnonymousClass001.A00(this.A0P)) * 31) + AnonymousClass001.A00(this.A0O)) * 31) + AnonymousClass001.A00(this.A0M)) * 31, this.A0U)), this.A0X)) + AnonymousClass001.A00(this.A0T)) * 31) + AnonymousClass001.A00(this.A01)) * 31) + AbstractC93734aB.A02(this.A0F)) * 31, this.A0c);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        C51T.A0F(parcel, this.A0D);
        C51T.A0F(parcel, this.A0E);
        parcel.writeInt(this.A0Y ? 1 : 0);
        parcel.writeInt(this.A0Z ? 1 : 0);
        parcel.writeInt(this.A0a ? 1 : 0);
        parcel.writeInt(this.A0b ? 1 : 0);
        C51T.A0F(parcel, this.A0A);
        C51T.A09(parcel, ImmutableList.copyOf((Collection) this.A0I));
        C51T.A0F(parcel, this.A07);
        C51T.A09(parcel, ImmutableList.copyOf((Collection) this.A0H));
        parcel.writeParcelable(this.A02, i);
        parcel.writeParcelable(this.A0G, i);
        parcel.writeParcelable(this.A04, i);
        parcel.writeParcelable(this.A05, i);
        parcel.writeString(this.A0R);
        parcel.writeInt(this.A0W ? 1 : 0);
        C51T.A0F(parcel, this.A0B);
        parcel.writeParcelable(this.A00, i);
        parcel.writeParcelable(this.A0C, i);
        parcel.writeInt(this.A0V ? 1 : 0);
        parcel.writeParcelable(this.A06, i);
        parcel.writeString(this.A0Q);
        parcel.writeParcelable(this.A03, i);
        C51T.A09(parcel, this.A0L.asList());
        C51T.A0F(parcel, this.A09);
        parcel.writeParcelable(this.A08, i);
        C51T.A0G(parcel, this.A0N);
        C51T.A0G(parcel, this.A0P);
        C51T.A0G(parcel, this.A0O);
        C51T.A0G(parcel, this.A0M);
        parcel.writeInt(this.A0U ? 1 : 0);
        parcel.writeList(this.A0J);
        parcel.writeInt(this.A0X ? 1 : 0);
        parcel.writeParcelable(this.A01, i);
        ImmutableMap immutableMap = this.A0K;
        if (immutableMap == null) {
            Preconditions.checkNotNull(immutableMap);
            throw C0RU.createAndThrow();
        }
        parcel.writeMap(immutableMap);
        parcel.writeParcelable(this.A0F, i);
        parcel.writeInt(this.A0c ? 1 : 0);
    }
}
