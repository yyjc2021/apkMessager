package p000X;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.accountswitch.model.MessengerAccountInfo;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.user.tiles.UserTileView;
import java.util.List;

/* renamed from: X.Eza, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32136Eza extends EOz {
    public Context A00;
    public View A01;
    public TextView A02;
    public TextView A03;
    public TextView A04;
    public FbUserSession A05;
    public C1CI A06;
    public C08060Dl A07;
    public C30467EOr A08;
    public GA0 A09;
    public MessengerAccountInfo A0A;
    public C4GU A0B;
    public FbSharedPreferences A0C;
    public C28051Cd A0D;
    public UserTileView A0E;
    public List A0F;

    public static final void A00(C32136Eza c32136Eza, int i) {
        TextView textView;
        if (i <= 0) {
            c32136Eza.A03.setVisibility(8);
            return;
        }
        if (i > 9) {
            int dimensionPixelSize = c32136Eza.A00.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19001f);
            textView = c32136Eza.A03;
            textView.setPadding(dimensionPixelSize, 0, dimensionPixelSize, 0);
        } else {
            textView = c32136Eza.A03;
            textView.setPadding(0, 0, 0, 0);
        }
        textView.setText(AbstractC139756gQ.A00(c32136Eza.A00, i));
        textView.setVisibility(0);
    }
}
