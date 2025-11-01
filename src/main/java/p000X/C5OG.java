package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;
import java.util.HashSet;

/* renamed from: X.5OG */
/* loaded from: classes4.dex */
public final class C5OG extends C7M2 implements InterfaceC165477o2 {
    public int A00;
    public Context A01;
    public FbUserSession A02;
    public C273418w A03;
    public C273418w A04;
    public C89W A05;
    public ThreadKey A06;
    public AnonymousClass289 A07;
    public MailboxThreadSourceKey A08;
    public C5O7 A09;
    public C0K4 A0A;

    public static final void A00(C5OG c5og) throws Resources.NotFoundException {
        C143806nn c143806nn;
        if (c5og.A00 < 1 || !A01(c5og)) {
            c143806nn = null;
        } else {
            int i = c5og.A00;
            boolean zA18 = c5og.A06.A18();
            Context context = c5og.A01;
            MigColorScheme migColorScheme = (MigColorScheme) C273318u.A05(context, 66203);
            HashSet hashSetA0x = AnonymousClass001.A0x();
            Drawable drawableA00 = AbstractC210069z9.A00(migColorScheme);
            C2N6.A07(drawableA00, "background");
            C2N6.A07(migColorScheme, "colorScheme");
            String quantityString = context.getResources().getQuantityString(R.plurals._name_removed__res_0x7f1200c3, i, AnonymousClass001.A1Z(i));
            C2N6.A07(quantityString, "text");
            C174088Ay c174088Ay = new C174088Ay(drawableA00, null, null, null, C29V.A09, C29T.A03, migColorScheme, null, null, null, null, null, null, null, null, null, null, "", "", "", "", "", quantityString, hashSetA0x, 10004, false);
            String string = context.getString(zA18 ? 2132031212 : 2132023352);
            C24750yX.A0F(string);
            String str = zA18 ? "ls://circleicon?icon=friend-man-add&iconColor=staticwhite&circleColor=purple" : "ls://circleicon?icon=friend-man-add&iconColor=staticwhite&circleColor=red";
            C24750yX.A0G(string, 2);
            c143806nn = new C143806nn(null, null, c174088Ay, str, null, string, null);
        }
        c5og.A09(c143806nn);
    }

    public static final boolean A01(C5OG c5og) {
        Object obj;
        C5O7 c5o7;
        Object obj2;
        C5O7 c5o72 = c5og.A09;
        if (c5o72 == null || (obj = c5o72.A04) == null || C18N.A04((ECS) obj) <= 0) {
            return false;
        }
        ThreadKey threadKey = c5og.A06;
        if (threadKey.A1C() || threadKey.A17()) {
            if (!C24750yX.areEqual(((ECS) obj).mResultSet.getNullableBoolean(0, 55), true) || (c5o7 = c5og.A09) == null || (obj2 = c5o7.A02) == null) {
                return false;
            }
            int iA04 = C18N.A04((ECS) obj2);
            for (int i = 0; i < iA04; i++) {
                ECS ecs = (ECS) obj2;
                if (ecs.mResultSet.getBoolean(i, 27)) {
                    if (!C24750yX.areEqual(ecs.mResultSet.getNullableBoolean(i, 15), true)) {
                        return false;
                    }
                }
            }
            return false;
        }
        if (((ECS) obj).mResultSet.getString(0, 65) != null) {
            return false;
        }
        return true;
    }

    @Override // p000X.InterfaceC165477o2
    public AnonymousClass289 Auy() {
        return this.A07;
    }

    @Override // p000X.InterfaceC163107ju
    public void CrH(int i) throws Resources.NotFoundException {
        if (i != 1) {
            ((InterfaceC163107ju) this.A0A.getValue()).CrH(i);
            A00(this);
        }
    }
}
