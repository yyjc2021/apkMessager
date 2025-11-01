package com.facebook.messaging.navigation.home.drawer.components.plugins.folderaccessorycomponents.badgetextcountcomponent;

import com.facebook.messaging.navigation.home.drawer.model.DrawerFolderKey;
import com.facebook.messaging.navigation.home.drawer.model.FolderNameDrawerFolderKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import p000X.C1H4;
import p000X.C23973BVo;
import p000X.C24750yX;
import p000X.C24875Bmq;
import p000X.C24889Bn4;
import p000X.C271918d;
import p000X.C57172hF;
import p000X.EnumC28011By;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class BadgeTextCountComponentImplementation {
    public final DrawerFolderKey A00;
    public final MigColorScheme A01;

    public BadgeTextCountComponentImplementation(DrawerFolderKey drawerFolderKey, MigColorScheme migColorScheme) {
        C24750yX.A0G(migColorScheme, 1);
        this.A01 = migColorScheme;
        this.A00 = drawerFolderKey;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C1H4 A00(HeterogeneousMap heterogeneousMap) {
        int i;
        C24889Bn4 c24889Bn4;
        C23973BVo c23973BVo = (C23973BVo) heterogeneousMap.A00(C23973BVo.A01);
        C24889Bn4 c24889Bn42 = null;
        c24889Bn42 = null;
        if (c23973BVo != null && (i = c23973BVo.A00) > 0) {
            C271918d c271918dA00 = C271918d.A00(67731);
            DrawerFolderKey drawerFolderKey = this.A00;
            boolean z = drawerFolderKey instanceof FolderNameDrawerFolderKey;
            boolean z2 = false;
            if (z) {
                boolean z3 = ((FolderNameDrawerFolderKey) drawerFolderKey).A00 != EnumC28011By.A0M;
                if (z && ((FolderNameDrawerFolderKey) drawerFolderKey).A00 == EnumC28011By.A0J) {
                    z2 = true;
                }
                if ((z3 && ((C57172hF) c271918dA00.get()).A00()) || z2) {
                    MigColorScheme migColorScheme = this.A01;
                    C24875Bmq c24875Bmq = new C24875Bmq();
                    c24875Bmq.A00 = migColorScheme;
                    c24889Bn4 = c24875Bmq;
                } else {
                    MigColorScheme migColorScheme2 = this.A01;
                    String strValueOf = String.valueOf(i);
                    C24750yX.A0G(strValueOf, 2);
                    C24889Bn4 c24889Bn43 = new C24889Bn4();
                    c24889Bn43.A00 = migColorScheme2;
                    c24889Bn43.A01 = strValueOf;
                    c24889Bn4 = c24889Bn43;
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c24889Bn42 = c24889Bn4;
            }
        }
        return c24889Bn42;
    }
}
