package p000X;

import com.facebook.messaging.media.editing.filters.model.MessengerIgluFilter;

/* renamed from: X.IEy, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38288IEy extends C0JW {
    public float A00;
    public MessengerIgluFilter A01;
    public MessengerIgluFilter A02;
    public MessengerIgluFilter A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C38288IEy) {
                C38288IEy c38288IEy = (C38288IEy) obj;
                if (this.A01 != c38288IEy.A01 || this.A02 != c38288IEy.A02 || this.A03 != c38288IEy.A03 || Float.compare(this.A00, c38288IEy.A00) != 0) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC36435HSq.A0B(AnonymousClass002.A03(this.A03, AnonymousClass002.A03(this.A02, C18N.A06(this.A01))), this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("SplitScreenFilterModel(currentFilter=");
        sbA0k.append(this.A01);
        sbA0k.append(", currentLeftFilter=");
        sbA0k.append(this.A02);
        sbA0k.append(", currentRightFilter=");
        sbA0k.append(this.A03);
        sbA0k.append(", currentSplitPercentage=");
        sbA0k.append(this.A00);
        return C18P.A0o(sbA0k);
    }
}
