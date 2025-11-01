package com.facebook.rsys.cowatch.gen;

import com.facebook.djinni.msys.infra.McfReference;
import java.util.ArrayList;
import p000X.AbstractC165627oS;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C18O;
import p000X.InterfaceC881448s;
import p000X.S1J;

/* loaded from: classes11.dex */
public class CowatchAddMediaDialogPrefetchModel {
    public static InterfaceC881448s CONVERTER = S1J.A00(13);
    public static long sMcfTypeId;
    public final ArrayList logs;
    public final int pageToPrefetch;

    public CowatchAddMediaDialogPrefetchModel(ArrayList arrayList, int i) {
        AbstractC165627oS.A1Q(arrayList, i);
        this.logs = arrayList;
        this.pageToPrefetch = i;
    }

    public static native CowatchAddMediaDialogPrefetchModel createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CowatchAddMediaDialogPrefetchModel) {
                CowatchAddMediaDialogPrefetchModel cowatchAddMediaDialogPrefetchModel = (CowatchAddMediaDialogPrefetchModel) obj;
                if (!this.logs.equals(cowatchAddMediaDialogPrefetchModel.logs) || this.pageToPrefetch != cowatchAddMediaDialogPrefetchModel.pageToPrefetch) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A03(this.logs, 527) + this.pageToPrefetch;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CowatchAddMediaDialogPrefetchModel{logs=");
        sbA0k.append(this.logs);
        sbA0k.append(",pageToPrefetch=");
        sbA0k.append(this.pageToPrefetch);
        return C18O.A0n(sbA0k);
    }
}
