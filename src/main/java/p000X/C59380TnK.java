package p000X;

import com.google.android.gms.internal.mlkit_vision_common.zzah;

/* renamed from: X.TnK, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59380TnK implements zzah {
    public final int A00;
    public final EnumC56721STe A01;

    public C59380TnK(EnumC56721STe enumC56721STe, int i) {
        this.A00 = i;
        this.A01 = enumC56721STe;
    }

    @Override // java.lang.annotation.Annotation
    public final Class annotationType() {
        return zzah.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof zzah) {
                zzah zzahVar = (zzah) obj;
                if (this.A00 != ((C59380TnK) zzahVar).A00 || !this.A01.equals(zzahVar.zzb())) {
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

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzah
    public final EnumC56721STe zzb() {
        return this.A01;
    }
}
