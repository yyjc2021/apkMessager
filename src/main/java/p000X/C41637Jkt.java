package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Jkt, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41637Jkt {
    public C41723JmT A00;
    public final C0M4 A01;
    public final C0M4 A02;
    public final C0M4 A03;
    public final C0M4 A04;
    public final Context A0C;
    public final C273418w A05 = C273518x.A00(114945);
    public final J0M A08 = new C38811IaQ(this);
    public final AbstractC190188xX A06 = new C38807IaM(this, 0);
    public final C4JB A09 = new C42594KDo(this, 1);
    public final InterfaceC44304KuP A07 = new C38808IaN(this, 1);
    public final C39140IhC A0A = C39140IhC.A00(this, 13);
    public final Set A0B = new CopyOnWriteArraySet();

    public C41637Jkt(FbUserSession fbUserSession, Context context) {
        this.A0C = context;
        this.A01 = AbstractC29061Hl.A00(context, fbUserSession, 66071);
        this.A04 = AbstractC29061Hl.A00(context, fbUserSession, 68132);
        this.A02 = AbstractC29061Hl.A00(context, fbUserSession, 68165);
        this.A03 = AbstractC29061Hl.A00(context, fbUserSession, 114754);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(C41637Jkt c41637Jkt) {
        boolean z;
        C41723JmT c41723JmT;
        boolean z2;
        if (c41637Jkt.A00 != null) {
            if (!((JYG) c41637Jkt.A03.get()).A07) {
                z = ((C40601pw) c41637Jkt.A04.get()).A05();
            }
            C41723JmT c41723JmT2 = c41637Jkt.A00;
            if (z) {
                C24750yX.A0F(c41723JmT2);
                C6IC c6icA01 = c41723JmT2.A01();
                z2 = false;
                if (c6icA01 != null) {
                    c6icA01.A0A(new C6IH(false));
                }
                C41723JmT c41723JmT3 = c41637Jkt.A00;
                C24750yX.A0F(c41723JmT3);
                EnumC39801Iv8 enumC39801Iv8 = EnumC39801Iv8.A02;
                C6IC c6icA012 = c41723JmT3.A01();
                if (c6icA012 != null) {
                    C39134Ih6.A00(enumC39801Iv8, c6icA012);
                }
                c41723JmT = c41637Jkt.A00;
                C24750yX.A0F(c41723JmT);
            } else {
                C24750yX.A0F(c41723JmT2);
                EnumC39801Iv8 enumC39801Iv82 = EnumC39801Iv8.A05;
                C6IC c6icA013 = c41723JmT2.A01();
                if (c6icA013 != null) {
                    C39134Ih6.A00(enumC39801Iv82, c6icA013);
                }
                c41723JmT = c41637Jkt.A00;
                C24750yX.A0F(c41723JmT);
                z2 = true;
            }
            C6IC c6icA014 = c41723JmT.A01();
            if (c6icA014 != null) {
                C138396dy c138396dy = new C138396dy();
                c138396dy.A00 = z2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c6icA014.A0A(c138396dy);
            }
        }
    }
}
