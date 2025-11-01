package com.facebook.rsys.metaaivoicestate.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC165647oU;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C18P;
import p000X.DIA;
import p000X.InterfaceC881448s;

/* loaded from: classes6.dex */
public class MetaAiBotContent {
    public static InterfaceC881448s CONVERTER = new DIA(2);
    public static long sMcfTypeId;
    public final GenAiBizAgentViewModel bizAgentViewModel;
    public final String botResponseId;
    public final String botSpeakerId;
    public final MetaAiCaption caption;
    public final Boolean isProactive;
    public final String llmResponseContents;
    public final String otid;
    public final GenAiTextPromptViewModel textPrompts;

    public MetaAiBotContent(MetaAiCaption metaAiCaption, String str, String str2, Boolean bool, GenAiTextPromptViewModel genAiTextPromptViewModel, String str3, GenAiBizAgentViewModel genAiBizAgentViewModel, String str4) {
        this.caption = metaAiCaption;
        this.llmResponseContents = str;
        this.otid = str2;
        this.isProactive = bool;
        this.textPrompts = genAiTextPromptViewModel;
        this.botResponseId = str3;
        this.bizAgentViewModel = genAiBizAgentViewModel;
        this.botSpeakerId = str4;
    }

    public static native MetaAiBotContent createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MetaAiBotContent) {
                MetaAiBotContent metaAiBotContent = (MetaAiBotContent) obj;
                MetaAiCaption metaAiCaption = this.caption;
                MetaAiCaption metaAiCaption2 = metaAiBotContent.caption;
                if (metaAiCaption != null ? metaAiCaption.equals(metaAiCaption2) : metaAiCaption2 == null) {
                    String str = this.llmResponseContents;
                    String str2 = metaAiBotContent.llmResponseContents;
                    if (str == null) {
                        if (str2 != null) {
                            return false;
                        }
                    } else if (str.equals(str2)) {
                    }
                    String str3 = this.otid;
                    String str4 = metaAiBotContent.otid;
                    if (str3 == null) {
                        if (str4 != null) {
                            return false;
                        }
                    } else if (str3.equals(str4)) {
                    }
                    Boolean bool = this.isProactive;
                    Boolean bool2 = metaAiBotContent.isProactive;
                    if (bool == null) {
                        if (bool2 != null) {
                            return false;
                        }
                    } else if (bool.equals(bool2)) {
                    }
                    GenAiTextPromptViewModel genAiTextPromptViewModel = this.textPrompts;
                    GenAiTextPromptViewModel genAiTextPromptViewModel2 = metaAiBotContent.textPrompts;
                    if (genAiTextPromptViewModel == null) {
                        if (genAiTextPromptViewModel2 != null) {
                            return false;
                        }
                    } else if (genAiTextPromptViewModel.equals(genAiTextPromptViewModel2)) {
                    }
                    String str5 = this.botResponseId;
                    String str6 = metaAiBotContent.botResponseId;
                    if (str5 == null) {
                        if (str6 != null) {
                            return false;
                        }
                    } else if (str5.equals(str6)) {
                    }
                    GenAiBizAgentViewModel genAiBizAgentViewModel = this.bizAgentViewModel;
                    GenAiBizAgentViewModel genAiBizAgentViewModel2 = metaAiBotContent.bizAgentViewModel;
                    if (genAiBizAgentViewModel == null) {
                        if (genAiBizAgentViewModel2 != null) {
                            return false;
                        }
                    } else if (genAiBizAgentViewModel.equals(genAiBizAgentViewModel2)) {
                    }
                    String str7 = this.botSpeakerId;
                    String str8 = metaAiBotContent.botSpeakerId;
                    if (str7 == null) {
                        if (str8 != null) {
                            return false;
                        }
                    } else if (str7.equals(str8)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((((((((527 + AnonymousClass001.A00(this.caption)) * 31) + C18P.A05(this.llmResponseContents)) * 31) + C18P.A05(this.otid)) * 31) + AnonymousClass001.A00(this.isProactive)) * 31) + AnonymousClass001.A00(this.textPrompts)) * 31) + C18P.A05(this.botResponseId)) * 31) + AnonymousClass001.A00(this.bizAgentViewModel)) * 31) + AbstractC93734aB.A04(this.botSpeakerId);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MetaAiBotContent{caption=");
        sbA0k.append(this.caption);
        sbA0k.append(",llmResponseContents=");
        sbA0k.append(this.llmResponseContents);
        sbA0k.append(",otid=");
        sbA0k.append(this.otid);
        sbA0k.append(",isProactive=");
        sbA0k.append(this.isProactive);
        sbA0k.append(",textPrompts=");
        sbA0k.append(this.textPrompts);
        sbA0k.append(",botResponseId=");
        sbA0k.append(this.botResponseId);
        sbA0k.append(",bizAgentViewModel=");
        sbA0k.append(this.bizAgentViewModel);
        sbA0k.append(",botSpeakerId=");
        return AbstractC165647oU.A0b(this.botSpeakerId, sbA0k);
    }
}
