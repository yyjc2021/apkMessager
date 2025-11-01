package com.facebook.rsys.cowatch.gen;

import com.facebook.djinni.msys.infra.McfReference;
import java.util.ArrayList;
import p000X.AbstractC165637oT;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C18N;
import p000X.C1RM;
import p000X.C36502HVw;
import p000X.InterfaceC881448s;

/* loaded from: classes8.dex */
public class CowatchSuggestedContentQueueModel {
    public static InterfaceC881448s CONVERTER = new C36502HVw(11);
    public static long sMcfTypeId;
    public final ArrayList nextMediaInfoModels;
    public final ArrayList previousMediaInfoModels;

    public CowatchSuggestedContentQueueModel(ArrayList arrayList, ArrayList arrayList2) {
        C1RM.A00(arrayList);
        C1RM.A00(arrayList2);
        this.previousMediaInfoModels = arrayList;
        this.nextMediaInfoModels = arrayList2;
    }

    public static native CowatchSuggestedContentQueueModel createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CowatchSuggestedContentQueueModel) {
                CowatchSuggestedContentQueueModel cowatchSuggestedContentQueueModel = (CowatchSuggestedContentQueueModel) obj;
                if (!this.previousMediaInfoModels.equals(cowatchSuggestedContentQueueModel.previousMediaInfoModels) || !this.nextMediaInfoModels.equals(cowatchSuggestedContentQueueModel.nextMediaInfoModels)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.nextMediaInfoModels, AnonymousClass002.A03(this.previousMediaInfoModels, 527));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CowatchSuggestedContentQueueModel{previousMediaInfoModels=");
        sbA0k.append(this.previousMediaInfoModels);
        sbA0k.append(",nextMediaInfoModels=");
        return AbstractC165637oT.A0v(this.nextMediaInfoModels, sbA0k);
    }
}
