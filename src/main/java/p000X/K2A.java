package p000X;

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.widget.titlebar.TitleBarButtonSpec;
import com.google.common.collect.ImmutableList;

/* loaded from: classes8.dex */
public final class K2A implements InterfaceC44204Ksm {

    /* renamed from: $t */
    public final int f2342$t;
    public final Object A00;

    public K2A(Object obj, int i) {
        this.f2342$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0044, code lost:
    
        r1 = r8.size();
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0048, code lost:
    
        if (r3 >= r1) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0052, code lost:
    
        if (((com.facebook.widget.titlebar.TitleBarButtonSpec) r8.get(r3)).A07 != r9) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0054, code lost:
    
        r2 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0073, code lost:
    
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:?, code lost:
    
        return false;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC44204Ksm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onMenuItemClick(MenuItem menuItem) {
        if (this.f2342$t == 0) {
            return ((C37354Hoc) this.A00).A00.onMenuItemSelected(0, menuItem);
        }
        C42691KHj c42691KHj = (C42691KHj) this.A00;
        if (c42691KHj.A01 == null) {
            return false;
        }
        FbUserSession fbUserSession = c42691KHj.A05;
        Context context = c42691KHj.A04.getContext();
        C24750yX.A0F(menuItem);
        ImmutableList immutableList = c42691KHj.A02;
        C24750yX.A0C(immutableList);
        AbstractC40249J6m abstractC40249J6m = c42691KHj.A01;
        if (abstractC40249J6m == null) {
            throw AnonymousClass001.A0O();
        }
        ImmutableList immutableList2 = AbstractC41187Jdb.A00;
        AbstractC93754aD.A1K(fbUserSession, menuItem);
        int itemId = menuItem.getItemId();
        ImmutableList immutableList3 = AbstractC41187Jdb.A00;
        int size = immutableList2.size();
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 < size) {
                Number number = (Number) immutableList3.get(i2);
                if (number != null && number.intValue() == itemId) {
                    if (i2 == -1) {
                        break;
                    }
                } else {
                    i2++;
                }
            } else {
                break;
            }
        }
        if (i2 < 0 || i2 >= immutableList.size()) {
            return false;
        }
        TitleBarButtonSpec titleBarButtonSpec = (TitleBarButtonSpec) immutableList.get(i2);
        if (menuItem.getActionView() == null) {
            new View(context);
        }
        abstractC40249J6m.A00(titleBarButtonSpec);
        return true;
    }
}
