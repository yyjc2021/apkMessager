package com.facebook.payments.p2p.messenger.core.prefs.transactions;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.util.AttributeSet;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.user.model.UserKey;
import com.facebook.user.tiles.UserTileView;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebook.widget.CustomLinearLayout;
import p000X.C18M;
import p000X.C18N;
import p000X.C1C7;
import p000X.C51282Os;
import p000X.C53512a1;
import p000X.InterfaceC44119KrP;
import p000X.InterfaceC44529KyB;
import p000X.KFK;
import p000X.OUH;

/* loaded from: classes8.dex */
public class UserMessengerPayHistoryItemView extends CustomLinearLayout implements OUH {
    public KFK A00;

    public UserMessengerPayHistoryItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        A0E(C01932._name_removed__res_0x7f1e07e2);
    }

    @Override // p000X.OUH
    public void D1L(FbUserSession fbUserSession, InterfaceC44119KrP interfaceC44119KrP) {
        C53512a1 c53512a1A00;
        this.A00 = (KFK) interfaceC44119KrP;
        UserTileView userTileView = (UserTileView) findViewById(R.id._name_removed__res_0x7f0b1800);
        InterfaceC44529KyB interfaceC44529KyB = this.A00.A01;
        if (interfaceC44529KyB != null) {
            String id = interfaceC44529KyB.getId();
            if (id == null || id.equals(ConstantsKt.CAMERA_ID_FRONT)) {
                int iBJU = interfaceC44529KyB.BJU();
                if (iBJU != 0) {
                    Uri.Builder builderScheme = new Uri.Builder().scheme(C18M.A00(157));
                    Resources resources = getResources();
                    c53512a1A00 = C53512a1.A00(builderScheme.authority(resources.getResourcePackageName(iBJU)).appendPath(resources.getResourceTypeName(iBJU)).appendPath(resources.getResourceEntryName(iBJU)).build());
                }
            } else {
                UserKey userKeyA0a = C18N.A0a(id);
                c53512a1A00 = C53512a1.A04(userKeyA0a, ((C51282Os) C1C7.A04(fbUserSession, 16785)).A05(userKeyA0a, 0, false, true));
            }
            userTileView.A03(c53512a1A00);
        }
        ((SimpleMessengerPayHistoryItemView) findViewById(R.id._name_removed__res_0x7f0b14a2)).A0F(this.A00.A00);
    }

    public UserMessengerPayHistoryItemView(Context context) {
        this(context, null);
    }

    public UserMessengerPayHistoryItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
