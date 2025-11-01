package com.facebook.rsys.metaaivoicestate.gen;

import com.facebook.djinni.msys.infra.McfReference;
import java.util.ArrayList;
import p000X.AbstractC165637oT;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C1RM;
import p000X.InterfaceC881448s;
import p000X.S1J;

/* loaded from: classes11.dex */
public class GenAiTextPromptViewModel {
    public static InterfaceC881448s CONVERTER = S1J.A00(62);
    public static long sMcfTypeId;
    public final ArrayList prompts;

    public GenAiTextPromptViewModel(ArrayList arrayList) {
        C1RM.A00(arrayList);
        this.prompts = arrayList;
    }

    public static native GenAiTextPromptViewModel createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof GenAiTextPromptViewModel) {
            return this.prompts.equals(((GenAiTextPromptViewModel) obj).prompts);
        }
        return false;
    }

    public int hashCode() {
        return C18N.A07(this.prompts, 527);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("GenAiTextPromptViewModel{prompts=");
        return AbstractC165637oT.A0v(this.prompts, sbA0k);
    }
}
