package com.facebook.rsys.metaaivoicestate.api.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.simplejni.NativeHolder;
import java.util.ArrayList;
import p000X.AbstractC58286T7x;
import p000X.C36502HVw;
import p000X.InterfaceC881448s;

/* loaded from: classes8.dex */
public abstract class MetaAiVoiceStateApi {
    public static InterfaceC881448s CONVERTER = new C36502HVw(17);

    public final class CProxy extends MetaAiVoiceStateApi {
        public static long sMcfTypeId;
        public final NativeHolder mNativeHolder;

        static {
            AbstractC58286T7x.A00();
        }

        public CProxy(NativeHolder nativeHolder) {
            this.mNativeHolder = nativeHolder;
        }

        public static native MetaAiVoiceStateApi createFromMcfType(McfReference mcfReference);

        private native boolean nativeEquals(Object obj);

        public static native long nativeGetMcfTypeId();

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !(obj instanceof MetaAiVoiceStateApi)) {
                return false;
            }
            return nativeEquals(obj);
        }

        public native int hashCode();

        @Override // com.facebook.rsys.metaaivoicestate.api.gen.MetaAiVoiceStateApi
        public native void sendAttachments(ArrayList arrayList);

        @Override // com.facebook.rsys.metaaivoicestate.api.gen.MetaAiVoiceStateApi
        public native void sendBotStateMessage(String str);

        @Override // com.facebook.rsys.metaaivoicestate.api.gen.MetaAiVoiceStateApi
        public native void sendContextTokens(ArrayList arrayList, int i);

        @Override // com.facebook.rsys.metaaivoicestate.api.gen.MetaAiVoiceStateApi
        public native void sendContextTokensWithSpeculation(ArrayList arrayList, ArrayList arrayList2, int i);

        @Override // com.facebook.rsys.metaaivoicestate.api.gen.MetaAiVoiceStateApi
        public native void sendCreatorBotClientReadyMessage(String str);

        @Override // com.facebook.rsys.metaaivoicestate.api.gen.MetaAiVoiceStateApi
        public native void sendEvent(int i);

        @Override // com.facebook.rsys.metaaivoicestate.api.gen.MetaAiVoiceStateApi
        public native void sendLocationData(LocationData locationData);

        @Override // com.facebook.rsys.metaaivoicestate.api.gen.MetaAiVoiceStateApi
        public native void sendMessage(String str, ChatHistory chatHistory);

        @Override // com.facebook.rsys.metaaivoicestate.api.gen.MetaAiVoiceStateApi
        public native void sendPrompt(String str, String str2, boolean z);

        @Override // com.facebook.rsys.metaaivoicestate.api.gen.MetaAiVoiceStateApi
        public native void sendPsiToolResponse(PsiToolData psiToolData);

        @Override // com.facebook.rsys.metaaivoicestate.api.gen.MetaAiVoiceStateApi
        public native void sendReadAloudData(ReadAloudData readAloudData);

        @Override // com.facebook.rsys.metaaivoicestate.api.gen.MetaAiVoiceStateApi
        public native void sendSummarizeUnreadToolResponse(SummarizeUnreadToolData summarizeUnreadToolData);

        @Override // com.facebook.rsys.metaaivoicestate.api.gen.MetaAiVoiceStateApi
        public native void sendUserContextUpdate(String str, int i);

        @Override // com.facebook.rsys.metaaivoicestate.api.gen.MetaAiVoiceStateApi
        public native void switchUgcBot(int i, long j);
    }

    public abstract void sendAttachments(ArrayList arrayList);

    public abstract void sendBotStateMessage(String str);

    public abstract void sendContextTokens(ArrayList arrayList, int i);

    public abstract void sendContextTokensWithSpeculation(ArrayList arrayList, ArrayList arrayList2, int i);

    public abstract void sendCreatorBotClientReadyMessage(String str);

    public abstract void sendEvent(int i);

    public abstract void sendLocationData(LocationData locationData);

    public abstract void sendMessage(String str, ChatHistory chatHistory);

    public abstract void sendPrompt(String str, String str2, boolean z);

    public abstract void sendPsiToolResponse(PsiToolData psiToolData);

    public abstract void sendReadAloudData(ReadAloudData readAloudData);

    public abstract void sendSummarizeUnreadToolResponse(SummarizeUnreadToolData summarizeUnreadToolData);

    public abstract void sendUserContextUpdate(String str, int i);

    public abstract void switchUgcBot(int i, long j);
}
