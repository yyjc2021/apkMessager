package p000X;

import java.io.Serializable;

/* renamed from: X.3Vq */
/* loaded from: classes2.dex */
public final class C72663Vq implements Serializable {
    public static final long serialVersionUID = 0;
    public String algorithmName;
    public int bytes;
    public String toString;

    private Object readResolve() {
        return new C1JA(this.algorithmName, this.bytes, this.toString);
    }
}
