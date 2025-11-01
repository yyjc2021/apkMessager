package p000X;

/* renamed from: X.8D9, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8D9 implements Cloneable {
    public Integer A00;
    public boolean A01;

    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public C8D9 clone() throws CloneNotSupportedException {
        try {
            Object objClone = super.clone();
            C24750yX.A0K(objClone, "null cannot be cast to non-null type com.facebook.videocodec.effects.renderers.copyrenderer.CopyRenderer.CopyRendererProgramConfig");
            return (C8D9) objClone;
        } catch (CloneNotSupportedException unused) {
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.A0T(this, obj)) {
                C8D9 c8d9 = (C8D9) obj;
                if (this.A00 != c8d9.A00 || this.A01 != c8d9.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str;
        int i = (this.A01 ? 1 : 0) * 31;
        int iIntValue = this.A00.intValue();
        switch (iIntValue) {
            case 1:
                str = "BGRA";
                break;
            case 2:
                str = "YUV_GL3";
                break;
            default:
                str = "DEFAULT";
                break;
        }
        return i + str.hashCode() + iIntValue;
    }
}
