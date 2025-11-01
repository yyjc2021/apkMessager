package p000X;

import java.util.Map;

/* renamed from: X.1co, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC33811co {
    public static final Map A00;
    public static final Map A01;
    public static final Map A02;

    static {
        EnumC33821cp enumC33821cp = EnumC33821cp.A04;
        EnumC34861eq enumC34861eq = EnumC34861eq.A05;
        EnumC34861eq enumC34861eq2 = EnumC34861eq.A02;
        EnumC34861eq enumC34861eq3 = EnumC34861eq.A04;
        EnumC34861eq enumC34861eq4 = EnumC34861eq.A03;
        C03R c03r = new C03R(enumC33821cp, new EnumC34861eq[]{enumC34861eq, enumC34861eq2, enumC34861eq3, enumC34861eq4});
        EnumC33821cp enumC33821cp2 = EnumC33821cp.A02;
        C03R c03r2 = new C03R(enumC33821cp2, new EnumC34861eq[]{enumC34861eq, enumC34861eq2, enumC34861eq4});
        EnumC33821cp enumC33821cp3 = EnumC33821cp.A03;
        A00 = C05A.A0D(c03r, c03r2, new C03R(enumC33821cp3, new EnumC34861eq[]{enumC34861eq, enumC34861eq2, enumC34861eq4}));
        A01 = C05A.A0D(new C03R(enumC33821cp2, "message_expiration_lockbox_state_sync_opt_out_key"), new C03R(enumC33821cp3, "message_expiration_lockbox_state_sync_triggered_key"));
        A02 = C05A.A0D(new C03R("secure_key_store_identity_private_key", "ipr"), new C03R("secure_key_store_identity_public_key", "ipu"));
    }
}
