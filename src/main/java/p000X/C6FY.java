package p000X;

import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.6FY */
/* loaded from: classes4.dex */
public final class C6FY extends AbstractC187598s8 {
    public Capabilities A00;
    public ImmutableList A01;
    public Long A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public List A07;
    public final List A08;

    public C6FY(C6Fb c6Fb) {
        super(c6Fb);
        this.A06 = "";
        this.A07 = C17700kr.A00;
        ImmutableList immutableListM410of = ImmutableList.m410of();
        C24750yX.A0C(immutableListM410of);
        this.A01 = immutableListM410of;
        this.A00 = Capabilities.A02;
        this.A06 = c6Fb.A06;
        this.A07 = c6Fb.A08;
        this.A01 = c6Fb.A01;
        this.A08 = AbstractC12100Xa.A0g(c6Fb.A07);
        this.A03 = c6Fb.A03;
        this.A05 = c6Fb.A05;
        this.A04 = c6Fb.A04;
        this.A02 = c6Fb.A02;
    }

    @Override // p000X.AbstractC187598s8
    public /* bridge */ /* synthetic */ InterfaceC164647mX A00() {
        return new C6Fb(this);
    }

    public final void A05(InterfaceC1519178w interfaceC1519178w) {
        if (interfaceC1519178w != null) {
            this.A08.add(interfaceC1519178w);
        }
    }

    public C6FY() {
        this.A06 = "";
        this.A07 = C17700kr.A00;
        ImmutableList immutableListM410of = ImmutableList.m410of();
        C24750yX.A0C(immutableListM410of);
        this.A01 = immutableListM410of;
        this.A00 = Capabilities.A02;
        this.A08 = new ArrayList();
    }
}
