package p000X;

import android.app.Application;
import android.graphics.Bitmap;
import com.facebook.errorreporting.field.ReportFieldString;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.metaai.imagine.canvas.repository.ImagineCanvasDataRepository;
import com.meta.metaai.imagine.canvas.viewmodel.CanvasCreationViewModel;
import com.meta.metaai.imagine.canvas.viewmodel.CanvasIcebreakersViewModel;
import com.meta.metaai.imagine.canvas.viewmodel.InspirationViewModel;
import com.meta.metaai.imagine.creation.impl.data.ImagineEditRepository;
import com.meta.metaai.imagine.creation.impl.data.ImagineGenerationImageRepository;
import com.meta.metaai.imagine.creation.model.ImagineCanvasParams;
import com.meta.metaai.imagine.edit.data.ImagineEditCanvasRepository;
import com.meta.metaai.imagine.memu.impl.data.MEmuDataRepository;
import com.meta.metaai.imagine.memu.impl.service.MEmuNetworkService;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.model.ImagineSource;
import com.meta.metaai.imagine.model.MediaEditParams;
import com.meta.metaai.imagine.model.PromptParams;
import com.meta.metaai.imagine.service.ImagineNetworkService;
import com.meta.metaai.imagine.service.model.ImagineError;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function2;
import org.json.JSONArray;
import redex.C$StoreFenceHelper;

