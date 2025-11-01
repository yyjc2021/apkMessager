package com.facebook.rsys.devxagent.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC10760Rg;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C18P;
import p000X.C1RM;
import p000X.C51284OpR;
import p000X.InterfaceC881448s;

/* loaded from: classes10.dex */
public class VoiceAdContext {
    public static InterfaceC881448s CONVERTER = C51284OpR.A00(13);
    public static long sMcfTypeId;
    public final String adId;
    public final String conversationStarterPrompt;
    public final String conversationStarterResponse;

    public VoiceAdContext(String str, String str2, String str3) {
        C1RM.A00(str);
        this.adId = str;
        this.conversationStarterPrompt = str2;
        this.conversationStarterResponse = str3;
    }

    public static native VoiceAdContext createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof VoiceAdContext) {
                VoiceAdContext voiceAdContext = (VoiceAdContext) obj;
                if (this.adId.equals(voiceAdContext.adId)) {
                    String str = this.conversationStarterPrompt;
                    String str2 = voiceAdContext.conversationStarterPrompt;
                    if (str != null ? str.equals(str2) : str2 == null) {
                        String str3 = this.conversationStarterResponse;
                        String str4 = voiceAdContext.conversationStarterResponse;
                        if (str3 == null) {
                            if (str4 != null) {
                                return false;
                            }
                        } else if (str3.equals(str4)) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AnonymousClass001.A04(this.adId, 527) + C18P.A05(this.conversationStarterPrompt)) * 31) + AbstractC93734aB.A04(this.conversationStarterResponse);
    }

    public String toString() {
        return AbstractC10760Rg.A15("VoiceAdContext{adId=", this.adId, ",conversationStarterPrompt=", this.conversationStarterPrompt, ",conversationStarterResponse=", this.conversationStarterResponse, "}");
    }
}
