package p000X;

import android.content.Context;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.google.common.collect.ImmutableList;

/* renamed from: X.GlC, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35137GlC implements InterfaceC36373HPy {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ int A02;
    public final /* synthetic */ int A03;
    public final /* synthetic */ int A04;
    public final /* synthetic */ Context A05;
    public final /* synthetic */ ThreadSummary A06;
    public final /* synthetic */ C30229EEa A07;
    public final /* synthetic */ FN5 A08;
    public final /* synthetic */ InterfaceC36423HSd A09;
    public final /* synthetic */ C30246EEu A0A;

    public C35137GlC(Context context, ThreadSummary threadSummary, C30229EEa c30229EEa, FN5 fn5, InterfaceC36423HSd interfaceC36423HSd, C30246EEu c30246EEu, int i, int i2, int i3, int i4, int i5) {
        this.A07 = c30229EEa;
        this.A0A = c30246EEu;
        this.A05 = context;
        this.A09 = interfaceC36423HSd;
        this.A08 = fn5;
        this.A00 = i;
        this.A02 = i2;
        this.A01 = i3;
        this.A04 = i4;
        this.A03 = i5;
        this.A06 = threadSummary;
    }

    @Override // p000X.InterfaceC36373HPy
    public void Bky(int i) {
        C30229EEa c30229EEa = this.A07;
        C5TV c5tv = c30229EEa.A0A;
        if (c5tv == null) {
            throw AnonymousClass001.A0O();
        }
        c5tv.A0C(this.A0A.A08);
        C30229EEa.A08(this.A05, c30229EEa, null, i);
    }

    @Override // p000X.InterfaceC36373HPy
    public void Bl0(ThreadKey threadKey) {
        C30229EEa c30229EEa = this.A07;
        C30246EEu c30246EEu = this.A0A;
        InterfaceC36423HSd interfaceC36423HSd = this.A09;
        Context context = this.A05;
        C30229EEa.A0M(c30229EEa, interfaceC36423HSd, c30246EEu);
        C5TV c5tv = c30229EEa.A0A;
        if (c5tv == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        c5tv.A0C(c30246EEu.A08);
        FN5 fn5 = this.A08;
        int i = this.A00;
        int i2 = this.A02;
        int i3 = this.A01;
        int i4 = this.A04;
        int i5 = this.A03;
        ThreadSummary threadSummary = this.A06;
        C1072752b c1072752b = c30229EEa.A0C;
        if (c1072752b == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        ImmutableList immutableListA01 = C1072752b.A01(c1072752b, threadSummary, true);
        C24750yX.A0C(immutableListA01);
        C30229EEa.A0G(new C31755Es2(context, null, threadSummary, fn5, interfaceC36423HSd, c30246EEu, immutableListA01, null, i, i2, i3, i4, i5, 0, false), c30229EEa, EnumC28021Bz.A1Q);
    }

    @Override // p000X.InterfaceC36373HPy
    public void DAX(int i) {
    }
}
