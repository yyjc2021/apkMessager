package p000X;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.browser.lite.ipc.BrowserLiteJSBridgeCall;
import com.facebook.businessextension.jscalls.RequestAutofillJSBridgeCall;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* renamed from: X.O4t */
/* loaded from: classes9.dex */
public final class C49934O4t implements C4LW {

    /* renamed from: $t */
    public final int f3002$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final String A04;

    public C49934O4t(Object obj, Object obj2, Object obj3, Object obj4, String str, int i) {
        this.f3002$t = i;
        this.A03 = obj3;
        this.A00 = obj;
        this.A02 = obj4;
        this.A01 = obj2;
        this.A04 = str;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        if (this.f3002$t == 0) {
            C18N.A0I(((LVR) this.A00).A06).softReport("RequestAutofillJSBridgeCallHandler", th);
        } else {
            C24750yX.A0G(th, 0);
            ((ECD) this.A02).AH8(th);
        }
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        Object objA0u;
        Lj2 lj2;
        C45721Lj1 c45721Lj1;
        C45720Lj0 c45720Lj0;
        if (this.f3002$t == 0) {
            List list = (List) obj;
            if (list == null || list.isEmpty()) {
                new C50302OKx(EnumC46647MJd.A06, (LinkedHashSet) this.A03);
                return;
            }
            LVR lvr = (LVR) this.A00;
            BrowserLiteJSBridgeCall browserLiteJSBridgeCall = (BrowserLiteJSBridgeCall) this.A01;
            RequestAutofillJSBridgeCall requestAutofillJSBridgeCall = lvr.A03;
            if (requestAutofillJSBridgeCall == null || requestAutofillJSBridgeCall.AdQ() == null || browserLiteJSBridgeCall.AdQ() == null || !browserLiteJSBridgeCall.AdQ().equals(lvr.A03.AdQ())) {
                C18N.A0I(lvr.A06).DBI("RequestAutofillJSBridgeCallHandler", "Autofill callback ID does not match");
                return;
            }
            new C50302OKx(EnumC46647MJd.A05, C48425N4n.A00(list));
            Context context = browserLiteJSBridgeCall.A00;
            ArrayList<? extends Parcelable> arrayListA0v = AnonymousClass001.A0v(list);
            String str = this.A04;
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putParcelableArrayList("EXTRA_AUTOFILL_DATA", arrayListA0v);
            bundleA0G.putString("EXTRA_AUTOFILL_CALLBACK_ID", str);
            N4N.A00(context, bundleA0G, "ACTION_SHOW_AUTOFILL_BAR", false);
            return;
        }
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
        Nya nya = (Nya) this.A03;
        FbUserSession fbUserSession = (FbUserSession) this.A00;
        ECD ecd = (ECD) this.A02;
        BTO bto = (BTO) this.A01;
        String str2 = this.A04;
        try {
            ImmutableList.Builder builder = ImmutableList.builder();
            if (abstractC1519679d != null && (lj2 = (Lj2) abstractC1519679d.A03) != null && (c45721Lj1 = (C45721Lj1) lj2.A0O(C45721Lj1.class, 86088926)) != null && (c45720Lj0 = (C45720Lj0) c45721Lj1.A0L(1602484120, C45720Lj0.class, 823742360)) != null) {
                ImmutableList immutableListA0b = c45720Lj0.A0b(-1835160430, C45719Liz.class);
                C24750yX.A0C(immutableListA0b);
                Iterator<E> it = immutableListA0b.iterator();
                while (it.hasNext()) {
                    QuickPromotionDefinition quickPromotionDefinitionA03 = QuickPromotionDefinition.Companion.A03((InterfaceC165287ng) AbstractC165607oQ.A0H((C45719Liz) it.next(), C154137Ia.class, 668888591, -37765545));
                    if (quickPromotionDefinitionA03 != null) {
                        builder.add((Object) new C119195jf(quickPromotionDefinitionA03));
                    }
                }
            }
            ImmutableList immutableListBuild = builder.build();
            N1k n1kA00 = ((C118995iy) C273418w.A0D(nya.A00)).A00(fbUserSession);
            if (n1kA00 != null) {
                long j = Long.parseLong(bto.A02);
                C24750yX.A0F(immutableListBuild);
                ArrayList arrayListA1R = AnonymousClass177.A1R(immutableListBuild);
                Iterator<E> it2 = immutableListBuild.iterator();
                while (it2.hasNext()) {
                    C18N.A1R(arrayListA1R, Long.parseLong(((C119195jf) it2.next()).A00._promotionId));
                }
                n1kA00.A01("FETCH_COMPLETE", str2, C18O.A0x(Property.SYMBOL_Z_ORDER_SOURCE, "push_fetcher"), AbstractC12100Xa.A0x(arrayListA1R), j);
            }
            C24750yX.A0F(immutableListBuild);
            objA0u = Boolean.valueOf(((C2C4) ecd).A0U(new C27187CqI(immutableListBuild, null)));
        } catch (Throwable th) {
            objA0u = AbstractC22352AkD.A0u(th);
        }
        Throwable thA00 = C0AW.A00(objA0u);
        if (thA00 != null) {
            ecd.AH8(thA00);
        }
    }
}
