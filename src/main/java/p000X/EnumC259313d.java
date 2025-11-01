package p000X;

import java.util.HashSet;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'A06' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* renamed from: X.13d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public class EnumC259313d {
    public static final /* synthetic */ EnumC259313d[] A00;

    @Deprecated
    public static final EnumC259313d A01;
    public static final EnumC259313d A02;
    public static final EnumC259313d A03;
    public static final EnumC259313d A04;
    public static final EnumC259313d A05;
    public static final EnumC259313d A06;
    public static final EnumC259313d A07;
    public static final EnumC259313d A08;
    public static final EnumC259313d A09;
    public static final EnumC259313d A0A;
    public static final EnumC259313d A0B;
    public static final EnumC259313d A0C;
    public static final EnumC259313d A0D;
    public static final EnumC259313d A0E;

    static {
        final int i = 0;
        final int i2 = 5;
        EnumC259313d enumC259313d = new EnumC259313d(i2) { // from class: X.17V

            /* renamed from: $t */
            public final int f35$t;

            /* JADX WARN: Illegal instructions before constructor call */
            {
                String str;
                int i3;
                this.f35$t = i2;
                switch (i2) {
                    case 0:
                        str = "ANY_APP_SIGNED_WITH_PORTAL_PLATFORM_KEY";
                        i3 = 9;
                        break;
                    case 1:
                        str = "ANY_APP_SIGNED_WITH_ANY_PORTAL_KEY";
                        i3 = 10;
                        break;
                    case 2:
                        str = "ANY_APP_SIGNED_WITH_PORTAL_INHOUSE_KEY";
                        i3 = 11;
                        break;
                    case 3:
                        str = "ANY_APP_SIGNED_WITH_ANY_MILAN_KEY";
                        i3 = 12;
                        break;
                    case 4:
                        str = "ANY_APP_SIGNED_WITH_ANY_RL_KEY";
                        i3 = 13;
                        break;
                    case 5:
                        str = "ANY_APP_SIGNED_WITH_FB_INHOUSE_KEY";
                        i3 = 0;
                        break;
                    case 6:
                        str = "ANY_APP_SIGNED_WITH_FB_APP_KEY";
                        i3 = 1;
                        break;
                    case 7:
                        str = "ANY_APP_SIGNED_WITH_FB_FAMILY_KEY";
                        i3 = 2;
                        break;
                    case 8:
                        str = "ANY_APP_SIGNED_WITH_FB_INHOUSE_OR_APP_OR_FAMILY_KEY";
                        i3 = 3;
                        break;
                    case 9:
                        str = "ANY_APP_SIGNED_WITH_INSTAGRAM_KEY";
                        i3 = 4;
                        break;
                    case 10:
                        str = "ANY_APP_SIGNED_WITH_OCULUS_PLATFORM_APPS_KEY";
                        i3 = 5;
                        break;
                    case 11:
                        str = "ANY_APP_SIGNED_WITH_OCULUS_STANDALONE_DEVICE_SYSTEM_KEY";
                        i3 = 6;
                        break;
                    case 12:
                        str = "ANY_APP_SIGNED_WITH_WHATSAPP_KEY";
                        i3 = 7;
                        break;
                    default:
                        str = "ANY_APP_SIGNED_WITH_OXYGEN_PRELOADS_KEY";
                        i3 = 8;
                        break;
                }
                super(str, i3);
            }

            @Override // p000X.EnumC259313d
            public C061504w A00() {
                return AbstractC061404v.A02(C0Cj.A0y);
            }

            @Override // p000X.EnumC259313d
            public C061504w A01() {
                return AbstractC061404v.A02(new HashSet<C061204t>() { // from class: X.11c
                    {
                        addAll(C0Cj.A0i);
                        addAll(C0Cj.A0y);
                    }
                });
            }
        };
        A06 = enumC259313d;
        final int i3 = 1;
        final int i4 = 6;
        EnumC259313d enumC259313d2 = new EnumC259313d(i4) { // from class: X.17V

            /* renamed from: $t */
            public final int f35$t;

            /* JADX WARN: Illegal instructions before constructor call */
            {
                String str;
                int i32;
                this.f35$t = i4;
                switch (i4) {
                    case 0:
                        str = "ANY_APP_SIGNED_WITH_PORTAL_PLATFORM_KEY";
                        i32 = 9;
                        break;
                    case 1:
                        str = "ANY_APP_SIGNED_WITH_ANY_PORTAL_KEY";
                        i32 = 10;
                        break;
                    case 2:
                        str = "ANY_APP_SIGNED_WITH_PORTAL_INHOUSE_KEY";
                        i32 = 11;
                        break;
                    case 3:
                        str = "ANY_APP_SIGNED_WITH_ANY_MILAN_KEY";
                        i32 = 12;
                        break;
                    case 4:
                        str = "ANY_APP_SIGNED_WITH_ANY_RL_KEY";
                        i32 = 13;
                        break;
                    case 5:
                        str = "ANY_APP_SIGNED_WITH_FB_INHOUSE_KEY";
                        i32 = 0;
                        break;
                    case 6:
                        str = "ANY_APP_SIGNED_WITH_FB_APP_KEY";
                        i32 = 1;
                        break;
                    case 7:
                        str = "ANY_APP_SIGNED_WITH_FB_FAMILY_KEY";
                        i32 = 2;
                        break;
                    case 8:
                        str = "ANY_APP_SIGNED_WITH_FB_INHOUSE_OR_APP_OR_FAMILY_KEY";
                        i32 = 3;
                        break;
                    case 9:
                        str = "ANY_APP_SIGNED_WITH_INSTAGRAM_KEY";
                        i32 = 4;
                        break;
                    case 10:
                        str = "ANY_APP_SIGNED_WITH_OCULUS_PLATFORM_APPS_KEY";
                        i32 = 5;
                        break;
                    case 11:
                        str = "ANY_APP_SIGNED_WITH_OCULUS_STANDALONE_DEVICE_SYSTEM_KEY";
                        i32 = 6;
                        break;
                    case 12:
                        str = "ANY_APP_SIGNED_WITH_WHATSAPP_KEY";
                        i32 = 7;
                        break;
                    default:
                        str = "ANY_APP_SIGNED_WITH_OXYGEN_PRELOADS_KEY";
                        i32 = 8;
                        break;
                }
                super(str, i32);
            }

            @Override // p000X.EnumC259313d
            public C061504w A00() {
                return AbstractC061404v.A02(C0Cj.A0y);
            }

            @Override // p000X.EnumC259313d
            public C061504w A01() {
                return AbstractC061404v.A02(new HashSet<C061204t>() { // from class: X.11c
                    {
                        addAll(C0Cj.A0i);
                        addAll(C0Cj.A0y);
                    }
                });
            }
        };
        A04 = enumC259313d2;
        final int i5 = 2;
        final int i6 = 7;
        EnumC259313d enumC259313d3 = new EnumC259313d(i6) { // from class: X.17V

            /* renamed from: $t */
            public final int f35$t;

            /* JADX WARN: Illegal instructions before constructor call */
            {
                String str;
                int i32;
                this.f35$t = i6;
                switch (i6) {
                    case 0:
                        str = "ANY_APP_SIGNED_WITH_PORTAL_PLATFORM_KEY";
                        i32 = 9;
                        break;
                    case 1:
                        str = "ANY_APP_SIGNED_WITH_ANY_PORTAL_KEY";
                        i32 = 10;
                        break;
                    case 2:
                        str = "ANY_APP_SIGNED_WITH_PORTAL_INHOUSE_KEY";
                        i32 = 11;
                        break;
                    case 3:
                        str = "ANY_APP_SIGNED_WITH_ANY_MILAN_KEY";
                        i32 = 12;
                        break;
                    case 4:
                        str = "ANY_APP_SIGNED_WITH_ANY_RL_KEY";
                        i32 = 13;
                        break;
                    case 5:
                        str = "ANY_APP_SIGNED_WITH_FB_INHOUSE_KEY";
                        i32 = 0;
                        break;
                    case 6:
                        str = "ANY_APP_SIGNED_WITH_FB_APP_KEY";
                        i32 = 1;
                        break;
                    case 7:
                        str = "ANY_APP_SIGNED_WITH_FB_FAMILY_KEY";
                        i32 = 2;
                        break;
                    case 8:
                        str = "ANY_APP_SIGNED_WITH_FB_INHOUSE_OR_APP_OR_FAMILY_KEY";
                        i32 = 3;
                        break;
                    case 9:
                        str = "ANY_APP_SIGNED_WITH_INSTAGRAM_KEY";
                        i32 = 4;
                        break;
                    case 10:
                        str = "ANY_APP_SIGNED_WITH_OCULUS_PLATFORM_APPS_KEY";
                        i32 = 5;
                        break;
                    case 11:
                        str = "ANY_APP_SIGNED_WITH_OCULUS_STANDALONE_DEVICE_SYSTEM_KEY";
                        i32 = 6;
                        break;
                    case 12:
                        str = "ANY_APP_SIGNED_WITH_WHATSAPP_KEY";
                        i32 = 7;
                        break;
                    default:
                        str = "ANY_APP_SIGNED_WITH_OXYGEN_PRELOADS_KEY";
                        i32 = 8;
                        break;
                }
                super(str, i32);
            }

            @Override // p000X.EnumC259313d
            public C061504w A00() {
                return AbstractC061404v.A02(C0Cj.A0y);
            }

            @Override // p000X.EnumC259313d
            public C061504w A01() {
                return AbstractC061404v.A02(new HashSet<C061204t>() { // from class: X.11c
                    {
                        addAll(C0Cj.A0i);
                        addAll(C0Cj.A0y);
                    }
                });
            }
        };
        A05 = enumC259313d3;
        final int i7 = 3;
        final int i8 = 8;
        EnumC259313d enumC259313d4 = new EnumC259313d(i8) { // from class: X.17V

            /* renamed from: $t */
            public final int f35$t;

            /* JADX WARN: Illegal instructions before constructor call */
            {
                String str;
                int i32;
                this.f35$t = i8;
                switch (i8) {
                    case 0:
                        str = "ANY_APP_SIGNED_WITH_PORTAL_PLATFORM_KEY";
                        i32 = 9;
                        break;
                    case 1:
                        str = "ANY_APP_SIGNED_WITH_ANY_PORTAL_KEY";
                        i32 = 10;
                        break;
                    case 2:
                        str = "ANY_APP_SIGNED_WITH_PORTAL_INHOUSE_KEY";
                        i32 = 11;
                        break;
                    case 3:
                        str = "ANY_APP_SIGNED_WITH_ANY_MILAN_KEY";
                        i32 = 12;
                        break;
                    case 4:
                        str = "ANY_APP_SIGNED_WITH_ANY_RL_KEY";
                        i32 = 13;
                        break;
                    case 5:
                        str = "ANY_APP_SIGNED_WITH_FB_INHOUSE_KEY";
                        i32 = 0;
                        break;
                    case 6:
                        str = "ANY_APP_SIGNED_WITH_FB_APP_KEY";
                        i32 = 1;
                        break;
                    case 7:
                        str = "ANY_APP_SIGNED_WITH_FB_FAMILY_KEY";
                        i32 = 2;
                        break;
                    case 8:
                        str = "ANY_APP_SIGNED_WITH_FB_INHOUSE_OR_APP_OR_FAMILY_KEY";
                        i32 = 3;
                        break;
                    case 9:
                        str = "ANY_APP_SIGNED_WITH_INSTAGRAM_KEY";
                        i32 = 4;
                        break;
                    case 10:
                        str = "ANY_APP_SIGNED_WITH_OCULUS_PLATFORM_APPS_KEY";
                        i32 = 5;
                        break;
                    case 11:
                        str = "ANY_APP_SIGNED_WITH_OCULUS_STANDALONE_DEVICE_SYSTEM_KEY";
                        i32 = 6;
                        break;
                    case 12:
                        str = "ANY_APP_SIGNED_WITH_WHATSAPP_KEY";
                        i32 = 7;
                        break;
                    default:
                        str = "ANY_APP_SIGNED_WITH_OXYGEN_PRELOADS_KEY";
                        i32 = 8;
                        break;
                }
                super(str, i32);
            }

            @Override // p000X.EnumC259313d
            public C061504w A00() {
                return AbstractC061404v.A02(C0Cj.A0y);
            }

            @Override // p000X.EnumC259313d
            public C061504w A01() {
                return AbstractC061404v.A02(new HashSet<C061204t>() { // from class: X.11c
                    {
                        addAll(C0Cj.A0i);
                        addAll(C0Cj.A0y);
                    }
                });
            }
        };
        A07 = enumC259313d4;
        final int i9 = 4;
        final int i10 = 9;
        EnumC259313d enumC259313d5 = new EnumC259313d(i10) { // from class: X.17V

            /* renamed from: $t */
            public final int f35$t;

            /* JADX WARN: Illegal instructions before constructor call */
            {
                String str;
                int i32;
                this.f35$t = i10;
                switch (i10) {
                    case 0:
                        str = "ANY_APP_SIGNED_WITH_PORTAL_PLATFORM_KEY";
                        i32 = 9;
                        break;
                    case 1:
                        str = "ANY_APP_SIGNED_WITH_ANY_PORTAL_KEY";
                        i32 = 10;
                        break;
                    case 2:
                        str = "ANY_APP_SIGNED_WITH_PORTAL_INHOUSE_KEY";
                        i32 = 11;
                        break;
                    case 3:
                        str = "ANY_APP_SIGNED_WITH_ANY_MILAN_KEY";
                        i32 = 12;
                        break;
                    case 4:
                        str = "ANY_APP_SIGNED_WITH_ANY_RL_KEY";
                        i32 = 13;
                        break;
                    case 5:
                        str = "ANY_APP_SIGNED_WITH_FB_INHOUSE_KEY";
                        i32 = 0;
                        break;
                    case 6:
                        str = "ANY_APP_SIGNED_WITH_FB_APP_KEY";
                        i32 = 1;
                        break;
                    case 7:
                        str = "ANY_APP_SIGNED_WITH_FB_FAMILY_KEY";
                        i32 = 2;
                        break;
                    case 8:
                        str = "ANY_APP_SIGNED_WITH_FB_INHOUSE_OR_APP_OR_FAMILY_KEY";
                        i32 = 3;
                        break;
                    case 9:
                        str = "ANY_APP_SIGNED_WITH_INSTAGRAM_KEY";
                        i32 = 4;
                        break;
                    case 10:
                        str = "ANY_APP_SIGNED_WITH_OCULUS_PLATFORM_APPS_KEY";
                        i32 = 5;
                        break;
                    case 11:
                        str = "ANY_APP_SIGNED_WITH_OCULUS_STANDALONE_DEVICE_SYSTEM_KEY";
                        i32 = 6;
                        break;
                    case 12:
                        str = "ANY_APP_SIGNED_WITH_WHATSAPP_KEY";
                        i32 = 7;
                        break;
                    default:
                        str = "ANY_APP_SIGNED_WITH_OXYGEN_PRELOADS_KEY";
                        i32 = 8;
                        break;
                }
                super(str, i32);
            }

            @Override // p000X.EnumC259313d
            public C061504w A00() {
                return AbstractC061404v.A02(C0Cj.A0y);
            }

            @Override // p000X.EnumC259313d
            public C061504w A01() {
                return AbstractC061404v.A02(new HashSet<C061204t>() { // from class: X.11c
                    {
                        addAll(C0Cj.A0i);
                        addAll(C0Cj.A0y);
                    }
                });
            }
        };
        A08 = enumC259313d5;
        final int i11 = 10;
        EnumC259313d enumC259313d6 = new EnumC259313d(i11) { // from class: X.17V

            /* renamed from: $t */
            public final int f35$t;

            /* JADX WARN: Illegal instructions before constructor call */
            {
                String str;
                int i32;
                this.f35$t = i11;
                switch (i11) {
                    case 0:
                        str = "ANY_APP_SIGNED_WITH_PORTAL_PLATFORM_KEY";
                        i32 = 9;
                        break;
                    case 1:
                        str = "ANY_APP_SIGNED_WITH_ANY_PORTAL_KEY";
                        i32 = 10;
                        break;
                    case 2:
                        str = "ANY_APP_SIGNED_WITH_PORTAL_INHOUSE_KEY";
                        i32 = 11;
                        break;
                    case 3:
                        str = "ANY_APP_SIGNED_WITH_ANY_MILAN_KEY";
                        i32 = 12;
                        break;
                    case 4:
                        str = "ANY_APP_SIGNED_WITH_ANY_RL_KEY";
                        i32 = 13;
                        break;
                    case 5:
                        str = "ANY_APP_SIGNED_WITH_FB_INHOUSE_KEY";
                        i32 = 0;
                        break;
                    case 6:
                        str = "ANY_APP_SIGNED_WITH_FB_APP_KEY";
                        i32 = 1;
                        break;
                    case 7:
                        str = "ANY_APP_SIGNED_WITH_FB_FAMILY_KEY";
                        i32 = 2;
                        break;
                    case 8:
                        str = "ANY_APP_SIGNED_WITH_FB_INHOUSE_OR_APP_OR_FAMILY_KEY";
                        i32 = 3;
                        break;
                    case 9:
                        str = "ANY_APP_SIGNED_WITH_INSTAGRAM_KEY";
                        i32 = 4;
                        break;
                    case 10:
                        str = "ANY_APP_SIGNED_WITH_OCULUS_PLATFORM_APPS_KEY";
                        i32 = 5;
                        break;
                    case 11:
                        str = "ANY_APP_SIGNED_WITH_OCULUS_STANDALONE_DEVICE_SYSTEM_KEY";
                        i32 = 6;
                        break;
                    case 12:
                        str = "ANY_APP_SIGNED_WITH_WHATSAPP_KEY";
                        i32 = 7;
                        break;
                    default:
                        str = "ANY_APP_SIGNED_WITH_OXYGEN_PRELOADS_KEY";
                        i32 = 8;
                        break;
                }
                super(str, i32);
            }

            @Override // p000X.EnumC259313d
            public C061504w A00() {
                return AbstractC061404v.A02(C0Cj.A0y);
            }

            @Override // p000X.EnumC259313d
            public C061504w A01() {
                return AbstractC061404v.A02(new HashSet<C061204t>() { // from class: X.11c
                    {
                        addAll(C0Cj.A0i);
                        addAll(C0Cj.A0y);
                    }
                });
            }
        };
        A09 = enumC259313d6;
        final int i12 = 11;
        EnumC259313d enumC259313d7 = new EnumC259313d(i12) { // from class: X.17V

            /* renamed from: $t */
            public final int f35$t;

            /* JADX WARN: Illegal instructions before constructor call */
            {
                String str;
                int i32;
                this.f35$t = i12;
                switch (i12) {
                    case 0:
                        str = "ANY_APP_SIGNED_WITH_PORTAL_PLATFORM_KEY";
                        i32 = 9;
                        break;
                    case 1:
                        str = "ANY_APP_SIGNED_WITH_ANY_PORTAL_KEY";
                        i32 = 10;
                        break;
                    case 2:
                        str = "ANY_APP_SIGNED_WITH_PORTAL_INHOUSE_KEY";
                        i32 = 11;
                        break;
                    case 3:
                        str = "ANY_APP_SIGNED_WITH_ANY_MILAN_KEY";
                        i32 = 12;
                        break;
                    case 4:
                        str = "ANY_APP_SIGNED_WITH_ANY_RL_KEY";
                        i32 = 13;
                        break;
                    case 5:
                        str = "ANY_APP_SIGNED_WITH_FB_INHOUSE_KEY";
                        i32 = 0;
                        break;
                    case 6:
                        str = "ANY_APP_SIGNED_WITH_FB_APP_KEY";
                        i32 = 1;
                        break;
                    case 7:
                        str = "ANY_APP_SIGNED_WITH_FB_FAMILY_KEY";
                        i32 = 2;
                        break;
                    case 8:
                        str = "ANY_APP_SIGNED_WITH_FB_INHOUSE_OR_APP_OR_FAMILY_KEY";
                        i32 = 3;
                        break;
                    case 9:
                        str = "ANY_APP_SIGNED_WITH_INSTAGRAM_KEY";
                        i32 = 4;
                        break;
                    case 10:
                        str = "ANY_APP_SIGNED_WITH_OCULUS_PLATFORM_APPS_KEY";
                        i32 = 5;
                        break;
                    case 11:
                        str = "ANY_APP_SIGNED_WITH_OCULUS_STANDALONE_DEVICE_SYSTEM_KEY";
                        i32 = 6;
                        break;
                    case 12:
                        str = "ANY_APP_SIGNED_WITH_WHATSAPP_KEY";
                        i32 = 7;
                        break;
                    default:
                        str = "ANY_APP_SIGNED_WITH_OXYGEN_PRELOADS_KEY";
                        i32 = 8;
                        break;
                }
                super(str, i32);
            }

            @Override // p000X.EnumC259313d
            public C061504w A00() {
                return AbstractC061404v.A02(C0Cj.A0y);
            }

            @Override // p000X.EnumC259313d
            public C061504w A01() {
                return AbstractC061404v.A02(new HashSet<C061204t>() { // from class: X.11c
                    {
                        addAll(C0Cj.A0i);
                        addAll(C0Cj.A0y);
                    }
                });
            }
        };
        A0A = enumC259313d7;
        final int i13 = 12;
        EnumC259313d enumC259313d8 = new EnumC259313d(i13) { // from class: X.17V

            /* renamed from: $t */
            public final int f35$t;

            /* JADX WARN: Illegal instructions before constructor call */
            {
                String str;
                int i32;
                this.f35$t = i13;
                switch (i13) {
                    case 0:
                        str = "ANY_APP_SIGNED_WITH_PORTAL_PLATFORM_KEY";
                        i32 = 9;
                        break;
                    case 1:
                        str = "ANY_APP_SIGNED_WITH_ANY_PORTAL_KEY";
                        i32 = 10;
                        break;
                    case 2:
                        str = "ANY_APP_SIGNED_WITH_PORTAL_INHOUSE_KEY";
                        i32 = 11;
                        break;
                    case 3:
                        str = "ANY_APP_SIGNED_WITH_ANY_MILAN_KEY";
                        i32 = 12;
                        break;
                    case 4:
                        str = "ANY_APP_SIGNED_WITH_ANY_RL_KEY";
                        i32 = 13;
                        break;
                    case 5:
                        str = "ANY_APP_SIGNED_WITH_FB_INHOUSE_KEY";
                        i32 = 0;
                        break;
                    case 6:
                        str = "ANY_APP_SIGNED_WITH_FB_APP_KEY";
                        i32 = 1;
                        break;
                    case 7:
                        str = "ANY_APP_SIGNED_WITH_FB_FAMILY_KEY";
                        i32 = 2;
                        break;
                    case 8:
                        str = "ANY_APP_SIGNED_WITH_FB_INHOUSE_OR_APP_OR_FAMILY_KEY";
                        i32 = 3;
                        break;
                    case 9:
                        str = "ANY_APP_SIGNED_WITH_INSTAGRAM_KEY";
                        i32 = 4;
                        break;
                    case 10:
                        str = "ANY_APP_SIGNED_WITH_OCULUS_PLATFORM_APPS_KEY";
                        i32 = 5;
                        break;
                    case 11:
                        str = "ANY_APP_SIGNED_WITH_OCULUS_STANDALONE_DEVICE_SYSTEM_KEY";
                        i32 = 6;
                        break;
                    case 12:
                        str = "ANY_APP_SIGNED_WITH_WHATSAPP_KEY";
                        i32 = 7;
                        break;
                    default:
                        str = "ANY_APP_SIGNED_WITH_OXYGEN_PRELOADS_KEY";
                        i32 = 8;
                        break;
                }
                super(str, i32);
            }

            @Override // p000X.EnumC259313d
            public C061504w A00() {
                return AbstractC061404v.A02(C0Cj.A0y);
            }

            @Override // p000X.EnumC259313d
            public C061504w A01() {
                return AbstractC061404v.A02(new HashSet<C061204t>() { // from class: X.11c
                    {
                        addAll(C0Cj.A0i);
                        addAll(C0Cj.A0y);
                    }
                });
            }
        };
        A0E = enumC259313d8;
        final int i14 = 13;
        EnumC259313d enumC259313d9 = new EnumC259313d(i14) { // from class: X.17V

            /* renamed from: $t */
            public final int f35$t;

            /* JADX WARN: Illegal instructions before constructor call */
            {
                String str;
                int i32;
                this.f35$t = i14;
                switch (i14) {
                    case 0:
                        str = "ANY_APP_SIGNED_WITH_PORTAL_PLATFORM_KEY";
                        i32 = 9;
                        break;
                    case 1:
                        str = "ANY_APP_SIGNED_WITH_ANY_PORTAL_KEY";
                        i32 = 10;
                        break;
                    case 2:
                        str = "ANY_APP_SIGNED_WITH_PORTAL_INHOUSE_KEY";
                        i32 = 11;
                        break;
                    case 3:
                        str = "ANY_APP_SIGNED_WITH_ANY_MILAN_KEY";
                        i32 = 12;
                        break;
                    case 4:
                        str = "ANY_APP_SIGNED_WITH_ANY_RL_KEY";
                        i32 = 13;
                        break;
                    case 5:
                        str = "ANY_APP_SIGNED_WITH_FB_INHOUSE_KEY";
                        i32 = 0;
                        break;
                    case 6:
                        str = "ANY_APP_SIGNED_WITH_FB_APP_KEY";
                        i32 = 1;
                        break;
                    case 7:
                        str = "ANY_APP_SIGNED_WITH_FB_FAMILY_KEY";
                        i32 = 2;
                        break;
                    case 8:
                        str = "ANY_APP_SIGNED_WITH_FB_INHOUSE_OR_APP_OR_FAMILY_KEY";
                        i32 = 3;
                        break;
                    case 9:
                        str = "ANY_APP_SIGNED_WITH_INSTAGRAM_KEY";
                        i32 = 4;
                        break;
                    case 10:
                        str = "ANY_APP_SIGNED_WITH_OCULUS_PLATFORM_APPS_KEY";
                        i32 = 5;
                        break;
                    case 11:
                        str = "ANY_APP_SIGNED_WITH_OCULUS_STANDALONE_DEVICE_SYSTEM_KEY";
                        i32 = 6;
                        break;
                    case 12:
                        str = "ANY_APP_SIGNED_WITH_WHATSAPP_KEY";
                        i32 = 7;
                        break;
                    default:
                        str = "ANY_APP_SIGNED_WITH_OXYGEN_PRELOADS_KEY";
                        i32 = 8;
                        break;
                }
                super(str, i32);
            }

            @Override // p000X.EnumC259313d
            public C061504w A00() {
                return AbstractC061404v.A02(C0Cj.A0y);
            }

            @Override // p000X.EnumC259313d
            public C061504w A01() {
                return AbstractC061404v.A02(new HashSet<C061204t>() { // from class: X.11c
                    {
                        addAll(C0Cj.A0i);
                        addAll(C0Cj.A0y);
                    }
                });
            }
        };
        A0B = enumC259313d9;
        EnumC259313d enumC259313d10 = new EnumC259313d(i) { // from class: X.17V

            /* renamed from: $t */
            public final int f35$t;

            /* JADX WARN: Illegal instructions before constructor call */
            {
                String str;
                int i32;
                this.f35$t = i;
                switch (i) {
                    case 0:
                        str = "ANY_APP_SIGNED_WITH_PORTAL_PLATFORM_KEY";
                        i32 = 9;
                        break;
                    case 1:
                        str = "ANY_APP_SIGNED_WITH_ANY_PORTAL_KEY";
                        i32 = 10;
                        break;
                    case 2:
                        str = "ANY_APP_SIGNED_WITH_PORTAL_INHOUSE_KEY";
                        i32 = 11;
                        break;
                    case 3:
                        str = "ANY_APP_SIGNED_WITH_ANY_MILAN_KEY";
                        i32 = 12;
                        break;
                    case 4:
                        str = "ANY_APP_SIGNED_WITH_ANY_RL_KEY";
                        i32 = 13;
                        break;
                    case 5:
                        str = "ANY_APP_SIGNED_WITH_FB_INHOUSE_KEY";
                        i32 = 0;
                        break;
                    case 6:
                        str = "ANY_APP_SIGNED_WITH_FB_APP_KEY";
                        i32 = 1;
                        break;
                    case 7:
                        str = "ANY_APP_SIGNED_WITH_FB_FAMILY_KEY";
                        i32 = 2;
                        break;
                    case 8:
                        str = "ANY_APP_SIGNED_WITH_FB_INHOUSE_OR_APP_OR_FAMILY_KEY";
                        i32 = 3;
                        break;
                    case 9:
                        str = "ANY_APP_SIGNED_WITH_INSTAGRAM_KEY";
                        i32 = 4;
                        break;
                    case 10:
                        str = "ANY_APP_SIGNED_WITH_OCULUS_PLATFORM_APPS_KEY";
                        i32 = 5;
                        break;
                    case 11:
                        str = "ANY_APP_SIGNED_WITH_OCULUS_STANDALONE_DEVICE_SYSTEM_KEY";
                        i32 = 6;
                        break;
                    case 12:
                        str = "ANY_APP_SIGNED_WITH_WHATSAPP_KEY";
                        i32 = 7;
                        break;
                    default:
                        str = "ANY_APP_SIGNED_WITH_OXYGEN_PRELOADS_KEY";
                        i32 = 8;
                        break;
                }
                super(str, i32);
            }

            @Override // p000X.EnumC259313d
            public C061504w A00() {
                return AbstractC061404v.A02(C0Cj.A0y);
            }

            @Override // p000X.EnumC259313d
            public C061504w A01() {
                return AbstractC061404v.A02(new HashSet<C061204t>() { // from class: X.11c
                    {
                        addAll(C0Cj.A0i);
                        addAll(C0Cj.A0y);
                    }
                });
            }
        };
        A0D = enumC259313d10;
        EnumC259313d enumC259313d11 = new EnumC259313d(i3) { // from class: X.17V

            /* renamed from: $t */
            public final int f35$t;

            /* JADX WARN: Illegal instructions before constructor call */
            {
                String str;
                int i32;
                this.f35$t = i3;
                switch (i3) {
                    case 0:
                        str = "ANY_APP_SIGNED_WITH_PORTAL_PLATFORM_KEY";
                        i32 = 9;
                        break;
                    case 1:
                        str = "ANY_APP_SIGNED_WITH_ANY_PORTAL_KEY";
                        i32 = 10;
                        break;
                    case 2:
                        str = "ANY_APP_SIGNED_WITH_PORTAL_INHOUSE_KEY";
                        i32 = 11;
                        break;
                    case 3:
                        str = "ANY_APP_SIGNED_WITH_ANY_MILAN_KEY";
                        i32 = 12;
                        break;
                    case 4:
                        str = "ANY_APP_SIGNED_WITH_ANY_RL_KEY";
                        i32 = 13;
                        break;
                    case 5:
                        str = "ANY_APP_SIGNED_WITH_FB_INHOUSE_KEY";
                        i32 = 0;
                        break;
                    case 6:
                        str = "ANY_APP_SIGNED_WITH_FB_APP_KEY";
                        i32 = 1;
                        break;
                    case 7:
                        str = "ANY_APP_SIGNED_WITH_FB_FAMILY_KEY";
                        i32 = 2;
                        break;
                    case 8:
                        str = "ANY_APP_SIGNED_WITH_FB_INHOUSE_OR_APP_OR_FAMILY_KEY";
                        i32 = 3;
                        break;
                    case 9:
                        str = "ANY_APP_SIGNED_WITH_INSTAGRAM_KEY";
                        i32 = 4;
                        break;
                    case 10:
                        str = "ANY_APP_SIGNED_WITH_OCULUS_PLATFORM_APPS_KEY";
                        i32 = 5;
                        break;
                    case 11:
                        str = "ANY_APP_SIGNED_WITH_OCULUS_STANDALONE_DEVICE_SYSTEM_KEY";
                        i32 = 6;
                        break;
                    case 12:
                        str = "ANY_APP_SIGNED_WITH_WHATSAPP_KEY";
                        i32 = 7;
                        break;
                    default:
                        str = "ANY_APP_SIGNED_WITH_OXYGEN_PRELOADS_KEY";
                        i32 = 8;
                        break;
                }
                super(str, i32);
            }

            @Override // p000X.EnumC259313d
            public C061504w A00() {
                return AbstractC061404v.A02(C0Cj.A0y);
            }

            @Override // p000X.EnumC259313d
            public C061504w A01() {
                return AbstractC061404v.A02(new HashSet<C061204t>() { // from class: X.11c
                    {
                        addAll(C0Cj.A0i);
                        addAll(C0Cj.A0y);
                    }
                });
            }
        };
        A02 = enumC259313d11;
        EnumC259313d enumC259313d12 = new EnumC259313d(i5) { // from class: X.17V

            /* renamed from: $t */
            public final int f35$t;

            /* JADX WARN: Illegal instructions before constructor call */
            {
                String str;
                int i32;
                this.f35$t = i5;
                switch (i5) {
                    case 0:
                        str = "ANY_APP_SIGNED_WITH_PORTAL_PLATFORM_KEY";
                        i32 = 9;
                        break;
                    case 1:
                        str = "ANY_APP_SIGNED_WITH_ANY_PORTAL_KEY";
                        i32 = 10;
                        break;
                    case 2:
                        str = "ANY_APP_SIGNED_WITH_PORTAL_INHOUSE_KEY";
                        i32 = 11;
                        break;
                    case 3:
                        str = "ANY_APP_SIGNED_WITH_ANY_MILAN_KEY";
                        i32 = 12;
                        break;
                    case 4:
                        str = "ANY_APP_SIGNED_WITH_ANY_RL_KEY";
                        i32 = 13;
                        break;
                    case 5:
                        str = "ANY_APP_SIGNED_WITH_FB_INHOUSE_KEY";
                        i32 = 0;
                        break;
                    case 6:
                        str = "ANY_APP_SIGNED_WITH_FB_APP_KEY";
                        i32 = 1;
                        break;
                    case 7:
                        str = "ANY_APP_SIGNED_WITH_FB_FAMILY_KEY";
                        i32 = 2;
                        break;
                    case 8:
                        str = "ANY_APP_SIGNED_WITH_FB_INHOUSE_OR_APP_OR_FAMILY_KEY";
                        i32 = 3;
                        break;
                    case 9:
                        str = "ANY_APP_SIGNED_WITH_INSTAGRAM_KEY";
                        i32 = 4;
                        break;
                    case 10:
                        str = "ANY_APP_SIGNED_WITH_OCULUS_PLATFORM_APPS_KEY";
                        i32 = 5;
                        break;
                    case 11:
                        str = "ANY_APP_SIGNED_WITH_OCULUS_STANDALONE_DEVICE_SYSTEM_KEY";
                        i32 = 6;
                        break;
                    case 12:
                        str = "ANY_APP_SIGNED_WITH_WHATSAPP_KEY";
                        i32 = 7;
                        break;
                    default:
                        str = "ANY_APP_SIGNED_WITH_OXYGEN_PRELOADS_KEY";
                        i32 = 8;
                        break;
                }
                super(str, i32);
            }

            @Override // p000X.EnumC259313d
            public C061504w A00() {
                return AbstractC061404v.A02(C0Cj.A0y);
            }

            @Override // p000X.EnumC259313d
            public C061504w A01() {
                return AbstractC061404v.A02(new HashSet<C061204t>() { // from class: X.11c
                    {
                        addAll(C0Cj.A0i);
                        addAll(C0Cj.A0y);
                    }
                });
            }
        };
        A0C = enumC259313d12;
        EnumC259313d enumC259313d13 = new EnumC259313d(i7) { // from class: X.17V

            /* renamed from: $t */
            public final int f35$t;

            /* JADX WARN: Illegal instructions before constructor call */
            {
                String str;
                int i32;
                this.f35$t = i7;
                switch (i7) {
                    case 0:
                        str = "ANY_APP_SIGNED_WITH_PORTAL_PLATFORM_KEY";
                        i32 = 9;
                        break;
                    case 1:
                        str = "ANY_APP_SIGNED_WITH_ANY_PORTAL_KEY";
                        i32 = 10;
                        break;
                    case 2:
                        str = "ANY_APP_SIGNED_WITH_PORTAL_INHOUSE_KEY";
                        i32 = 11;
                        break;
                    case 3:
                        str = "ANY_APP_SIGNED_WITH_ANY_MILAN_KEY";
                        i32 = 12;
                        break;
                    case 4:
                        str = "ANY_APP_SIGNED_WITH_ANY_RL_KEY";
                        i32 = 13;
                        break;
                    case 5:
                        str = "ANY_APP_SIGNED_WITH_FB_INHOUSE_KEY";
                        i32 = 0;
                        break;
                    case 6:
                        str = "ANY_APP_SIGNED_WITH_FB_APP_KEY";
                        i32 = 1;
                        break;
                    case 7:
                        str = "ANY_APP_SIGNED_WITH_FB_FAMILY_KEY";
                        i32 = 2;
                        break;
                    case 8:
                        str = "ANY_APP_SIGNED_WITH_FB_INHOUSE_OR_APP_OR_FAMILY_KEY";
                        i32 = 3;
                        break;
                    case 9:
                        str = "ANY_APP_SIGNED_WITH_INSTAGRAM_KEY";
                        i32 = 4;
                        break;
                    case 10:
                        str = "ANY_APP_SIGNED_WITH_OCULUS_PLATFORM_APPS_KEY";
                        i32 = 5;
                        break;
                    case 11:
                        str = "ANY_APP_SIGNED_WITH_OCULUS_STANDALONE_DEVICE_SYSTEM_KEY";
                        i32 = 6;
                        break;
                    case 12:
                        str = "ANY_APP_SIGNED_WITH_WHATSAPP_KEY";
                        i32 = 7;
                        break;
                    default:
                        str = "ANY_APP_SIGNED_WITH_OXYGEN_PRELOADS_KEY";
                        i32 = 8;
                        break;
                }
                super(str, i32);
            }

            @Override // p000X.EnumC259313d
            public C061504w A00() {
                return AbstractC061404v.A02(C0Cj.A0y);
            }

            @Override // p000X.EnumC259313d
            public C061504w A01() {
                return AbstractC061404v.A02(new HashSet<C061204t>() { // from class: X.11c
                    {
                        addAll(C0Cj.A0i);
                        addAll(C0Cj.A0y);
                    }
                });
            }
        };
        A01 = enumC259313d13;
        EnumC259313d enumC259313d14 = new EnumC259313d(i9) { // from class: X.17V

            /* renamed from: $t */
            public final int f35$t;

            /* JADX WARN: Illegal instructions before constructor call */
            {
                String str;
                int i32;
                this.f35$t = i9;
                switch (i9) {
                    case 0:
                        str = "ANY_APP_SIGNED_WITH_PORTAL_PLATFORM_KEY";
                        i32 = 9;
                        break;
                    case 1:
                        str = "ANY_APP_SIGNED_WITH_ANY_PORTAL_KEY";
                        i32 = 10;
                        break;
                    case 2:
                        str = "ANY_APP_SIGNED_WITH_PORTAL_INHOUSE_KEY";
                        i32 = 11;
                        break;
                    case 3:
                        str = "ANY_APP_SIGNED_WITH_ANY_MILAN_KEY";
                        i32 = 12;
                        break;
                    case 4:
                        str = "ANY_APP_SIGNED_WITH_ANY_RL_KEY";
                        i32 = 13;
                        break;
                    case 5:
                        str = "ANY_APP_SIGNED_WITH_FB_INHOUSE_KEY";
                        i32 = 0;
                        break;
                    case 6:
                        str = "ANY_APP_SIGNED_WITH_FB_APP_KEY";
                        i32 = 1;
                        break;
                    case 7:
                        str = "ANY_APP_SIGNED_WITH_FB_FAMILY_KEY";
                        i32 = 2;
                        break;
                    case 8:
                        str = "ANY_APP_SIGNED_WITH_FB_INHOUSE_OR_APP_OR_FAMILY_KEY";
                        i32 = 3;
                        break;
                    case 9:
                        str = "ANY_APP_SIGNED_WITH_INSTAGRAM_KEY";
                        i32 = 4;
                        break;
                    case 10:
                        str = "ANY_APP_SIGNED_WITH_OCULUS_PLATFORM_APPS_KEY";
                        i32 = 5;
                        break;
                    case 11:
                        str = "ANY_APP_SIGNED_WITH_OCULUS_STANDALONE_DEVICE_SYSTEM_KEY";
                        i32 = 6;
                        break;
                    case 12:
                        str = "ANY_APP_SIGNED_WITH_WHATSAPP_KEY";
                        i32 = 7;
                        break;
                    default:
                        str = "ANY_APP_SIGNED_WITH_OXYGEN_PRELOADS_KEY";
                        i32 = 8;
                        break;
                }
                super(str, i32);
            }

            @Override // p000X.EnumC259313d
            public C061504w A00() {
                return AbstractC061404v.A02(C0Cj.A0y);
            }

            @Override // p000X.EnumC259313d
            public C061504w A01() {
                return AbstractC061404v.A02(new HashSet<C061204t>() { // from class: X.11c
                    {
                        addAll(C0Cj.A0i);
                        addAll(C0Cj.A0y);
                    }
                });
            }
        };
        A03 = enumC259313d14;
        A00 = new EnumC259313d[]{enumC259313d, enumC259313d2, enumC259313d3, enumC259313d4, enumC259313d5, enumC259313d6, enumC259313d7, enumC259313d8, enumC259313d9, enumC259313d10, enumC259313d11, enumC259313d12, enumC259313d13, enumC259313d14, new EnumC259313d("ANY_APP_SIGNED_WITH_ANY_FB_TRUSTED_KEY", 14)};
    }

    public static EnumC259313d valueOf(String str) {
        return (EnumC259313d) Enum.valueOf(EnumC259313d.class, str);
    }

    public static EnumC259313d[] values() {
        return (EnumC259313d[]) A00.clone();
    }

    public C061504w A00() {
        return AbstractC061404v.A00();
    }

    public C061504w A01() {
        return AbstractC061404v.A00();
    }

    public EnumC259313d(String str, int i) {
    }
}
