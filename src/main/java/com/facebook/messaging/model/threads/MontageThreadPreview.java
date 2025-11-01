package com.facebook.messaging.model.threads;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.montage.model.montagemetadata.MontageMetadata;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import p000X.AbstractC22364AkP;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2A9;
import p000X.C51T;
import p000X.EDQ;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class MontageThreadPreview implements Parcelable {
    public static final Parcelable.Creator CREATOR = EDQ.A00(44);
    public long A00;
    public Attachment A01;
    public C2A9 A02;
    public ParticipantInfo A03;
    public MontageMetadata A04;
    public MediaResource A05;
    public String A06;
    public String A07;
    public String A08;

    public MontageThreadPreview(Attachment attachment, C2A9 c2a9, ParticipantInfo participantInfo, MontageMetadata montageMetadata, MediaResource mediaResource, String str, String str2, String str3, long j) {
        this.A00 = j;
        this.A06 = str;
        this.A02 = c2a9;
        this.A03 = participantInfo;
        this.A01 = attachment;
        this.A07 = str2;
        this.A08 = str3;
        this.A05 = mediaResource;
        this.A04 = montageMetadata;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.A0T(this, obj)) {
                MontageThreadPreview montageThreadPreview = (MontageThreadPreview) obj;
                if (this.A00 == montageThreadPreview.A00 && C24750yX.areEqual(this.A06, montageThreadPreview.A06)) {
                    Attachment attachment = this.A01;
                    Attachment attachment2 = montageThreadPreview.A01;
                    if (attachment != null) {
                        if (attachment.equals(attachment2)) {
                        }
                    } else if (attachment2 != null) {
                        return false;
                    }
                    String str = this.A07;
                    String str2 = montageThreadPreview.A07;
                    if (str != null) {
                        if (!str.equals(str2)) {
                            return false;
                        }
                    } else if (str2 != null) {
                        return false;
                    }
                    if (this.A02 == montageThreadPreview.A02) {
                        MediaResource mediaResource = this.A05;
                        MediaResource mediaResource2 = montageThreadPreview.A05;
                        if (mediaResource != null) {
                            if (!mediaResource.equals(mediaResource2)) {
                                return false;
                            }
                        } else if (mediaResource2 != null) {
                            return false;
                        }
                        if (C24750yX.areEqual(this.A03, montageThreadPreview.A03)) {
                            MontageMetadata montageMetadata = this.A04;
                            MontageMetadata montageMetadata2 = montageThreadPreview.A04;
                            if (montageMetadata != null) {
                                if (!montageMetadata.equals(montageMetadata2)) {
                                    return false;
                                }
                            } else if (montageMetadata2 != null) {
                                return false;
                            }
                            String str3 = this.A08;
                            String str4 = montageThreadPreview.A08;
                            if (str3 != null) {
                                return str3.equals(str4);
                            }
                            if (str4 == null) {
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = (((AnonymousClass002.A03(this.A02, (((((AbstractC22364AkP.A00(this.A00, AbstractC93734aB.A03(this.A06)) + AnonymousClass001.A03(this.A01)) * 31) + C18P.A06(this.A07)) * 31) + C18P.A06(this.A08)) * 31) + AnonymousClass001.A03(this.A05)) * 31) + AnonymousClass001.A03(this.A03)) * 31;
        MontageMetadata montageMetadata = this.A04;
        return iA03 + (montageMetadata != null ? montageMetadata.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeLong(this.A00);
        parcel.writeString(this.A06);
        parcel.writeParcelable(this.A01, i);
        parcel.writeString(this.A07);
        parcel.writeString(this.A08);
        C51T.A0F(parcel, this.A02);
        parcel.writeParcelable(this.A05, i);
        parcel.writeParcelable(this.A03, i);
        parcel.writeParcelable(this.A04, i);
    }
}
