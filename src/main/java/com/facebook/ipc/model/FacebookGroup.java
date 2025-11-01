package com.facebook.ipc.model;

import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.C54143QqF;

@AutoGenJsonDeserializer(baseDeserializer = "FacebookProfileDeserializer")
@JsonSerialize(using = FacebookProfileSerializer.class)
/* loaded from: classes9.dex */
public class FacebookGroup extends FacebookProfile {
    public static final Parcelable.Creator CREATOR = new C54143QqF(93);

    @Override // com.facebook.ipc.model.FacebookProfile
    public boolean equals(Object obj) {
        return (obj instanceof FacebookGroup) && this.mId == ((FacebookProfile) obj).mId;
    }
}