/* renamed from: X.KdY */
/* loaded from: classes8.dex */
public final class C43331KdY extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f2521$t;
    public int A00;
    public Object A01;
    public final Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43331KdY(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f2521$t = i;
        this.A02 = obj;
    }

    public static void A00(Object obj, Object obj2, C4D0 c4d0, int i) {
        AbstractC42681u7.A02(null, null, new C43331KdY(obj, obj2, null, i), c4d0, 3);
    }

    public static void A01(Object obj, C43331KdY c43331KdY) {
        C0AX.A01(obj);
        AbstractC42861uR.A00(((C4D0) c43331KdY.A01).getCoroutineContext());
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        Object obj2;
        Object obj3;
        int i;
        Object obj4;
        int i2;
        Object obj5;
        Object obj6;
        int i3;
        Object obj7;
        int i4;
        switch (this.f2521$t) {
            case 0:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 0;
                return new C43331KdY(obj2, obj3, interfaceC09350Kg, i);
            case 1:
                obj4 = this.A02;
                i2 = 1;
                return new C43331KdY(obj4, interfaceC09350Kg, i2);
            case 2:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 2;
                return new C43331KdY(obj2, obj3, interfaceC09350Kg, i);
            case 3:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 3;
                return new C43331KdY(obj2, obj3, interfaceC09350Kg, i);
            case 4:
                obj4 = this.A02;
                i2 = 4;
                return new C43331KdY(obj4, interfaceC09350Kg, i2);
            case 5:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 5;
                return new C43331KdY(obj2, obj3, interfaceC09350Kg, i);
            case 6:
                obj4 = this.A02;
                i2 = 6;
                return new C43331KdY(obj4, interfaceC09350Kg, i2);
            case 7:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 7;
                return new C43331KdY(obj2, obj3, interfaceC09350Kg, i);
            case 8:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 8;
                return new C43331KdY(obj2, obj3, interfaceC09350Kg, i);
            case 9:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 9;
                return new C43331KdY(obj2, obj3, interfaceC09350Kg, i);
            case 10:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 10;
                return new C43331KdY(obj2, obj3, interfaceC09350Kg, i);
            case 11:
                obj7 = this.A02;
                i4 = 11;
                C43331KdY c43331KdY = new C43331KdY(obj7, interfaceC09350Kg, i4);
                c43331KdY.A01 = obj;
                return c43331KdY;
            case 12:
                obj7 = this.A02;
                i4 = 12;
                C43331KdY c43331KdY2 = new C43331KdY(obj7, interfaceC09350Kg, i4);
                c43331KdY2.A01 = obj;
                return c43331KdY2;
            case 13:
                obj5 = this.A01;
                obj6 = this.A02;
                i3 = 13;
                return new C43331KdY(obj6, obj5, interfaceC09350Kg, i3);
            case 14:
                obj5 = this.A01;
                obj6 = this.A02;
                i3 = 14;
                return new C43331KdY(obj6, obj5, interfaceC09350Kg, i3);
            case 15:
                obj5 = this.A01;
                obj6 = this.A02;
                i3 = 15;
                return new C43331KdY(obj6, obj5, interfaceC09350Kg, i3);
            case 16:
                obj7 = this.A02;
                i4 = 16;
                C43331KdY c43331KdY22 = new C43331KdY(obj7, interfaceC09350Kg, i4);
                c43331KdY22.A01 = obj;
                return c43331KdY22;
            case 17:
                obj7 = this.A02;
                i4 = 17;
                C43331KdY c43331KdY222 = new C43331KdY(obj7, interfaceC09350Kg, i4);
                c43331KdY222.A01 = obj;
                return c43331KdY222;
            case 18:
                obj7 = this.A02;
                i4 = 18;
                C43331KdY c43331KdY2222 = new C43331KdY(obj7, interfaceC09350Kg, i4);
                c43331KdY2222.A01 = obj;
                return c43331KdY2222;
            case 19:
                obj7 = this.A02;
                i4 = 19;
                C43331KdY c43331KdY22222 = new C43331KdY(obj7, interfaceC09350Kg, i4);
                c43331KdY22222.A01 = obj;
                return c43331KdY22222;
            case 20:
                obj7 = this.A02;
                i4 = 20;
                C43331KdY c43331KdY222222 = new C43331KdY(obj7, interfaceC09350Kg, i4);
                c43331KdY222222.A01 = obj;
                return c43331KdY222222;
            case 21:
                obj7 = this.A02;
                i4 = 21;
                C43331KdY c43331KdY2222222 = new C43331KdY(obj7, interfaceC09350Kg, i4);
                c43331KdY2222222.A01 = obj;
                return c43331KdY2222222;
            case 22:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 22;
                return new C43331KdY(obj2, obj3, interfaceC09350Kg, i);
            case 23:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 23;
                return new C43331KdY(obj2, obj3, interfaceC09350Kg, i);
            case 24:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 24;
                return new C43331KdY(obj2, obj3, interfaceC09350Kg, i);
            case 25:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 25;
                return new C43331KdY(obj2, obj3, interfaceC09350Kg, i);
            case 26:
                obj7 = this.A02;
                i4 = 26;
                C43331KdY c43331KdY22222222 = new C43331KdY(obj7, interfaceC09350Kg, i4);
                c43331KdY22222222.A01 = obj;
                return c43331KdY22222222;
            case 27:
                obj5 = this.A01;
                obj6 = this.A02;
                i3 = 27;
                return new C43331KdY(obj6, obj5, interfaceC09350Kg, i3);
            case 28:
                obj7 = this.A02;
                i4 = 28;
                C43331KdY c43331KdY222222222 = new C43331KdY(obj7, interfaceC09350Kg, i4);
                c43331KdY222222222.A01 = obj;
                return c43331KdY222222222;
            case 29:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 29;
                return new C43331KdY(obj2, obj3, interfaceC09350Kg, i);
            case 30:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 30;
                return new C43331KdY(obj2, obj3, interfaceC09350Kg, i);
            case 31:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 31;
                return new C43331KdY(obj2, obj3, interfaceC09350Kg, i);
            case 32:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 32;
                return new C43331KdY(obj2, obj3, interfaceC09350Kg, i);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 33;
                return new C43331KdY(obj2, obj3, interfaceC09350Kg, i);
            case 34:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 34;
                return new C43331KdY(obj2, obj3, interfaceC09350Kg, i);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 35;
                return new C43331KdY(obj2, obj3, interfaceC09350Kg, i);
            case 36:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 36;
                return new C43331KdY(obj2, obj3, interfaceC09350Kg, i);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 37;
                return new C43331KdY(obj2, obj3, interfaceC09350Kg, i);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 38;
                return new C43331KdY(obj2, obj3, interfaceC09350Kg, i);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 39;
                return new C43331KdY(obj2, obj3, interfaceC09350Kg, i);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 40;
                return new C43331KdY(obj2, obj3, interfaceC09350Kg, i);
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 41;
                return new C43331KdY(obj2, obj3, interfaceC09350Kg, i);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 42;
                return new C43331KdY(obj2, obj3, interfaceC09350Kg, i);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 43;
                return new C43331KdY(obj2, obj3, interfaceC09350Kg, i);
            case 44:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 44;
                return new C43331KdY(obj2, obj3, interfaceC09350Kg, i);
            case 45:
                obj4 = this.A02;
                i2 = 45;
                return new C43331KdY(obj4, interfaceC09350Kg, i2);
            case 46:
                obj7 = this.A02;
                i4 = 46;
                C43331KdY c43331KdY2222222222 = new C43331KdY(obj7, interfaceC09350Kg, i4);
                c43331KdY2222222222.A01 = obj;
                return c43331KdY2222222222;
            case 47:
                obj5 = this.A01;
                obj6 = this.A02;
                i3 = 47;
                return new C43331KdY(obj6, obj5, interfaceC09350Kg, i3);
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                obj5 = this.A01;
                obj6 = this.A02;
                i3 = 48;
                return new C43331KdY(obj6, obj5, interfaceC09350Kg, i3);
            default:
                obj7 = this.A02;
                i4 = 49;
                C43331KdY c43331KdY22222222222 = new C43331KdY(obj7, interfaceC09350Kg, i4);
                c43331KdY22222222222.A01 = obj;
                return c43331KdY22222222222;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C43331KdY) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Code restructure failed: missing block: B:1132:0x093c, code lost:
    
        if (r3 == r6) goto L1133;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1221:0x0af9, code lost:
    
        if (r3 == r4) goto L1222;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1244:0x0b3b, code lost:
    
        if (r1 != null) goto L1245;
     */
    /* JADX WARN: Removed duplicated region for block: B:1067:0x080a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:1081:0x085d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:1093:0x0895  */
    /* JADX WARN: Removed duplicated region for block: B:1096:0x08a8  */
    /* JADX WARN: Removed duplicated region for block: B:1121:0x090c A[PHI: r2
      0x090c: PHI (r2v23 java.lang.String) = (r2v21 java.lang.String), (r2v24 java.lang.String) binds: [B:1120:0x090a, B:1118:0x0906] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:1222:0x0afb A[PHI: r4
      0x0afb: PHI (r4v18 java.lang.Object) = 
      (r4v1 java.lang.Object)
      (r4v4 java.lang.Object)
      (r4v4 java.lang.Object)
      (r4v4 java.lang.Object)
      (r4v6 java.lang.Object)
      (r4v19 java.lang.Object)
     binds: [B:1221:0x0af9, B:1214:0x0acc, B:1208:0x0aba, B:1210:0x0abe, B:1199:0x0aa6, B:1248:0x0b56] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:1237:0x0b2b A[PHI: r2
      0x0b2b: PHI (r2v3 java.lang.String) = (r2v1 java.lang.String), (r2v4 java.lang.String) binds: [B:1236:0x0b29, B:1234:0x0b25] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:727:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:734:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:745:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:902:0x047c A[RETURN] */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Exception {
        Object objA0E;
        Boolean bool;
        Object obj2;
        JT5 jt5;
        C25860CHg c25860CHg;
        Object obj3;
        C4D0 c4d0;
        Object next;
        String str;
        C0AY c0ay;
        Object objCollect;
        CanvasCreationViewModel canvasCreationViewModel;
        C0AY c0ay2;
        int i;
        ImagineCanvasDataRepository imagineCanvasDataRepository;
        String str2;
        String str3;
        EnumC39840Ivl enumC39840Ivl;
        Object objA04;
        CanvasIcebreakersViewModel canvasIcebreakersViewModel;
        int i2;
        String str4;
        ImagineCanvasDataRepository imagineCanvasDataRepository2;
        InspirationViewModel inspirationViewModel;
        JGU jgu;
        ImagineEditRepository imagineEditRepository;
        AbstractC41978Jt9 abstractC41978Jt9;
        InterfaceC09350Kg interfaceC09350Kg;
        int i3;
        J10 c39529IqW;
        String str5;
        C4D0 c4d02;
        C0AY c0ay3;
        int i4;
        ImagineGenerationImageRepository imagineGenerationImageRepository;
        int i5;
        ImagineGenerationImageRepository imagineGenerationImageRepository2;
        Object objA05;
        Object next2;
        int i6;
        ImagineEditRepository imagineEditRepository2;
        String str6;
        String str7;
        EnumC39840Ivl enumC39840Ivl2;
        List listA1P;
        Object objA07 = obj;
        switch (this.f2521$t) {
            case 0:
                c0ay = C0AY.A02;
                int i7 = this.A00;
                if (i7 != 0) {
                    if (i7 == 1) {
                        C0AX.A01(objA07);
                        C18A c18a = new C18A((InterfaceC17500kW) this.A01, 2);
                        HT9 ht9 = new HT9(this.A02, 23);
                        this.A00 = 2;
                        objCollect = c18a.collect(ht9, this);
                    }
                    C0AX.A01(objA07);
                    return C0Es.A00;
                }
                C0AX.A01(objA07);
                Object obj4 = this.A02;
                InterfaceC17500kW interfaceC17500kW = (InterfaceC17500kW) this.A01;
                HT9 ht92 = new HT9(obj4, 24);
                this.A00 = 3;
                objCollect = interfaceC17500kW.collect(ht92, this);
                if (objCollect == c0ay) {
                    return c0ay;
                }
                return C0Es.A00;
            case 1:
                C0AY c0ay4 = C0AY.A02;
                int i8 = this.A00;
                if (i8 == 0) {
                    C0AX.A01(objA07);
                    canvasCreationViewModel = (CanvasCreationViewModel) this.A02;
                    ImagineCanvasDataRepository imagineCanvasDataRepository3 = canvasCreationViewModel.A04;
                    this.A01 = canvasCreationViewModel;
                    this.A00 = 1;
                    objA07 = imagineCanvasDataRepository3.A02(this);
                    if (objA07 == c0ay4) {
                        return c0ay4;
                    }
                } else {
                    if (i8 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    canvasCreationViewModel = (CanvasCreationViewModel) this.A01;
                    C0AX.A01(objA07);
                }
                canvasCreationViewModel.A06 = (EnumC39783Iuq) objA07;
                return C0Es.A00;
            case 2:
                c0ay2 = C0AY.A02;
                int i9 = this.A00;
                i = 1;
                if (i9 != 0) {
                    if (i9 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA07);
                    return C0Es.A00;
                }
                C0AX.A01(objA07);
                imagineCanvasDataRepository = ((CanvasCreationViewModel) this.A02).A04;
                C40966JZv c40966JZv = (C40966JZv) this.A01;
                str2 = c40966JZv.A08;
                str3 = c40966JZv.A09;
                enumC39840Ivl = EnumC39840Ivl.A02;
                this.A00 = i;
                objA04 = imagineCanvasDataRepository.A04(enumC39840Ivl, str2, str3, this);
                if (objA04 == c0ay2) {
                    return c0ay2;
                }
                return C0Es.A00;
            case 3:
                c0ay2 = C0AY.A02;
                int i10 = this.A00;
                i = 1;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA07);
                    return C0Es.A00;
                }
                C0AX.A01(objA07);
                imagineCanvasDataRepository = ((CanvasCreationViewModel) this.A02).A04;
                C40966JZv c40966JZv2 = (C40966JZv) this.A01;
                str2 = c40966JZv2.A08;
                str3 = c40966JZv2.A09;
                enumC39840Ivl = EnumC39840Ivl.A09;
                this.A00 = i;
                objA04 = imagineCanvasDataRepository.A04(enumC39840Ivl, str2, str3, this);
                if (objA04 == c0ay2) {
                }
                return C0Es.A00;
            case 4:
                C0AY c0ay5 = C0AY.A02;
                int i11 = this.A00;
                if (i11 == 0) {
                    C0AX.A01(objA07);
                    canvasIcebreakersViewModel = (CanvasIcebreakersViewModel) this.A02;
                    ImagineCanvasDataRepository imagineCanvasDataRepository4 = canvasIcebreakersViewModel.A02;
                    this.A01 = canvasIcebreakersViewModel;
                    this.A00 = 1;
                    objA07 = imagineCanvasDataRepository4.A02(this);
                    if (objA07 == c0ay5) {
                        return c0ay5;
                    }
                } else {
                    if (i11 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    canvasIcebreakersViewModel = (CanvasIcebreakersViewModel) this.A01;
                    C0AX.A01(objA07);
                }
                canvasIcebreakersViewModel.A04 = (EnumC39783Iuq) objA07;
                return C0Es.A00;
            case 5:
                c0ay2 = C0AY.A02;
                int i12 = this.A00;
                i2 = 1;
                if (i12 != 0) {
                    if (i12 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA07);
                    return C0Es.A00;
                }
                C0AX.A01(objA07);
                CanvasIcebreakersViewModel canvasIcebreakersViewModel2 = (CanvasIcebreakersViewModel) this.A02;
                canvasIcebreakersViewModel2.A06.invoke(C24750yX.A07(this.A01));
                ImagineCanvasParams imagineCanvasParams = canvasIcebreakersViewModel2.A03;
                str4 = imagineCanvasParams.A0F;
                if (str4 != null && imagineCanvasParams.A00 == EnumC77263iL.A01) {
                    imagineCanvasDataRepository2 = canvasIcebreakersViewModel2.A02;
                    String str8 = ((C40966JZv) this.A01).A03;
                    this.A00 = i2;
                    objA04 = imagineCanvasDataRepository2.A03.A02(str8, str4, this);
                    if (objA04 == c0ay2) {
                    }
                }
                return C0Es.A00;
            case 6:
                C0AY c0ay6 = C0AY.A02;
                int i13 = this.A00;
                if (i13 == 0) {
                    C0AX.A01(objA07);
                    inspirationViewModel = (InspirationViewModel) this.A02;
                    ImagineCanvasDataRepository imagineCanvasDataRepository5 = inspirationViewModel.A03;
                    this.A01 = inspirationViewModel;
                    this.A00 = 1;
                    objA07 = imagineCanvasDataRepository5.A02(this);
                    if (objA07 == c0ay6) {
                        return c0ay6;
                    }
                } else {
                    if (i13 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    inspirationViewModel = (InspirationViewModel) this.A01;
                    C0AX.A01(objA07);
                }
                EnumC39783Iuq enumC39783Iuq = (EnumC39783Iuq) objA07;
                C24750yX.A0G(enumC39783Iuq, 0);
                inspirationViewModel.A05 = enumC39783Iuq;
                return C0Es.A00;
            case 7:
                c0ay2 = C0AY.A02;
                int i14 = this.A00;
                i2 = 1;
                if (i14 != 0) {
                    if (i14 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA07);
                    return C0Es.A00;
                }
                C0AX.A01(objA07);
                InspirationViewModel inspirationViewModel2 = (InspirationViewModel) this.A02;
                str4 = inspirationViewModel2.A04.A0F;
                if (str4 != null) {
                    imagineCanvasDataRepository2 = inspirationViewModel2.A03;
                    String str82 = ((C40966JZv) this.A01).A03;
                    this.A00 = i2;
                    objA04 = imagineCanvasDataRepository2.A03.A02(str82, str4, this);
                    if (objA04 == c0ay2) {
                    }
                }
                return C0Es.A00;
            case 8:
                C0AY c0ay7 = C0AY.A02;
                int i15 = this.A00;
                if (i15 == 0) {
                    C0AX.A01(objA07);
                    ImagineEditRepository imagineEditRepository3 = (ImagineEditRepository) this.A02;
                    ImagineNetworkService imagineNetworkService = imagineEditRepository3.A05;
                    ImagineGeneratedMedia imagineGeneratedMedia = (ImagineGeneratedMedia) this.A01;
                    ImageAspectRatio imageAspectRatio = imagineEditRepository3.A04;
                    this.A00 = 1;
                    objA07 = imagineNetworkService.A08(imageAspectRatio, imagineGeneratedMedia, this);
                    if (objA07 == c0ay7) {
                        return c0ay7;
                    }
                } else {
                    if (i15 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA07);
                }
                jgu = (JGU) objA07;
                imagineEditRepository = (ImagineEditRepository) this.A02;
                C42000JtW.A00(imagineEditRepository.A02).markerPoint(325726718, "query_end");
                if (jgu instanceof C25860CHg) {
                    imagineEditRepository.A0D(new C41762Jn7(null, (ImagineGeneratedMedia) ((C25860CHg) jgu).A00, null, null, false, false), null);
                    return C0Es.A00;
                }
                if (!(jgu instanceof C39433Iox)) {
                    throw C18N.A16();
                }
                ImagineEditRepository.A02(imagineEditRepository, (ImagineError) ((C39433Iox) jgu).A00);
                return C0Es.A00;
            case 9:
                C0AY c0ay8 = C0AY.A02;
                int i16 = this.A00;
                if (i16 == 0) {
                    C0AX.A01(objA07);
                    ImagineNetworkService imagineNetworkService2 = ((ImagineEditRepository) this.A02).A05;
                    this.A00 = 1;
                    objA07 = imagineNetworkService2.A04(10, this);
                    if (objA07 == c0ay8) {
                        return c0ay8;
                    }
                } else {
                    if (i16 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA07);
                }
                JGU jgu2 = (JGU) objA07;
                if (jgu2 instanceof C25860CHg) {
                    JT5 jt52 = (JT5) this.A01;
                    if (jt52 != null) {
                        JT5.A00(jt52, "backdrop_suggestions_fetch_success");
                    }
                    C0WC c0wc = ((ImagineEditRepository) this.A02).A07;
                    while (!c0wc.AH4(c0wc.getValue(), AbstractC16950jO.A1N((Iterable) ((C25860CHg) jgu2).A00))) {
                    }
                } else {
                    if (!(jgu2 instanceof C39433Iox)) {
                        throw C18N.A16();
                    }
                    JT5 jt53 = (JT5) this.A01;
                    if (jt53 != null) {
                        JT5.A00(jt53, "backdrop_suggestions_fetch_failure");
                    }
                }
                return C0Es.A00;
            case 10:
                C0AY c0ay9 = C0AY.A02;
                int i17 = this.A00;
                if (i17 == 0) {
                    C0AX.A01(objA07);
                    ImagineEditRepository imagineEditRepository4 = (ImagineEditRepository) this.A02;
                    ImagineNetworkService imagineNetworkService3 = imagineEditRepository4.A05;
                    ImagineGeneratedMedia imagineGeneratedMedia2 = (ImagineGeneratedMedia) this.A01;
                    ImageAspectRatio imageAspectRatio2 = imagineEditRepository4.A04;
                    this.A00 = 1;
                    objA07 = imagineNetworkService3.A07(imageAspectRatio2, imagineGeneratedMedia2, null, this);
                    if (objA07 == c0ay9) {
                        return c0ay9;
                    }
                } else {
                    if (i17 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA07);
                }
                jgu = (JGU) objA07;
                imagineEditRepository = (ImagineEditRepository) this.A02;
                imagineEditRepository.A02.A08("query_end");
                if (jgu instanceof C25860CHg) {
                    imagineEditRepository.A0D(new C41762Jn7(null, (ImagineGeneratedMedia) ((C25860CHg) jgu).A00, null, null, false, true), null);
                    return C0Es.A00;
                }
                if (!(jgu instanceof C39433Iox)) {
                    throw C18N.A16();
                }
                ImagineEditRepository.A02(imagineEditRepository, (ImagineError) ((C39433Iox) jgu).A00);
                return C0Es.A00;
            case 11:
            case 12:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA07);
                while (!AbstractC22355AkG.A1a(this.A01, ((ImagineGenerationImageRepository) this.A02).A0B)) {
                }
                return C0Es.A00;
            case 13:
            case 14:
                C0AY c0ay10 = C0AY.A02;
                int i18 = this.A00;
                objA0E = null;
                if (i18 == 0) {
                    C0AX.A01(objA07);
                    C40957JZm c40957JZm = (C40957JZm) this.A01;
                    if (c40957JZm.A08) {
                        ImagineNetworkService imagineNetworkService4 = ((ImagineGenerationImageRepository) this.A02).A08;
                        String str9 = c40957JZm.A04;
                        this.A00 = 1;
                        objA07 = imagineNetworkService4.A0E(str9, this);
                        if (objA07 == c0ay10) {
                            return c0ay10;
                        }
                    }
                }
                if (i18 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA07);
                if ((objA07 instanceof C25860CHg) && (c25860CHg = (C25860CHg) objA07) != null) {
                    return c25860CHg.A00;
                }
            case 15:
                C0AY c0ay11 = C0AY.A02;
                int i19 = this.A00;
                if (i19 != 0) {
                    if (i19 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA07);
                    return obj;
                }
                C0AX.A01(objA07);
                C40957JZm c40957JZm2 = (C40957JZm) this.A01;
                if (!c40957JZm2.A08) {
                    return null;
                }
                ImagineNetworkService imagineNetworkService5 = ((ImagineGenerationImageRepository) this.A02).A08;
                String str10 = c40957JZm2.A04;
                this.A00 = 1;
                objA0E = imagineNetworkService5.A0E(str10, this);
                return objA0E == c0ay11 ? c0ay11 : objA0E;
            case 16:
                C0AY c0ay12 = C0AY.A02;
                int i20 = this.A00;
                if (i20 == 0) {
                    A01(objA07, this);
                    C39656Isk c39656Isk = (C39656Isk) this.A02;
                    C37465HrF c37465HrF = c39656Isk.A0G;
                    if (c37465HrF == null) {
                        C24750yX.A0O("nuxViewModel");
                        throw C0RU.createAndThrow();
                    }
                    C0WF c0wf = c37465HrF.A0C;
                    HT9 ht93 = new HT9(c39656Isk, 34);
                    this.A00 = 1;
                    if (c0wf.collect(ht93, this) == c0ay12) {
                        return c0ay12;
                    }
                } else {
                    if (i20 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA07);
                }
                throw AbstractC22352AkD.A0t();
            case 17:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                A01(objA07, this);
                abstractC41978Jt9 = (AbstractC41978Jt9) this.A02;
                interfaceC09350Kg = null;
                i3 = 35;
                abstractC41978Jt9.A0E(new C43334Kdb(abstractC41978Jt9, interfaceC09350Kg, i3));
                return C0Es.A00;
            case 18:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                A01(objA07, this);
                abstractC41978Jt9 = (AbstractC41978Jt9) this.A02;
                interfaceC09350Kg = null;
                i3 = 36;
                abstractC41978Jt9.A0E(new C43334Kdb(abstractC41978Jt9, interfaceC09350Kg, i3));
                return C0Es.A00;
            case 19:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                A01(objA07, this);
                abstractC41978Jt9 = (AbstractC41978Jt9) this.A02;
                interfaceC09350Kg = null;
                i3 = 37;
                abstractC41978Jt9.A0E(new C43334Kdb(abstractC41978Jt9, interfaceC09350Kg, i3));
                return C0Es.A00;
            case 20:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                A01(objA07, this);
                abstractC41978Jt9 = (AbstractC41978Jt9) this.A02;
                interfaceC09350Kg = null;
                i3 = 38;
                abstractC41978Jt9.A0E(new C43334Kdb(abstractC41978Jt9, interfaceC09350Kg, i3));
                return C0Es.A00;
            case 21:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                A01(objA07, this);
                abstractC41978Jt9 = (AbstractC41978Jt9) this.A02;
                interfaceC09350Kg = null;
                i3 = 39;
                abstractC41978Jt9.A0E(new C43334Kdb(abstractC41978Jt9, interfaceC09350Kg, i3));
                return C0Es.A00;
            case 22:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA07);
                AbstractC41978Jt9 abstractC41978Jt92 = (AbstractC41978Jt9) this.A02;
                AbstractC41978Jt9.A06(null, abstractC41978Jt92, (C41781JnR) this.A01, "ImagineCreationFlow", AbstractC36435HSq.A1L(abstractC41978Jt92, 22));
                return C0Es.A00;
            case 23:
                c0ay2 = C0AY.A02;
                int i21 = this.A00;
                if (i21 != 0) {
                    if (i21 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA07);
                    return C0Es.A00;
                }
                C0AX.A01(objA07);
                C39656Isk c39656Isk2 = (C39656Isk) this.A02;
                C37454Hqy c37454Hqy = c39656Isk2.A0B;
                if (c37454Hqy == null) {
                    C24750yX.A0O("editViewModel");
                    throw C0RU.createAndThrow();
                }
                C0BC c0bcA01 = C0BB.A01(new C43339Kdg(c39656Isk2, (AbstractC40110J0z) this.A01, (InterfaceC09350Kg) null), c37454Hqy.A0G, c37454Hqy.A0H);
                this.A00 = 1;
                objA04 = C0B1.A01(this, c0bcA01);
                if (objA04 == c0ay2) {
                }
                return C0Es.A00;
            case 24:
            case 25:
            default:
                C0AY c0ay13 = C0AY.A02;
                int i22 = this.A00;
                if (i22 == 0) {
                    C0AX.A01(objA07);
                    if (((C40963JZs) this.A02).A0B) {
                        this.A00 = 1;
                        if (AbstractC43451vZ.A01(this, 500L) == c0ay13) {
                            return c0ay13;
                        }
                    }
                    return C0Es.A00;
                }
                if (i22 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA07);
                ((C36894Hf4) this.A01).A07();
                return C0Es.A00;
            case 26:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA07);
                String str11 = (String) this.A01;
                C37455Hqz c37455Hqz = (C37455Hqz) this.A02;
                if (C42031JuB.A06(c37455Hqz.A03)) {
                    JYL jyl = c37455Hqz.A09;
                    if (str11 == null) {
                        str11 = "";
                    }
                    C24750yX.A0G(c37455Hqz.A03, 0);
                    C1BN.A0A();
                    jyl.A01(str11, C18O.A0k(C1CO.A08(), 36887167708890836L));
                }
                return C0Es.A00;
            case 27:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA07);
                Object obj5 = this.A01;
                if (obj5 != EnumC39782Iup.A04) {
                    EnumC39782Iup enumC39782Iup = EnumC39782Iup.A03;
                    C37455Hqz c37455Hqz2 = (C37455Hqz) this.A02;
                    if (obj5 == enumC39782Iup) {
                        PromptParams promptParams = c37455Hqz2.A0D.A09;
                        if (promptParams == null || (str5 = promptParams.A01) == null) {
                            C39528IqV c39528IqV = new C39528IqV();
                            c39528IqV.A00 = true;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c39529IqW = c39528IqV;
                        } else {
                            c39529IqW = new C39529IqW(null, str5, promptParams.A00, true);
                        }
                        C37455Hqz.A06(c37455Hqz2, c39529IqW);
                    } else {
                        c37455Hqz2.A0D();
                    }
                }
                return C0Es.A00;
            case 28:
                C0AY c0ay14 = C0AY.A02;
                int i23 = this.A00;
                if (i23 == 0) {
                    C0AX.A01(objA07);
                    c4d02 = (C4D0) this.A01;
                    C37455Hqz c37455Hqz3 = (C37455Hqz) this.A02;
                    ImagineGenerationImageRepository imagineGenerationImageRepository3 = c37455Hqz3.A08;
                    AnonymousClass473 anonymousClass473 = c37455Hqz3.A03;
                    this.A01 = c4d02;
                    this.A00 = 1;
                    objA07 = imagineGenerationImageRepository3.A04(anonymousClass473, this);
                    if (objA07 == c0ay14) {
                        return c0ay14;
                    }
                } else {
                    if (i23 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    c4d02 = (C4D0) this.A01;
                    C0AX.A01(objA07);
                }
                AbstractC63382tr abstractC63382tr = AbstractC42501to.A00;
                AbstractC42681u7.A02(null, AbstractC42631u1.A00, new C43331KdY(this.A02, objA07, null, 27), c4d02, 2);
                return C0Es.A00;
            case 29:
                objA0E = C0AY.A02;
                int i24 = this.A00;
                if (i24 == 0) {
                    C0AX.A01(objA07);
                    C37454Hqy c37454Hqy2 = (C37454Hqy) this.A02;
                    ImagineEditRepository imagineEditRepository5 = c37454Hqy2.A03;
                    Bitmap bitmap = (Bitmap) this.A01;
                    JT5 jt54 = c37454Hqy2.A01;
                    this.A00 = 1;
                    objA07 = imagineEditRepository5.A07(bitmap, jt54, this);
                    break;
                } else {
                    if (i24 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA07);
                }
                bool = (Boolean) objA07;
                obj2 = bool;
                boolean zBooleanValue = bool.booleanValue();
                C37454Hqy c37454Hqy3 = (C37454Hqy) this.A02;
                jt5 = c37454Hqy3.A01;
                if (zBooleanValue) {
                    if (jt5 != null) {
                        JT5.A00(jt5, "ent_conversion_success");
                    }
                    MediaEditParams mediaEditParams = c37454Hqy3.A06;
                    if (mediaEditParams == null || (str = mediaEditParams.A08) == null) {
                        String str12 = "";
                        Integer num = mediaEditParams != null ? mediaEditParams.A03 : null;
                        if (num == C0RG.A01 && !AbstractC18130li.A0Q(str12)) {
                            C37454Hqy.A04(c37454Hqy3, str12);
                            return bool;
                        }
                    }
                }
                return obj2;
            case 30:
                c0ay3 = C0AY.A02;
                int i25 = this.A00;
                i4 = 1;
                if (i25 != 0) {
                    if (i25 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA07);
                    return C0Es.A00;
                }
                C0AX.A01(objA07);
                imagineGenerationImageRepository = ((C37457Hr2) this.A02).A05;
                ImagineGeneratedMedia imagineGeneratedMedia3 = (ImagineGeneratedMedia) this.A01;
                String str13 = imagineGeneratedMedia3.A0C;
                String str14 = imagineGeneratedMedia3.A0D;
                EnumC39840Ivl enumC39840Ivl3 = EnumC39840Ivl.A02;
                this.A00 = i4;
                objA05 = imagineGenerationImageRepository.A05(enumC39840Ivl3, str13, str14, this);
                if (objA05 == c0ay3) {
                    return c0ay3;
                }
                return C0Es.A00;
            case 31:
                c0ay3 = C0AY.A02;
                int i26 = this.A00;
                i5 = 1;
                if (i26 != 0) {
                    if (i26 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA07);
                    return C0Es.A00;
                }
                C0AX.A01(objA07);
                imagineGenerationImageRepository2 = ((C37457Hr2) this.A02).A05;
                ImagineGeneratedMedia imagineGeneratedMedia4 = (ImagineGeneratedMedia) this.A01;
                String str15 = imagineGeneratedMedia4.A0C;
                String str16 = imagineGeneratedMedia4.A0D;
                EnumC39840Ivl enumC39840Ivl4 = EnumC39840Ivl.A09;
                this.A00 = i5;
                objA05 = imagineGenerationImageRepository2.A05(enumC39840Ivl4, str15, str16, this);
                if (objA05 == c0ay3) {
                }
                return C0Es.A00;
            case 32:
                c0ay3 = C0AY.A02;
                int i27 = this.A00;
                i4 = 1;
                if (i27 != 0) {
                    if (i27 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA07);
                    return C0Es.A00;
                }
                C0AX.A01(objA07);
                imagineGenerationImageRepository = ((C37447Hqo) this.A02).A05;
                ImagineGeneratedMedia imagineGeneratedMedia32 = (ImagineGeneratedMedia) this.A01;
                String str132 = imagineGeneratedMedia32.A0C;
                String str142 = imagineGeneratedMedia32.A0D;
                EnumC39840Ivl enumC39840Ivl32 = EnumC39840Ivl.A02;
                this.A00 = i4;
                objA05 = imagineGenerationImageRepository.A05(enumC39840Ivl32, str132, str142, this);
                if (objA05 == c0ay3) {
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                c0ay3 = C0AY.A02;
                int i28 = this.A00;
                i5 = 1;
                if (i28 != 0) {
                    if (i28 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA07);
                    return C0Es.A00;
                }
                C0AX.A01(objA07);
                imagineGenerationImageRepository2 = ((C37447Hqo) this.A02).A05;
                ImagineGeneratedMedia imagineGeneratedMedia42 = (ImagineGeneratedMedia) this.A01;
                String str152 = imagineGeneratedMedia42.A0C;
                String str162 = imagineGeneratedMedia42.A0D;
                EnumC39840Ivl enumC39840Ivl42 = EnumC39840Ivl.A09;
                this.A00 = i5;
                objA05 = imagineGenerationImageRepository2.A05(enumC39840Ivl42, str152, str162, this);
                if (objA05 == c0ay3) {
                }
                return C0Es.A00;
            case 34:
                C0AY c0ay15 = C0AY.A02;
                int i29 = this.A00;
                if (i29 == 0) {
                    C0AX.A01(objA07);
                    InterfaceC12090Wz interfaceC12090Wz = ((IL0) this.A02).A01.A0K;
                    HT9 ht94 = new HT9(this.A01, 50);
                    this.A00 = 1;
                    if (interfaceC12090Wz.collect(ht94, this) == c0ay15) {
                        return c0ay15;
                    }
                } else {
                    if (i29 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA07);
                }
                throw AbstractC22352AkD.A0t();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                c0ay3 = C0AY.A02;
                int i30 = this.A00;
                if (i30 != 0) {
                    if (i30 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA07);
                    return C0Es.A00;
                }
                C0AX.A01(objA07);
                InterfaceC17500kW interfaceC17500kW2 = ((IL0) this.A02).A01.A0G;
                HT9 ht95 = new HT9(this.A01, 51);
                this.A00 = 1;
                objA05 = interfaceC17500kW2.collect(ht95, this);
                if (objA05 == c0ay3) {
                }
                return C0Es.A00;
            case 36:
                C0AY c0ay16 = C0AY.A02;
                int i31 = this.A00;
                if (i31 == 0) {
                    C0AX.A01(objA07);
                    ImagineEditCanvasRepository imagineEditCanvasRepository = ((C37453Hqx) this.A02).A03;
                    ImagineGeneratedMedia imagineGeneratedMedia5 = (ImagineGeneratedMedia) this.A01;
                    this.A00 = 1;
                    objA07 = imagineEditCanvasRepository.A03.A03(ImageAspectRatio.A03, imagineGeneratedMedia5, this);
                    if (objA07 == c0ay16) {
                        return c0ay16;
                    }
                } else {
                    if (i31 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA07);
                }
                JGU jgu3 = (JGU) objA07;
                if (jgu3 instanceof C25860CHg) {
                    C37453Hqx.A02(new C41763Jn8(C42851KNw.A00, null, (ImagineGeneratedMedia) ((C25860CHg) jgu3).A00, (ImagineGeneratedMedia) this.A01, null, true), (C37453Hqx) this.A02, null);
                } else {
                    if (!(jgu3 instanceof C39433Iox)) {
                        throw C18N.A16();
                    }
                    C37453Hqx.A04((C37453Hqx) this.A02, (ImagineError) ((C39433Iox) jgu3).A00, (ImagineGeneratedMedia) this.A01, null);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                c0ay3 = C0AY.A02;
                int i32 = this.A00;
                if (i32 != 0) {
                    if (i32 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA07);
                    return C0Es.A00;
                }
                C0AX.A01(objA07);
                C37453Hqx c37453Hqx = (C37453Hqx) this.A02;
                ImagineEditCanvasRepository imagineEditCanvasRepository2 = c37453Hqx.A03;
                ImagineGeneratedMedia imagineGeneratedMedia6 = ((C41763Jn8) this.A01).A02;
                imagineEditCanvasRepository2.A08(C42852KNx.A00, imagineGeneratedMedia6 != null ? imagineGeneratedMedia6.A08 : null);
                List list = ((C41742Jmn) imagineEditCanvasRepository2.A06.getValue()).A01;
                C41763Jn8 c41763Jn8 = (C41763Jn8) this.A01;
                Iterator it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next2 = it.next();
                        ImagineGeneratedMedia imagineGeneratedMedia7 = ((C41763Jn8) next2).A02;
                        String str17 = imagineGeneratedMedia7 != null ? imagineGeneratedMedia7.A08 : null;
                        ImagineGeneratedMedia imagineGeneratedMedia8 = c41763Jn8.A03;
                        if (C24750yX.areEqual(str17, imagineGeneratedMedia8 != null ? imagineGeneratedMedia8.A08 : null)) {
                        }
                    } else {
                        next2 = null;
                    }
                }
                C41763Jn8 c41763Jn82 = (C41763Jn8) next2;
                if (c41763Jn82 != null) {
                    String strA00 = C37453Hqx.A00(c41763Jn82, c37453Hqx);
                    ImagineGeneratedMedia imagineGeneratedMedia9 = c41763Jn82.A02;
                    C36447HTf c36447HTfA01 = imagineEditCanvasRepository2.A01(null, imagineGeneratedMedia9 != null ? imagineGeneratedMedia9.A08 : null, strA00);
                    C43258Kbm c43258Kbm = new C43258Kbm(c37453Hqx, this.A01, 13);
                    this.A00 = 1;
                    objA05 = c36447HTfA01.collect(c43258Kbm, this);
                    if (objA05 == c0ay3) {
                    }
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                c0ay3 = C0AY.A02;
                int i33 = this.A00;
                if (i33 != 0) {
                    if (i33 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA07);
                    return C0Es.A00;
                }
                C0AX.A01(objA07);
                ImagineEditCanvasRepository imagineEditCanvasRepository3 = ((C37453Hqx) this.A02).A03;
                ImagineGeneratedMedia imagineGeneratedMedia10 = (ImagineGeneratedMedia) this.A01;
                String str18 = imagineGeneratedMedia10.A0C;
                String str19 = imagineGeneratedMedia10.A0D;
                EnumC39840Ivl enumC39840Ivl5 = EnumC39840Ivl.A02;
                this.A00 = 1;
                objA05 = imagineEditCanvasRepository3.A05(enumC39840Ivl5, str18, str19, this);
                if (objA05 == c0ay3) {
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                c0ay3 = C0AY.A02;
                int i34 = this.A00;
                if (i34 != 0) {
                    if (i34 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA07);
                    return C0Es.A00;
                }
                C0AX.A01(objA07);
                ImagineEditCanvasRepository imagineEditCanvasRepository4 = ((C37453Hqx) this.A02).A03;
                ImagineGeneratedMedia imagineGeneratedMedia11 = (ImagineGeneratedMedia) this.A01;
                String str20 = imagineGeneratedMedia11.A0C;
                String str21 = imagineGeneratedMedia11.A0D;
                EnumC39840Ivl enumC39840Ivl6 = EnumC39840Ivl.A09;
                this.A00 = 1;
                objA05 = imagineEditCanvasRepository4.A05(enumC39840Ivl6, str20, str21, this);
                if (objA05 == c0ay3) {
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                C0AY c0ay17 = C0AY.A02;
                int i35 = this.A00;
                if (i35 == 0) {
                    C0AX.A01(objA07);
                    Application application = ((C37453Hqx) this.A02).A00;
                    String string = this.A01.toString();
                    long jA08 = AbstractC08010Dg.A01.A08();
                    this.A00 = 1;
                    objA07 = AbstractC41987JtI.A03(application, string, this, jA08);
                    if (objA07 == c0ay17) {
                        return c0ay17;
                    }
                } else {
                    if (i35 != 1) {
                        if (i35 != 2) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA07);
                        ((C37453Hqx) this.A02).A0A.invoke(objA07);
                        return C0Es.A00;
                    }
                    C0AX.A01(objA07);
                }
                Bitmap bitmap2 = (Bitmap) objA07;
                if (bitmap2 != null) {
                    ImagineEditCanvasRepository imagineEditCanvasRepository5 = ((C37453Hqx) this.A02).A03;
                    this.A00 = 2;
                    objA07 = imagineEditCanvasRepository5.A03.A05.A00(bitmap2, EnumC44931LCz.A0a, this);
                    if (objA07 == c0ay17) {
                        return c0ay17;
                    }
                    ((C37453Hqx) this.A02).A0A.invoke(objA07);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                C0AY c0ay18 = C0AY.A02;
                int i36 = this.A00;
                if (i36 == 0) {
                    C0AX.A01(objA07);
                    C37451Hqs c37451Hqs = (C37451Hqs) this.A02;
                    ImagineEditRepository imagineEditRepository6 = c37451Hqs.A04;
                    Bitmap bitmap3 = (Bitmap) this.A01;
                    JT5 jt55 = c37451Hqs.A02;
                    this.A00 = 1;
                    objA07 = imagineEditRepository6.A07(bitmap3, jt55, this);
                    if (objA07 == c0ay18) {
                        return c0ay18;
                    }
                } else {
                    if (i36 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA07);
                }
                bool = (Boolean) objA07;
                obj3 = bool;
                boolean zBooleanValue2 = bool.booleanValue();
                C37451Hqs c37451Hqs2 = (C37451Hqs) this.A02;
                jt5 = c37451Hqs2.A02;
                if (zBooleanValue2) {
                    JT5.A00(jt5, "ent_conversion_success");
                    MediaEditParams mediaEditParams2 = c37451Hqs2.A05.A04;
                    if (mediaEditParams2 == null || (str = mediaEditParams2.A08) == null) {
                        String str22 = "";
                        Integer num2 = mediaEditParams2 != null ? mediaEditParams2.A03 : null;
                        if (num2 == C0RG.A01 && !AbstractC18130li.A0Q(str22)) {
                            c37451Hqs2.A02(str22);
                            return bool;
                        }
                    }
                    return obj3;
                }
                JT5.A00(jt5, "ent_conversion_failure");
                return bool;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                c0ay = C0AY.A02;
                int i37 = this.A00;
                i6 = 1;
                if (i37 != 0) {
                    if (i37 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA07);
                    return C0Es.A00;
                }
                C0AX.A01(objA07);
                imagineEditRepository2 = ((C37451Hqs) this.A02).A04;
                ImagineGeneratedMedia imagineGeneratedMedia12 = (ImagineGeneratedMedia) this.A01;
                str6 = imagineGeneratedMedia12.A0C;
                str7 = imagineGeneratedMedia12.A0D;
                enumC39840Ivl2 = EnumC39840Ivl.A02;
                this.A00 = i6;
                objCollect = imagineEditRepository2.A08(enumC39840Ivl2, str6, str7, this);
                if (objCollect == c0ay) {
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                c0ay = C0AY.A02;
                int i38 = this.A00;
                i6 = 1;
                if (i38 != 0) {
                    if (i38 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA07);
                    return C0Es.A00;
                }
                C0AX.A01(objA07);
                imagineEditRepository2 = ((C37451Hqs) this.A02).A04;
                ImagineGeneratedMedia imagineGeneratedMedia13 = (ImagineGeneratedMedia) this.A01;
                str6 = imagineGeneratedMedia13.A0C;
                str7 = imagineGeneratedMedia13.A0D;
                enumC39840Ivl2 = EnumC39840Ivl.A09;
                this.A00 = i6;
                objCollect = imagineEditRepository2.A08(enumC39840Ivl2, str6, str7, this);
                if (objCollect == c0ay) {
                }
                return C0Es.A00;
            case 44:
                obj2 = C0AY.A02;
                int i39 = this.A00;
                if (i39 != 0) {
                    if (i39 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA07);
                    return obj;
                }
                C0AX.A01(objA07);
                MEmuNetworkService mEmuNetworkService = ((MEmuDataRepository) this.A02).A00;
                Bitmap bitmap4 = (Bitmap) this.A01;
                this.A00 = 1;
                objA0E = mEmuNetworkService.A02(bitmap4, this);
                if (objA0E == obj2) {
                    return obj2;
                }
                break;
            case 45:
                C0AY c0ay19 = C0AY.A02;
                int i40 = this.A00;
                boolean z = false;
                if (i40 == 0) {
                    C0AX.A01(objA07);
                    C39562Ir3 c39562Ir3 = (C39562Ir3) this.A02;
                    AbstractC36435HSq.A0y(c39562Ir3.A0D).markerStart(164823041);
                    String str23 = c39562Ir3.A0B;
                    if (C24750yX.areEqual(str23, "AI_BOT")) {
                        C24750yX.A0G(c39562Ir3.A03, 0);
                        C1BN.A0A();
                        boolean z2 = C18N.A1X(C1CO.A08(), 36324071725880485L);
                        C09H c09hA1O = AbstractC16950jO.A1O();
                        C41749Jmu c41749Jmu = c39562Ir3.A06.A00.A00;
                        if (c41749Jmu != null) {
                            c09hA1O.add(c41749Jmu);
                        }
                        c09hA1O.addAll(c39562Ir3.A06.A00.A01);
                        listA1P = AbstractC16950jO.A1P(c09hA1O);
                        MEmuDataRepository mEmuDataRepository = c39562Ir3.A05;
                        boolean z3 = c39562Ir3.A0O;
                        String str24 = null;
                        if (z2) {
                            str24 = c39562Ir3.A0C;
                        } else {
                            str23 = null;
                        }
                        if (!c39562Ir3.A06.A04) {
                            boolean z4 = c39562Ir3.A0P;
                            ImagineSource imagineSource = c39562Ir3.A0A.A02;
                            this.A01 = listA1P;
                            this.A00 = 1;
                            objA07 = mEmuDataRepository.A04(imagineSource, str23, str24, listA1P, this, z3, z4);
                            if (objA07 == c0ay19) {
                                return c0ay19;
                            }
                        }
                    }
                    return C0Es.A00;
                }
                if (i40 != 1) {
                    throw AnonymousClass001.A0N();
                }
                listA1P = (List) this.A01;
                C0AX.A01(objA07);
                Object objA18 = (JGU) objA07;
                C39562Ir3 c39562Ir32 = (C39562Ir3) this.A02;
                if (objA18 instanceof C25860CHg) {
                    C41750Jmv c41750Jmv = (C41750Jmv) ((C25860CHg) objA18).A00;
                    InterfaceC60216UDy interfaceC60216UDy = c41750Jmv.A01;
                    if (!interfaceC60216UDy.isEmpty()) {
                        JSONArray jSONArray = new JSONArray();
                        int size = interfaceC60216UDy.size();
                        Iterator<E> it2 = interfaceC60216UDy.iterator();
                        boolean z5 = true;
                        int i41 = 0;
                        while (it2.hasNext()) {
                            boolean zA1W = C18O.A1W(JZG.A00(it2, jSONArray), EnumC40016Iyf.VERIFIED);
                            if (z5) {
                                z5 = true;
                                if (!zA1W) {
                                    z5 = false;
                                    if (zA1W) {
                                    }
                                }
                                i41++;
                            }
                        }
                        C41916Jrg c41916Jrg = c39562Ir32.A04;
                        if (z5) {
                            c41916Jrg.A07(jSONArray, i41, size);
                        } else {
                            c41916Jrg.A06(jSONArray, i41, size);
                        }
                    }
                    if (c41750Jmv.A02) {
                        c39562Ir32.A0E = c41750Jmv.A00;
                        if (interfaceC60216UDy.isEmpty() || ((interfaceC60216UDy instanceof Collection) && interfaceC60216UDy.isEmpty())) {
                            z = true;
                            C41907JrW c41907JrW = c39562Ir32.A06;
                            c39562Ir32.A06 = new C41907JrW(c41907JrW.A00, c41750Jmv, c41907JrW.A02);
                            c39562Ir32.A04.A04(CNK.SUCCESS, c39562Ir32.A0Q);
                            AbstractC36435HSq.A0y(c39562Ir32.A0D).markerEnd(164823041, (short) 2);
                            C39562Ir3.A02(c39562Ir32, z, z);
                        } else {
                            Iterator<E> it3 = interfaceC60216UDy.iterator();
                            while (it3.hasNext()) {
                                if (((JZG) it3.next()).A01 != EnumC40016Iyf.VERIFIED) {
                                    C41907JrW c41907JrW2 = c39562Ir32.A06;
                                    c39562Ir32.A06 = new C41907JrW(c41907JrW2.A00, c41750Jmv, c41907JrW2.A02);
                                    c39562Ir32.A04.A04(CNK.SUCCESS, c39562Ir32.A0Q);
                                    AbstractC36435HSq.A0y(c39562Ir32.A0D).markerEnd(164823041, (short) 2);
                                    C39562Ir3.A02(c39562Ir32, z, z);
                                }
                            }
                            z = true;
                            C41907JrW c41907JrW22 = c39562Ir32.A06;
                            c39562Ir32.A06 = new C41907JrW(c41907JrW22.A00, c41750Jmv, c41907JrW22.A02);
                            c39562Ir32.A04.A04(CNK.SUCCESS, c39562Ir32.A0Q);
                            AbstractC36435HSq.A0y(c39562Ir32.A0D).markerEnd(164823041, (short) 2);
                            C39562Ir3.A02(c39562Ir32, z, z);
                        }
                        return C0Es.A00;
                    }
                    C39562Ir3.A01(c39562Ir32, (short) 3);
                    objA18 = AbstractC36435HSq.A18(C0Es.A00);
                } else if (!(objA18 instanceof C39433Iox)) {
                    throw C18N.A16();
                }
                if (!(objA18 instanceof C25860CHg)) {
                    if (!(objA18 instanceof C39433Iox)) {
                        throw C18N.A16();
                    }
                    C39562Ir3.A01(c39562Ir32, (short) 87);
                }
                Iterator it4 = listA1P.iterator();
                while (it4.hasNext()) {
                    Bitmap bitmap5 = ((C41749Jmu) it4.next()).A00;
                    if (bitmap5 != null) {
                        bitmap5.recycle();
                    }
                }
                return C0Es.A00;
            case 46:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA07);
                if (AbstractC42831uN.A05((C4D0) this.A01)) {
                    C40961JZq c40961JZq = ((C39562Ir3) this.A02).A09;
                    if (c40961JZq == null) {
                        C24750yX.A0O("navigationManager");
                        throw C0RU.createAndThrow();
                    }
                    c40961JZq.A00();
                }
                return C0Es.A00;
            case 47:
                C0AY c0ay20 = C0AY.A02;
                int i42 = this.A00;
                if (i42 == 0) {
                    C0AX.A01(objA07);
                    long jA07 = AnonymousClass001.A07(this.A01);
                    this.A00 = 1;
                    if (AbstractC43451vZ.A01(this, jA07) == c0ay20) {
                        return c0ay20;
                    }
                } else {
                    if (i42 != 1) {
                        if (i42 != 2) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA07);
                        return C0Es.A00;
                    }
                    C0AX.A01(objA07);
                }
                AbstractC63382tr abstractC63382tr2 = AbstractC42501to.A00;
                AbstractC75223cg abstractC75223cg = AbstractC42631u1.A00;
                C43331KdY c43331KdY = new C43331KdY(this.A02, null, 46);
                this.A00 = 2;
                if (AbstractC42681u7.A00(this, abstractC75223cg, c43331KdY) == c0ay20) {
                    return c0ay20;
                }
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                C0AY c0ay21 = C0AY.A02;
                int i43 = this.A00;
                if (i43 == 0) {
                    C0AX.A01(objA07);
                    C41749Jmu c41749Jmu2 = (C41749Jmu) this.A01;
                    str = c41749Jmu2.A02;
                    if (str == null) {
                        MEmuDataRepository mEmuDataRepository2 = ((C39562Ir3) this.A02).A05;
                        Bitmap bitmap6 = c41749Jmu2.A00;
                        this.A00 = 1;
                        objA07 = mEmuDataRepository2.A03(bitmap6, this);
                        if (objA07 == c0ay21) {
                            return c0ay21;
                        }
                    }
                    C41916Jrg c41916Jrg2 = ((C39562Ir3) this.A02).A04;
                    if (str != null) {
                        C41916Jrg.A02(EnumC40075Izp.A0L, c41916Jrg2);
                    } else {
                        C41916Jrg.A02(EnumC40075Izp.A0M, c41916Jrg2);
                    }
                    C41749Jmu c41749Jmu3 = (C41749Jmu) this.A01;
                    return new C41749Jmu(c41749Jmu3.A00, c41749Jmu3.A01, str);
                }
                if (i43 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA07);
                str = (String) objA07;
                C41916Jrg c41916Jrg22 = ((C39562Ir3) this.A02).A04;
                if (str != null) {
                }
                C41749Jmu c41749Jmu32 = (C41749Jmu) this.A01;
                return new C41749Jmu(c41749Jmu32.A00, c41749Jmu32.A01, str);
            case 49:
                obj3 = C0AY.A02;
                int i44 = this.A00;
                if (i44 == 0) {
                    C0AX.A01(objA07);
                    c4d0 = (C4D0) this.A01;
                    C39562Ir3 c39562Ir33 = (C39562Ir3) this.A02;
                    C09H c09hA1O2 = AbstractC16950jO.A1O();
                    C41749Jmu c41749Jmu4 = c39562Ir33.A06.A00.A00;
                    if (c41749Jmu4 != null) {
                        c09hA1O2.add(c41749Jmu4);
                    }
                    List<JZV> list2 = c39562Ir33.A06.A02;
                    ArrayList arrayListA1S = AnonymousClass177.A1S(list2);
                    for (JZV jzv : list2) {
                        Integer num3 = C0RG.A0N;
                        Bitmap bitmapA00 = AbstractC41987JtI.A00(c39562Ir33.A01, jzv.A00);
                        if (bitmapA00 == null) {
                            bitmapA00 = null;
                        } else if (bitmapA00.getWidth() > 1080 && bitmapA00.getHeight() > 1080) {
                            Bitmap bitmapA01 = AbstractC41987JtI.A01(bitmapA00, 1080);
                            bitmapA00.recycle();
                            bitmapA00 = bitmapA01;
                        }
                        arrayListA1S.add(new C41749Jmu(bitmapA00, num3, null));
                    }
                    c09hA1O2.addAll(arrayListA1S);
                    C09H c09hA1P = AbstractC16950jO.A1P(c09hA1O2);
                    ArrayList arrayListA1S2 = AnonymousClass177.A1S(c09hA1P);
                    Iterator<E> it5 = c09hA1P.iterator();
                    while (it5.hasNext()) {
                        arrayListA1S2.add(AbstractC22356AkH.A11(new C43331KdY(c39562Ir33, it5.next(), null, 48), c4d0));
                    }
                    this.A01 = c4d0;
                    this.A00 = 1;
                    objA07 = AbstractC126935yV.A00(arrayListA1S2, this);
                    break;
                } else {
                    if (i44 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    c4d0 = (C4D0) this.A01;
                    C0AX.A01(objA07);
                }
                List list3 = (List) objA07;
                Iterator it6 = list3.iterator();
                while (true) {
                    if (it6.hasNext()) {
                        next = it6.next();
                        if (((C41749Jmu) next).A01 == C0RG.A0C) {
                        }
                    } else {
                        next = null;
                    }
                }
                C41749Jmu c41749Jmu5 = (C41749Jmu) next;
                if (c41749Jmu5 != null) {
                    C39562Ir3 c39562Ir34 = (C39562Ir3) this.A02;
                    C41907JrW c41907JrW3 = c39562Ir34.A06;
                    c39562Ir34.A06 = C41902JrN.A01(c41907JrW3, c41749Jmu5, c41907JrW3.A00.A01);
                }
                C39562Ir3 c39562Ir35 = (C39562Ir3) this.A02;
                C41907JrW c41907JrW4 = c39562Ir35.A06;
                C41902JrN c41902JrN = c41907JrW4.A00;
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                for (Object obj6 : list3) {
                    if (((C41749Jmu) obj6).A01 == C0RG.A0N) {
                        arrayListA0t.add(obj6);
                    }
                }
                c39562Ir35.A06 = C41902JrN.A01(c41907JrW4, c41902JrN.A00, arrayListA0t);
                C43335Kdc.A04(c39562Ir35, c4d0, 36);
                return C0Es.A00;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43331KdY(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f2521$t = i;
        this.A02 = obj;
        this.A01 = obj2;
    }
}
