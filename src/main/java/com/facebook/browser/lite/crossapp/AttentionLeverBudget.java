package com.facebook.browser.lite.crossapp;

import kotlinx.serialization.Serializable;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C24750yX;
import p000X.C47R;
import p000X.HH9;

@Serializable
/* loaded from: classes7.dex */
public final class AttentionLeverBudget extends C0JW {
    public static final Companion Companion = new Companion();
    public int A00;
    public String A01;
    public String A02;

    public final class Companion {
        public final C47R serializer() {
            return HH9.A00;
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AttentionLeverBudget) {
                AttentionLeverBudget attentionLeverBudget = (AttentionLeverBudget) obj;
                if (!C24750yX.areEqual(this.A02, attentionLeverBudget.A02) || !C24750yX.areEqual(this.A01, attentionLeverBudget.A01) || this.A00 != attentionLeverBudget.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass001.A04(this.A01, AbstractC93734aB.A03(this.A02)) + this.A00;
    }
}
