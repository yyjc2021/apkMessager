package p000X;

import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import com.meta.metaai.imagine.service.model.ImagineSuggestion;

/* loaded from: classes8.dex */
public abstract class JWN {
    public final int A00;
    public final boolean A01;

    public JWN(int i, boolean z) {
        this.A00 = i;
        this.A01 = z;
    }

    public final String A00() {
        ImagineGeneratedMedia imagineGeneratedMedia;
        if (this instanceof C39505Iq8) {
            ImagineSuggestion imagineSuggestion = ((C39505Iq8) this).A01;
            if (imagineSuggestion != null) {
                return imagineSuggestion.A07;
            }
            return null;
        }
        if (!(this instanceof C39504Iq7) || (imagineGeneratedMedia = ((C39504Iq7) this).A01.A01) == null) {
            return null;
        }
        return imagineGeneratedMedia.A0F;
    }
}
