package com.facebook.browser.lite.crossapp;

import java.util.Arrays;
import kotlinx.serialization.Serializable;
import p000X.C08O;
import p000X.C0JW;
import p000X.C24750yX;
import p000X.C47R;
import p000X.C55420Rha;
import p000X.HH9;
import p000X.OIM;

@Serializable
/* loaded from: classes9.dex */
public final class AttentionLeverImpressionBudgetConfig extends C0JW {
    public static final C47R[] A03;
    public static final Companion Companion = new Companion();
    public int A00;
    public AttentionLeverBudget[] A01;
    public AttentionLeverBudget[] A02;

    public final class Companion {
        public final C47R serializer() {
            return OIM.A00;
        }
    }

    static {
        C08O c08o = new C08O(AttentionLeverBudget.class);
        HH9 hh9 = HH9.A00;
        A03 = new C47R[]{null, new C55420Rha(c08o, hh9), new C55420Rha(new C08O(AttentionLeverBudget.class), hh9)};
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AttentionLeverImpressionBudgetConfig) {
                AttentionLeverImpressionBudgetConfig attentionLeverImpressionBudgetConfig = (AttentionLeverImpressionBudgetConfig) obj;
                if (this.A00 != attentionLeverImpressionBudgetConfig.A00 || !C24750yX.areEqual(this.A02, attentionLeverImpressionBudgetConfig.A02) || !C24750yX.areEqual(this.A01, attentionLeverImpressionBudgetConfig.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((this.A00 * 31) + Arrays.hashCode(this.A02)) * 31) + Arrays.hashCode(this.A01);
    }
}
