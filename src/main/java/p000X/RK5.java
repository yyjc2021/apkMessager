package p000X;

/* loaded from: classes10.dex */
public final class RK5 implements Cloneable {
    public Integer A00;
    public boolean A01;

    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public RK5 clone() throws CloneNotSupportedException {
        try {
            Object objClone = super.clone();
            C24750yX.A0K(objClone, "null cannot be cast to non-null type com.facebook.videocodec.effects.literenderers.LiteCopyRenderer.CopyRendererProgramConfig");
            return (RK5) objClone;
        } catch (CloneNotSupportedException unused) {
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.A0T(this, obj)) {
                RK5 rk5 = (RK5) obj;
                if (this.A00 != rk5.A00 || this.A01 != rk5.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int i = (this.A01 ? 1 : 0) * 31;
        int iIntValue = this.A00.intValue();
        return i + (1 != iIntValue ? "DEFAULT" : "BGRA").hashCode() + iIntValue;
    }
}
