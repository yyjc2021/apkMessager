package p000X;

import android.view.Menu;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* renamed from: X.Jdb, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC41187Jdb {
    public static final ImmutableList A00 = ImmutableList.m414of((Object) Integer.valueOf(R.id._name_removed__res_0x7f0b170c), (Object) Integer.valueOf(R.id._name_removed__res_0x7f0b170d), (Object) Integer.valueOf(R.id._name_removed__res_0x7f0b170e), (Object) Integer.valueOf(R.id._name_removed__res_0x7f0b170f));

    public static final void A00(Menu menu, FbUserSession fbUserSession, AbstractC40249J6m abstractC40249J6m, List list) {
        C24750yX.A0G(fbUserSession, 0);
        int size = menu.size();
        for (int i = 0; i < size; i++) {
            View actionView = menu.getItem(i).getActionView();
            if (actionView != null) {
                actionView.setOnClickListener(new ViewOnClickListenerC48802NbF(i, 1, fbUserSession, abstractC40249J6m, list));
            }
        }
    }
}
