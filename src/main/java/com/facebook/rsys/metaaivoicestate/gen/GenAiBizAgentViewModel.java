package com.facebook.rsys.metaaivoicestate.gen;

import com.facebook.djinni.msys.infra.McfReference;
import java.util.ArrayList;
import java.util.Arrays;
import p000X.AbstractC165647oU;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C1RM;
import p000X.C51284OpR;
import p000X.InterfaceC881448s;

/* loaded from: classes10.dex */
public class GenAiBizAgentViewModel {
    public static InterfaceC881448s CONVERTER = C51284OpR.A00(20);
    public static long sMcfTypeId;
    public final ArrayList appClientActions;
    public final String feMessage;
    public final byte[] feOmnibotMessage;
    public final ArrayList relatedProductIds;

    public GenAiBizAgentViewModel(ArrayList arrayList, ArrayList arrayList2, byte[] bArr, String str) {
        C1RM.A00(arrayList);
        C1RM.A00(arrayList2);
        this.relatedProductIds = arrayList;
        this.appClientActions = arrayList2;
        this.feOmnibotMessage = bArr;
        this.feMessage = str;
    }

    public static native GenAiBizAgentViewModel createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof GenAiBizAgentViewModel) {
                GenAiBizAgentViewModel genAiBizAgentViewModel = (GenAiBizAgentViewModel) obj;
                if (this.relatedProductIds.equals(genAiBizAgentViewModel.relatedProductIds) && this.appClientActions.equals(genAiBizAgentViewModel.appClientActions)) {
                    byte[] bArr = this.feOmnibotMessage;
                    byte[] bArr2 = genAiBizAgentViewModel.feOmnibotMessage;
                    if (bArr != null ? Arrays.equals(bArr, bArr2) : bArr2 == null) {
                        String str = this.feMessage;
                        String str2 = genAiBizAgentViewModel.feMessage;
                        if (str == null) {
                            if (str2 != null) {
                                return false;
                            }
                        } else if (str.equals(str2)) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AnonymousClass002.A03(this.appClientActions, AnonymousClass002.A03(this.relatedProductIds, 527)) + AnonymousClass001.A00(this.feOmnibotMessage)) * 31) + AbstractC93734aB.A04(this.feMessage);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("GenAiBizAgentViewModel{relatedProductIds=");
        sbA0k.append(this.relatedProductIds);
        sbA0k.append(",appClientActions=");
        sbA0k.append(this.appClientActions);
        sbA0k.append(",feOmnibotMessage=");
        sbA0k.append(this.feOmnibotMessage);
        sbA0k.append(",feMessage=");
        return AbstractC165647oU.A0b(this.feMessage, sbA0k);
    }
}
