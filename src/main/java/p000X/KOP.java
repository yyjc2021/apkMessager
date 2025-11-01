package p000X;

import android.content.Context;
import android.view.View;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class KOP implements InterfaceC44640Kzz {
    public C141626jv A00;
    public InterfaceC44640Kzz A01;

    @Override // p000X.InterfaceC44640Kzz
    public void APJ(List list, Function1 function1, int i, boolean z) {
        C24750yX.A0G(list, 0);
        C141626jv c141626jv = this.A00;
        c141626jv.A04(EnumC40018Iyh.A07, "download_media");
        c141626jv.A06("index", String.valueOf(i));
        c141626jv.A06("count", String.valueOf(list.size()));
        c141626jv.A03();
        this.A01.APJ(list, function1, i, z);
    }

    @Override // p000X.InterfaceC44640Kzz
    public JHO BG7() {
        return this.A01.BG7();
    }

    @Override // p000X.InterfaceC44640Kzz
    public void C2L() {
        this.A01.C2L();
    }

    @Override // p000X.InterfaceC44640Kzz
    public void C9O(View view, AnonymousClass473 anonymousClass473, AbstractC40254J6r abstractC40254J6r, float f, float f2) {
        C24750yX.A0G(anonymousClass473, 4);
        C141626jv c141626jv = this.A00;
        c141626jv.A04(EnumC40018Iyh.A07, AbstractC93724aA.A00(1222));
        c141626jv.A03();
        this.A01.C9O(view, anonymousClass473, abstractC40254J6r, f, f2);
    }

    @Override // p000X.InterfaceC44640Kzz
    public void CEE(View view, AnonymousClass473 anonymousClass473, List list, int i, boolean z) {
        C18O.A1M(list, 0, anonymousClass473);
        C141626jv c141626jv = this.A00;
        c141626jv.A04(EnumC40018Iyh.A07, "media_grid_item");
        c141626jv.A06("index", String.valueOf(i));
        c141626jv.A06("count", String.valueOf(list.size()));
        c141626jv.A03();
        this.A01.CEE(view, anonymousClass473, list, i, z);
    }

    @Override // p000X.InterfaceC44640Kzz
    public void CFL(boolean z) {
        this.A01.CFL(z);
    }

    @Override // p000X.InterfaceC44640Kzz
    public void COb(Context context, AnonymousClass473 anonymousClass473, String str) {
        AbstractC93754aD.A1K(context, anonymousClass473);
        C141626jv c141626jv = this.A00;
        c141626jv.A04(EnumC40018Iyh.A07, "reels_item");
        c141626jv.A03();
        this.A01.COb(context, anonymousClass473, str);
    }

    @Override // p000X.InterfaceC44640Kzz
    public void CR0() {
        this.A01.CR0();
    }

    @Override // p000X.InterfaceC44640Kzz
    public void CSc() {
        this.A01.CSc();
    }

    @Override // p000X.InterfaceC44640Kzz
    public boolean D90() {
        return this.A01.D90();
    }
}
