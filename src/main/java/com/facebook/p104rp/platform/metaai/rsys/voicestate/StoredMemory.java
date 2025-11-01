package com.facebook.p104rp.platform.metaai.rsys.voicestate;

import com.google.gson.annotations.SerializedName;
import p000X.AbstractC22360AkL;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C24750yX;

/* loaded from: classes6.dex */
public final class StoredMemory extends C0JW {

    @SerializedName("memory_id")
    public final Long memoryId;

    @SerializedName("memory_text")
    public final String memoryText;

    public StoredMemory(Long l, String str) {
        this.memoryId = l;
        this.memoryText = str;
    }

    public static /* synthetic */ StoredMemory copy$default(StoredMemory storedMemory, Long l, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            l = storedMemory.memoryId;
        }
        if ((i & 2) != 0) {
            str = storedMemory.memoryText;
        }
        return new StoredMemory(l, str);
    }

    public final Long component1() {
        return this.memoryId;
    }

    public final String component2() {
        return this.memoryText;
    }

    public final StoredMemory copy(Long l, String str) {
        return new StoredMemory(l, str);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof StoredMemory) {
                StoredMemory storedMemory = (StoredMemory) obj;
                if (!C24750yX.areEqual(this.memoryId, storedMemory.memoryId) || !C24750yX.areEqual(this.memoryText, storedMemory.memoryText)) {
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
        sbA0k.append("StoredMemory(memoryId=");
        sbA0k.append(this.memoryId);
        sbA0k.append(", memoryText=");
        return AbstractC22360AkL.A0t(this.memoryText, sbA0k);
    }
}
