package p000X;

import android.app.Activity;
import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.montage.model.art.BaseItem;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import dalvik.annotation.optimization.NeverInline;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

/* renamed from: X.8HY */
/* loaded from: classes5.dex */
public final class C8HY {
    public final FbUserSession A00;
    public final C9a7 A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final Set A09;

    public C8HY(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A02 = AbstractC29061Hl.A02(fbUserSession, 66451);
        this.A07 = C273318u.A00(67102);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A06 = C273318u.A01(contextA00, 66879);
        Context contextA002 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA002);
        this.A03 = C273318u.A01(contextA002, 66844);
        this.A04 = C273518x.A00(65663);
        this.A05 = C273318u.A00(114839);
        this.A08 = C273318u.A00(67257);
        this.A09 = new CopyOnWriteArraySet();
        this.A01 = new C8HZ(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean A00(Context context, A26 a26, final Function0 function0, final Function0 function02) {
        InterfaceC22095Afd interfaceC22095Afd;
        EffectItem effectItem;
        C24750yX.A0G(context, 1);
        if (!(context instanceof InterfaceC22095Afd) || (interfaceC22095Afd = (InterfaceC22095Afd) context) == null || (effectItem = a26.A00) == null || !effectItem.A10 || !interfaceC22095Afd.D8i()) {
            return false;
        }
        interfaceC22095Afd.DA2(EnumC39896Iwf.A04, new Runnable() { // from class: X.APL
            public static final String __redex_internal_original_name = "EffectApplicationDelegate$sam$java_lang_Runnable$0";

            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                function0.invoke();
            }
        }, new Runnable() { // from class: X.APL
            public static final String __redex_internal_original_name = "EffectApplicationDelegate$sam$java_lang_Runnable$0";

            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                function02.invoke();
            }
        });
        return true;
    }

    public final void A01(Context context, A26 a26) {
        C24750yX.A0G(context, 1);
        if (A00(context, a26, new HTR(14, a26, this), AXQ.A00)) {
            return;
        }
        EffectItem effectItem = a26.A00;
        if (effectItem != null && effectItem.A06() && (A04(a26) || A05(new HTR(15, a26, this)))) {
            return;
        }
        A02(a26);
    }

    public final void A02(A26 a26) {
        C24750yX.A0G(a26, 0);
        EffectItem effectItem = a26.A00;
        if ((effectItem != null ? ((BaseItem) effectItem).A04 : null) != C8I3.AVATAR_EFFECT) {
            if ((effectItem != null ? ((BaseItem) effectItem).A04 : null) != C8I3.AVATAR_SDK_PRESETS) {
                InterfaceC22260Aig interfaceC22260AigA00 = C8QT.A00(this.A02);
                if (interfaceC22260AigA00 != null) {
                    interfaceC22260AigA00.Cyc(a26);
                    return;
                }
                return;
            }
        }
        ((C8I7) AbstractC29061Hl.A06(this.A00, 66475)).A09(effectItem, null, true);
    }

    @NeverInline
    public final void A03(JSONObject jSONObject) {
        InterfaceC22260Aig interfaceC22260AigA00 = C8QT.A00(this.A02);
        if (interfaceC22260AigA00 != null) {
            interfaceC22260AigA00.CvQ(jSONObject);
        }
    }

    public final boolean A04(A26 a26) {
        Activity activityA0B;
        C0M4 c0m4 = this.A07.A00;
        if (C18N.A1V(C1DO.A0A, C177198Rk.A01(c0m4), 36315236978468432L) || ((C177198Rk) c0m4.get()).A02(this.A00, a26.A03) || (activityA0B = AbstractC165637oT.A0B()) == null) {
            return false;
        }
        C200139dG c200139dG = (C200139dG) C273418w.A0D(this.A03);
        C273418w.A0G(c200139dG.A01);
        MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(c200139dG.A02);
        C24750yX.A0I(activityA0B, migColorSchemeA0o);
        C23061AwO c23061AwO = new C23061AwO(activityA0B, migColorSchemeA0o);
        c23061AwO.A0M(2132021978);
        c23061AwO.A05(2132021976);
        c23061AwO.A0C(null, 2132021977);
        c23061AwO.A03();
        return true;
    }

    public final boolean A05(Function0 function0) {
        Activity activityA0B;
        if (C273418w.A0B(this.A04).Ac7(AbstractC103204s7.A0E, false) || (activityA0B = AbstractC165637oT.A0B()) == null) {
            return false;
        }
        C200649fQ c200649fQ = (C200649fQ) C273418w.A0D(this.A06);
        FbUserSession fbUserSession = this.A00;
        ARS ars = new ARS(this, function0);
        DialogInterfaceC37358Hog dialogInterfaceC37358HogA0L = c200649fQ.A00;
        if (dialogInterfaceC37358HogA0L == null) {
            C273418w.A0G(c200649fQ.A04);
            MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(c200649fQ.A05);
            C24750yX.A0I(activityA0B, migColorSchemeA0o);
            C23061AwO c23061AwO = new C23061AwO(activityA0B, migColorSchemeA0o);
            c23061AwO.A0M(2132028793);
            c23061AwO.A05(2132028792);
            c23061AwO.A0D(new A6d(c200649fQ, ars, 0), 2132028791);
            c23061AwO.A0B(A6o.A00, 2132028790);
            c23061AwO.A0H(new DialogInterfaceOnDismissListenerC21091A6z(fbUserSession, c200649fQ, 1));
            dialogInterfaceC37358HogA0L = c23061AwO.A0L();
            c200649fQ.A00 = dialogInterfaceC37358HogA0L;
        }
        if (dialogInterfaceC37358HogA0L != null) {
            dialogInterfaceC37358HogA0L.show();
        }
        ((C40601pw) AbstractC165617oR.A0m(c200649fQ.A02, fbUserSession, 68132)).A02(c200649fQ.A07);
        ((C40561pr) AbstractC165617oR.A0m(c200649fQ.A02, fbUserSession, 68177)).A03(c200649fQ.A06, C18170lm.A00);
        return true;
    }
}
