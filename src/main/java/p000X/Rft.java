package p000X;

import kotlin.jvm.functions.Function1;

/* loaded from: classes10.dex */
public final class Rft extends C0RQ implements Function1 {
    public static final Rft A00 = new Rft();

    public Rft() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C52810Ptm c52810Ptm = (C52810Ptm) obj;
        StringBuilder sbA13 = ECI.A13(c52810Ptm);
        sbA13.append(c52810Ptm.A01.A02);
        sbA13.append(':');
        C132756Mc c132756Mc = c52810Ptm.A00;
        return AnonymousClass001.A0e(c132756Mc != null ? c132756Mc.A0Y : null, sbA13);
    }
}
