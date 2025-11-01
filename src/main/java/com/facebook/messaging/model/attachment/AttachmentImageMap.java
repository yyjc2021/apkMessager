package com.facebook.messaging.model.attachment;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.base.Objects;
import com.google.common.collect.ImmutableMap;
import dalvik.annotation.optimization.NeverInline;
import java.util.Arrays;
import java.util.Map;
import p000X.C2d6;
import p000X.C61592qo;
import p000X.C8VT;
import p000X.G0S;

/* loaded from: classes2.dex */
public final class AttachmentImageMap implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C61592qo(27);
    public final C8VT A00;
    public final ImmutableMap A01;

    public AttachmentImageMap(C8VT c8vt, Map map) {
        this.A01 = ImmutableMap.copyOf(map);
        this.A00 = c8vt;
    }

    @NeverInline
    public AttachmentImageMap(Parcel parcel) {
        this.A01 = ImmutableMap.copyOf((Map) parcel.readHashMap(C2d6.class.getClassLoader()));
        this.A00 = C8VT.A00(parcel.readString());
    }

    public ImageUrl A00(C2d6 c2d6) {
        return (ImageUrl) this.A01.get(c2d6);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                AttachmentImageMap attachmentImageMap = (AttachmentImageMap) obj;
                if (!Objects.equal(this.A01, attachmentImageMap.A01) || !Objects.equal(this.A00, attachmentImageMap.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A01, this.A00});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeMap(this.A01);
        C8VT c8vt = this.A00;
        parcel.writeString(c8vt != null ? c8vt.stringValue : null);
    }

    public AttachmentImageMap(G0S g0s) {
        this.A01 = ImmutableMap.copyOf(g0s.A01);
        this.A00 = g0s.A00;
    }
}
