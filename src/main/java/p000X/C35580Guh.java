package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.chatheads.plugins.core.mesetting.ChatHeadsMeSetting;
import org.json.JSONException;

/* renamed from: X.Guh, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35580Guh implements UBW {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ C0X0 A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ C48192Aj A03;
    public final /* synthetic */ boolean A04;

    public C35580Guh(Context context, C0X0 c0x0, FbUserSession fbUserSession, C48192Aj c48192Aj, boolean z) {
        this.A02 = fbUserSession;
        this.A00 = context;
        this.A04 = z;
        this.A01 = c0x0;
        this.A03 = c48192Aj;
    }

    @Override // p000X.UBW
    public final void onClick(View view) throws JSONException {
        AbstractC272018e.A05(98311);
        boolean z = this.A04;
        ChatHeadsMeSetting.A00(z, z, ECI.A1W());
        C48192Aj.A00(this.A01);
    }
}
