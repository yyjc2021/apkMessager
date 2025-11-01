package com.meta.metaai.shared.litho.p129ui.feedback;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.meta.metaai.shared.feedback.model.FeedbackSuggestionPreviewState;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC165637oT;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22364AkP;
import p000X.AbstractC36440HSv;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.AnonymousClass473;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C42123Jvq;
import p000X.InterfaceC30062E6z;
import p000X.JGS;

/* loaded from: classes8.dex */
public final class FeedbackFragmentArgs implements Parcelable, InterfaceC30062E6z {
    public static final Parcelable.Creator CREATOR = C42123Jvq.A00(79);
    public final AnonymousClass473 A00;
    public final FeedbackSuggestionPreviewState A01;
    public final Integer A02;
    public final Integer A03;
    public final List A04;

    @NeverInline
    public FeedbackFragmentArgs(AnonymousClass473 anonymousClass473, FeedbackSuggestionPreviewState feedbackSuggestionPreviewState, Integer num, Integer num2, List list) {
        AbstractC165637oT.A1P(anonymousClass473, num, list);
        this.A00 = anonymousClass473;
        this.A03 = num;
        this.A01 = feedbackSuggestionPreviewState;
        this.A04 = list;
        this.A02 = num2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof FeedbackFragmentArgs) {
                FeedbackFragmentArgs feedbackFragmentArgs = (FeedbackFragmentArgs) obj;
                if (!C24750yX.areEqual(this.A00, feedbackFragmentArgs.A00) || this.A03 != feedbackFragmentArgs.A03 || !C24750yX.areEqual(this.A01, feedbackFragmentArgs.A01) || !C24750yX.areEqual(this.A04, feedbackFragmentArgs.A04) || !C24750yX.areEqual(this.A02, feedbackFragmentArgs.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA06 = C18N.A06(this.A00);
        Integer num = this.A03;
        return AnonymousClass002.A03(this.A04, (AbstractC36440HSv.A0A(num, num.intValue() != 0 ? "FEEDBACK" : "REASON", iA06) + AnonymousClass001.A00(this.A01)) * 31) + AbstractC93734aB.A02(this.A02);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("FeedbackFragmentArgs(foaUserSession=");
        sbA0k.append(this.A00);
        sbA0k.append(", type=");
        sbA0k.append(this.A03.intValue() != 0 ? "FEEDBACK" : "REASON");
        sbA0k.append(", suggestionPreviewState=");
        sbA0k.append(this.A01);
        sbA0k.append(", feedbackBadOptions=");
        sbA0k.append(this.A04);
        sbA0k.append(", disclaimerTextResId=");
        return AnonymousClass001.A0a(this.A02, sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        AnonymousClass473 anonymousClass473 = this.A00;
        Bundle bundleA0G = C18N.A0G();
        JGS.A00(bundleA0G, anonymousClass473);
        parcel.writeBundle(bundleA0G);
        parcel.writeString(this.A03.intValue() != 0 ? "FEEDBACK" : "REASON");
        parcel.writeParcelable(this.A01, i);
        Iterator itA12 = AbstractC22359AkK.A12(parcel, this.A04);
        while (itA12.hasNext()) {
            AbstractC22356AkH.A14(parcel, itA12, i);
        }
        parcel.writeInt(AbstractC22364AkP.A01(parcel, this.A02));
    }
}
