package p000X;

import android.content.Context;
import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.memories.model.MemoriesTrayPogModel;
import com.facebook.messaging.memories.model.MemoryListItemModel;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.33F, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C33F extends C1H4 {
    public FbUserSession A00;
    public C78063jw A01;
    public InterfaceC881948z A02;
    public MigColorScheme A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C29X c29xA01;
        boolean z;
        C53382Zo c53382Zo;
        int iBB9;
        C24750yX.A0G(c479229a, 0);
        MemoriesTrayPogModel memoriesTrayPogModel = this.A01.A00;
        C29Y c29y = C29X.A02;
        MigColorScheme migColorScheme = this.A03;
        int iBHB = migColorScheme.BHB();
        Integer num = C0RG.A00;
        C29X c29x = new C29X(null, new C61692qy(num, new C480229l(iBHB), 2));
        Integer num2 = C0RG.A0C;
        C29X c29xA00 = C61672qw.A00(c29x, num2, 0.0f, 1);
        C120065lK c120065lK = (C120065lK) AbstractC272018e.A05(69108);
        C273418w c273418wA00 = C273318u.A00(69109);
        if (memoriesTrayPogModel instanceof MemoriesTrayPogModel.Memory) {
            MemoryListItemModel memoryListItemModel = (MemoryListItemModel) AbstractC12100Xa.A0U(((MemoriesTrayPogModel.Memory) memoriesTrayPogModel).A00);
            long j = memoryListItemModel.A01;
            AbstractC272018e.A05(82670);
            C27819D5u.A01(this.A00, "memory_presend_impression", "inbox_tray", j);
            C120065lK.A03(c120065lK, Long.valueOf(j), 7L, 5L);
            c29xA01 = C61692qy.A01(C61692qy.A01(c29xA00, C0RG.A1G, new C22419AlJ(19, this, c273418wA00, c120065lK, c479229a, memoryListItemModel), 2), C0RG.A03, new C29965E3g(this, 2), 2);
        } else {
            if (!(memoriesTrayPogModel instanceof MemoriesTrayPogModel.Consent)) {
                throw C18N.A16();
            }
            c29xA01 = C61692qy.A01(c29xA00, C0RG.A1G, new C22383Akj(41, c479229a, this), 2);
            C120065lK.A01(c120065lK, 48L, 10L, 7L);
            AbstractC272018e.A05(82670);
            FbUserSession fbUserSession = this.A00;
            C24750yX.A0G(fbUserSession, 0);
            MailboxFeature mailboxFeature = (MailboxFeature) C1C7.A01(null, null, fbUserSession, 82000);
            InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeature, 0);
            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
            C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new C22463Am3(mailboxFeature, mailboxFutureImplA04, 24), false);
        }
        C28u c28u = C28u.FLEX_START;
        C28u c28u2 = C28u.FLEX_END;
        C29X c29xA012 = C61692qy.A01(C61672qw.A00(null, num2, 0.0f, 1), num2, false, 2);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A00 = C1GB.A00(c41681s6);
        C28u c28u3 = C28u.CENTER;
        C41681s6 c41681s62 = c2h4A00.A00;
        C2H4 c2h4A002 = C1GB.A00(c41681s62);
        FbUserSession fbUserSession2 = this.A00;
        UserKey userKeyA0a = C18N.A0a(((FbUserSessionImpl) fbUserSession2).A00);
        C35791gc c35791gc = (C35791gc) AbstractC272018e.A05(68418);
        C41681s6 c41681s63 = c2h4A002.A00;
        Context contextA00 = C41681s6.A00(c41681s63);
        C53292Zf c53292ZfA02 = AbstractC480629q.A02(contextA00);
        C53402Zq c53402ZqA05 = C53382Zo.A05(c41681s63);
        c53402ZqA05.A2P(fbUserSession2);
        c53402ZqA05.A2S(userKeyA0a);
        MigColorScheme migColorScheme2 = this.A03;
        c53402ZqA05.A2R(migColorScheme2);
        c53402ZqA05.A2Q(c53292ZfA02);
        c53402ZqA05.A0s(AbstractC480629q.A01(contextA00, fbUserSession2, c35791gc));
        MemoriesTrayPogModel memoriesTrayPogModel2 = this.A01.A00;
        if (memoriesTrayPogModel2 instanceof MemoriesTrayPogModel.Memory) {
            ImmutableList immutableList = ((MemoriesTrayPogModel.Memory) memoriesTrayPogModel2).A00;
            z = true;
            if (!(immutableList instanceof Collection) || !immutableList.isEmpty()) {
                Iterator<E> it = immutableList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (!C18O.A1Y(((MemoryListItemModel) it.next()).A04, true)) {
                        z = false;
                        break;
                    }
                }
            }
        } else {
            if (!(memoriesTrayPogModel2 instanceof MemoriesTrayPogModel.Consent)) {
                throw C18N.A16();
            }
            z = ((MemoriesTrayPogModel.Consent) memoriesTrayPogModel2).A00;
        }
        if (memoriesTrayPogModel2 instanceof MemoriesTrayPogModel.Memory) {
            EnumC53342Zk enumC53342Zk = z ? EnumC53342Zk.A0E : EnumC53342Zk.A0D;
            c53382Zo = c53402ZqA05.A01;
            c53382Zo.A07 = enumC53342Zk;
            ImmutableList immutableList2 = ((MemoriesTrayPogModel.Memory) memoriesTrayPogModel2).A00;
            C24750yX.A0G(immutableList2, 1);
            C3U9 c3u9 = new C3U9();
            c3u9.A00 = immutableList2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c53382Zo.A0D = c3u9;
        } else {
            if (!(memoriesTrayPogModel2 instanceof MemoriesTrayPogModel.Consent)) {
                throw C18N.A16();
            }
            KEC kec = new KEC();
            kec.A00 = fbUserSession2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c53382Zo = c53402ZqA05.A01;
            c53382Zo.A04 = kec;
        }
        if (z) {
            c53382Zo.A09 = EnumC53392Zp.A05;
            iBB9 = migColorScheme2.BB9();
        } else {
            c53382Zo.A09 = EnumC53392Zp.A02;
            iBB9 = 0;
        }
        c53382Zo.A00 = iBB9;
        c2h4A002.A00(c53402ZqA05.A2N());
        C29X c29xA013 = C61692qy.A01(C61692qy.A01(C61682qx.A00(null, C0RG.A0A, 0, Double.doubleToRawLongBits(4.0d)), num, new C480229l(migColorScheme.BHB()), 2), num, C28u.STRETCH, 1);
        C2H4 c2h4A003 = C1GB.A00(c41681s63);
        C29X c29xA002 = C61682qx.A00(C61672qw.A00(null, num2, 0.0f, 1), num, 0, Double.doubleToRawLongBits(AbstractC81563qU.A00(num)));
        String strA08 = AbstractC480029j.A08(c2h4A003, 2132027301);
        C29T c29t = C29T.A0A;
        c2h4A003.A00(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, c29xA002, C29W.A02, EnumC49722Gy.A04, C29V.A09, null, c29t, migColorScheme, null, strA08, null, null, 1.0f, Float.MAX_VALUE, 1, true, false, true, false, false, false, false));
        c2h4A002.A00(C2H5.A07(c41681s63, c2h4A003, c29xA013));
        c2h4A00.A00(C2H5.A0J(c41681s62, c2h4A002, c29xA01, c28u3, c28u3));
        return C2H5.A0k(c41681s6, c2h4A00, c29xA012, c28u, c28u2, null);
    }
}
