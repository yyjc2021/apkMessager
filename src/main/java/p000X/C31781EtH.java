package p000X;

import com.facebook.xapp.messaging.tee.data.AiClientAction;
import com.facebook.xapp.messaging.tee.data.AiClientAction$AiAskMetaAiAction$Companion;
import kotlinx.serialization.Serializable;

@Serializable
/* renamed from: X.EtH */
/* loaded from: classes7.dex */
public final class C31781EtH extends C0JW implements AiClientAction {
    public static final AiClientAction$AiAskMetaAiAction$Companion Companion = new AiClientAction$AiAskMetaAiAction$Companion();
    public String A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C31781EtH) {
                C31781EtH c31781EtH = (C31781EtH) obj;
                if (!C24750yX.areEqual(this.A00, c31781EtH.A00) || !C24750yX.areEqual(this.A01, c31781EtH.A01)) {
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
