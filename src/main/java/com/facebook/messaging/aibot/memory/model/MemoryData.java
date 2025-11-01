package com.facebook.messaging.aibot.memory.model;

import p000X.AbstractC93734aB;
import p000X.C0JW;
import p000X.C24750yX;

/* loaded from: classes6.dex */
public final class MemoryData extends C0JW {
    public String A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MemoryData) {
                MemoryData memoryData = (MemoryData) obj;
                if (!C24750yX.areEqual(this.A00, memoryData.A00) || !C24750yX.areEqual(this.A01, memoryData.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A01, AbstractC93734aB.A03(this.A00));
    }
}
