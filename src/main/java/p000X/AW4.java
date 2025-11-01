package p000X;

import android.content.Context;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* loaded from: classes5.dex */
public final class AW4 implements InterfaceC12750aj {
    public final /* synthetic */ C0X0 A00;
    public final /* synthetic */ C41681s6 A01;
    public final /* synthetic */ InterfaceC187048r6 A02;
    public final /* synthetic */ InterfaceC141096ir A03;
    public final /* synthetic */ InterfaceC165037nE A04;
    public final /* synthetic */ InterfaceC22325Ajm A05;
    public final /* synthetic */ C6TD A06;
    public final /* synthetic */ C181488gO A07;
    public final /* synthetic */ C135486Wt A08;
    public final /* synthetic */ Capabilities A09;

    public AW4(C0X0 c0x0, C41681s6 c41681s6, InterfaceC187048r6 interfaceC187048r6, InterfaceC141096ir interfaceC141096ir, InterfaceC165037nE interfaceC165037nE, InterfaceC22325Ajm interfaceC22325Ajm, C6TD c6td, C181488gO c181488gO, C135486Wt c135486Wt, Capabilities capabilities) {
        this.A06 = c6td;
        this.A01 = c41681s6;
        this.A00 = c0x0;
        this.A02 = interfaceC187048r6;
        this.A09 = capabilities;
        this.A04 = interfaceC165037nE;
        this.A03 = interfaceC141096ir;
        this.A07 = c181488gO;
        this.A05 = interfaceC22325Ajm;
        this.A08 = c135486Wt;
    }

    @Override // p000X.InterfaceC12750aj
    public /* bridge */ /* synthetic */ Object get() {
        C6TE c6te = this.A06.A0M;
        Context context = this.A01.A0C;
        C0X0 c0x0 = this.A00;
        InterfaceC187048r6 interfaceC187048r6 = this.A02;
        Capabilities capabilities = this.A09;
        InterfaceC165037nE interfaceC165037nE = this.A04;
        C181488gO c181488gO = this.A07;
        return C6TE.A00(context, c0x0, c6te.A01, interfaceC187048r6, interfaceC165037nE, this.A05, c6te, c181488gO, this.A08, null, null, capabilities, C0RG.A0C);
    }
}
