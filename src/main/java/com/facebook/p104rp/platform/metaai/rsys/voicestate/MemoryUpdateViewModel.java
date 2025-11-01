package com.facebook.p104rp.platform.metaai.rsys.voicestate;

import com.google.gson.annotations.SerializedName;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C24750yX;

/* loaded from: classes6.dex */
public final class MemoryUpdateViewModel extends C0JW {

    @SerializedName("memory_disclosure")
    public final MemoryDisclosure memoryDisclosure;

    @SerializedName("memory_update")
    public final MemoryUpdate memoryUpdate;

    public MemoryUpdateViewModel(MemoryDisclosure memoryDisclosure, MemoryUpdate memoryUpdate) {
        this.memoryDisclosure = memoryDisclosure;
        this.memoryUpdate = memoryUpdate;
    }

    public static /* synthetic */ MemoryUpdateViewModel copy$default(MemoryUpdateViewModel memoryUpdateViewModel, MemoryDisclosure memoryDisclosure, MemoryUpdate memoryUpdate, int i, Object obj) {
        if ((i & 1) != 0) {
            memoryDisclosure = memoryUpdateViewModel.memoryDisclosure;
        }
        if ((i & 2) != 0) {
            memoryUpdate = memoryUpdateViewModel.memoryUpdate;
        }
        return new MemoryUpdateViewModel(memoryDisclosure, memoryUpdate);
    }

    public final MemoryDisclosure component1() {
        return this.memoryDisclosure;
    }

    public final MemoryUpdate component2() {
        return this.memoryUpdate;
    }

    public final MemoryUpdateViewModel copy(MemoryDisclosure memoryDisclosure, MemoryUpdate memoryUpdate) {
        return new MemoryUpdateViewModel(memoryDisclosure, memoryUpdate);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MemoryUpdateViewModel) {
                MemoryUpdateViewModel memoryUpdateViewModel = (MemoryUpdateViewModel) obj;
                if (!C24750yX.areEqual(this.memoryDisclosure, memoryUpdateViewModel.memoryDisclosure) || !C24750yX.areEqual(this.memoryUpdate, memoryUpdateViewModel.memoryUpdate)) {
                }
            }
            return false;
        }
        return true;
    }

    public final MemoryDisclosure getMemoryDisclosure() {
        return this.memoryDisclosure;
    }

    public final MemoryUpdate getMemoryUpdate() {
        return this.memoryUpdate;
    }

    public int hashCode() {
        return (AnonymousClass001.A00(this.memoryDisclosure) * 31) + AbstractC93734aB.A02(this.memoryUpdate);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MemoryUpdateViewModel(memoryDisclosure=");
        sbA0k.append(this.memoryDisclosure);
        sbA0k.append(", memoryUpdate=");
        return AnonymousClass001.A0a(this.memoryUpdate, sbA0k);
    }
}
