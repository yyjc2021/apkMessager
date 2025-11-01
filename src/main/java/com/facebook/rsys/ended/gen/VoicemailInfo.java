package com.facebook.rsys.ended.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC165647oU;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C187028r1;
import p000X.C1RM;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public class VoicemailInfo {
    public static InterfaceC881448s CONVERTER = new C187028r1(47);
    public static long sMcfTypeId;
    public final boolean shouldPlayPromptWithSpeakerOn;
    public final boolean shouldTriggerVoicemail;
    public final String voicemailPromptLocale;

    public VoicemailInfo(boolean z, String str, boolean z2) {
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf == null) {
            C1RM.A00(boolValueOf);
        } else if (str != null) {
            boolValueOf = Boolean.valueOf(z2);
            if (boolValueOf != null) {
                this.shouldTriggerVoicemail = z;
                this.voicemailPromptLocale = str;
                this.shouldPlayPromptWithSpeakerOn = z2;
                return;
            }
            C1RM.A00(boolValueOf);
        } else {
            C1RM.A00(str);
        }
        throw C0RU.createAndThrow();
    }

    public static native VoicemailInfo createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof VoicemailInfo) {
                VoicemailInfo voicemailInfo = (VoicemailInfo) obj;
                if (this.shouldTriggerVoicemail != voicemailInfo.shouldTriggerVoicemail || !this.voicemailPromptLocale.equals(voicemailInfo.voicemailPromptLocale) || this.shouldPlayPromptWithSpeakerOn != voicemailInfo.shouldPlayPromptWithSpeakerOn) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass001.A04(this.voicemailPromptLocale, (527 + (this.shouldTriggerVoicemail ? 1 : 0)) * 31) + (this.shouldPlayPromptWithSpeakerOn ? 1 : 0);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("VoicemailInfo{shouldTriggerVoicemail=");
        sbA0k.append(this.shouldTriggerVoicemail);
        sbA0k.append(",voicemailPromptLocale=");
        sbA0k.append(this.voicemailPromptLocale);
        sbA0k.append(",shouldPlayPromptWithSpeakerOn=");
        return AbstractC165647oU.A0c(sbA0k, this.shouldPlayPromptWithSpeakerOn);
    }
}
