package com.facebook.rsys.voiceads.gen;

import com.facebook.djinni.msys.infra.McfReference;
import java.util.ArrayList;
import p000X.AbstractC165637oT;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C18P;
import p000X.C1RM;
import p000X.C51284OpR;
import p000X.InterfaceC881448s;

/* loaded from: classes10.dex */
public class AdContext {
    public static InterfaceC881448s CONVERTER = C51284OpR.A00(41);
    public static long sMcfTypeId;
    public final String adId;
    public final String conversationStarterPrompt;
    public final String conversationStarterResponse;
    public final ArrayList pillProductIds;
    public final ArrayList productIds;

    public AdContext(String str, String str2, String str3, ArrayList arrayList, ArrayList arrayList2) {
        C1RM.A00(str);
        this.adId = str;
        this.conversationStarterPrompt = str2;
        this.conversationStarterResponse = str3;
        this.productIds = arrayList;
        this.pillProductIds = arrayList2;
    }

    public static native AdContext createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AdContext) {
                AdContext adContext = (AdContext) obj;
                if (this.adId.equals(adContext.adId)) {
                    String str = this.conversationStarterPrompt;
                    String str2 = adContext.conversationStarterPrompt;
                    if (str != null ? str.equals(str2) : str2 == null) {
                        String str3 = this.conversationStarterResponse;
                        String str4 = adContext.conversationStarterResponse;
                        if (str3 == null) {
                            if (str4 != null) {
                                return false;
                            }
                        } else if (str3.equals(str4)) {
                        }
                        ArrayList arrayList = this.productIds;
                        ArrayList arrayList2 = adContext.productIds;
                        if (arrayList == null) {
                            if (arrayList2 != null) {
                                return false;
                            }
                        } else if (arrayList.equals(arrayList2)) {
                        }
                        ArrayList arrayList3 = this.pillProductIds;
                        ArrayList arrayList4 = adContext.pillProductIds;
                        if (arrayList3 == null) {
                            if (arrayList4 != null) {
                                return false;
                            }
                        } else if (arrayList3.equals(arrayList4)) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((AnonymousClass001.A04(this.adId, 527) + C18P.A05(this.conversationStarterPrompt)) * 31) + C18P.A05(this.conversationStarterResponse)) * 31) + AnonymousClass001.A00(this.productIds)) * 31) + AbstractC93734aB.A02(this.pillProductIds);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AdContext{adId=");
        sbA0k.append(this.adId);
        sbA0k.append(",conversationStarterPrompt=");
        sbA0k.append(this.conversationStarterPrompt);
        sbA0k.append(",conversationStarterResponse=");
        sbA0k.append(this.conversationStarterResponse);
        sbA0k.append(",productIds=");
        sbA0k.append(this.productIds);
        sbA0k.append(",pillProductIds=");
        return AbstractC165637oT.A0v(this.pillProductIds, sbA0k);
    }
}
