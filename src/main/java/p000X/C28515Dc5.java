package p000X;

import com.facebook.graphservice.tree.TreeJNI;

/* renamed from: X.Dc5, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28515Dc5 implements C4LW {

    /* renamed from: $t */
    public final int f1383$t;

    public C28515Dc5(int i) {
        this.f1383$t = i;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        String str;
        String str2;
        switch (this.f1383$t) {
            case 0:
            case 2:
                str = "JewelServerNotificationDataSource";
                str2 = "[jewel] Failed to mark jewels as seen";
                break;
            case 1:
                str = "JewelServerNotificationDataSource";
                str2 = "[jewel] Failed to mark jewels as read";
                break;
            default:
                return;
        }
        C18960nH.A0G(str, str2);
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        TreeJNI treeJNI;
        int i;
        switch (this.f1383$t) {
            case 0:
                treeJNI = (TreeJNI) obj;
                C24750yX.A0G(treeJNI, 0);
                i = 1826074520;
                break;
            case 1:
                treeJNI = (TreeJNI) obj;
                C24750yX.A0G(treeJNI, 0);
                i = -1788618618;
                break;
            case 2:
                treeJNI = (TreeJNI) obj;
                C24750yX.A0G(treeJNI, 0);
                i = -1788588693;
                break;
            default:
                return;
        }
        treeJNI.getBooleanValue(i);
    }
}
