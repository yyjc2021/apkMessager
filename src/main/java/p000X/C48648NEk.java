package p000X;

import com.facebook.proxygen.TraceFieldType;

/* renamed from: X.NEk */
/* loaded from: classes9.dex */
public final class C48648NEk {
    public final C0M4 A01 = AbstractC44811L6q.A0F();
    public final C0M4 A00 = AbstractC36436HSr.A0Y();

    public static final C48648NEk A00() {
        return new C48648NEk();
    }

    public void A01(EnumC40074Izo enumC40074Izo, String str, String str2, int i, int i2, boolean z, boolean z2) {
        C62112rg c62112rgA0K = AbstractC93734aB.A0K(C1OD.A04, AbstractC93734aB.A0J(this.A00), C18M.A00(2253));
        if (c62112rgA0K.isSampled()) {
            c62112rgA0K.A7f("datr_device_snaptu", AbstractC44812L6r.A12(this.A01));
            c62112rgA0K.A5q(enumC40074Izo, "event");
            c62112rgA0K.A7f("location", str);
            c62112rgA0K.A5N("has_banner_seen", Boolean.valueOf(z));
            c62112rgA0K.A7f("consent_event", str2);
            c62112rgA0K.A5N("is_consent_required", Boolean.valueOf(z2));
            c62112rgA0K.A6X(TraceFieldType.ContentType, C18N.A0l(i));
            c62112rgA0K.A6X("carrier_id", C18N.A0l(i2));
            c62112rgA0K.Beo();
        }
    }
}
