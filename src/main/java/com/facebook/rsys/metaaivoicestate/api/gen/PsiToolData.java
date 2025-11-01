package com.facebook.rsys.metaaivoicestate.api.gen;

import com.facebook.djinni.msys.infra.McfReference;
import java.util.ArrayList;
import p000X.AbstractC165647oU;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C1RM;
import p000X.DIA;
import p000X.InterfaceC881448s;

/* loaded from: classes6.dex */
public class PsiToolData {
    public static InterfaceC881448s CONVERTER = new DIA(0);
    public static long sMcfTypeId;
    public final ChatHistory chatHistory;
    public final ArrayList conversations;
    public final String originalPrompt;
    public final String queryType;
    public final String requestId;
    public final String turnId;

    public PsiToolData(String str, String str2, String str3, ArrayList arrayList, ChatHistory chatHistory, String str4) {
        C1RM.A00(str);
        C1RM.A00(str2);
        C1RM.A00(str3);
        C1RM.A00(arrayList);
        C1RM.A00(chatHistory);
        C1RM.A00(str4);
        this.turnId = str;
        this.requestId = str2;
        this.originalPrompt = str3;
        this.conversations = arrayList;
        this.chatHistory = chatHistory;
        this.queryType = str4;
    }

    public static native PsiToolData createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof PsiToolData) {
                PsiToolData psiToolData = (PsiToolData) obj;
                if (!this.turnId.equals(psiToolData.turnId) || !this.requestId.equals(psiToolData.requestId) || !this.originalPrompt.equals(psiToolData.originalPrompt) || !this.conversations.equals(psiToolData.conversations) || !this.chatHistory.equals(psiToolData.chatHistory) || !this.queryType.equals(psiToolData.queryType)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.queryType, AnonymousClass002.A03(this.chatHistory, AnonymousClass002.A03(this.conversations, AnonymousClass001.A04(this.originalPrompt, AnonymousClass001.A04(this.requestId, AnonymousClass001.A04(this.turnId, 527))))));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("PsiToolData{turnId=");
        sbA0k.append(this.turnId);
        sbA0k.append(",requestId=");
        sbA0k.append(this.requestId);
        sbA0k.append(",originalPrompt=");
        sbA0k.append(this.originalPrompt);
        sbA0k.append(",conversations=");
        sbA0k.append(this.conversations);
        sbA0k.append(",chatHistory=");
        sbA0k.append(this.chatHistory);
        sbA0k.append(",queryType=");
        return AbstractC165647oU.A0b(this.queryType, sbA0k);
    }
}
