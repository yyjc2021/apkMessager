package p000X;

import android.app.Application;
import android.content.Context;
import android.view.View;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.JmL, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41715JmL {
    public final Context A00;
    public final Application A01;
    public final AnonymousClass473 A02;

    public C41715JmL(Application application, Context context, AnonymousClass473 anonymousClass473) {
        C18Q.A0W(application, anonymousClass473, context);
        this.A01 = application;
        this.A02 = anonymousClass473;
        this.A00 = context;
    }

    public static final void A00(View view, C41715JmL c41715JmL, InterfaceC44189KsX interfaceC44189KsX, C41969Jsg c41969Jsg, Function0 function0, Function0 function02, Function0 function03, Function0 function04) {
        String strA0t;
        EnumC39807IvE enumC39807IvE;
        View viewA00;
        View viewA002;
        C24750yX.A0G(interfaceC44189KsX, 0);
        if (interfaceC44189KsX instanceof C42875KOx) {
            if (c41969Jsg != null && (viewA002 = C41969Jsg.A01(c41969Jsg).A00.A00()) != null) {
                view = viewA002;
            }
            strA0t = C18N.A0t(c41715JmL.A00, 2132026686);
            enumC39807IvE = EnumC39807IvE.A04;
        } else {
            if (!(interfaceC44189KsX instanceof C42874KOw)) {
                if (interfaceC44189KsX instanceof C42873KOv) {
                    function0.invoke();
                    return;
                }
                if (interfaceC44189KsX instanceof C42869KOr) {
                    function02.invoke();
                    return;
                } else if (interfaceC44189KsX instanceof C42871KOt) {
                    function03.invoke();
                    return;
                } else {
                    if (interfaceC44189KsX instanceof C42872KOu) {
                        function04.invoke();
                        return;
                    }
                    return;
                }
            }
            if (c41969Jsg != null && (viewA00 = C41969Jsg.A01(c41969Jsg).A00.A00()) != null) {
                view = viewA00;
            }
            strA0t = C18N.A0t(c41715JmL.A00, 2132026603);
            enumC39807IvE = EnumC39807IvE.A03;
        }
        if (view != null) {
            new C40846JUy().A00(null, view, new HKA(enumC39807IvE, null, null, strA0t, 5));
        }
    }

    public final C37463HrA A01(ViewModelStoreOwner viewModelStoreOwner, JTZ jtz, boolean z) {
        C24750yX.A0G(jtz, 1);
        Application application = this.A01;
        AnonymousClass473 anonymousClass473 = this.A02;
        J1B j1b = jtz.A00;
        MetaAILoggingParams metaAILoggingParams = jtz.A01;
        Integer num = jtz.A02;
        C42313K2s c42313K2s = new C42313K2s();
        c42313K2s.A05 = z;
        c42313K2s.A00 = application;
        c42313K2s.A01 = anonymousClass473;
        c42313K2s.A03 = metaAILoggingParams;
        c42313K2s.A02 = j1b;
        c42313K2s.A04 = num;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return (C37463HrA) new ViewModelProvider(viewModelStoreOwner, c42313K2s).get(C37463HrA.class);
    }

    public final void A02() {
        InterfaceC22272Ais.A00.A00(AbstractC22353AkE.A08(this.A01), this.A02, C0RG.A01, C0RG.A0j, "https://www.facebook.com/privacy/guide/generative-ai/");
    }
}
