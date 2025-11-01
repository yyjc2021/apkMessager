package p000X;

import com.facebook.messaging.model.messages.ParticipantInfo;
import com.google.common.base.MoreObjects;
import com.google.common.collect.ImmutableList;

/* renamed from: X.5TN */
/* loaded from: classes4.dex */
public final class C5TN extends C53062Yh {
    public final long A00;
    public final ParticipantInfo A01;

    public C5TN(ParticipantInfo participantInfo, ImmutableList immutableList, String str, long j) {
        super(immutableList, str);
        this.A01 = participantInfo;
        this.A00 = j;
    }

    @Override // p000X.C53062Yh
    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(C5TN.class);
        stringHelper.add("name", this.A03);
        stringHelper.add("memberNames", this.A02);
        ParticipantInfo participantInfo = this.A01;
        stringHelper.add("canonicalThreadParticipantInfo", participantInfo);
        stringHelper.add("canonicalThreadParticipantLastReadTime", participantInfo != null ? this.A00 : -1L);
        return C24750yX.A03(stringHelper);
    }
}
