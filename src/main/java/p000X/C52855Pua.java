package p000X;

/* renamed from: X.Pua, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52855Pua {
    public String A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C52855Pua) {
                C52855Pua c52855Pua = (C52855Pua) obj;
                if (!C24750yX.areEqual(this.A01, c52855Pua.A01) || !C24750yX.areEqual(this.A00, c52855Pua.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A00, AbstractC93734aB.A03(this.A01));
    }

    public String toString() {
        return AbstractC10760Rg.A0y("VoiceEmbodimentShaderSources(vertexShaderCode=", this.A01, ", fragmentShaderCode=", this.A00, ')');
    }
}
