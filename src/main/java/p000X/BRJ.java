package p000X;

import android.content.Context;
import com.facebook.messaging.navigation.home.drawer.model.DrawerFolderKey;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import java.util.List;

/* loaded from: classes6.dex */
public final class BRJ extends C0JW {
    public final Context A00;
    public final CKX A01;
    public final AbstractC26044CPn A02;
    public final DrawerFolderKey A03;
    public final HeterogeneousMap A04;
    public final Integer A05;
    public final String A06;
    public final List A07;

    public BRJ(Context context, CKX ckx, AbstractC26044CPn abstractC26044CPn, DrawerFolderKey drawerFolderKey, HeterogeneousMap heterogeneousMap, Integer num, String str, List list) {
        AbstractC93764aE.A0k(1, drawerFolderKey, str, heterogeneousMap);
        this.A03 = drawerFolderKey;
        this.A02 = abstractC26044CPn;
        this.A06 = str;
        this.A04 = heterogeneousMap;
        this.A05 = num;
        this.A07 = list;
        this.A01 = ckx;
        this.A00 = context;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BRJ) {
                BRJ brj = (BRJ) obj;
                if (!C24750yX.areEqual(this.A03, brj.A03) || !C24750yX.areEqual(this.A02, brj.A02) || !C24750yX.areEqual(this.A06, brj.A06) || !C24750yX.areEqual(this.A04, brj.A04) || !C24750yX.areEqual(this.A05, brj.A05) || !C24750yX.areEqual(this.A07, brj.A07) || this.A01 != brj.A01 || !C24750yX.areEqual(this.A00, brj.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((AnonymousClass002.A03(this.A04, AnonymousClass001.A04(this.A06, (C18N.A06(this.A03) + AnonymousClass001.A00(this.A02)) * 31)) + AnonymousClass001.A00(this.A05)) * 31) + AnonymousClass001.A00(this.A07)) * 31) + AnonymousClass001.A00(this.A01)) * 31) + AbstractC93734aB.A02(this.A00);
    }
}
