package p000X;

import com.facebook.fbui.fonts.prefetch.FontPrefetcher;

/* renamed from: X.5KB, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C5KB implements InterfaceC50455OTl {
    @Override // p000X.InterfaceC50455OTl
    public /* bridge */ /* synthetic */ void C5Z(Object obj) {
        FontPrefetcher fontPrefetcher;
        EnumC99894lW enumC99894lW;
        String str;
        if (this instanceof C100034ll) {
            C100034ll c100034ll = (C100034ll) this;
            fontPrefetcher = c100034ll.A02;
            enumC99894lW = c100034ll.A01;
            str = "Optimistic VF App Lite";
        } else {
            C55e c55e = (C55e) this;
            fontPrefetcher = c55e.A02;
            enumC99894lW = c55e.A01;
            str = "Facebook Sans VF App";
        }
        FontPrefetcher.A00(enumC99894lW, fontPrefetcher, str);
    }
}
