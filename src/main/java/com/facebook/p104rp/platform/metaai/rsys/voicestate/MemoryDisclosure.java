package com.facebook.p104rp.platform.metaai.rsys.voicestate;

import com.google.gson.annotations.SerializedName;
import p000X.AbstractC93764aE;
import p000X.C0JW;
import p000X.C24750yX;

/* loaded from: classes6.dex */
public final class MemoryDisclosure extends C0JW {

    @SerializedName("disclosure_text")
    public final String disclosureText;

    public MemoryDisclosure(String str) {
        this.disclosureText = str;
    }

    public static /* synthetic */ MemoryDisclosure copy$default(MemoryDisclosure memoryDisclosure, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = memoryDisclosure.disclosureText;
        }
        return new MemoryDisclosure(str);
    }

    public final String component1() {
        return this.disclosureText;
    }

    public final MemoryDisclosure copy(String str) {
        return new MemoryDisclosure(str);
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof MemoryDisclosure) && C24750yX.areEqual(this.disclosureText, ((MemoryDisclosure) obj).disclosureText));
    }

    public final String getDisclosureText() {
        return this.disclosureText;
    }

    public int hashCode() {
        String str = this.disclosureText;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        return AbstractC93764aE.A0b("MemoryDisclosure(disclosureText=", this.disclosureText);
    }
}
