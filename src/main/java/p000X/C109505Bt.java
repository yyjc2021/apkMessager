package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.navigation.home.drawer.model.DrawerFolderKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.5Bt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C109505Bt implements InterfaceC165347no {
    public final FbUserSession A00;
    public final C26960CmO A01;
    public final DrawerFolderKey A02;
    public final MigColorScheme A03;
    public final HeterogeneousMap A04;

    public C109505Bt(FbUserSession fbUserSession, C26960CmO c26960CmO, DrawerFolderKey drawerFolderKey, MigColorScheme migColorScheme, HeterogeneousMap heterogeneousMap) {
        C24750yX.A0G(c26960CmO, 5);
        this.A03 = migColorScheme;
        this.A00 = fbUserSession;
        this.A02 = drawerFolderKey;
        this.A04 = heterogeneousMap;
        this.A01 = c26960CmO;
    }

    @Override // p000X.InterfaceC162277iT
    public boolean Bam(InterfaceC162277iT interfaceC162277iT) {
        C24750yX.A0G(interfaceC162277iT, 0);
        if (!(interfaceC162277iT instanceof C109505Bt)) {
            return false;
        }
        C109505Bt c109505Bt = (C109505Bt) interfaceC162277iT;
        return C24750yX.areEqual(c109505Bt.A03, this.A03) && C24750yX.areEqual(c109505Bt.A02, this.A02) && C24750yX.areEqual(c109505Bt.A04, this.A04) && C24750yX.areEqual(c109505Bt.A01, this.A01);
    }
}
