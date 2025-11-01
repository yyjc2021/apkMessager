package p000X;

import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.model.ImagineSource;

/* loaded from: classes8.dex */
public final class K8J implements InterfaceC50457OTn {
    public final /* synthetic */ int A00;
    public final /* synthetic */ AnonymousClass473 A01;
    public final /* synthetic */ ImageAspectRatio A02;
    public final /* synthetic */ ImagineSource A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ boolean A05;
    public final /* synthetic */ boolean A06;
    public final /* synthetic */ boolean A07;
    public final /* synthetic */ boolean A08;
    public final /* synthetic */ boolean A09;

    public K8J(AnonymousClass473 anonymousClass473, ImageAspectRatio imageAspectRatio, ImagineSource imagineSource, String str, int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.A03 = imagineSource;
        this.A04 = str;
        this.A08 = z;
        this.A09 = z2;
        this.A07 = z3;
        this.A05 = z4;
        this.A00 = i;
        this.A02 = imageAspectRatio;
        this.A06 = z5;
        this.A01 = anonymousClass473;
    }

    @Override // p000X.InterfaceC50457OTn
    /* renamed from: ACQ */
    public final InterfaceC89604Fx ACR() {
        ImagineSource imagineSource = this.A03;
        String str = this.A04;
        boolean z = this.A08;
        boolean z2 = this.A09;
        boolean z3 = this.A07;
        boolean z4 = this.A05;
        int i = this.A00;
        return JH6.A00(null, this.A02, imagineSource, null, str, i, C42031JuB.A00(this.A01), z, true, z2, z3, z4, this.A06);
    }
}
