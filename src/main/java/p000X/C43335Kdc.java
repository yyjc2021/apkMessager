package p000X;

import androidx.lifecycle.ViewModelKt;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.proxygen.LigerSamplePolicy;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.metaai.imagine.creation.impl.data.ImagineEditRepository;
import com.meta.metaai.imagine.creation.impl.data.ImagineGenerationImageRepository;
import com.meta.metaai.imagine.edit.data.ImagineEditCanvasRepository;
import com.meta.metaai.imagine.memu.impl.data.MEmuDataRepository;
import com.meta.metaai.imagine.video.data.ImagineVideoRepository;
import com.meta.metaai.imagine.video.viewmodel.ImagineVideoViewModel;
import java.util.List;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Kdc */
/* loaded from: classes8.dex */
public final class C43335Kdc extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f2525$t;
    public int A00;
    public Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43335Kdc(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f2525$t = i;
        this.A01 = obj;
    }

    public static Object A00(Object obj, C43335Kdc c43335Kdc) {
        C0AX.A01(obj);
        return c43335Kdc.A01;
    }

    public static Object A01(Object obj, C43335Kdc c43335Kdc, InterfaceC12090Wz interfaceC12090Wz, int i) {
        C43246KbY c43246KbY = new C43246KbY(obj, i);
        c43335Kdc.A00 = 1;
        return interfaceC12090Wz.collect(c43246KbY, c43335Kdc);
    }

    public static Object A02(Object obj, C43335Kdc c43335Kdc, InterfaceC12090Wz interfaceC12090Wz, int i) {
        HT9 ht9 = new HT9(obj, i);
        c43335Kdc.A00 = 1;
        return interfaceC12090Wz.collect(ht9, c43335Kdc);
    }

    public static void A03(Object obj, InterfaceC09530Lf interfaceC09530Lf, C4D0 c4d0, int i) {
        AbstractC42681u7.A02(null, interfaceC09530Lf, new C43335Kdc(obj, null, i), c4d0, 2);
    }

    public static void A04(Object obj, C4D0 c4d0, int i) {
        AbstractC42681u7.A02(null, null, new C43335Kdc(obj, null, i), c4d0, 3);
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        int i;
        Object obj2;
        int i2;
        switch (this.f2525$t) {
            case 0:
                obj2 = this.A01;
                i2 = 0;
                return new C43335Kdc(obj2, interfaceC09350Kg, i2);
            case 1:
                obj2 = this.A01;
                i2 = 1;
                return new C43335Kdc(obj2, interfaceC09350Kg, i2);
            case 2:
                obj2 = this.A01;
                i2 = 2;
                return new C43335Kdc(obj2, interfaceC09350Kg, i2);
            case 3:
                obj2 = this.A01;
                i2 = 3;
                return new C43335Kdc(obj2, interfaceC09350Kg, i2);
            case 4:
                obj2 = this.A01;
                i2 = 4;
                return new C43335Kdc(obj2, interfaceC09350Kg, i2);
            case 5:
                obj2 = this.A01;
                i2 = 5;
                return new C43335Kdc(obj2, interfaceC09350Kg, i2);
            case 6:
                obj2 = this.A01;
                i2 = 6;
                return new C43335Kdc(obj2, interfaceC09350Kg, i2);
            case 7:
                obj2 = this.A01;
                i2 = 7;
                return new C43335Kdc(obj2, interfaceC09350Kg, i2);
            case 8:
                obj2 = this.A01;
                i2 = 8;
                return new C43335Kdc(obj2, interfaceC09350Kg, i2);
            case 9:
                obj2 = this.A01;
                i2 = 9;
                return new C43335Kdc(obj2, interfaceC09350Kg, i2);
            case 10:
                obj2 = this.A01;
                i2 = 10;
                return new C43335Kdc(obj2, interfaceC09350Kg, i2);
            case 11:
                obj2 = this.A01;
                i2 = 11;
                return new C43335Kdc(obj2, interfaceC09350Kg, i2);
            case 12:
                obj2 = this.A01;
                i2 = 12;
                return new C43335Kdc(obj2, interfaceC09350Kg, i2);
            case 13:
                obj2 = this.A01;
                i2 = 13;
                return new C43335Kdc(obj2, interfaceC09350Kg, i2);
            case 14:
                obj2 = this.A01;
                i2 = 14;
                return new C43335Kdc(obj2, interfaceC09350Kg, i2);
            case 15:
                obj2 = this.A01;
                i2 = 15;
                return new C43335Kdc(obj2, interfaceC09350Kg, i2);
            case 16:
                obj2 = this.A01;
                i2 = 16;
                return new C43335Kdc(obj2, interfaceC09350Kg, i2);
            case 17:
                obj2 = this.A01;
                i2 = 17;
                return new C43335Kdc(obj2, interfaceC09350Kg, i2);
            case 18:
                obj2 = this.A01;
                i2 = 18;
                return new C43335Kdc(obj2, interfaceC09350Kg, i2);
            case 19:
                obj2 = this.A01;
                i2 = 19;
                return new C43335Kdc(obj2, interfaceC09350Kg, i2);
            case 20:
                obj2 = this.A01;
                i2 = 20;
                return new C43335Kdc(obj2, interfaceC09350Kg, i2);
            case 21:
                obj2 = this.A01;
                i2 = 21;
                return new C43335Kdc(obj2, interfaceC09350Kg, i2);
            case 22:
                obj2 = this.A01;
                i2 = 22;
                return new C43335Kdc(obj2, interfaceC09350Kg, i2);
            case 23:
                obj2 = this.A01;
                i2 = 23;
                return new C43335Kdc(obj2, interfaceC09350Kg, i2);
            case 24:
                obj2 = this.A01;
                i2 = 24;
                return new C43335Kdc(obj2, interfaceC09350Kg, i2);
            case 25:
                obj2 = this.A01;
                i2 = 25;
                return new C43335Kdc(obj2, interfaceC09350Kg, i2);
            case 26:
                obj2 = this.A01;
                i2 = 26;
                return new C43335Kdc(obj2, interfaceC09350Kg, i2);
            case 27:
                obj2 = this.A01;
                i2 = 27;
                return new C43335Kdc(obj2, interfaceC09350Kg, i2);
            case 28:
                obj2 = null;
                i2 = 28;
                return new C43335Kdc(obj2, interfaceC09350Kg, i2);
            case 29:
                obj2 = null;
                i2 = 29;
                return new C43335Kdc(obj2, interfaceC09350Kg, i2);
            case 30:
                obj2 = null;
                i2 = 30;
                return new C43335Kdc(obj2, interfaceC09350Kg, i2);
            case 31:
                obj2 = null;
                i2 = 31;
                return new C43335Kdc(obj2, interfaceC09350Kg, i2);
            case 32:
                obj2 = this.A01;
                i2 = 32;
                return new C43335Kdc(obj2, interfaceC09350Kg, i2);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                obj2 = this.A01;
                i2 = 33;
                return new C43335Kdc(obj2, interfaceC09350Kg, i2);
            case 34:
                obj2 = this.A01;
                i2 = 34;
                return new C43335Kdc(obj2, interfaceC09350Kg, i2);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                obj2 = this.A01;
                i2 = 35;
                return new C43335Kdc(obj2, interfaceC09350Kg, i2);
            case 36:
                obj2 = this.A01;
                i2 = 36;
                return new C43335Kdc(obj2, interfaceC09350Kg, i2);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                obj2 = this.A01;
                i2 = 37;
                return new C43335Kdc(obj2, interfaceC09350Kg, i2);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                obj2 = this.A01;
                i2 = 38;
                return new C43335Kdc(obj2, interfaceC09350Kg, i2);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                obj2 = this.A01;
                i2 = 39;
                return new C43335Kdc(obj2, interfaceC09350Kg, i2);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                obj2 = this.A01;
                i2 = 40;
                return new C43335Kdc(obj2, interfaceC09350Kg, i2);
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                obj2 = this.A01;
                i2 = 41;
                return new C43335Kdc(obj2, interfaceC09350Kg, i2);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                i = 42;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                obj2 = this.A01;
                i2 = 43;
                return new C43335Kdc(obj2, interfaceC09350Kg, i2);
            case 44:
                obj2 = this.A01;
                i2 = 44;
                return new C43335Kdc(obj2, interfaceC09350Kg, i2);
            case 45:
                obj2 = this.A01;
                i2 = 45;
                return new C43335Kdc(obj2, interfaceC09350Kg, i2);
            case 46:
                obj2 = this.A01;
                i2 = 46;
                return new C43335Kdc(obj2, interfaceC09350Kg, i2);
            case 47:
                i = 47;
                break;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                obj2 = this.A01;
                i2 = 48;
                return new C43335Kdc(obj2, interfaceC09350Kg, i2);
            default:
                obj2 = this.A01;
                i2 = 49;
                return new C43335Kdc(obj2, interfaceC09350Kg, i2);
        }
        C43335Kdc c43335Kdc = new C43335Kdc(i, interfaceC09350Kg);
        c43335Kdc.A01 = obj;
        return c43335Kdc;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C43335Kdc) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:419:0x0020 A[RETURN] */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Exception {
        ImagineEditRepository imagineEditRepository;
        JT5 jt5;
        C36894Hf4 c36894Hf4;
        Object value;
        Object value2;
        C0AY c0ay;
        int i;
        ImagineGenerationImageRepository imagineGenerationImageRepository;
        AnonymousClass473 anonymousClass473;
        Object objA04;
        int i2;
        InterfaceC17500kW interfaceC17500kWA01;
        Object obj2;
        int i3;
        int i4;
        Object obj3;
        InterfaceC17470kT ht9;
        Object objA01 = obj;
        switch (this.f2525$t) {
            case 0:
                c0ay = C0AY.A02;
                i = 1;
                if (this.A00 == 0) {
                    C37455Hqz c37455Hqz = (C37455Hqz) A00(objA01, this);
                    imagineGenerationImageRepository = c37455Hqz.A08;
                    anonymousClass473 = c37455Hqz.A03;
                    this.A00 = i;
                    objA04 = imagineGenerationImageRepository.A04(anonymousClass473, this);
                    if (objA04 == c0ay) {
                        return c0ay;
                    }
                    return C0Es.A00;
                }
                C0AX.A01(objA01);
                return C0Es.A00;
            case 1:
                C0AY c0ay2 = C0AY.A02;
                if (this.A00 != 0) {
                    C0AX.A01(objA01);
                } else {
                    C37454Hqy c37454Hqy = (C37454Hqy) A00(objA01, this);
                    if (A02(c37454Hqy, this, c37454Hqy.A03.A0A, 42) == c0ay2) {
                        return c0ay2;
                    }
                }
                throw AbstractC22352AkD.A0t();
            case 2:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C37454Hqy c37454Hqy2 = (C37454Hqy) A00(objA01, this);
                imagineEditRepository = c37454Hqy2.A03;
                jt5 = c37454Hqy2.A01;
                C43331KdY.A00(imagineEditRepository, jt5, imagineEditRepository.A06, 9);
                return C0Es.A00;
            case 3:
                C0AY c0ay3 = C0AY.A02;
                if (this.A00 != 0) {
                    C0AX.A01(objA01);
                } else {
                    C37449Hqq c37449Hqq = (C37449Hqq) A00(objA01, this);
                    if (A02(c37449Hqq, this, c37449Hqq.A05.A0E, 43) == c0ay3) {
                        return c0ay3;
                    }
                }
                throw AbstractC22352AkD.A0t();
            case 4:
                c0ay = C0AY.A02;
                i = 1;
                if (this.A00 == 0) {
                    C37449Hqq c37449Hqq2 = (C37449Hqq) A00(objA01, this);
                    imagineGenerationImageRepository = c37449Hqq2.A05;
                    anonymousClass473 = c37449Hqq2.A01;
                    this.A00 = i;
                    objA04 = imagineGenerationImageRepository.A04(anonymousClass473, this);
                    if (objA04 == c0ay) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(objA01);
                return C0Es.A00;
            case 5:
                C0AY c0ay4 = C0AY.A02;
                if (this.A00 != 0) {
                    C0AX.A01(objA01);
                } else {
                    C37456Hr1 c37456Hr1 = (C37456Hr1) A00(objA01, this);
                    if (A02(c37456Hr1, this, c37456Hr1.A05.A04, 44) == c0ay4) {
                        return c0ay4;
                    }
                }
                throw AbstractC22352AkD.A0t();
            case 6:
                C0AY c0ay5 = C0AY.A02;
                if (this.A00 != 0) {
                    C0AX.A01(objA01);
                } else {
                    C37457Hr2 c37457Hr2 = (C37457Hr2) A00(objA01, this);
                    if (A02(c37457Hr2, this, c37457Hr2.A05.A0D, 45) == c0ay5) {
                        return c0ay5;
                    }
                }
                throw AbstractC22352AkD.A0t();
            case 7:
                C0AY c0ay6 = C0AY.A02;
                if (this.A00 != 0) {
                    C0AX.A01(objA01);
                } else {
                    C37447Hqo c37447Hqo = (C37447Hqo) A00(objA01, this);
                    if (A02(c37447Hqo, this, c37447Hqo.A05.A0F, 46) == c0ay6) {
                        return c0ay6;
                    }
                }
                throw AbstractC22352AkD.A0t();
            case 8:
                C0AY c0ay7 = C0AY.A02;
                if (this.A00 != 0) {
                    C0AX.A01(objA01);
                } else {
                    if (A01(this.A01, this, AbstractC36438HSt.A0p(A00(objA01, this)).A0M, 12) == c0ay7) {
                        return c0ay7;
                    }
                }
                throw AbstractC22352AkD.A0t();
            case 9:
                C0AY c0ay8 = C0AY.A02;
                if (this.A00 != 0) {
                    C0AX.A01(objA01);
                } else {
                    if (A01(this.A01, this, AbstractC36438HSt.A0p(A00(objA01, this)).A0L, 13) == c0ay8) {
                        return c0ay8;
                    }
                }
                throw AbstractC22352AkD.A0t();
            case 10:
                c0ay = C0AY.A02;
                i2 = 1;
                if (this.A00 == 0) {
                    interfaceC17500kWA01 = AbstractC36438HSt.A0p(A00(objA01, this)).A0G;
                    obj2 = this.A01;
                    i3 = 14;
                    ht9 = new C43246KbY(obj2, i3);
                    this.A00 = i2;
                    objA04 = interfaceC17500kWA01.collect(ht9, this);
                    if (objA04 == c0ay) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(objA01);
                return C0Es.A00;
            case 11:
                c0ay = C0AY.A02;
                i2 = 1;
                if (this.A00 == 0) {
                    C39571IrL c39571IrL = (C39571IrL) A00(objA01, this);
                    interfaceC17500kWA01 = c39571IrL.A09.A03;
                    i4 = 47;
                    obj3 = c39571IrL;
                    ht9 = new HT9(obj3, i4);
                    this.A00 = i2;
                    objA04 = interfaceC17500kWA01.collect(ht9, this);
                    if (objA04 == c0ay) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(objA01);
                return C0Es.A00;
            case 12:
                c0ay = C0AY.A02;
                i2 = 1;
                if (this.A00 == 0) {
                    C39647Isb c39647Isb = (C39647Isb) A00(objA01, this);
                    interfaceC17500kWA01 = c39647Isb.A06.A03;
                    i4 = 48;
                    obj3 = c39647Isb;
                    ht9 = new HT9(obj3, i4);
                    this.A00 = i2;
                    objA04 = interfaceC17500kWA01.collect(ht9, this);
                    if (objA04 == c0ay) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(objA01);
                return C0Es.A00;
            case 13:
                c0ay = C0AY.A02;
                i2 = 1;
                if (this.A00 == 0) {
                    C39647Isb c39647Isb2 = (C39647Isb) A00(objA01, this);
                    JTa jTa = c39647Isb2.A02;
                    if (jTa == null) {
                        C24750yX.A0O("keyboardVisibilityChangeDetector");
                        throw C0RU.createAndThrow();
                    }
                    interfaceC17500kWA01 = jTa.A03;
                    i4 = 49;
                    obj3 = c39647Isb2;
                    ht9 = new HT9(obj3, i4);
                    this.A00 = i2;
                    objA04 = interfaceC17500kWA01.collect(ht9, this);
                    if (objA04 == c0ay) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(objA01);
                return C0Es.A00;
            case 14:
                C0AY c0ay9 = C0AY.A02;
                if (this.A00 == 0) {
                    INO ino = (INO) A00(objA01, this);
                    if (ino.A01 != null) {
                        ino.A00.A02();
                        long jA02 = AbstractC065506r.A02(C06q.A05, 50);
                        this.A00 = 1;
                        if (AbstractC43451vZ.A02(this, jA02) == c0ay9) {
                            return c0ay9;
                        }
                    }
                    return C0Es.A00;
                }
                C0AX.A01(objA01);
                c36894Hf4 = ((INO) this.A01).A00;
                c36894Hf4.A07();
                return C0Es.A00;
            case 15:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                INO ino2 = (INO) A00(objA01, this);
                if (!ino2.A06) {
                    ino2.A00.A02();
                    ((INO) this.A01).A00.A03();
                }
                return C0Es.A00;
            case 16:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C37453Hqx c37453Hqx = (C37453Hqx) A00(objA01, this);
                C0WF c0wf = c37453Hqx.A03.A06;
                AbstractC42681u7.A02(null, null, new C43336Kdd(C36628Had.A00(c37453Hqx, 36), c37453Hqx, c0wf, (InterfaceC09350Kg) null, 17), ViewModelKt.getViewModelScope(c37453Hqx), 3);
                return C0Es.A00;
            case 17:
                c0ay = C0AY.A02;
                i2 = 1;
                if (this.A00 == 0) {
                    C37453Hqx c37453Hqx2 = (C37453Hqx) A00(objA01, this);
                    interfaceC17500kWA01 = c37453Hqx2.A0G;
                    i4 = 52;
                    obj3 = c37453Hqx2;
                    ht9 = new HT9(obj3, i4);
                    this.A00 = i2;
                    objA04 = interfaceC17500kWA01.collect(ht9, this);
                    if (objA04 == c0ay) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(objA01);
                return C0Es.A00;
            case 18:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                ImagineEditCanvasRepository imagineEditCanvasRepository = ((C37453Hqx) A00(objA01, this)).A03;
                if (imagineEditCanvasRepository.A07) {
                    AnonymousClass473 anonymousClass4732 = imagineEditCanvasRepository.A01;
                    C24750yX.A0G(anonymousClass4732, 0);
                    ((JPB) AbstractC36439HSu.A0o(anonymousClass4732, JPB.class, C43609KiF.A00)).A00 = (C41742Jmn) imagineEditCanvasRepository.A05.getValue();
                }
                C0WC c0wc = ((C37453Hqx) this.A01).A0J;
                do {
                    value = c0wc.getValue();
                } while (!c0wc.AH4(value, C41995JtQ.A01(null, null, (C41995JtQ) value, null, null, null, null, null, null, null, 0.0f, 4186111, false, false, false, false, false, false, false)));
                ((C37453Hqx) this.A01).A06.invoke();
                return C0Es.A00;
            case 19:
                c0ay = C0AY.A02;
                i2 = 1;
                if (this.A00 == 0) {
                    C37451Hqs c37451Hqs = (C37451Hqs) A00(objA01, this);
                    interfaceC17500kWA01 = c37451Hqs.A0B;
                    i4 = 53;
                    obj3 = c37451Hqs;
                    ht9 = new HT9(obj3, i4);
                    this.A00 = i2;
                    objA04 = interfaceC17500kWA01.collect(ht9, this);
                    if (objA04 == c0ay) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(objA01);
                return C0Es.A00;
            case 20:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C37451Hqs c37451Hqs2 = (C37451Hqs) A00(objA01, this);
                imagineEditRepository = c37451Hqs2.A04;
                jt5 = c37451Hqs2.A02;
                C43331KdY.A00(imagineEditRepository, jt5, imagineEditRepository.A06, 9);
                return C0Es.A00;
            case 21:
                C0AY c0ay10 = C0AY.A02;
                if (this.A00 == 0) {
                    AbstractC37452Hqt abstractC37452HqtA1B = AbstractC36435HSq.A1B(((C39643IsX) A00(objA01, this)).A0B);
                    C40961JZq c40961JZq = abstractC37452HqtA1B instanceof C39563Ir4 ? ((C39563Ir4) abstractC37452HqtA1B).A09 : ((C39562Ir3) abstractC37452HqtA1B).A09;
                    if (c40961JZq != null) {
                        if (A01(this.A01, this, c40961JZq.A05, 15) == c0ay10) {
                            return c0ay10;
                        }
                    }
                    C24750yX.A0O("navigationManager");
                    throw C0RU.createAndThrow();
                }
                C0AX.A01(objA01);
                throw AbstractC22352AkD.A0t();
            case 22:
                C0AY c0ay11 = C0AY.A02;
                if (this.A00 != 0) {
                    C0AX.A01(objA01);
                } else {
                    AbstractC37452Hqt abstractC37452HqtA1B2 = AbstractC36435HSq.A1B(((C39643IsX) A00(objA01, this)).A0B);
                    if (A01(this.A01, this, abstractC37452HqtA1B2 instanceof C39563Ir4 ? ((C39563Ir4) abstractC37452HqtA1B2).A0L : ((C39562Ir3) abstractC37452HqtA1B2).A0M, 16) == c0ay11) {
                        return c0ay11;
                    }
                }
                throw AbstractC22352AkD.A0t();
            case 23:
                C0AY c0ay12 = C0AY.A02;
                if (this.A00 != 0) {
                    C0AX.A01(objA01);
                } else {
                    AbstractC37452Hqt abstractC37452HqtA1B3 = AbstractC36435HSq.A1B(((C39643IsX) A00(objA01, this)).A0B);
                    if (A02(this.A01, this, abstractC37452HqtA1B3 instanceof C39563Ir4 ? ((C39563Ir4) abstractC37452HqtA1B3).A0M : ((C39562Ir3) abstractC37452HqtA1B3).A0N, 54) == c0ay12) {
                        return c0ay12;
                    }
                }
                throw AbstractC22352AkD.A0t();
            case 24:
                C0AY c0ay13 = C0AY.A02;
                if (this.A00 != 0) {
                    C0AX.A01(objA01);
                } else {
                    C40816JTr c40816JTr = ((C39562Ir3) ((C39654Isi) A00(objA01, this)).A06.getValue()).A08;
                    if (c40816JTr == null) {
                        C24750yX.A0O("bottomSheetConfigProvider");
                        throw C0RU.createAndThrow();
                    }
                    if (A01(this.A01, this, c40816JTr.A05, 17) == c0ay13) {
                        return c0ay13;
                    }
                }
                throw AbstractC22352AkD.A0t();
            case 25:
                C0AY c0ay14 = C0AY.A02;
                if (this.A00 != 0) {
                    C0AX.A01(objA01);
                } else {
                    if (A01(this.A01, this, AbstractC36435HSq.A1B(((C39654Isi) A00(objA01, this)).A06).A05(), 18) == c0ay14) {
                        return c0ay14;
                    }
                }
                throw AbstractC22352AkD.A0t();
            case 26:
                C0AY c0ay15 = C0AY.A02;
                if (this.A00 != 0) {
                    C0AX.A01(objA01);
                } else {
                    if (A01(this.A01, this, ((C39562Ir3) ((C39654Isi) A00(objA01, this)).A06.getValue()).A0M, 19) == c0ay15) {
                        return c0ay15;
                    }
                }
                throw AbstractC22352AkD.A0t();
            case 27:
                C0AY c0ay16 = C0AY.A02;
                if (this.A00 != 0) {
                    C0AX.A01(objA01);
                } else {
                    if (A02(this.A01, this, ((C39562Ir3) ((C39654Isi) A00(objA01, this)).A06.getValue()).A0N, 55) == c0ay16) {
                        return c0ay16;
                    }
                }
                throw AbstractC22352AkD.A0t();
            case 28:
                if (this.A00 != 0) {
                    C0AX.A01(objA01);
                    throw AbstractC22352AkD.A0t();
                }
                C0AX.A01(objA01);
                throw AnonymousClass001.A0R("getValue");
            case 29:
                if (this.A00 != 0) {
                    C0AX.A01(objA01);
                    throw AbstractC22352AkD.A0t();
                }
                C0AX.A01(objA01);
                throw AnonymousClass001.A0R("getValue");
            case 30:
                if (this.A00 != 0) {
                    C0AX.A01(objA01);
                    throw AbstractC22352AkD.A0t();
                }
                C0AX.A01(objA01);
                throw AnonymousClass001.A0R("getValue");
            case 31:
                if (this.A00 != 0) {
                    C0AX.A01(objA01);
                    throw AbstractC22352AkD.A0t();
                }
                C0AX.A01(objA01);
                throw AnonymousClass001.A0R("getValue");
            case 32:
                C0AY c0ay17 = C0AY.A02;
                if (this.A00 != 0) {
                    C0AX.A01(objA01);
                } else {
                    C0AX.A01(objA01);
                    this.A00 = 1;
                    if (AbstractC43451vZ.A01(this, 3000L) == c0ay17) {
                        return c0ay17;
                    }
                }
                C39562Ir3 c39562Ir3 = (C39562Ir3) this.A01;
                InterfaceC880948m interfaceC880948m = c39562Ir3.A0I;
                if (interfaceC880948m != null) {
                    interfaceC880948m.ADv(null);
                }
                C40961JZq c40961JZq2 = c39562Ir3.A09;
                if (c40961JZq2 != null) {
                    c40961JZq2.A00();
                    return C0Es.A00;
                }
                C24750yX.A0O("navigationManager");
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                c0ay = C0AY.A02;
                i2 = 1;
                if (this.A00 == 0) {
                    C39562Ir3 c39562Ir32 = (C39562Ir3) A00(objA01, this);
                    C41902JrN c41902JrN = c39562Ir32.A06.A00;
                    C41749Jmu c41749Jmu = c41902JrN.A00;
                    List list = c41902JrN.A01;
                    MEmuDataRepository mEmuDataRepository = c39562Ir32.A05;
                    C24750yX.A0G(list, 0);
                    interfaceC17500kWA01 = C0G6.A01(new C43323KdQ(mEmuDataRepository, c41749Jmu, list, null));
                    i4 = 56;
                    obj3 = this.A01;
                    ht9 = new HT9(obj3, i4);
                    this.A00 = i2;
                    objA04 = interfaceC17500kWA01.collect(ht9, this);
                    if (objA04 == c0ay) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(objA01);
                return C0Es.A00;
            case 34:
                C0AY c0ay18 = C0AY.A02;
                if (this.A00 != 0) {
                    C0AX.A01(objA01);
                } else {
                    if (A02(this.A01, this, ((AbstractC37452Hqt) A00(objA01, this)).A05(), 57) == c0ay18) {
                        return c0ay18;
                    }
                }
                throw AbstractC22352AkD.A0t();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                c0ay = C0AY.A02;
                i2 = 1;
                if (this.A00 == 0) {
                    interfaceC17500kWA01 = AbstractC07440Ax.A00(C44040Kpc.A00, ((AbstractC37452Hqt) A00(objA01, this)).A05());
                    obj2 = this.A01;
                    i3 = 20;
                    ht9 = new C43246KbY(obj2, i3);
                    this.A00 = i2;
                    objA04 = interfaceC17500kWA01.collect(ht9, this);
                    if (objA04 == c0ay) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(objA01);
                return C0Es.A00;
            case 36:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C39562Ir3 c39562Ir33 = (C39562Ir3) A00(objA01, this);
                C40961JZq c40961JZq3 = c39562Ir33.A09;
                if (c40961JZq3 != null) {
                    InterfaceC44177KsL interfaceC44177KsL = c40961JZq3.A00;
                    if (interfaceC44177KsL instanceof C42830KNb) {
                        InterfaceC880948m interfaceC880948m2 = c39562Ir33.A0G;
                        if (interfaceC880948m2 != null) {
                            interfaceC880948m2.ADv(null);
                        }
                        C41907JrW c41907JrW = c39562Ir33.A06;
                        C41749Jmu c41749Jmu2 = c41907JrW.A00.A00;
                        if (!c39562Ir33.A0P && c41749Jmu2 == null) {
                            C39562Ir3.A01(c39562Ir33, (short) 3);
                        } else if (c41907JrW.A04 && (c41907JrW.A02.isEmpty() || c39562Ir33.A06.A03)) {
                            C39562Ir3.A02(c39562Ir33, true, true);
                        } else {
                            C41916Jrg.A02(EnumC40075Izp.A05, c39562Ir33.A04);
                            c39562Ir33.A0G = AbstractC42681u7.A02(null, null, new C43331KdY(c39562Ir33, null, 45), ViewModelKt.getViewModelScope(c39562Ir33), 3);
                        }
                    } else if (interfaceC44177KsL instanceof C42829KNa) {
                        InterfaceC880948m interfaceC880948m3 = c39562Ir33.A0H;
                        if (interfaceC880948m3 != null) {
                            interfaceC880948m3.ADv(null);
                        }
                        c39562Ir33.A0H = AbstractC42681u7.A02(null, null, new C43335Kdc(c39562Ir33, null, 33), ViewModelKt.getViewModelScope(c39562Ir33), 3);
                    }
                    return C0Es.A00;
                }
                C24750yX.A0O("navigationManager");
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                c0ay = C0AY.A02;
                i2 = 1;
                if (this.A00 == 0) {
                    C39563Ir4 c39563Ir4 = (C39563Ir4) A00(objA01, this);
                    C41902JrN c41902JrN2 = c39563Ir4.A06.A00;
                    C41749Jmu c41749Jmu3 = c41902JrN2.A00;
                    List list2 = c41902JrN2.A01;
                    MEmuDataRepository mEmuDataRepository2 = c39563Ir4.A05;
                    C24750yX.A0G(list2, 0);
                    interfaceC17500kWA01 = C0G6.A01(new C43323KdQ(mEmuDataRepository2, c41749Jmu3, list2, null));
                    i4 = 58;
                    obj3 = this.A01;
                    ht9 = new HT9(obj3, i4);
                    this.A00 = i2;
                    objA04 = interfaceC17500kWA01.collect(ht9, this);
                    if (objA04 == c0ay) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(objA01);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                C0AY c0ay19 = C0AY.A02;
                if (this.A00 != 0) {
                    C0AX.A01(objA01);
                } else {
                    if (A02(this.A01, this, ((AbstractC37452Hqt) A00(objA01, this)).A05(), 59) == c0ay19) {
                        return c0ay19;
                    }
                }
                throw AbstractC22352AkD.A0t();
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                c0ay = C0AY.A02;
                i2 = 1;
                if (this.A00 == 0) {
                    interfaceC17500kWA01 = AbstractC07440Ax.A00(C44041Kpd.A00, ((AbstractC37452Hqt) A00(objA01, this)).A05());
                    obj2 = this.A01;
                    i3 = 21;
                    ht9 = new C43246KbY(obj2, i3);
                    this.A00 = i2;
                    objA04 = interfaceC17500kWA01.collect(ht9, this);
                    if (objA04 == c0ay) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(objA01);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C39563Ir4 c39563Ir42 = (C39563Ir4) A00(objA01, this);
                C40961JZq c40961JZq4 = c39563Ir42.A09;
                if (c40961JZq4 != null) {
                    InterfaceC44177KsL interfaceC44177KsL2 = c40961JZq4.A00;
                    if (interfaceC44177KsL2 instanceof C42830KNb) {
                        InterfaceC880948m interfaceC880948m4 = c39563Ir42.A0F;
                        if (interfaceC880948m4 != null) {
                            interfaceC880948m4.ADv(null);
                        }
                        C41907JrW c41907JrW2 = c39563Ir42.A06;
                        C41749Jmu c41749Jmu4 = c41907JrW2.A00.A00;
                        if (!c39563Ir42.A0O && c41749Jmu4 == null) {
                            C39563Ir4.A03(c39563Ir42, (short) 3);
                        } else if (c41907JrW2.A04 && (c41907JrW2.A02.isEmpty() || c39563Ir42.A06.A03)) {
                            C39563Ir4.A04(c39563Ir42, true);
                        } else {
                            C41916Jrg.A02(EnumC40075Izp.A05, c39563Ir42.A04);
                            c39563Ir42.A0F = AbstractC42681u7.A02(null, null, new C36564HYr(c39563Ir42, null, 0), ViewModelKt.getViewModelScope(c39563Ir42), 3);
                        }
                    } else if (interfaceC44177KsL2 instanceof C42829KNa) {
                        InterfaceC880948m interfaceC880948m5 = c39563Ir42.A0G;
                        if (interfaceC880948m5 != null) {
                            interfaceC880948m5.ADv(null);
                        }
                        c39563Ir42.A0G = AbstractC42681u7.A02(null, null, new C43335Kdc(c39563Ir42, null, 37), ViewModelKt.getViewModelScope(c39563Ir42), 3);
                    }
                    return C0Es.A00;
                }
                C24750yX.A0O("navigationManager");
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                C0AY c0ay20 = C0AY.A02;
                if (this.A00 != 0) {
                    C0AX.A01(objA01);
                } else {
                    C0AX.A01(objA01);
                    this.A00 = 1;
                    if (AbstractC43451vZ.A01(this, LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT) == c0ay20) {
                        return c0ay20;
                    }
                }
                if (!((C41689Jlq) this.A01).A01.isEmpty()) {
                    ((C41689Jlq) this.A01).A01.remove();
                    if (((C41689Jlq) this.A01).A01.isEmpty()) {
                        ((C41689Jlq) this.A01).A04.DG3(null);
                    }
                }
                C41743Jmo c41743Jmo = (C41743Jmo) ((C41689Jlq) this.A01).A01.peek();
                if (c41743Jmo != null) {
                    C41689Jlq.A00(c41743Jmo, (C41689Jlq) this.A01);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA01);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                C0AY c0ay21 = C0AY.A02;
                if (this.A00 != 0) {
                    C0AX.A01(objA01);
                } else {
                    if (A01(this.A01, this, (InterfaceC12090Wz) ((C39632IsM) A00(objA01, this)).A01.getValue(), 22) == c0ay21) {
                        return c0ay21;
                    }
                }
                throw AbstractC22352AkD.A0t();
            case 44:
                C0AY c0ay22 = C0AY.A02;
                if (this.A00 != 0) {
                    C0AX.A01(objA01);
                } else {
                    C0WF c0wf2 = AbstractC36437HSs.A0t((C39632IsM) A00(objA01, this)).A0Q;
                    C43261Kbq c43261Kbq = new C43261Kbq(this.A01, 5);
                    this.A00 = 1;
                    if (c0wf2.collect(c43261Kbq, this) == c0ay22) {
                        return c0ay22;
                    }
                }
                throw AbstractC22352AkD.A0t();
            case 45:
                C0AY c0ay23 = C0AY.A02;
                if (this.A00 != 0) {
                    C0AX.A01(objA01);
                } else {
                    InterfaceC12090Wz interfaceC12090Wz = AbstractC36437HSs.A0t((C39632IsM) A00(objA01, this)).A0P;
                    C43261Kbq c43261Kbq2 = new C43261Kbq(this.A01, 6);
                    this.A00 = 1;
                    if (interfaceC12090Wz.collect(c43261Kbq2, this) == c0ay23) {
                        return c0ay23;
                    }
                }
                throw AbstractC22352AkD.A0t();
            case 46:
                C0AY c0ay24 = C0AY.A02;
                if (this.A00 != 0) {
                    C0AX.A01(objA01);
                } else {
                    C0AX.A01(objA01);
                    long jA022 = AbstractC065506r.A02(C06q.A05, 50);
                    this.A00 = 1;
                    if (AbstractC43451vZ.A02(this, jA022) == c0ay24) {
                        return c0ay24;
                    }
                }
                c36894Hf4 = (C36894Hf4) this.A01;
                c36894Hf4.A07();
                return C0Es.A00;
            case 47:
                if (this.A00 == 0) {
                    return AbstractC22353AkE.A0q(((List) A00(objA01, this)).isEmpty());
                }
                throw AnonymousClass001.A0N();
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                C0AY c0ay25 = C0AY.A02;
                if (this.A00 != 0) {
                    C0AX.A01(objA01);
                } else {
                    C36447HTf c36447HTf = new C36447HTf(ImagineVideoViewModel.A00((ImagineVideoViewModel) A00(objA01, this)).A0A, 9);
                    C43335Kdc c43335Kdc = new C43335Kdc(47, null);
                    this.A00 = 1;
                    objA01 = AbstractC12960b4.A01(this, c43335Kdc, c36447HTf);
                    if (objA01 == c0ay25) {
                        return c0ay25;
                    }
                }
                if (objA01 != null) {
                    C0WC c0wc2 = ((ImagineVideoViewModel) this.A01).A0O;
                    do {
                        value2 = c0wc2.getValue();
                    } while (!c0wc2.AH4(value2, C42034JuE.A00(null, null, null, (C42034JuE) value2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0.0f, 0.0f, 0, -33, 2047, 0L, false, true, false, false, false, false, false, false, false, false, false, false, false, false, false, false)));
                }
                return C0Es.A00;
            default:
                c0ay = C0AY.A02;
                if (this.A00 == 0) {
                    ImagineVideoRepository imagineVideoRepository = ((ImagineVideoViewModel) A00(objA01, this)).A0E;
                    this.A00 = 1;
                    objA04 = imagineVideoRepository.A06(this);
                    if (objA04 == c0ay) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(objA01);
                return C0Es.A00;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43335Kdc(int i, InterfaceC09350Kg interfaceC09350Kg) {
        super(2, interfaceC09350Kg);
        this.f2525$t = i;
    }
}
