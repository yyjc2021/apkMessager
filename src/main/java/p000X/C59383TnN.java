package p000X;

import com.google.android.gms.internal.mlkit_vision_text_common.zzcz;

/* renamed from: X.TnN, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59383TnN implements zzcz {
    public final int A00;
    public final EnumC56722STf A01;

    public C59383TnN(EnumC56722STf enumC56722STf, int i) {
        this.A00 = i;
        this.A01 = enumC56722STf;
    }

    @Override // java.lang.annotation.Annotation
    public final Class annotationType() {
        return zzcz.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof zzcz) {
                zzcz zzczVar = (zzcz) obj;
                if (this.A00 != ((C59383TnN) zzczVar).A00 || !this.A01.equals(zzczVar.zzb())) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return (this.A00 ^ 14552422) + (this.A01.hashCode() ^ 2041407134);
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        StringBuilder sb = new StringBuilder("@com.google.firebase.encoders.proto.Protobuf");
        sb.append("(tag=");
        sb.append(this.A00);
        sb.append("intEncoding=");
        return AnonymousClass001.A0a(this.A01, sb);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_common.zzcz
    public final EnumC56722STf zzb() {
        return this.A01;
    }
}
