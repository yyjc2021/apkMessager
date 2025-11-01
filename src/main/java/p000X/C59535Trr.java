package p000X;

import com.google.firebase.encoders.proto.Protobuf;

/* renamed from: X.Trr, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59535Trr implements Protobuf {
    public final int A00;
    public final EnumC56728STl A01;

    public C59535Trr(EnumC56728STl enumC56728STl, int i) {
        this.A00 = i;
        this.A01 = enumC56728STl;
    }

    public static C58543TMy A00(TWH twh, EnumC56728STl enumC56728STl, int i) {
        twh.A0L(new C59535Trr(enumC56728STl, i));
        return twh.A0K();
    }

    @Override // java.lang.annotation.Annotation
    public Class annotationType() {
        return Protobuf.class;
    }

    @Override // java.lang.annotation.Annotation
    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof Protobuf) {
                Protobuf protobuf = (Protobuf) obj;
                if (this.A00 != ((C59535Trr) protobuf).A00 || !this.A01.equals(protobuf.intEncoding())) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.lang.annotation.Annotation
    public int hashCode() {
        return (14552422 ^ this.A00) + (this.A01.hashCode() ^ 2041407134);
    }

    @Override // com.google.firebase.encoders.proto.Protobuf
    public EnumC56728STl intEncoding() {
        return this.A01;
    }

    @Override // java.lang.annotation.Annotation
    public String toString() {
        StringBuilder sb = new StringBuilder("@com.google.firebase.encoders.proto.Protobuf");
        sb.append('(');
        sb.append("tag=");
        sb.append(this.A00);
        sb.append("intEncoding=");
        return AnonymousClass001.A0a(this.A01, sb);
    }
}
