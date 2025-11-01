package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.stickers.model.Sticker;
import com.facebook.xapp.messaging.generatedsticker.fragment.GeneratedStickersSearchFragment;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.DbJ */
/* loaded from: classes6.dex */
public final class C28468DbJ implements HOY {

    /* renamed from: $t */
    public final int f1378$t;
    public final int A00;
    public final Object A01;

    @NeverInline
    public C28468DbJ(int i, int i2, Object obj) {
        this.f1378$t = i2;
        this.A01 = obj;
        this.A00 = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x00ea  */
    @Override // p000X.HOY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CEo(Context context, View view, C0X0 c0x0, Sticker sticker, InterfaceC22548AnS interfaceC22548AnS) {
        long jA0w;
        String str;
        switch (this.f1378$t) {
            case 0:
                C24750yX.A0G(sticker, 0);
                C37489Hrk c37489Hrk = (C37489Hrk) this.A01;
                InterfaceC44608KzS interfaceC44608KzS = c37489Hrk.A0B;
                if (interfaceC44608KzS != null) {
                    interfaceC44608KzS.CWn(sticker, c37489Hrk.A0F, false, c37489Hrk.A0I, ((C208809w7) C273418w.A0D(c37489Hrk.A04)).A00(sticker), this.A00);
                    return;
                }
                return;
            case 1:
                C18Q.A0J(0, sticker, view, c0x0, interfaceC22548AnS);
                GeneratedStickersSearchFragment generatedStickersSearchFragment = (GeneratedStickersSearchFragment) this.A01;
                Context contextRequireContext = generatedStickersSearchFragment.requireContext();
                int i = this.A00;
                Integer numValueOf = Integer.valueOf(i);
                String str2 = sticker.A0D;
                GeneratedStickersSearchFragment.A06(contextRequireContext, generatedStickersSearchFragment, AbstractC93734aB.A0y(C18N.A17(numValueOf, str2)));
                D3A d3a = (D3A) C273418w.A0D(generatedStickersSearchFragment.A0I);
                if (generatedStickersSearchFragment.A00 != null) {
                    ThreadKey threadKey = generatedStickersSearchFragment.A03;
                    long j = i;
                    String str3 = generatedStickersSearchFragment.A08;
                    if (str3 == null) {
                        str3 = "";
                    }
                    C27615Cyf c27615Cyf = generatedStickersSearchFragment.A05;
                    if (c27615Cyf != null) {
                        String str4 = c27615Cyf.A07;
                        String strA00 = ((C208809w7) C273418w.A0D(generatedStickersSearchFragment.A0G)).A00(sticker);
                        Boolean boolValueOf = Boolean.valueOf(generatedStickersSearchFragment.A0A);
                        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(d3a.A00), "msg_click_ai_sticker_animate");
                        if (c62112rgA0A.isSampled()) {
                            AbstractC22363AkO.A1H(c62112rgA0A, str3, j);
                            if (threadKey != null) {
                                C273418w.A0G(d3a.A01);
                                jA0w = threadKey.A15() ^ true ? threadKey.A0w() : 0L;
                            }
                            AbstractC22362AkN.A1H(c62112rgA0A, boolValueOf, str4, jA0w);
                            D3A.A00(c62112rgA0A, threadKey, sticker, str2, strA00);
                            c62112rgA0A.A0E("is_animated");
                            c62112rgA0A.Beo();
                            return;
                        }
                        return;
                    }
                    str = "viewData";
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            default:
                GeneratedStickersSearchFragment generatedStickersSearchFragment2 = (GeneratedStickersSearchFragment) this.A01;
                GeneratedStickersSearchFragment.A06(generatedStickersSearchFragment2.requireContext(), generatedStickersSearchFragment2, AbstractC93734aB.A0y(C18N.A17(Integer.valueOf(this.A00), null)));
                C273418w.A0G(generatedStickersSearchFragment2.A0I);
                if (generatedStickersSearchFragment2.A00 != null) {
                    return;
                }
                break;
        }
        str = "fbUserSession";
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
