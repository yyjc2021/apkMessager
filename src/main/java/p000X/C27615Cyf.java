package p000X;

import androidx.lifecycle.LifecycleOwner;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.generatedsticker.fragment.GeneratedStickerSearchViewData$runFetch$2;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Cyf, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27615Cyf {
    public LifecycleOwner A00;
    public C273418w A01;
    public C273418w A02;
    public C4If A03;
    public C120855mo A04;
    public ThreadKey A05;
    public C71L A06;
    public String A07;
    public C0WC A08;
    public C0WF A09;
    public boolean A0A;

    public static final void A00(C27615Cyf c27615Cyf, ImmutableList immutableList, String str, long j, boolean z) {
        Object value;
        BSS bss;
        c27615Cyf.A07 = str;
        C0WC c0wc = c27615Cyf.A08;
        do {
            value = c0wc.getValue();
            bss = (BSS) value;
        } while (!c0wc.AH4(value, BSS.A00(bss.A00, (immutableList == null || immutableList.isEmpty()) ? AbstractC12100Xa.A0e(bss.A01, AbstractC16250gj.A1H(null, null, null, null)) : bss.A01, false, true, (immutableList == null || immutableList.isEmpty()) ? true : bss.A05, false)));
        AbstractC42681u7.A02(null, null, new GeneratedStickerSearchViewData$runFetch$2(c27615Cyf, immutableList, str, null, j, z), AbstractC22358AkJ.A11(c27615Cyf.A00), 3);
    }

    public final void A01(String str) {
        Object value;
        BSS bss;
        C0WC c0wc = this.A08;
        do {
            value = c0wc.getValue();
            bss = (BSS) value;
        } while (!c0wc.AH4(value, BSS.A00(bss.A00, C17700kr.A00, bss.A03, bss.A04, bss.A05, bss.A02)));
        C273418w.A0D(this.A01);
        A00(this, null, str, 200L, false);
    }

    public final void A02(boolean z) {
        Object value;
        BSS bss;
        C0WC c0wc = this.A08;
        if (((BSS) c0wc.getValue()).A03 != z) {
            do {
                value = c0wc.getValue();
                bss = (BSS) value;
            } while (!BSS.A01(bss, value, c0wc, z, bss.A04));
        }
    }
}
