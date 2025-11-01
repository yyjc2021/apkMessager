package p000X;

/* renamed from: X.Qgz, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53834Qgz {
    public static final QZA A00 = new QZA();
    public static final QZA A01;

    static {
        QZA qza = null;
        try {
            qza = (QZA) AbstractC50864Ofz.A0v("com.google.protobuf.ExtensionSchemaFull");
        } catch (Exception unused) {
        }
        A01 = qza;
    }

    public static QZA A00() {
        QZA qza = A01;
        if (qza != null) {
            return qza;
        }
        throw AnonymousClass001.A0P("Protobuf runtime is not correctly loaded.");
    }

    public static QZA A01() {
        return A00;
    }
}
