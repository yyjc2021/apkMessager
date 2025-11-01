package p000X;

/* loaded from: classes8.dex */
public final class J9K {
    public float A00;
    public float A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof J9K) {
                J9K j9k = (J9K) obj;
                if (Float.compare(this.A00, j9k.A00) != 0 || Float.compare(this.A01, j9k.A01) != 0) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC36435HSq.A0B(AbstractC36435HSq.A09(this.A00), this.A01);
    }

    public String toString() {
        return AbstractC10760Rg.A0d("AudioLevel(botAudioLevel=", ", userAudioLevel=", ')', this.A00, this.A01);
    }
}
