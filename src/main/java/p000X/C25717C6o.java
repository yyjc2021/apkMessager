package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.litho.LithoView;

/* renamed from: X.C6o, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25717C6o extends AbstractC25831CFz implements C4AH {
    public static final String __redex_internal_original_name = "MemuUploadedPhotosFragment";
    public InterfaceC875145m A00;
    public final C273418w A01 = AbstractC22354AkF.A0C();
    public final C0K4 A02;
    public final C0K4 A03;
    public final C0K4 A04;

    public C25717C6o() {
        Integer num = C0RG.A0C;
        this.A02 = C22782ArZ.A00(num, this, 44);
        this.A03 = C22782ArZ.A00(num, this, 45);
        C08O c08oA1G = AbstractC93734aB.A1G(C23098Ax4.class);
        this.A04 = AbstractC22352AkD.A0C(C22782ArZ.A01(this, 46), C22782ArZ.A01(this, 47), C29676DwV.A00(this, null, 37), c08oA1G);
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1789010881);
        C24750yX.A0G(layoutInflater, 0);
        super.onCreateView(layoutInflater, viewGroup, bundle);
        LithoView lithoViewA08 = AbstractC25831CFz.A08(layoutInflater, viewGroup, this);
        AnonymousClass209 anonymousClass209A0a = AbstractC22354AkF.A0a(lithoViewA08);
        anonymousClass209A0a.A08 = AnonymousClass050.A00(null, AnonymousClass050.defaultInstance, null, null, null, null, null, null, null, null, null, -33, StringTreeSet.OFFSET_BASE_ENCODING, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false);
        AbstractC22354AkF.A1L(anonymousClass209A0a, lithoViewA08);
        C0DX.A08(336477070, iA02);
        return lithoViewA08;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A00 = AbstractC44921yC.A00(view);
        C22436Ala.A03(this, AbstractC22355AkG.A0E(this), 30);
    }
}
