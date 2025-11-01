package androidx.compose.p002ui.draw;

import p000X.AbstractC36435HSq;
import p000X.AbstractC56225RyY;
import p000X.AbstractC56782gY;
import p000X.AbstractC58639TaC;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C24750yX;
import p000X.C59565TsU;
import p000X.InterfaceC60085U7f;
import p000X.TVs;

/* loaded from: classes11.dex */
public final class ShadowGraphicsLayerElement extends AbstractC58639TaC {
    public float A00;
    public long A01;
    public long A02;
    public InterfaceC60085U7f A03;

    @Override // p000X.AbstractC58639TaC
    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ShadowGraphicsLayerElement) {
                ShadowGraphicsLayerElement shadowGraphicsLayerElement = (ShadowGraphicsLayerElement) obj;
                if (C59565TsU.A01(this.A00, shadowGraphicsLayerElement.A00) && C24750yX.areEqual(this.A03, shadowGraphicsLayerElement.A03)) {
                    long j = this.A01;
                    long j2 = shadowGraphicsLayerElement.A01;
                    long j3 = TVs.A01;
                    if (j != j2 || this.A02 != shadowGraphicsLayerElement.A02) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.AbstractC58639TaC
    public int hashCode() {
        int iA03 = (AnonymousClass002.A03(this.A03, AbstractC36435HSq.A09(this.A00)) + AbstractC56782gY.A00()) * 31;
        long j = this.A01;
        long j2 = TVs.A01;
        return AnonymousClass002.A02(this.A02, AnonymousClass002.A01(j, iA03));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ShadowGraphicsLayerElement(elevation=");
        sbA0k.append((Object) C59565TsU.A00(this.A00));
        sbA0k.append(", shape=");
        sbA0k.append(this.A03);
        sbA0k.append(", clip=");
        sbA0k.append(false);
        sbA0k.append(", ambientColor=");
        AbstractC56225RyY.A18(this.A01, sbA0k);
        sbA0k.append(", spotColor=");
        return AnonymousClass001.A0a(TVs.A07(this.A02), sbA0k);
    }
}
