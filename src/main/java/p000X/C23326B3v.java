package p000X;

import android.content.Context;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import java.io.Serializable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.B3v, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23326B3v extends C62082rd {
    public static final String __redex_internal_original_name = "UgcAiBotPickerImmersiveThreadFirstBloksFragment";
    public InterfaceC875145m A00;
    public final C0K4 A02 = C22424AlO.A00(C0RG.A0C, this, 37);
    public final C273418w A01 = C273318u.A00(82349);

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-274066799);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e07d7, viewGroup, false);
        C0DX.A08(607043068, iA02);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() throws IllegalStateException {
        int iA02 = C0DX.A02(1500456687);
        MediaPlayer mediaPlayer = AbstractC26633Cgy.A00.A00;
        if (mediaPlayer != null) {
            mediaPlayer.stop();
        }
        AbstractC22359AkK.A1C(this);
        super.onDestroy();
        C0DX.A08(1415080679, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(-689474972);
        super.onResume();
        C0DX.A08(-484538469, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Long lValueOf;
        C2ON c2on;
        C24750yX.A0G(view, 0);
        Context contextRequireContext = requireContext();
        C41681s6 c41681s6A0I = AbstractC22357AkI.A0I(this);
        view.setSystemUiVisibility(view.getSystemUiVisibility() | 4);
        this.A00 = AbstractC44921yC.A00(view);
        MigColorScheme migColorSchemeA0h = AbstractC22354AkF.A0h(contextRequireContext, 66204);
        LithoView lithoViewA0J = AbstractC22357AkI.A0J(this, R.id._name_removed__res_0x7f0b0c9f);
        C93934aX c93934aXA05 = C93914aV.A05(c41681s6A0I);
        c93934aXA05.A2a(false);
        c93934aXA05.A2b(false);
        c93934aXA05.A2T(migColorSchemeA0h);
        c93934aXA05.A2P();
        C28261DSh.A03(c93934aXA05, this, 2);
        c93934aXA05.A2Z(false);
        AbstractC22355AkG.A1M(lithoViewA0J, c93934aXA05);
        HXU.A00(contextRequireContext);
        Bundle bundle2 = this.mArguments;
        Serializable serializable = bundle2 != null ? bundle2.getSerializable("UgcAiBotPickerImmersiveThreadFirstBloksFragment.entry_point") : null;
        if (!(serializable instanceof C2ON) || (c2on = (C2ON) serializable) == null || (lValueOf = Long.valueOf(c2on.mValue)) == null) {
            lValueOf = Long.valueOf(C2ON.A0x.mValue);
        }
        Map mapA0y = AbstractC93754aD.A0y("msg_ai_agent_entry_point", lValueOf, C18N.A17("ig_ai_home_entry_point", null));
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        if (AbstractC165637oT.A09(linkedHashMapA10, mapA0y) < 0) {
            throw AbstractC165607oQ.A0z();
        }
        LinkedHashMap linkedHashMapA102 = C18N.A10();
        Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            AbstractC165637oT.A1R(entryA13.getKey(), linkedHashMapA102, entryA13, DHH.A00);
        }
        Map mapA0A = C05A.A0A(linkedHashMapA10);
        C48951Ndv c48951Ndv = new C48951Ndv(new LFO(new BTE((BT6) null, (String) null, (String) null, (List) null, true), migColorSchemeA0h, null, null, null, false), AbstractC48479N6w.A00(contextRequireContext, null), null, null, C05A.A05(C05A.A05(mapA0A, new C48944Ndo(true, "com.bloks.www.gen_ai.ai_studio.BloksGenAIStudioImmersiveThreadFirstScreenQuery", null, mapA0A, linkedHashMapA102, 719983200, 30L, true).AVi()), C18O.A0x(AbstractC44809L6o.A00(38), 16700)), null);
        Bundle bundleA0G = C18N.A0G();
        c48951Ndv.A01(bundleA0G, false);
        LFR lfr = new LFR();
        lfr.setArguments(bundleA0G);
        D9J d9j = (D9J) C273418w.A0D(this.A01);
        this.A02.getValue();
        Bundle bundle3 = this.mArguments;
        d9j.A0A(AbstractC22356AkH.A0H(bundle3 != null ? bundle3.getSerializable("UgcAiBotPickerImmersiveThreadFirstBloksFragment.entry_point") : null), true);
        C0A7 c0a7A0L = AbstractC22358AkJ.A0L(this);
        c0a7A0L.A0P(lfr, R.id._name_removed__res_0x7f0b026c);
        c0a7A0L.A08();
    }
}
