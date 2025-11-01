package com.meta.metaai.shared.nux.data;

import java.util.List;
import kotlinx.serialization.Serializable;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C2WP;
import p000X.C36172HHl;
import p000X.C36173HHm;
import p000X.C47R;

@Serializable
/* loaded from: classes7.dex */
public final class MAITextWithEntitiesModel {
    public String A00;
    public List A01;
    public static final Companion Companion = new Companion();
    public static final C47R[] A02 = {null, new C2WP(C36173HHm.A00)};

    public final class Companion {
        public final C47R serializer() {
            return C36172HHl.A00;
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MAITextWithEntitiesModel) {
                MAITextWithEntitiesModel mAITextWithEntitiesModel = (MAITextWithEntitiesModel) obj;
                if (!C24750yX.areEqual(this.A00, mAITextWithEntitiesModel.A00) || !C24750yX.areEqual(this.A01, mAITextWithEntitiesModel.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, AbstractC93734aB.A03(this.A00));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MAITextWithEntitiesModel(text=");
        sbA0k.append(this.A00);
        sbA0k.append(", entities=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}
