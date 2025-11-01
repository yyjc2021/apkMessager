package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.RDd, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54596RDd implements InterfaceC55961RtH {
    public QTS A00;
    public InterfaceC55564RkX A01;
    public QTT A02;

    @Override // p000X.InterfaceC55961RtH
    public final int DNT(Object obj) {
        return ((PMK) obj).zzc.hashCode();
    }

    @Override // p000X.InterfaceC55961RtH
    public final PMK DO0() {
        if (this.A01 instanceof PMK) {
            return new PMJ();
        }
        if ((((PMK) PMJ.zzb).zzd & Integer.MIN_VALUE) != 0) {
            throw AnonymousClass001.A0L("Default instance must be immutable.");
        }
        PMJ pmj = new PMJ();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if ((((PMK) pmj).zzd & Integer.MIN_VALUE) == 0) {
            return pmj;
        }
        QYT.A02.A00(pmj.getClass()).DOB(pmj);
        ((PMK) pmj).zzd &= Integer.MAX_VALUE;
        return pmj;
    }

    @Override // p000X.InterfaceC55961RtH
    public final void DOB(Object obj) {
        C53993Qkp c53993Qkp = ((PMK) obj).zzc;
        if (c53993Qkp.A01) {
            c53993Qkp.A01 = false;
        }
        throw AnonymousClass001.A0R("zzb");
    }

    @Override // p000X.InterfaceC55961RtH
    public final void DOJ(Object obj, Object obj2) {
        AbstractC53643QUn.A00(obj, obj2);
    }

    @Override // p000X.InterfaceC55961RtH
    public final void DOM(C53485QJo c53485QJo, Object obj, byte[] bArr, int i, int i2) {
        PMK pmk = (PMK) obj;
        if (pmk.zzc == C53993Qkp.A04) {
            pmk.zzc = C53993Qkp.A00();
        }
        throw null;
    }

    @Override // p000X.InterfaceC55961RtH
    public final boolean DOT(Object obj, Object obj2) {
        return ((PMK) obj).zzc.equals(((PMK) obj2).zzc);
    }
}
