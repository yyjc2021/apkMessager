package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.distribgw.client.presence.streamhandler.PresenceStreamHandler;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.presence.api.model.Note;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import java.util.ArrayList;

/* renamed from: X.5uU */
/* loaded from: classes4.dex */
public final class C124995uU extends C1H4 {
    public FbUserSession A00;
    public C41681s6 A01;
    public C36251hR A02;
    public C78453ki A03;
    public C31991Xn A04;
    public AbstractC127115ys A05;
    public C2QP A06;
    public EnumC53342Zk A07;
    public MigColorScheme A08;
    public C35791gc A09;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C81543qS c81543qS;
        String str;
        ThreadKey threadKey;
        EnumC50882Mq enumC50882Mq;
        C26T c26tA0H;
        C24750yX.A0G(c479229a, 0);
        final C78453ki c78453ki = this.A03;
        User userA04 = c78453ki.A04();
        UserKey userKey = userA04 != null ? userA04.A0n : null;
        if (userKey == null) {
            return null;
        }
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4 = new C2H4(c41681s6, new ArrayList());
        final FbUserSession fbUserSession = this.A00;
        final C41681s6 c41681s62 = this.A01;
        final MigColorScheme migColorScheme = this.A08;
        final EnumC53342Zk enumC53342Zk = this.A07;
        final C35791gc c35791gc = this.A09;
        final C36251hR c36251hR = this.A02;
        final UserKey userKey2 = userKey;
        c2h4.A00(new C1H4(fbUserSession, c41681s62, c36251hR, c78453ki, enumC53342Zk, migColorScheme, c35791gc, userKey2) { // from class: X.5uW
            public final FbUserSession A00;
            public final C41681s6 A01;
            public final C36251hR A02;
            public final C78453ki A03;
            public final EnumC53342Zk A04;
            public final MigColorScheme A05;
            public final C35791gc A06;
            public final UserKey A07;

            {
                C24750yX.A0G(fbUserSession, 1);
                C24750yX.A0G(c41681s62, 2);
                C24750yX.A0G(migColorScheme, 5);
                C24750yX.A0G(enumC53342Zk, 6);
                C24750yX.A0G(c35791gc, 7);
                C24750yX.A0G(c36251hR, 8);
                this.A00 = fbUserSession;
                this.A01 = c41681s62;
                this.A03 = c78453ki;
                this.A07 = userKey2;
                this.A05 = migColorScheme;
                this.A04 = enumC53342Zk;
                this.A06 = c35791gc;
                this.A02 = c36251hR;
            }

            /* JADX WARN: Removed duplicated region for block: B:17:0x0102  */
            /* JADX WARN: Removed duplicated region for block: B:29:0x013c  */
            @Override // p000X.C1H4
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public C1GB render(C479229a c479229a2) {
                C41681s6 c41681s63 = this.A01;
                C53402Zq c53402ZqA05 = C53382Zo.A05(c41681s63);
                FbUserSession fbUserSession2 = this.A00;
                c53402ZqA05.A2P(fbUserSession2);
                UserKey userKey3 = this.A07;
                c53402ZqA05.A2S(userKey3);
                MigColorScheme migColorScheme2 = this.A05;
                c53402ZqA05.A2R(migColorScheme2);
                Context context = c41681s63.A0C;
                C24750yX.A0C(context);
                C35791gc c35791gc2 = this.A06;
                c53402ZqA05.A2Q(AbstractC480629q.A03(context, fbUserSession2, c35791gc2));
                EnumC53342Zk enumC53342Zk2 = this.A04;
                C53382Zo c53382Zo = c53402ZqA05.A01;
                c53382Zo.A07 = enumC53342Zk2;
                c53402ZqA05.A1o(C28u.CENTER);
                c53402ZqA05.A1s(AnonymousClass277.TOP, AbstractC480629q.A01(context, fbUserSession2, c35791gc2));
                C78453ki c78453ki2 = this.A03;
                MontageBucketPreview montageBucketPreview = c78453ki2.A06;
                C272118f.A01(68201);
                C24750yX.A0G(fbUserSession2, 0);
                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36324836229797821L)) {
                    if (montageBucketPreview != null) {
                        if (montageBucketPreview.A0C) {
                            AbstractC272018e.A05(83294);
                            int i = c78453ki2.AxD().A01;
                            String str2 = userKey3.f3830id;
                            boolean z = c78453ki2.A09;
                            C62112rg c62112rgA00 = C1NF.A00((C1NF) AbstractC93754aD.A0K(), C1OD.A02, "messenger_inbox_tray_event");
                            if (c62112rgA00.isSampled() && str2 != null) {
                                c62112rgA00.A0B();
                                C81813qu c81813qu = new C81813qu();
                                c81813qu.A01(C2KN.A0C, "major_surface");
                                c81813qu.A01(C2KO.A0Z, "minor_surface");
                                c62112rgA00.A7h(c81813qu, "surface");
                                C81783qr c81783qr = new C81783qr();
                                c81783qr.A01(C2KS.A13, "type");
                                C81793qs c81793qs = new C81793qs();
                                c81793qs.A06("id", C18O.A0c(str2));
                                c81783qr.A02(c81793qs, "user");
                                C81803qt c81803qt = new C81803qt();
                                c81803qt.A01(z ? EnumC81763qp.ACTIVE_NOW : EnumC81763qp.OFFLINE, "status");
                                c81783qr.A02(c81803qt, PresenceStreamHandler.STREAM_NAME);
                                C81773qq c81773qq = new C81773qq();
                                c81773qq.A06("absolute_position", C18N.A0l(i));
                                c81783qr.A02(c81773qq, "ranking");
                                c62112rgA00.A7h(c81783qr, "target");
                                c62112rgA00.Beo();
                            }
                            c53382Zo.A09 = EnumC53392Zp.A02;
                        }
                        if (this.A02.A00()) {
                            AbstractC272018e.A05(68042);
                            boolean zEquals = C0RG.A0C.equals(C2QS.A00(montageBucketPreview));
                            C24750yX.A0G(migColorScheme2, 2);
                            int iBB9 = 0;
                            if (montageBucketPreview.A0C || (montageBucketPreview.A0D && montageBucketPreview.A00())) {
                                if (!zEquals) {
                                    iBB9 = migColorScheme2.BB9();
                                }
                                c53382Zo.A00 = iBB9;
                                c53402ZqA05.A2Q(AbstractC480629q.A04(context, fbUserSession2, c35791gc2));
                            } else {
                                if (zEquals) {
                                    iBB9 = migColorScheme2.BBA();
                                }
                                c53382Zo.A00 = iBB9;
                                c53402ZqA05.A2Q(AbstractC480629q.A04(context, fbUserSession2, c35791gc2));
                            }
                        }
                    }
                } else if (montageBucketPreview != null) {
                    if (this.A02.A00()) {
                    }
                }
                return c53402ZqA05.A2N();
            }
        });
        User userA042 = c78453ki.A04();
        if (userA042 != null && (str = userA042.A17) != null && (threadKey = c78453ki.A04) != null && (enumC50882Mq = c78453ki.A05) != null) {
            if ((enumC50882Mq == EnumC50882Mq.A06 || enumC50882Mq == EnumC50882Mq.A07) && ((MobileConfigUnsafeContext) C31991Xn.A01(this.A04)).Ac4(72340009621131151L)) {
                C29Y c29y = C29X.A02;
                C29X c29x = new C29X(new C29X(null, new C61672qw(C0RG.A01, 100.0f, 0)), new C61692qy(C0RG.A0Y, C2GD.ABSOLUTE, 1));
                Integer num = C0RG.A00;
                C29X c29x2 = new C29X(c29x, new C61672qw(num, AbstractC81563qU.A00(num), 0));
                C41681s6 c41681s63 = c2h4.A00;
                C2H4 c2h42 = new C2H4(c41681s63, new ArrayList());
                c2h42.A00(new C25050Bpf(fbUserSession, threadKey, enumC50882Mq, this.A06, migColorScheme, Integer.valueOf(c78453ki.AxD().A02), Long.parseLong(str)));
                c26tA0H = C2H5.A0H(c41681s63, c2h42, c29x2, null, null, null, null, null, false);
            } else {
                c26tA0H = null;
            }
            c2h4.A00(c26tA0H);
        }
        if (C35791gc.A04(fbUserSession)) {
            C81343q8 c81343q8 = (C81343q8) AbstractC29061Hl.A06(fbUserSession, 82481);
            Note noteA03 = c78453ki.A03();
            c81543qS = new C81543qS(fbUserSession, noteA03 != null ? c81343q8.A00(noteA03) : null, this.A05, migColorScheme, noteA03, null, null, null);
        } else {
            c81543qS = null;
        }
        c2h4.A00(c81543qS);
        return C2H5.A0H(c41681s6, c2h4, null, null, null, null, null, null, false);
    }
}
