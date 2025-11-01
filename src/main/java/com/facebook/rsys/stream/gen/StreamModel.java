package com.facebook.rsys.stream.gen;

import com.facebook.djinni.msys.infra.McfReference;
import java.util.ArrayList;
import java.util.HashSet;
import p000X.AbstractC165617oR;
import p000X.AbstractC165637oT;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C187028r1;
import p000X.C18N;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public class StreamModel {
    public static InterfaceC881448s CONVERTER = C187028r1.A00(77);
    public static long sMcfTypeId;
    public final HashSet allowedCustomVideoContentTypes;
    public final ArrayList localVideoStreams;

    @Deprecated
    public final HashSet processedUserIds;

    @Deprecated
    public final ArrayList supportedCustomVideoCodecs;

    public StreamModel(ArrayList arrayList, HashSet hashSet, HashSet hashSet2, ArrayList arrayList2) {
        AbstractC165617oR.A1Y(hashSet, hashSet2, arrayList2);
        this.supportedCustomVideoCodecs = arrayList;
        this.allowedCustomVideoContentTypes = hashSet;
        this.processedUserIds = hashSet2;
        this.localVideoStreams = arrayList2;
    }

    public static native StreamModel createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof StreamModel) {
                StreamModel streamModel = (StreamModel) obj;
                ArrayList arrayList = this.supportedCustomVideoCodecs;
                ArrayList arrayList2 = streamModel.supportedCustomVideoCodecs;
                if (arrayList != null ? arrayList.equals(arrayList2) : arrayList2 == null) {
                    if (!this.allowedCustomVideoContentTypes.equals(streamModel.allowedCustomVideoContentTypes) || !this.processedUserIds.equals(streamModel.processedUserIds) || !this.localVideoStreams.equals(streamModel.localVideoStreams)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.localVideoStreams, AnonymousClass002.A03(this.processedUserIds, AnonymousClass002.A03(this.allowedCustomVideoContentTypes, (527 + AnonymousClass001.A00(this.supportedCustomVideoCodecs)) * 31)));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("StreamModel{supportedCustomVideoCodecs=");
        sbA0k.append(this.supportedCustomVideoCodecs);
        sbA0k.append(",allowedCustomVideoContentTypes=");
        sbA0k.append(this.allowedCustomVideoContentTypes);
        sbA0k.append(",processedUserIds=");
        sbA0k.append(this.processedUserIds);
        sbA0k.append(",localVideoStreams=");
        return AbstractC165637oT.A0v(this.localVideoStreams, sbA0k);
    }
}
