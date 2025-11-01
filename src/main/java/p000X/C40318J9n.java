package p000X;

import android.graphics.Bitmap;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;

/* renamed from: X.J9n */
/* loaded from: classes8.dex */
public final class C40318J9n {
    public int A00;
    public Bitmap A01;
    public ImagineGeneratedMedia A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40318J9n) {
                C40318J9n c40318J9n = (C40318J9n) obj;
                if (!C24750yX.areEqual(this.A02, c40318J9n.A02) || !C24750yX.areEqual(this.A01, c40318J9n.A01) || this.A00 != c40318J9n.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A03(this.A01, C18N.A06(this.A02)) + this.A00;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("EmuFlashGeneratedImage(generatedMedia=");
        sbA0k.append(this.A02);
        sbA0k.append(", bitmap=");
        sbA0k.append(this.A01);
        sbA0k.append(", instanceKey=");
        return AbstractC36440HSv.A0h(sbA0k, this.A00);
    }
}
