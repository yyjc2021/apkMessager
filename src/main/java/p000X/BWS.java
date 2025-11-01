package p000X;

import com.facebook.p116ui.emoji.model.Emoji;
import java.io.Serializable;

/* loaded from: classes6.dex */
public final class BWS extends C0JW implements Serializable {
    public Emoji emoji;
    public String fallbackUrl;

    /* renamed from: id */
    public String f1127id;
    public String instructionKeyId;
    public String instructionKeyName;
    public String label;
    public String templateName;
    public String url;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BWS) {
                BWS bws = (BWS) obj;
                if (!C24750yX.areEqual(this.f1127id, bws.f1127id) || !C24750yX.areEqual(this.url, bws.url) || !C24750yX.areEqual(this.fallbackUrl, bws.fallbackUrl) || !C24750yX.areEqual(this.label, bws.label) || !C24750yX.areEqual(this.emoji, bws.emoji) || !C24750yX.areEqual(this.templateName, bws.templateName) || !C24750yX.areEqual(this.instructionKeyId, bws.instructionKeyId) || !C24750yX.areEqual(this.instructionKeyName, bws.instructionKeyName)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.instructionKeyName, AnonymousClass001.A04(this.instructionKeyId, AnonymousClass001.A04(this.templateName, AnonymousClass002.A03(this.emoji, AnonymousClass001.A04(this.label, AnonymousClass001.A04(this.fallbackUrl, AnonymousClass001.A04(this.url, AbstractC93734aB.A03(this.f1127id))))))));
    }
}
