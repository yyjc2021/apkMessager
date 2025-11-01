package p000X;

/* renamed from: X.289, reason: invalid class name */
/* loaded from: classes2.dex */
public final class AnonymousClass289 {
    public final Class A00;
    public final String A01;

    public AnonymousClass289(Class cls, String str) {
        this.A00 = cls;
        String canonicalName = cls.getCanonicalName();
        if (canonicalName == null) {
            throw AnonymousClass001.A0L("Unable to determine name of class. Use a dedicated string-key or make your class a top-level class.");
        }
        this.A01 = AbstractC10760Rg.A0Z(canonicalName, (str == null || AbstractC18130li.A0Q(str)) ? "" : AbstractC10760Rg.A0N(str, ':'));
    }
}
