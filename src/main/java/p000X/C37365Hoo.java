package p000X;

import android.content.Context;
import android.view.Menu;
import android.view.MenuItem;

/* renamed from: X.Hoo, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37365Hoo extends C37222Hke {
    public Context A00;

    @Override // p000X.C37222Hke, android.view.MenuInflater
    public void inflate(int i, Menu menu) {
        super.inflate(i, menu);
        for (int i2 = 0; i2 < menu.size(); i2++) {
            MenuItem item = menu.getItem(i2);
            item.setTitle(AbstractC79683n4.A00(this.A00, item.getTitle()));
        }
    }
}
