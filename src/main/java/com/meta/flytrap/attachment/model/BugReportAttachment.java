package com.meta.flytrap.attachment.model;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import dalvik.annotation.optimization.NeverInline;
import java.io.File;
import kotlinx.serialization.Serializable;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22363AkO;
import p000X.AbstractC36440HSv;
import p000X.AbstractC44814L6t;
import p000X.AbstractC44815L6u;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C0AK;
import p000X.C18N;
import p000X.C18O;
import p000X.C18Q;
import p000X.C24750yX;
import p000X.C42123Jvq;
import p000X.C47R;
import p000X.C50252OIo;
import redex.C$StoreFenceHelper;

@Serializable
/* loaded from: classes9.dex */
public final class BugReportAttachment implements Parcelable {
    public BugReportAttachmentMediaSource A00;
    public BugReportAttachmentMediaType A01;
    public String A02;
    public String A03;
    public boolean A04;
    public static final Companion Companion = new Companion();
    public static final Parcelable.Creator CREATOR = new C42123Jvq(8);
    public static final C47R[] A05 = AbstractC44815L6u.A1a();

    public final class Companion {
        public static final BugReportAttachment A00(Uri uri, BugReportAttachmentMediaSource bugReportAttachmentMediaSource, BugReportAttachmentMediaType bugReportAttachmentMediaType, String str) {
            Object objA0u;
            C24750yX.A0G(uri, 0);
            C18Q.A0W(str, bugReportAttachmentMediaType, bugReportAttachmentMediaSource);
            try {
                objA0u = AbstractC44814L6t.A0g(uri.toString());
            } catch (Throwable th) {
                objA0u = AbstractC22352AkD.A0u(th);
            }
            if (objA0u instanceof C0AK) {
                objA0u = null;
            }
            File file = (File) objA0u;
            if (file != null) {
                return new BugReportAttachment(bugReportAttachmentMediaSource, bugReportAttachmentMediaType, file, str);
            }
            return null;
        }

        public final C47R serializer() {
            return C50252OIo.A00;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BugReportAttachment(BugReportAttachmentMediaSource bugReportAttachmentMediaSource, BugReportAttachmentMediaType bugReportAttachmentMediaType, File file, String str) {
        C18O.A1M(str, 2, bugReportAttachmentMediaSource);
        String path = file.getPath();
        C24750yX.A0C(path);
        this(bugReportAttachmentMediaSource, bugReportAttachmentMediaType, path, str, true);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @NeverInline
    public final Uri A00() {
        Uri uriFromFile = Uri.fromFile(AnonymousClass001.A0G(this.A03));
        C24750yX.A0C(uriFromFile);
        return uriFromFile;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BugReportAttachment) {
                BugReportAttachment bugReportAttachment = (BugReportAttachment) obj;
                if (!C24750yX.areEqual(this.A03, bugReportAttachment.A03) || !C24750yX.areEqual(this.A02, bugReportAttachment.A02) || this.A01 != bugReportAttachment.A01 || this.A00 != bugReportAttachment.A00 || this.A04 != bugReportAttachment.A04) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AnonymousClass002.A03(this.A00, AnonymousClass002.A03(this.A01, AnonymousClass001.A04(this.A02, AbstractC93734aB.A03(this.A03)))), this.A04);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("BugReportAttachment(path=");
        sbA0k.append(this.A03);
        sbA0k.append(", generatorName=");
        sbA0k.append(this.A02);
        sbA0k.append(", mediaType=");
        sbA0k.append(this.A01);
        sbA0k.append(", mediaSource=");
        sbA0k.append(this.A00);
        sbA0k.append(", async=");
        return AbstractC36440HSv.A0i(sbA0k, this.A04);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A03);
        parcel.writeString(this.A02);
        C18N.A1D(parcel, this.A01);
        this.A00.writeToParcel(parcel, i);
        parcel.writeInt(this.A04 ? 1 : 0);
    }

    public BugReportAttachment(BugReportAttachmentMediaSource bugReportAttachmentMediaSource, BugReportAttachmentMediaType bugReportAttachmentMediaType, String str, String str2, boolean z) {
        AbstractC22363AkO.A1U(str, str2, bugReportAttachmentMediaType, bugReportAttachmentMediaSource);
        this.A03 = str;
        this.A02 = str2;
        this.A01 = bugReportAttachmentMediaType;
        this.A00 = bugReportAttachmentMediaSource;
        this.A04 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
