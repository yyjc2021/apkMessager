package p000X;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import java.util.ArrayList;
import redex.C$StoreFenceHelper;

/* renamed from: X.K1p */
/* loaded from: classes8.dex */
public final class C42284K1p implements InterfaceC44545KyR {
    public Context A00;
    public ActionMode.Callback A01;
    public C0SJ A02;
    public ArrayList A03;

    public C37206HkO A00(J85 j85) {
        ArrayList arrayList = this.A03;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            C37206HkO c37206HkO = (C37206HkO) arrayList.get(i);
            if (c37206HkO != null && c37206HkO.A01 == j85) {
                return c37206HkO;
            }
        }
        Context context = this.A00;
        C37206HkO c37206HkO2 = new C37206HkO();
        c37206HkO2.A00 = context;
        c37206HkO2.A01 = j85;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        arrayList.add(c37206HkO2);
        return c37206HkO2;
    }

    @Override // p000X.InterfaceC44545KyR
    public boolean BnW(MenuItem menuItem, J85 j85) {
        ActionMode.Callback callback = this.A01;
        C37206HkO c37206HkOA00 = A00(j85);
        Context context = this.A00;
        C0TU c0tu = (C0TU) menuItem;
        MenuItemC37367Hoq menuItemC37367Hoq = new MenuItemC37367Hoq();
        ((J71) menuItemC37367Hoq).A00 = context;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (c0tu == null) {
            throw AnonymousClass001.A0L("Wrapped Object can not be null.");
        }
        menuItemC37367Hoq.A00 = c0tu;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return callback.onActionItemClicked(c37206HkOA00, menuItemC37367Hoq);
    }

    @Override // p000X.InterfaceC44545KyR
    public boolean ByY(Menu menu, J85 j85) {
        ActionMode.Callback callback = this.A01;
        C37206HkO c37206HkOA00 = A00(j85);
        C0SJ c0sj = this.A02;
        Menu menuC37366Hop = (Menu) c0sj.get(menu);
        if (menuC37366Hop == null) {
            menuC37366Hop = new MenuC37366Hop(this.A00, (C0TS) menu);
            c0sj.put(menu, menuC37366Hop);
        }
        return callback.onCreateActionMode(c37206HkOA00, menuC37366Hop);
    }

    @Override // p000X.InterfaceC44545KyR
    public void C0A(J85 j85) {
        this.A01.onDestroyActionMode(A00(j85));
    }

    @Override // p000X.InterfaceC44545KyR
    public boolean CLh(Menu menu, J85 j85) {
        ActionMode.Callback callback = this.A01;
        C37206HkO c37206HkOA00 = A00(j85);
        C0SJ c0sj = this.A02;
        Menu menuC37366Hop = (Menu) c0sj.get(menu);
        if (menuC37366Hop == null) {
            menuC37366Hop = new MenuC37366Hop(this.A00, (C0TS) menu);
            c0sj.put(menu, menuC37366Hop);
        }
        return callback.onPrepareActionMode(c37206HkOA00, menuC37366Hop);
    }
}
