package p000X;

import android.content.Context;
import android.util.SparseArray;
import com.facebook.litho.ComponentHost;
import redex.C$StoreFenceHelper;

/* renamed from: X.2Hb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C49752Hb extends AbstractC63432tz {
    public SparseArray A00;
    public boolean A01;
    public final AbstractC63052tF A02;
    public final Integer A03;

    public C49752Hb(AbstractC63052tF abstractC63052tF, Integer num) {
        super("HostComponent");
        this.A01 = false;
        this.A03 = num;
        this.A02 = abstractC63052tF;
    }

    public static C49752Hb A05(C41681s6 c41681s6) {
        AnonymousClass050 anonymousClass050 = c41681s6.A03.A01;
        Integer num = anonymousClass050.A06;
        if (num != C0RG.A01 && anonymousClass050.A04.A01) {
            num = C0RG.A00;
        }
        return new C49752Hb(anonymousClass050.A04, num);
    }

    @Override // p000X.AbstractC63432tz
    public void A0s(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C42061sp c42061sp;
        ComponentHost componentHost = (ComponentHost) obj;
        if (componentHost.A0H && componentHost.A0E && (c42061sp = componentHost.A06) != null) {
            c42061sp.A0d();
        }
    }

    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        ComponentHost componentHost = (ComponentHost) obj;
        componentHost.A0E = this.A01;
        if (c41681s6 != null) {
            componentHost.setClipChildren(c41681s6.A03.A01.A0F);
        }
    }

    @Override // p000X.AbstractC63432tz, p000X.C4E5
    public AbstractC63052tF B6b() {
        return this.A02;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000b  */
    @Override // p000X.AbstractC63432tz, p000X.C4E5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C2K3 Byd(int i) {
        boolean z;
        AbstractC63052tF abstractC63052tF = this.A02;
        if (!abstractC63052tF.A00) {
            z = abstractC63052tF.A01;
        }
        C3TX c3tx = new C3TX();
        c3tx.A00 = z ? new C2K5(ComponentHost.class, i) : null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c3tx;
    }

    @Override // p000X.C1GB
    public EnumC472725y getMountType() {
        return EnumC472725y.VIEW;
    }

    @Override // p000X.C1GB
    public Object onCreateMountContent(Context context) {
        Integer num = this.A03;
        C24750yX.A0G(context, 1);
        return new ComponentHost(context, null, num);
    }

    @Override // p000X.C1GB
    public boolean shouldUpdate(C1GB c1gb, AbstractC64162vT abstractC64162vT, C1GB c1gb2, AbstractC64162vT abstractC64162vT2) {
        return true;
    }
}
