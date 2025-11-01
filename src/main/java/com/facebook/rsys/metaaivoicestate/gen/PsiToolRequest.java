package com.facebook.rsys.metaaivoicestate.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC165637oT;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C18P;
import p000X.InterfaceC881448s;
import p000X.S1J;

/* loaded from: classes11.dex */
public class PsiToolRequest {
    public static InterfaceC881448s CONVERTER = S1J.A00(69);
    public static long sMcfTypeId;
    public final PsiToolQueryPlan psiToolQueryPlan;
    public final String requestId;
    public final String turnId;

    public PsiToolRequest(String str, String str2, PsiToolQueryPlan psiToolQueryPlan) {
        this.turnId = str;
        this.requestId = str2;
        this.psiToolQueryPlan = psiToolQueryPlan;
    }

    public static native PsiToolRequest createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof PsiToolRequest) {
                PsiToolRequest psiToolRequest = (PsiToolRequest) obj;
                String str = this.turnId;
                String str2 = psiToolRequest.turnId;
                if (str != null ? str.equals(str2) : str2 == null) {
                    String str3 = this.requestId;
                    String str4 = psiToolRequest.requestId;
                    if (str3 == null) {
                        if (str4 != null) {
                            return false;
                        }
                    } else if (str3.equals(str4)) {
                    }
                    PsiToolQueryPlan psiToolQueryPlan = this.psiToolQueryPlan;
                    PsiToolQueryPlan psiToolQueryPlan2 = psiToolRequest.psiToolQueryPlan;
                    if (psiToolQueryPlan == null) {
                        if (psiToolQueryPlan2 != null) {
                            return false;
                        }
                    } else if (psiToolQueryPlan.equals(psiToolQueryPlan2)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((527 + C18P.A05(this.turnId)) * 31) + C18P.A05(this.requestId)) * 31) + AbstractC93734aB.A02(this.psiToolQueryPlan);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("PsiToolRequest{turnId=");
        sbA0k.append(this.turnId);
        sbA0k.append(",requestId=");
        sbA0k.append(this.requestId);
        sbA0k.append(",psiToolQueryPlan=");
        return AbstractC165637oT.A0v(this.psiToolQueryPlan, sbA0k);
    }
}
