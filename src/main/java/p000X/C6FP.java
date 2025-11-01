package p000X;

import com.facebook.stickers.model.Sticker;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.6FP, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6FP extends AbstractC187598s8 {
    public Sticker A00;
    public Boolean A01;
    public String A02;
    public String A03;
    public String A04;

    @NeverInline
    public C6FP(C113935Wc c113935Wc) {
        super(c113935Wc);
        this.A03 = c113935Wc.A03;
        this.A04 = c113935Wc.A04;
        this.A00 = c113935Wc.A00;
        this.A02 = c113935Wc.A02;
        this.A01 = c113935Wc.A01;
    }

    @Override // p000X.AbstractC187598s8
    public /* bridge */ /* synthetic */ InterfaceC164647mX A00() {
        return new C113935Wc(this);
    }

    @NeverInline
    public final void A05(String str) {
        C24750yX.A0G(str, 0);
        this.A03 = str;
    }

    public C6FP() {
        this.A0F = true;
    }
}
