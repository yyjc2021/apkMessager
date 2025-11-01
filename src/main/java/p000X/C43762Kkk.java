package p000X;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RectShape;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.errorreporting.field.ReportFieldString;
import com.mapbox.mapboxsdk.C0424R;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Kkk */
/* loaded from: classes8.dex */
public final class C43762Kkk extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f2578$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43762Kkk(Object obj, int i) {
        super(0);
        this.f2578$t = i;
        this.A00 = obj;
    }

    public static C0K4 A00(Integer num, Object obj, int i) {
        return AnonymousClass016.A00(num, new C43762Kkk(new C43762Kkk(obj, i), 19));
    }

    public static C43762Kkk A01(Object obj, int i) {
        return new C43762Kkk(obj, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x000d A[PHI: r0
      0x000d: PHI (r0v162 kotlin.jvm.functions.Function0) = 
      (r0v122 kotlin.jvm.functions.Function0)
      (r0v135 kotlin.jvm.functions.Function0)
      (r0v139 kotlin.jvm.functions.Function0)
      (r0v148 kotlin.jvm.functions.Function0)
      (r0v151 kotlin.jvm.functions.Function0)
      (r0v165 kotlin.jvm.functions.Function0)
     binds: [B:148:0x00cf, B:135:0x0074, B:133:0x0067, B:130:0x0052, B:137:0x0081, B:121:0x0007] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() {
        Object value;
        Function0 function0;
        C06E c06e;
        switch (this.f2578$t) {
            case 0:
                ((AbstractC39424Ioo) ((InterfaceC44804L6j) this.A00)).A0I(null);
                return C0Es.A00;
            case 1:
                InterfaceC44804L6j interfaceC44804L6j = (InterfaceC44804L6j) this.A00;
                interfaceC44804L6j.BvN();
                interfaceC44804L6j.Aoc().A08(interfaceC44804L6j.B0K(), interfaceC44804L6j.B0L(), null);
                return C0Es.A00;
            case 2:
                InterfaceC44804L6j interfaceC44804L6j2 = (InterfaceC44804L6j) this.A00;
                interfaceC44804L6j2.BvJ();
                interfaceC44804L6j2.Aoc().A03();
                return C0Es.A00;
            case 3:
                throw AbstractC36436HSr.A0o();
            case 4:
                throw AnonymousClass001.A0R("viewObserver");
            case 5:
                throw AbstractC36436HSr.A0o();
            case 6:
                throw AnonymousClass001.A0R("getContainerParams");
            case 7:
                throw AnonymousClass001.A0R("closeBottomSheet");
            case 8:
                throw AnonymousClass001.A0R("popScreen");
            case 9:
                return ((AbstractC37438Hqe) ((AbstractC37436Hqc) this.A00).A02.getValue()).A08();
            case 10:
                return ((AbstractC39424Ioo) ((AbstractC37436Hqc) this.A00).A02.getValue()).A0E();
            case 11:
                return ((AbstractC39424Ioo) ((AbstractC37436Hqc) this.A00).A02.getValue()).A02.getValue();
            case 12:
                value = ((Fragment) this.A00).mParentFragment;
                if (!(value instanceof AbstractC39424Ioo) || value == null) {
                    throw AnonymousClass001.A0P("Parent fragment must be MetaAiBaseLauncherFragment");
                }
                return value;
            case 13:
                return ((AbstractC37436Hqc) this.A00).A00();
            case 14:
                value = ((AbstractC37438Hqe) ((AbstractC37436Hqc) this.A00).A02.getValue()).A09.getValue();
                if (value == null) {
                    throw AnonymousClass001.A0P("Session can't be null");
                }
                return value;
            case 15:
                return AbstractC07270Ab.A00(((AbstractC39424Ioo) this.A00).A02.getValue());
            case 16:
                function0 = (Function0) this.A00;
                if (function0 != null) {
                    function0.invoke();
                }
                return C0Es.A00;
            case 17:
                AbstractC39424Ioo abstractC39424Ioo = (AbstractC39424Ioo) this.A00;
                String strA0t = C18N.A0t(abstractC39424Ioo.requireContext(), 2132026582);
                C17700kr c17700kr = C17700kr.A00;
                EnumC39955Ixc enumC39955IxcA0E = abstractC39424Ioo.A0E();
                boolean z = !(abstractC39424Ioo instanceof C39642IsW);
                Context context = abstractC39424Ioo.getContext();
                EnumC40033Iyx enumC40033Iyx = null;
                if (context != null && new KPS(context).AUs(EnumC40025Iyp.A05)) {
                    enumC40033Iyx = EnumC40033Iyx.A0C;
                }
                return new C42023Ju0(null, null, enumC39955IxcA0E, null, null, enumC40033Iyx, null, null, strA0t, null, c17700kr, 16755582, false, false, z, false, false);
            case 18:
                AbstractC39424Ioo abstractC39424Ioo2 = (AbstractC39424Ioo) this.A00;
                C0WF c0wf = (C0WF) abstractC39424Ioo2.A01.getValue();
                KP1 kp1 = new KP1(abstractC39424Ioo2);
                C24750yX.A0G(c0wf, 1);
                ILA ila = new ILA();
                ila.A01 = c0wf;
                ila.A00 = kp1;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return ila;
            case 19:
                Thread threadA15 = AbstractC36437HSs.A15();
                Thread threadCurrentThread = Thread.currentThread();
                if (C24750yX.areEqual(threadA15, threadCurrentThread)) {
                    return AbstractC22353AkE.A0t(this.A00);
                }
                throw AbstractC36439HSu.A0m(threadCurrentThread);
            case 20:
                ((InterfaceC44248KtU) this.A00).cancel();
                return C0Es.A00;
            case 21:
                AbstractC41978Jt9 abstractC41978Jt9 = (AbstractC41978Jt9) this.A00;
                Context context2 = abstractC41978Jt9.A00;
                AnonymousClass473 anonymousClass473 = abstractC41978Jt9.A01;
                C0WC c0wc = abstractC41978Jt9.A02;
                C43345Kdp c43345KdpA1L = AbstractC36435HSq.A1L(abstractC41978Jt9, 53);
                C43344Kdo c43344KdoA1M = AbstractC36435HSq.A1M(abstractC41978Jt9, 31);
                C43345Kdp c43345KdpA1L2 = AbstractC36435HSq.A1L(abstractC41978Jt9, 54);
                C24750yX.A0G(c0wc, 3);
                C41969Jsg c41969Jsg = new C41969Jsg();
                c41969Jsg.A00 = context2;
                c41969Jsg.A02 = anonymousClass473;
                c41969Jsg.A08 = c0wc;
                c41969Jsg.A06 = c43345KdpA1L;
                c41969Jsg.A05 = c43344KdoA1M;
                c41969Jsg.A07 = c43345KdpA1L2;
                C43662Kj6 c43662Kj6 = C43662Kj6.A00;
                C24750yX.A0G(c43662Kj6, 0);
                c41969Jsg.A01 = new C20S(c43662Kj6);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c41969Jsg;
            case 22:
                function0 = ((IMS) this.A00).A03;
                function0.invoke();
                return C0Es.A00;
            case 23:
                function0 = ((IR8) this.A00).A01;
                if (function0 != null) {
                }
                return C0Es.A00;
            case 24:
                function0 = ((IR8) this.A00).A02;
                if (function0 != null) {
                }
                return C0Es.A00;
            case 25:
                return AbstractC42038JuL.A07((C479229a) this.A00, EnumC40033Iyx.A31);
            case 26:
                function0 = null;
                function0.invoke();
                return C0Es.A00;
            case 27:
                C29Y c29y = C29X.A02;
                C24750yX.A0G(C0RG.A00, 1);
                C24750yX.A0G(C0RG.A01, 1);
                return AbstractC22352AkD.A0P();
            case 28:
                return ((C38525IOs) this.A00).A00;
            case 29:
                ((IR5) this.A00).A03.invoke(null);
                return C0Es.A00;
            case 30:
                return Float.valueOf(AbstractC165637oT.A05((C479229a) this.A00, 24.0d));
            case 31:
                return Float.valueOf(AbstractC165637oT.A05((C479229a) this.A00, 26.0d));
            case 32:
                function0 = ((IPE) this.A00).A00;
                function0.invoke();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                function0 = ((IPE) this.A00).A01;
                if (function0 != null) {
                }
                return C0Es.A00;
            case 34:
                return AbstractC42038JuL.A07((C479229a) this.A00, EnumC40033Iyx.A3J);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                IM0 im0 = (IM0) this.A00;
                C0WF c0wf2 = im0.A02;
                Function1 function1 = im0.A01;
                KP3 kp3 = im0.A00;
                C18Q.A0W(c0wf2, function1, kp3);
                C38454ILz c38454ILz = new C38454ILz();
                c38454ILz.A02 = c0wf2;
                c38454ILz.A01 = function1;
                c38454ILz.A00 = kp3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c38454ILz;
            case 36:
                KP3 kp32 = (KP3) this.A00;
                c06e = kp32.A03;
                if (!c06e.isEmpty()) {
                    String str = ((C40323J9s) c06e.A0R()).A01;
                    if (str != null) {
                        kp32.A03(new C43376KeO(null, kp32, str, 25));
                    } else {
                        KP3.A00(kp32);
                        kp32.A00.A04(null);
                        c06e.clear();
                    }
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                KP3 kp33 = (KP3) this.A00;
                KP3.A00(kp33);
                kp33.A00.A04(null);
                c06e = kp33.A03;
                c06e.clear();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                ShapeDrawable shapeDrawable = new ShapeDrawable(new RectShape());
                shapeDrawable.getPaint().setColor(AbstractC42038JuL.A03((C479229a) this.A00, EnumC40033Iyx.A31, null));
                return shapeDrawable;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                IRJ irj = (IRJ) this.A00;
                long j = IRJ.A0B;
                return irj.A02;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                ((C38546IPn) this.A00).A04.invoke();
                return null;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return AbstractC42038JuL.A07((C479229a) this.A00, EnumC40033Iyx.A0H);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return C41744Jmp.A00(AbstractC10760Rg.A0V("meta_ai_suggestion_response_", ((C38504INx) this.A00).A00));
            case 44:
            case 46:
            default:
                function0 = ((IRQ) this.A00).A07;
                function0.invoke();
                return C0Es.A00;
            case 45:
                IRQ irq = (IRQ) this.A00;
                if (!irq.A0F) {
                    return null;
                }
                irq.A0D.invoke(irq.A04, String.valueOf(irq.A05));
                return null;
            case 47:
                ((View) this.A00).setKeepScreenOn(false);
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                int[] iArr = AbstractC37238Hl8.A0d;
                return new C39461IpQ(AbstractC22353AkE.A0A(this.A00));
            case 49:
                function0 = (Function0) this.A00;
                function0.invoke();
                return C0Es.A00;
        }
    }
}
