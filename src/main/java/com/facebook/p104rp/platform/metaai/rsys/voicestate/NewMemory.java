package com.facebook.p104rp.platform.metaai.rsys.voicestate;

import com.google.gson.annotations.SerializedName;
import p000X.AbstractC22360AkL;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C24750yX;

/* loaded from: classes6.dex */
public final class NewMemory extends C0JW {

    @SerializedName("memory_id")
    public final Long memoryId;

    @SerializedName("memory_text")
    public final String memoryText;

    public NewMemory(Long l, String str) {
        this.memoryId = l;
        this.memoryText = str;
    }

    public static /* synthetic */ NewMemory copy$default(NewMemory newMemory, Long l, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            l = newMemory.memoryId;
        }
        if ((i & 2) != 0) {
            str = newMemory.memoryText;
        }
        return new NewMemory(l, str);
    }

    public final Long component1() {
        return this.memoryId;
    }

    public final String component2() {
        return this.memoryText;
    }

    public final NewMemory copy(Long l, String str) {
        return new NewMemory(l, str);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof NewMemory) {
                NewMemory newMemory = (NewMemory) obj;
                if (!C24750yX.areEqual(this.memoryId, newMemory.memoryId) || !C24750yX.areEqual(this.memoryText, newMemory.memoryText)) {
                }
            }
            return false;
        }
        return true;
    }

    public final Long getMemoryId() {
        return this.memoryId;
    }

    public final String getMemoryText() {
        return this.memoryText;
    }

    public int hashCode() {
        return (AnonymousClass001.A00(this.memoryId) * 31) + AbstractC93734aB.A04(this.memoryText);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("NewMemory(memoryId=");
        sbA0k.append(this.memoryId);
        sbA0k.append(", memoryText=");
        return AbstractC22360AkL.A0t(this.memoryText, sbA0k);
    }
}
