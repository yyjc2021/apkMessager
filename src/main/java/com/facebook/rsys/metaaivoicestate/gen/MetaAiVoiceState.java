package com.facebook.rsys.metaaivoicestate.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC165647oU;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C18P;
import p000X.C1RM;
import p000X.DIA;
import p000X.InterfaceC881448s;

/* loaded from: classes6.dex */
public class MetaAiVoiceState {
    public static InterfaceC881448s CONVERTER = new DIA(4);
    public static long sMcfTypeId;
    public final MetaAiBotContent botContent;
    public final ClientInstruction clientInstruction;
    public final String envelopedOutput;
    public final String modelStage;
    public final PsiToolRequest psiToolRequest;
    public final int state;
    public final TurnMetaData turnMetaData;
    public final MetaAiUserContent userContent;

    public MetaAiVoiceState(int i, MetaAiBotContent metaAiBotContent, MetaAiUserContent metaAiUserContent, TurnMetaData turnMetaData, PsiToolRequest psiToolRequest, ClientInstruction clientInstruction, String str, String str2) {
        C1RM.A00(Integer.valueOf(i));
        this.state = i;
        this.botContent = metaAiBotContent;
        this.userContent = metaAiUserContent;
        this.turnMetaData = turnMetaData;
        this.psiToolRequest = psiToolRequest;
        this.clientInstruction = clientInstruction;
        this.envelopedOutput = str;
        this.modelStage = str2;
    }

    public static native MetaAiVoiceState createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MetaAiVoiceState) {
                MetaAiVoiceState metaAiVoiceState = (MetaAiVoiceState) obj;
                if (this.state == metaAiVoiceState.state) {
                    MetaAiBotContent metaAiBotContent = this.botContent;
                    MetaAiBotContent metaAiBotContent2 = metaAiVoiceState.botContent;
                    if (metaAiBotContent != null ? metaAiBotContent.equals(metaAiBotContent2) : metaAiBotContent2 == null) {
                        MetaAiUserContent metaAiUserContent = this.userContent;
                        MetaAiUserContent metaAiUserContent2 = metaAiVoiceState.userContent;
                        if (metaAiUserContent == null) {
                            if (metaAiUserContent2 != null) {
                                return false;
                            }
                        } else if (metaAiUserContent.equals(metaAiUserContent2)) {
                        }
                        TurnMetaData turnMetaData = this.turnMetaData;
                        TurnMetaData turnMetaData2 = metaAiVoiceState.turnMetaData;
                        if (turnMetaData == null) {
                            if (turnMetaData2 != null) {
                                return false;
                            }
                        } else if (turnMetaData.equals(turnMetaData2)) {
                        }
                        PsiToolRequest psiToolRequest = this.psiToolRequest;
                        PsiToolRequest psiToolRequest2 = metaAiVoiceState.psiToolRequest;
                        if (psiToolRequest == null) {
                            if (psiToolRequest2 != null) {
                                return false;
                            }
                        } else if (psiToolRequest.equals(psiToolRequest2)) {
                        }
                        ClientInstruction clientInstruction = this.clientInstruction;
                        ClientInstruction clientInstruction2 = metaAiVoiceState.clientInstruction;
                        if (clientInstruction == null) {
                            if (clientInstruction2 != null) {
                                return false;
                            }
                        } else if (clientInstruction.equals(clientInstruction2)) {
                        }
                        String str = this.envelopedOutput;
                        String str2 = metaAiVoiceState.envelopedOutput;
                        if (str == null) {
                            if (str2 != null) {
                                return false;
                            }
                        } else if (str.equals(str2)) {
                        }
                        String str3 = this.modelStage;
                        String str4 = metaAiVoiceState.modelStage;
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
        return ((((((((((((((527 + this.state) * 31) + AnonymousClass001.A00(this.botContent)) * 31) + AnonymousClass001.A00(this.userContent)) * 31) + AnonymousClass001.A00(this.turnMetaData)) * 31) + AnonymousClass001.A00(this.psiToolRequest)) * 31) + AnonymousClass001.A00(this.clientInstruction)) * 31) + C18P.A05(this.envelopedOutput)) * 31) + AbstractC93734aB.A04(this.modelStage);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MetaAiVoiceState{state=");
        sbA0k.append(this.state);
        sbA0k.append(",botContent=");
        sbA0k.append(this.botContent);
        sbA0k.append(",userContent=");
        sbA0k.append(this.userContent);
        sbA0k.append(",turnMetaData=");
        sbA0k.append(this.turnMetaData);
        sbA0k.append(",psiToolRequest=");
        sbA0k.append(this.psiToolRequest);
        sbA0k.append(",clientInstruction=");
        sbA0k.append(this.clientInstruction);
        sbA0k.append(",envelopedOutput=");
        sbA0k.append(this.envelopedOutput);
        sbA0k.append(",modelStage=");
        return AbstractC165647oU.A0b(this.modelStage, sbA0k);
    }
}
