package p000X;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.72A, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C72A {
    public final Context A00;
    public final Map A01;
    public final C146716t1 A02;

    public C72A(Context context, C146716t1 c146716t1, Map map) {
        C24750yX.A0G(c146716t1, 2);
        this.A00 = context;
        this.A02 = c146716t1;
        this.A01 = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0038  */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.7v4] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ActionModeCallbackC168917v4 A00(boolean z, boolean z2) {
        final C17700kr c17700kr;
        C146716t1 c146716t1 = this.A02;
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        if (z) {
            ?? arrayList = new ArrayList();
            if (z2) {
                c17700kr = arrayList;
                if (C18N.A1X(interfaceC90164IoA08, 36322589962292366L)) {
                }
            } else {
                if (c146716t1.A00) {
                    arrayList.add(AnonymousClass724.A05);
                }
                c17700kr = arrayList;
                if (((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac4(36322589961899148L)) {
                    arrayList.add(AnonymousClass724.A02);
                    arrayList.add(AnonymousClass724.A03);
                    arrayList.add(AnonymousClass724.A04);
                    c17700kr = arrayList;
                }
            }
        } else {
            c17700kr = C17700kr.A00;
        }
        if (c17700kr.isEmpty()) {
            return null;
        }
        return new ActionMode.Callback(this) { // from class: X.7v4
            public final /* synthetic */ C72A A00;

            {
                this.A00 = this;
            }

            @Override // android.view.ActionMode.Callback
            public boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
                C24750yX.A0G(menuItem, 1);
                AnonymousClass727 anonymousClass727 = (AnonymousClass727) AbstractC93744aC.A0h(this.A00.A01, menuItem.getItemId());
                if (anonymousClass727 == null) {
                    return false;
                }
                return anonymousClass727.A01.A01(anonymousClass727.A02);
            }

            @Override // android.view.ActionMode.Callback
            public boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
                C24750yX.A0G(menu, 1);
                List list = c17700kr;
                C72A c72a = this.A00;
                ArrayList<AnonymousClass727> arrayListA0t = AnonymousClass001.A0t();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    Object objA0h = AbstractC93744aC.A0h(c72a.A01, ((AnonymousClass724) it.next()).itemId);
                    if (objA0h != null) {
                        arrayListA0t.add(objA0h);
                    }
                }
                for (AnonymousClass727 anonymousClass727 : arrayListA0t) {
                    int i = anonymousClass727.A02.itemId;
                    Context context = c72a.A00;
                    menu.add(0, i, 1, AbstractC08530Ft.A01(context).getString(anonymousClass727.A00));
                    anonymousClass727.A01.A00();
                }
                return true;
            }

            @Override // android.view.ActionMode.Callback
            public void onDestroyActionMode(ActionMode actionMode) {
            }

            @Override // android.view.ActionMode.Callback
            public boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
                return false;
            }
        };
    }
}
