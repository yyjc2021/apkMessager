package p000X;

import com.facebook.inspiration.model.InspirationVideoTemplateTransitionContext;
import com.facebook.inspiration.model.InspirationVideoTemplateVideoIGLUEffect;
import com.google.common.collect.ImmutableList;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.QYv, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53714QYv {
    public int A00;
    public int A01;
    public InspirationVideoTemplateTransitionContext A02;
    public Pe3 A03;
    public ImmutableList A04;
    public Integer A05;
    public String A06;
    public String A07;
    public String A08;
    public Set A09;

    public C53714QYv(InspirationVideoTemplateVideoIGLUEffect inspirationVideoTemplateVideoIGLUEffect) {
        this.A09 = AnonymousClass001.A0x();
        C2N6.A06(inspirationVideoTemplateVideoIGLUEffect);
        this.A05 = inspirationVideoTemplateVideoIGLUEffect.A05;
        this.A06 = inspirationVideoTemplateVideoIGLUEffect.A06;
        this.A03 = inspirationVideoTemplateVideoIGLUEffect.A03;
        this.A00 = inspirationVideoTemplateVideoIGLUEffect.A00;
        this.A07 = inspirationVideoTemplateVideoIGLUEffect.A07;
        this.A04 = inspirationVideoTemplateVideoIGLUEffect.A04;
        this.A08 = inspirationVideoTemplateVideoIGLUEffect.A08;
        this.A01 = inspirationVideoTemplateVideoIGLUEffect.A01;
        this.A02 = inspirationVideoTemplateVideoIGLUEffect.A02;
        this.A09 = C18N.A0y(inspirationVideoTemplateVideoIGLUEffect.A09);
    }

    public void A00(Pe3 pe3) {
        this.A03 = pe3;
        C2N6.A07(pe3, "effectType");
        if (this.A09.contains("effectType")) {
            return;
        }
        HashSet hashSetA0y = C18N.A0y(this.A09);
        this.A09 = hashSetA0y;
        hashSetA0y.add("effectType");
    }

    public C53714QYv() {
        this.A09 = AnonymousClass001.A0x();
        this.A06 = "";
        this.A04 = ImmutableList.m410of();
    }
}
