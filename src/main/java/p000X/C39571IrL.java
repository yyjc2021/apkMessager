package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LifecycleOwnerKt;
import com.meta.metaai.imagine.edit.data.ImagineEditCanvasRepository;
import com.meta.metaai.imagine.edit.model.ImagineEditCanvasParams;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import dalvik.annotation.optimization.NeverInline;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.IrL */
/* loaded from: classes8.dex */
public final class C39571IrL extends AbstractC39634IsO {
    public static final String __redex_internal_original_name = "EditCanvasLauncherFragment";
    public C39012Iek A00;
    public ImagineGeneratedMedia A01;
    public String A02;
    public Map A03;
    public Function0 A04;
    public Function1 A05;
    public Function1 A06;
    public boolean A07;
    public InterfaceC44565Kyl A08;
    public final C41689Jlq A09;
    public final String A0A = __redex_internal_original_name;
    public final C0K4 A0B;
    public final C0K4 A0C;
    public final C0K4 A0D;
    public final C0K4 A0E;
    public final C0K4 A0F;
    public final C09a A0G;
    public final C0K4 A0H;

    public C39571IrL() {
        C43758Kkg c43758KkgA01 = C43758Kkg.A01(this, 9);
        Integer num = C0RG.A0C;
        this.A0B = C43758Kkg.A00(num, c43758KkgA01, 15);
        this.A0C = C43758Kkg.A00(num, C43610KiG.A00, 16);
        this.A0E = C43758Kkg.A00(num, C43758Kkg.A01(this, 12), 17);
        this.A09 = new C41689Jlq(LifecycleOwnerKt.getLifecycleScope(this));
        this.A03 = C05A.A0E();
        C09a c09aA00 = C09a.A00();
        C24750yX.A0C(c09aA00);
        this.A0G = c09aA00;
        this.A0D = C43758Kkg.A00(num, C43758Kkg.A01(this, 10), 18);
        this.A0H = C43758Kkg.A00(num, C43758Kkg.A01(this, 13), 19);
        this.A0F = C43758Kkg.A00(num, C43758Kkg.A01(this, 14), 20);
    }

    public static final void A02(C39571IrL c39571IrL, String str) {
        Object c0ak;
        ImagineGeneratedMedia imagineGeneratedMedia = c39571IrL.A01;
        if (imagineGeneratedMedia != null) {
            try {
                ImagineEditCanvasRepository imagineEditCanvasRepository = (ImagineEditCanvasRepository) c39571IrL.A0F.getValue();
                String str2 = imagineGeneratedMedia.A08;
                Bitmap bitmapA00 = imagineEditCanvasRepository.A02.A00(str2);
                c0ak = bitmapA00 != null ? AbstractC41987JtI.A04(imagineEditCanvasRepository.A00, bitmapA00, str2) : null;
            } catch (Throwable th) {
                c0ak = new C0AK(th);
            }
            if (c0ak instanceof C0AK) {
                c0ak = null;
            }
            String str3 = (String) c0ak;
            String str4 = AbstractC36439HSu.A0k(c39571IrL.A0E).A06;
            boolean z = c39571IrL.A07;
            String str5 = imagineGeneratedMedia.A08;
            if (str3 == null) {
                str3 = imagineGeneratedMedia.A0F;
            }
            String str6 = imagineGeneratedMedia.A0F;
            C03R c03r = imagineGeneratedMedia.A0J;
            int iA04 = AbstractC22357AkI.A04(c03r);
            int iA042 = AbstractC22356AkH.A04(c03r);
            EnumC39826IvX enumC39826IvX = imagineGeneratedMedia.A00;
            String str7 = imagineGeneratedMedia.A09;
            String str8 = imagineGeneratedMedia.A0C;
            String str9 = imagineGeneratedMedia.A0D;
            String str10 = imagineGeneratedMedia.A0G;
            C40353JAw c40353JAw = new C40353JAw();
            c40353JAw.A04 = str5;
            c40353JAw.A06 = str3;
            c40353JAw.A05 = str6;
            c40353JAw.A01 = iA04;
            c40353JAw.A00 = iA042;
            c40353JAw.A03 = str4;
            c40353JAw.A02 = enumC39826IvX;
            c40353JAw.A07 = str7;
            c40353JAw.A08 = str8;
            c40353JAw.A09 = str9;
            c40353JAw.A0A = str10;
            c40353JAw.A0B = z;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            Function1 function1 = c39571IrL.A06;
            if (function1 == null) {
                C24750yX.A0O("onResult");
                throw C0RU.createAndThrow();
            }
            Map map = c39571IrL.A03;
            String str11 = c39571IrL.A02;
            C24750yX.A0G(map, 2);
            JAH jah = new JAH();
            jah.A00 = c40353JAw;
            jah.A03 = map;
            jah.A01 = str11;
            jah.A02 = str;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            JV2.A01(function1, jah);
        }
    }

    @NeverInline
    public static final void A03(C39571IrL c39571IrL, Function1 function1) {
        View view = c39571IrL.mView;
        if (view != null) {
            new C40846JUy().A00(null, view, function1);
        }
    }

    @Override // p000X.AbstractC37438Hqe, androidx.fragment.app.Fragment
    public void onDestroy() {
        KKK kkkA0D;
        int iA02 = C0DX.A02(1627455145);
        super.onDestroy();
        if (this.A00 != null) {
            Context context = getContext();
            if (context != null) {
                context.unregisterReceiver(this.A00);
            }
            this.A00 = null;
        }
        InterfaceC44565Kyl interfaceC44565Kyl = this.A08;
        if (interfaceC44565Kyl != null && (kkkA0D = A0D()) != null) {
            kkkA0D.Cpk(interfaceC44565Kyl);
        }
        C0DX.A08(-332191014, iA02);
    }

    @Override // p000X.AbstractC39424Ioo, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        KKK kkkA0D = A0D();
        if (kkkA0D != null) {
            kkkA0D.A7y((C42884KPg) this.A0C.getValue());
        }
        AbstractC36439HSu.A16(null, AbstractC22360AkL.A0H(this), C39631IsL.class);
        C43335Kdc.A04(this, LifecycleOwnerKt.getLifecycleScope(this), 11);
        if (this.A00 == null) {
            this.A00 = new C39012Iek(new C43346Kdu(this, 11));
            C23940wd.A04(getContext(), this.A00);
        }
        C41857Jqc c41857Jqc = (C41857Jqc) this.A0D.getValue();
        C41803Jns c41803Jns = c41857Jqc.A03;
        ImagineEditCanvasParams imagineEditCanvasParams = c41857Jqc.A02;
        c41803Jns.A07(EnumC40067Izh.EDIT, TIM.A00(imagineEditCanvasParams.A03), imagineEditCanvasParams.A09);
        KKK kkkA0D2 = A0D();
        if (kkkA0D2 != null) {
            C36944Hfu c36944Hfu = new C36944Hfu(view, 2);
            this.A08 = c36944Hfu;
            kkkA0D2.A7y(c36944Hfu);
        }
    }
}
