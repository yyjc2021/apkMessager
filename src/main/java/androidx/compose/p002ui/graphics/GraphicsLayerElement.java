package androidx.compose.p002ui.graphics;

import p000X.AbstractC10760Rg;
import p000X.AbstractC36434HSp;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36440HSv;
import p000X.AbstractC56225RyY;
import p000X.AbstractC56226RyZ;
import p000X.AbstractC56782gY;
import p000X.AbstractC57393SmX;
import p000X.AbstractC58639TaC;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C18N;
import p000X.C24750yX;
import p000X.InterfaceC60085U7f;
import p000X.TGS;
import p000X.TVs;

/* loaded from: classes11.dex */
public final class GraphicsLayerElement extends AbstractC58639TaC {
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public int A04;
    public long A05;
    public long A06;
    public long A07;
    public InterfaceC60085U7f A08;
    public boolean A09;

    @Override // p000X.AbstractC58639TaC
    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof GraphicsLayerElement) {
                GraphicsLayerElement graphicsLayerElement = (GraphicsLayerElement) obj;
                if (Float.compare(this.A02, graphicsLayerElement.A02) == 0 && Float.compare(this.A03, graphicsLayerElement.A03) == 0 && Float.compare(this.A00, graphicsLayerElement.A00) == 0 && Float.compare(0.0f, 0.0f) == 0 && Float.compare(this.A01, graphicsLayerElement.A01) == 0) {
                    long j = this.A07;
                    long j2 = graphicsLayerElement.A07;
                    long j3 = TGS.A01;
                    if (j == j2 && C24750yX.areEqual(this.A08, graphicsLayerElement.A08) && this.A09 == graphicsLayerElement.A09) {
                        long j4 = this.A05;
                        long j5 = graphicsLayerElement.A05;
                        long j6 = TVs.A01;
                        if (j4 != j5 || this.A06 != graphicsLayerElement.A06 || this.A04 != graphicsLayerElement.A04) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.AbstractC58639TaC
    public int hashCode() {
        int iA01 = C18N.A01(C18N.A01(AbstractC36435HSq.A09(this.A02), this.A03), this.A00);
        int iFloatToIntBits = Float.floatToIntBits(0.0f);
        int iA012 = C18N.A01((((((((((((iA01 + iFloatToIntBits) * 31) + iFloatToIntBits) * 31) + iFloatToIntBits) * 31) + iFloatToIntBits) * 31) + iFloatToIntBits) * 31) + iFloatToIntBits) * 31, this.A01);
        long j = this.A07;
        long j2 = TGS.A01;
        int iA013 = AbstractC56782gY.A01(AnonymousClass002.A03(this.A08, AnonymousClass002.A01(j, iA012)), this.A09) * 31;
        long j3 = this.A05;
        long j4 = TVs.A01;
        return ((AnonymousClass002.A01(this.A06, AnonymousClass002.A01(j3, iA013)) * 31) + this.A04) * 31;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("GraphicsLayerElement(scaleX=");
        sbA0k.append(this.A02);
        sbA0k.append(", scaleY=");
        sbA0k.append(this.A03);
        sbA0k.append(", alpha=");
        AbstractC56226RyZ.A1C(sbA0k, this.A00);
        sbA0k.append(this.A01);
        sbA0k.append(", transformOrigin=");
        long j = this.A07;
        long j2 = TGS.A01;
        sbA0k.append((Object) AbstractC10760Rg.A0S("TransformOrigin(packedValue=", ')', j));
        sbA0k.append(", shape=");
        sbA0k.append(this.A08);
        sbA0k.append(", clip=");
        sbA0k.append(this.A09);
        AbstractC36440HSv.A1R(sbA0k, ", renderEffect=");
        sbA0k.append(AbstractC36434HSp.A00(60));
        AbstractC56225RyY.A18(this.A05, sbA0k);
        sbA0k.append(", spotShadowColor=");
        AbstractC56225RyY.A18(this.A06, sbA0k);
        sbA0k.append(", compositingStrategy=");
        sbA0k.append((Object) AbstractC10760Rg.A0R("CompositingStrategy(value=", ')', 0));
        sbA0k.append(", blendMode=");
        sbA0k.append((Object) AbstractC57393SmX.A00(this.A04));
        AbstractC36440HSv.A1R(sbA0k, ", colorFilter=");
        return AnonymousClass001.A0g(sbA0k, ')');
    }
}
