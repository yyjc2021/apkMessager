package com.facebook.payments.p2m.messenger.plugins.payment.ctahandler.informationalmessagebottomsheet;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.proxygen.TraceFieldType;
import com.google.common.base.Enums;
import com.google.common.base.Optional;
import java.util.Locale;
import java.util.Map;
import p000X.AbstractC104534v3;
import p000X.AbstractC165597oP;
import p000X.AbstractC22363AkO;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44921yC;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass039;
import p000X.C0X0;
import p000X.C18N;
import p000X.C18O;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C31742Erh;
import p000X.C44827L7j;
import p000X.C45092LOj;
import p000X.C62112rg;
import p000X.ECE;
import p000X.EnumC198469Zc;
import p000X.EnumC198499Zg;
import p000X.EnumC56835SXy;
import p000X.InterfaceC875145m;
import p000X.MK6;
import p000X.N3I;

/* loaded from: classes9.dex */
public final class P2mInformationalMessageBottomSheetXmaHandler {
    public Context A00;
    public FbUserSession A01;
    public C44827L7j A02;
    public C273418w A03;

    public static final void A00(View view, FbUserSession fbUserSession, C31742Erh c31742Erh, P2mInformationalMessageBottomSheetXmaHandler p2mInformationalMessageBottomSheetXmaHandler) {
        Context context = view.getContext();
        FragmentActivity fragmentActivity = (FragmentActivity) AnonymousClass039.A00(context, FragmentActivity.class);
        InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(view);
        N3I n3i = new N3I(ECE.A00(58));
        String str = c31742Erh.A01;
        n3i.A02(TraceFieldType.ContentType, str);
        n3i.A04 = true;
        Map map = c31742Erh.A03;
        if (map != null) {
            n3i.A06.put("extra_data", map);
        }
        String str2 = c31742Erh.A02;
        if (str2 != null) {
            n3i.A02("target_id", str2);
        }
        float f = c31742Erh.A00;
        if (f <= 0.0f) {
            f = 0.4f;
        } else if (f > 1.0f) {
            f = 1.0f;
        }
        Object objA0D = C273418w.A0D(p2mInformationalMessageBottomSheetXmaHandler.A03);
        EnumC198499Zg enumC198499Zg = EnumC198499Zg.A02;
        String strA00 = AbstractC165597oP.A00(773);
        AbstractC93754aD.A1K(fbUserSession, str);
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "user_click_p2mxma_atomic");
        Locale locale = Locale.ROOT;
        Optional ifPresent = Enums.getIfPresent(MK6.class, AbstractC44810L6p.A0u(locale, str));
        Optional ifPresent2 = Enums.getIfPresent(EnumC198469Zc.class, AbstractC44810L6p.A0u(locale, strA00));
        C45092LOj c45092LOj = new C45092LOj();
        AbstractC44810L6p.A1B(c45092LOj, objA0D.toString());
        c45092LOj.A07("target_name", enumC198499Zg.toString());
        c45092LOj.A07("target_url", "");
        if (ifPresent.isPresent()) {
            c45092LOj.A01((MK6) ifPresent.get(), "bottom_sheet_content_type");
        }
        if (ifPresent2.isPresent()) {
            c45092LOj.A08("cta_types", C24750yX.A07(ifPresent2.get()));
        }
        if (c62112rgA0A.isSampled()) {
            AbstractC93734aB.A1L(c62112rgA0A, AbstractC104534v3.A01());
            AbstractC22363AkO.A15(EnumC56835SXy.A0L, c45092LOj, c62112rgA0A);
            c62112rgA0A.Beo();
        }
        if (f == 1.0f) {
            C44827L7j c44827L7j = p2mInformationalMessageBottomSheetXmaHandler.A02;
            C24750yX.A0C(context);
            c44827L7j.A0B(context, n3i.A00());
        } else {
            if (fragmentActivity != null) {
                C44827L7j c44827L7j2 = p2mInformationalMessageBottomSheetXmaHandler.A02;
                C24750yX.A0C(context);
                C0X0 c0x0BH4 = fragmentActivity.BH4();
                C24750yX.A0C(c0x0BH4);
                C44827L7j.A02(context, c0x0BH4, null, c44827L7j2, n3i.A00(), (int) (f * 100.0f), 48);
                return;
            }
            if (C18N.A1X(C1CO.A08(), 36313059436075564L)) {
                C44827L7j c44827L7j3 = p2mInformationalMessageBottomSheetXmaHandler.A02;
                C24750yX.A0C(context);
                C44827L7j.A07(context, null, c44827L7j3, n3i.A00(), interfaceC875145mA00, (int) (f * 100.0f), 48);
            }
        }
    }
}
