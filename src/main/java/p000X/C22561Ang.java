package p000X;

import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.locationsharing.core.models.LiveLocationSession;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Ang */
/* loaded from: classes6.dex */
public final class C22561Ang extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f969$t;
    public int A00;
    public Object A01;
    public Object A02;
    public Object A03;
    public Object A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22561Ang(Object obj, Object obj2, Object obj3, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f969$t = i;
        this.A03 = obj;
        this.A02 = obj2;
        this.A01 = obj3;
    }

    public static C22561Ang A00(Object obj, Object obj2, Object obj3, InterfaceC09350Kg interfaceC09350Kg, int i) {
        return new C22561Ang(obj, obj2, obj3, interfaceC09350Kg, i, 42);
    }

    public static void A01(Object obj, Object obj2, C22561Ang c22561Ang, int i) {
        c22561Ang.A02 = obj;
        c22561Ang.A03 = obj2;
        c22561Ang.A00 = i;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        Object obj2;
        Object obj3;
        int i;
        Object obj4;
        Object obj5;
        Object obj6;
        int i2;
        Object obj7;
        int i3;
        Object obj8;
        Object obj9;
        Object obj10;
        int i4;
        Object obj11;
        Object obj12;
        int i5;
        C22561Ang c22561AngA00;
        C22561Ang c22561Ang;
        Boolean bool;
        InterfaceC36416HRw interfaceC36416HRw;
        C28038DJj c28038DJj;
        LiveLocationSession liveLocationSession;
        int i6;
        Object obj13;
        Object obj14;
        Object obj15;
        Object obj16;
        int i7;
        switch (this.f969$t) {
            case 0:
                obj13 = this.A04;
                obj14 = this.A02;
                obj15 = this.A01;
                obj16 = this.A03;
                i7 = 0;
                return new C22561Ang(obj13, obj16, obj14, obj15, interfaceC09350Kg, i7);
            case 1:
                obj2 = this.A01;
                obj3 = this.A04;
                i = 1;
                c22561Ang = new C22561Ang(obj2, obj3, interfaceC09350Kg, i);
                c22561Ang.A02 = obj;
                return c22561Ang;
            case 2:
                obj4 = this.A04;
                obj5 = this.A01;
                obj6 = this.A02;
                i2 = 2;
                c22561AngA00 = A00(obj5, obj4, obj6, interfaceC09350Kg, i2);
                c22561AngA00.A03 = obj;
                return c22561AngA00;
            case 3:
                obj2 = this.A01;
                obj3 = this.A04;
                i = 3;
                c22561Ang = new C22561Ang(obj2, obj3, interfaceC09350Kg, i);
                c22561Ang.A02 = obj;
                return c22561Ang;
            case 4:
                obj7 = this.A04;
                i3 = 4;
                C22561Ang c22561Ang2 = new C22561Ang(obj7, interfaceC09350Kg, i3);
                c22561Ang2.A01 = obj;
                return c22561Ang2;
            case 5:
                obj8 = this.A03;
                obj9 = this.A02;
                obj10 = this.A01;
                i4 = 5;
                C22561Ang c22561Ang3 = new C22561Ang(obj8, obj9, obj10, interfaceC09350Kg, i4);
                c22561Ang3.A04 = obj;
                return c22561Ang3;
            case 6:
                obj9 = this.A02;
                obj10 = this.A01;
                obj8 = this.A03;
                i4 = 6;
                C22561Ang c22561Ang32 = new C22561Ang(obj8, obj9, obj10, interfaceC09350Kg, i4);
                c22561Ang32.A04 = obj;
                return c22561Ang32;
            case 7:
                obj13 = this.A04;
                obj16 = this.A03;
                obj14 = this.A02;
                obj15 = this.A01;
                i7 = 7;
                return new C22561Ang(obj13, obj16, obj14, obj15, interfaceC09350Kg, i7);
            case 8:
                obj16 = this.A03;
                obj14 = this.A02;
                obj13 = this.A04;
                obj15 = this.A01;
                i7 = 8;
                return new C22561Ang(obj13, obj16, obj14, obj15, interfaceC09350Kg, i7);
            case 9:
                obj13 = this.A04;
                obj16 = this.A03;
                obj15 = this.A01;
                obj14 = this.A02;
                i7 = 9;
                return new C22561Ang(obj13, obj16, obj14, obj15, interfaceC09350Kg, i7);
            case 10:
                obj16 = this.A03;
                obj13 = this.A04;
                obj15 = this.A01;
                obj14 = this.A02;
                i7 = 10;
                return new C22561Ang(obj13, obj16, obj14, obj15, interfaceC09350Kg, i7);
            case 11:
                obj13 = this.A04;
                obj16 = this.A03;
                obj15 = this.A01;
                obj14 = this.A02;
                i7 = 11;
                return new C22561Ang(obj13, obj16, obj14, obj15, interfaceC09350Kg, i7);
            case 12:
                obj13 = this.A04;
                obj16 = this.A03;
                obj15 = this.A01;
                obj14 = this.A02;
                i7 = 12;
                return new C22561Ang(obj13, obj16, obj14, obj15, interfaceC09350Kg, i7);
            case 13:
                return A00(this.A01, this.A04, this.A02, interfaceC09350Kg, 13);
            case 14:
                obj15 = this.A01;
                obj14 = this.A02;
                obj16 = this.A03;
                obj13 = this.A04;
                i7 = 14;
                return new C22561Ang(obj13, obj16, obj14, obj15, interfaceC09350Kg, i7);
            case 15:
                obj4 = this.A04;
                obj5 = this.A01;
                obj6 = this.A02;
                i2 = 15;
                c22561AngA00 = A00(obj5, obj4, obj6, interfaceC09350Kg, i2);
                c22561AngA00.A03 = obj;
                return c22561AngA00;
            case 16:
                obj13 = this.A04;
                obj15 = this.A01;
                obj16 = this.A03;
                obj14 = this.A02;
                i7 = 16;
                return new C22561Ang(obj13, obj16, obj14, obj15, interfaceC09350Kg, i7);
            case 17:
                obj13 = this.A04;
                obj15 = this.A01;
                obj16 = this.A03;
                obj14 = this.A02;
                i7 = 17;
                return new C22561Ang(obj13, obj16, obj14, obj15, interfaceC09350Kg, i7);
            case 18:
                obj13 = this.A04;
                obj15 = this.A01;
                obj16 = this.A03;
                obj14 = this.A02;
                i7 = 18;
                return new C22561Ang(obj13, obj16, obj14, obj15, interfaceC09350Kg, i7);
            case 19:
                obj11 = this.A04;
                obj12 = this.A01;
                i5 = 19;
                c22561Ang = new C22561Ang(obj12, obj11, interfaceC09350Kg, i5);
                c22561Ang.A02 = obj;
                return c22561Ang;
            case 20:
                obj16 = this.A03;
                obj13 = this.A04;
                obj15 = this.A01;
                obj14 = this.A02;
                i7 = 20;
                return new C22561Ang(obj13, obj16, obj14, obj15, interfaceC09350Kg, i7);
            case 21:
                obj9 = this.A02;
                obj10 = this.A01;
                obj8 = this.A03;
                i4 = 21;
                C22561Ang c22561Ang322 = new C22561Ang(obj8, obj9, obj10, interfaceC09350Kg, i4);
                c22561Ang322.A04 = obj;
                return c22561Ang322;
            case 22:
                obj9 = this.A02;
                obj10 = this.A01;
                obj8 = this.A03;
                i4 = 22;
                C22561Ang c22561Ang3222 = new C22561Ang(obj8, obj9, obj10, interfaceC09350Kg, i4);
                c22561Ang3222.A04 = obj;
                return c22561Ang3222;
            case 23:
                obj9 = this.A02;
                obj10 = this.A01;
                obj8 = this.A03;
                i4 = 23;
                C22561Ang c22561Ang32222 = new C22561Ang(obj8, obj9, obj10, interfaceC09350Kg, i4);
                c22561Ang32222.A04 = obj;
                return c22561Ang32222;
            case 24:
                obj9 = this.A02;
                obj10 = this.A01;
                obj8 = this.A03;
                i4 = 24;
                C22561Ang c22561Ang322222 = new C22561Ang(obj8, obj9, obj10, interfaceC09350Kg, i4);
                c22561Ang322222.A04 = obj;
                return c22561Ang322222;
            case 25:
                obj13 = this.A04;
                obj15 = this.A01;
                obj14 = this.A02;
                obj16 = this.A03;
                i7 = 25;
                return new C22561Ang(obj13, obj16, obj14, obj15, interfaceC09350Kg, i7);
            case 26:
                obj13 = this.A04;
                obj15 = this.A01;
                obj14 = this.A02;
                obj16 = this.A03;
                i7 = 26;
                return new C22561Ang(obj13, obj16, obj14, obj15, interfaceC09350Kg, i7);
            case 27:
                obj4 = this.A04;
                obj5 = this.A01;
                obj6 = this.A02;
                i2 = 27;
                c22561AngA00 = A00(obj5, obj4, obj6, interfaceC09350Kg, i2);
                c22561AngA00.A03 = obj;
                return c22561AngA00;
            case 28:
                obj16 = this.A03;
                obj13 = this.A04;
                obj14 = this.A02;
                obj15 = this.A01;
                i7 = 28;
                return new C22561Ang(obj13, obj16, obj14, obj15, interfaceC09350Kg, i7);
            case 29:
                obj13 = this.A04;
                obj15 = this.A01;
                obj16 = this.A03;
                obj14 = this.A02;
                i7 = 29;
                return new C22561Ang(obj13, obj16, obj14, obj15, interfaceC09350Kg, i7);
            case 30:
                obj16 = this.A03;
                obj14 = this.A02;
                obj15 = this.A01;
                obj13 = this.A04;
                i7 = 30;
                return new C22561Ang(obj13, obj16, obj14, obj15, interfaceC09350Kg, i7);
            case 31:
                c22561AngA00 = A00(this.A01, this.A04, this.A02, interfaceC09350Kg, 31);
                c22561AngA00.A03 = obj;
                return c22561AngA00;
            case 32:
                c22561AngA00 = A00(this.A01, this.A04, this.A02, interfaceC09350Kg, 32);
                c22561AngA00.A03 = obj;
                return c22561AngA00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                obj13 = this.A04;
                obj15 = this.A01;
                obj14 = this.A02;
                obj16 = this.A03;
                i7 = 33;
                return new C22561Ang(obj13, obj16, obj14, obj15, interfaceC09350Kg, i7);
            case 34:
                obj13 = this.A04;
                obj16 = this.A03;
                obj15 = this.A01;
                obj14 = this.A02;
                i7 = 34;
                return new C22561Ang(obj13, obj16, obj14, obj15, interfaceC09350Kg, i7);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return new C22561Ang(this.A03, this.A02, this.A01, interfaceC09350Kg, 35);
            case 36:
                obj13 = this.A04;
                obj14 = this.A02;
                obj15 = this.A01;
                obj16 = this.A03;
                i7 = 36;
                return new C22561Ang(obj13, obj16, obj14, obj15, interfaceC09350Kg, i7);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                obj4 = this.A04;
                obj5 = this.A01;
                obj6 = this.A02;
                i2 = 37;
                c22561AngA00 = A00(obj5, obj4, obj6, interfaceC09350Kg, i2);
                c22561AngA00.A03 = obj;
                return c22561AngA00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                obj10 = this.A01;
                obj8 = this.A03;
                obj9 = this.A02;
                i4 = 38;
                C22561Ang c22561Ang3222222 = new C22561Ang(obj8, obj9, obj10, interfaceC09350Kg, i4);
                c22561Ang3222222.A04 = obj;
                return c22561Ang3222222;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                obj11 = this.A04;
                obj12 = this.A01;
                i5 = 39;
                c22561Ang = new C22561Ang(obj12, obj11, interfaceC09350Kg, i5);
                c22561Ang.A02 = obj;
                return c22561Ang;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                obj7 = this.A04;
                i3 = 40;
                C22561Ang c22561Ang22 = new C22561Ang(obj7, interfaceC09350Kg, i3);
                c22561Ang22.A01 = obj;
                return c22561Ang22;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                obj7 = this.A04;
                i3 = 41;
                C22561Ang c22561Ang222 = new C22561Ang(obj7, interfaceC09350Kg, i3);
                c22561Ang222.A01 = obj;
                return c22561Ang222;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                obj2 = this.A01;
                obj3 = this.A04;
                i = 42;
                c22561Ang = new C22561Ang(obj2, obj3, interfaceC09350Kg, i);
                c22561Ang.A02 = obj;
                return c22561Ang;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                bool = (Boolean) this.A01;
                interfaceC36416HRw = (InterfaceC36416HRw) this.A02;
                c28038DJj = (C28038DJj) this.A04;
                liveLocationSession = (LiveLocationSession) this.A03;
                i6 = 43;
                return new C22561Ang(interfaceC36416HRw, liveLocationSession, c28038DJj, bool, interfaceC09350Kg, i6);
            case 44:
                bool = (Boolean) this.A02;
                interfaceC36416HRw = (InterfaceC36416HRw) this.A01;
                c28038DJj = (C28038DJj) this.A04;
                liveLocationSession = (LiveLocationSession) this.A03;
                i6 = 44;
                return new C22561Ang(interfaceC36416HRw, liveLocationSession, c28038DJj, bool, interfaceC09350Kg, i6);
            case 45:
                c22561AngA00 = A00(this.A01, this.A04, this.A02, interfaceC09350Kg, 45);
                c22561AngA00.A03 = obj;
                return c22561AngA00;
            case 46:
                obj15 = this.A01;
                obj16 = this.A03;
                obj13 = this.A04;
                obj14 = this.A02;
                i7 = 46;
                return new C22561Ang(obj13, obj16, obj14, obj15, interfaceC09350Kg, i7);
            case 47:
                obj10 = this.A01;
                obj9 = this.A02;
                obj8 = this.A03;
                i4 = 47;
                C22561Ang c22561Ang32222222 = new C22561Ang(obj8, obj9, obj10, interfaceC09350Kg, i4);
                c22561Ang32222222.A04 = obj;
                return c22561Ang32222222;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                obj15 = this.A01;
                obj14 = this.A02;
                obj13 = this.A04;
                obj16 = this.A03;
                i7 = 48;
                return new C22561Ang(obj13, obj16, obj14, obj15, interfaceC09350Kg, i7);
            default:
                obj13 = this.A04;
                obj15 = this.A01;
                obj14 = this.A02;
                obj16 = this.A03;
                i7 = 49;
                return new C22561Ang(obj13, obj16, obj14, obj15, interfaceC09350Kg, i7);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C22561Ang) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:2027:0x0071 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:2031:0x0082  */
    /* JADX WARN: Type inference failed for: r4v192 */
    /* JADX WARN: Type inference failed for: r4v193 */
    /* JADX WARN: Type inference failed for: r4v95, types: [int] */
    /* JADX WARN: Type inference failed for: r4v98, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:2030:0x0080 -> B:2025:0x0056). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:2032:0x009f -> B:2025:0x0056). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:2051:0x00ee -> B:2041:0x00ca). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:2053:0x00f7 -> B:2041:0x00ca). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:2140:0x02f3 -> B:2132:0x02cb). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:2151:0x0341 -> B:2132:0x02cb). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:2154:0x0346 -> B:2132:0x02cb). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:2156:0x0357 -> B:2132:0x02cb). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:2159:0x0369 -> B:2132:0x02cb). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:2606:0x0f7e -> B:2609:0x0f90). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:2645:0x1087 -> B:2648:0x1099). Please report as a decompilation issue!!! */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r66) {
        /*
            Method dump skipped, instructions count: 7164
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000X.C22561Ang.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22561Ang(InterfaceC36416HRw interfaceC36416HRw, LiveLocationSession liveLocationSession, C28038DJj c28038DJj, Boolean bool, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f969$t = i;
        if (43 - i != 0) {
            this.A02 = bool;
            this.A01 = interfaceC36416HRw;
        } else {
            this.A01 = bool;
            this.A02 = interfaceC36416HRw;
        }
        this.A04 = c28038DJj;
        this.A03 = liveLocationSession;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22561Ang(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f969$t = i;
        this.A04 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22561Ang(Object obj, Object obj2, Object obj3, InterfaceC09350Kg interfaceC09350Kg, int i, int i2) {
        super(2, interfaceC09350Kg);
        this.f969$t = i;
        this.A01 = obj;
        this.A04 = obj2;
        this.A02 = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22561Ang(Object obj, Object obj2, Object obj3, Object obj4, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f969$t = i;
        this.A04 = obj;
        this.A03 = obj2;
        this.A02 = obj3;
        this.A01 = obj4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22561Ang(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f969$t = i;
        this.A01 = obj;
        this.A04 = obj2;
    }
}
