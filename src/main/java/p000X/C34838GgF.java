package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.MenuItem;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import com.facebook.user.model.UserKey;

/* renamed from: X.GgF */
/* loaded from: classes7.dex */
public final class C34838GgF implements InterfaceC44225Kt7 {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ EI1 A01;
    public final /* synthetic */ UserKey A02;
    public final /* synthetic */ String A03;

    public C34838GgF(FbUserSession fbUserSession, EI1 ei1, UserKey userKey, String str) {
        this.A01 = ei1;
        this.A00 = fbUserSession;
        this.A02 = userKey;
        this.A03 = str;
    }

    @Override // p000X.InterfaceC44225Kt7
    public void CEp(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id._name_removed__res_0x7f0b12e0) {
            EI1 ei1 = this.A01;
            FbUserSession fbUserSession = this.A00;
            UserKey userKey = this.A02;
            String str = this.A03;
            if (ei1.A04 == null) {
                ei1.A04 = new GmF(ei1, 4);
            }
            Context context = ei1.A0K;
            Resources resources = context.getResources();
            String string = str == null ? resources.getString(2132027599) : AbstractC93744aC.A0l(resources, str, 2132027598);
            C24750yX.A0F(string);
            C41804Jnv c41804Jnv = new C41804Jnv(context);
            c41804Jnv.A0A(string);
            c41804Jnv.A05(new GTZ(4, fbUserSession, ei1, userKey), 2132021635);
            c41804Jnv.A04(new GTO(9), 2132021610);
            DialogC37024HhJ dialogC37024HhJA00 = c41804Jnv.A00();
            C5ET.A00(dialogC37024HhJA00);
            dialogC37024HhJA00.show();
        }
    }
}
