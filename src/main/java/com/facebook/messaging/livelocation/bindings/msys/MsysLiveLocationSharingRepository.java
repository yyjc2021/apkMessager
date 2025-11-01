package com.facebook.messaging.livelocation.bindings.msys;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.locationsharing.core.models.LiveLocationSharer;
import com.facebook.locationsharing.core.models.Location;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.user.model.UserKey;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p000X.AbstractC29061Hl;
import p000X.AbstractC62092re;
import p000X.AbstractC63382tr;
import p000X.AnonymousClass001;
import p000X.C0AV;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0PP;
import p000X.C142346lG;
import p000X.C18M;
import p000X.C18N;
import p000X.C21180ABk;
import p000X.C22414AlE;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C29004Dku;
import p000X.C2N6;
import p000X.C30299EHe;
import p000X.C8A2;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC22098Afg;
import p000X.InterfaceC36416HRw;
import p000X.InterfaceC36417HRx;
import p000X.InterfaceExecutorC879147r;
import p000X.Rz1;
import p000X.TDX;

/* loaded from: classes5.dex */
public final class MsysLiveLocationSharingRepository implements InterfaceC22098Afg {
    public FbUserSession A00;
    public C273418w A01;
    public String A02;
    public AbstractC63382tr A03;
    public AbstractC63382tr A04;

    /* JADX WARN: Removed duplicated region for block: B:35:0x00c1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(C142346lG c142346lG, InterfaceC09350Kg interfaceC09350Kg, int i) throws Throwable {
        C29004Dku c29004Dku;
        TDX tdx;
        if (C29004Dku.A02(0, interfaceC09350Kg)) {
            c29004Dku = (C29004Dku) interfaceC09350Kg;
            int i2 = c29004Dku.A00;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c29004Dku.A00 = i2 - Integer.MIN_VALUE;
            } else {
                c29004Dku = new C29004Dku(this, interfaceC09350Kg, 0);
            }
        }
        Object objA00 = c29004Dku.A02;
        C0AY c0ay = C0AY.A02;
        int i3 = c29004Dku.A00;
        if (i3 == 0) {
            C0AX.A01(objA00);
            tdx = new TDX();
            tdx.A00 = c142346lG.mResultSet.getLong(i, 5);
            tdx.A01 = new Location(AnonymousClass001.A0x(), c142346lG.mResultSet.getDouble(i, 2), c142346lG.mResultSet.getDouble(i, 3), -1, c142346lG.mResultSet.getLong(i, 4));
            String strValueOf = String.valueOf(c142346lG.mResultSet.getLong(i, 1));
            tdx.A04 = strValueOf;
            C2N6.A07(strValueOf, "userId");
            c29004Dku.A01 = tdx;
            c29004Dku.A00 = 1;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C0PP.A01;
            C0PP c0pp = new C0PP(C0AV.A02(c29004Dku));
            UserKey userKeyA00 = UserKey.A00(new Long(c142346lG.mResultSet.getLong(i, 1)));
            C30299EHe c30299EHe = (C30299EHe) C273418w.A0D(this.A01);
            C24750yX.A0F(userKeyA00);
            c30299EHe.A03(new C21180ABk(this, c142346lG, c0pp, i), userKeyA00);
            objA00 = c0pp.A00();
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i3 != 1) {
                throw AnonymousClass001.A0N();
            }
            tdx = (TDX) c29004Dku.A01;
            C0AX.A01(objA00);
        }
        String str = (String) objA00;
        tdx.A05 = str;
        C2N6.A07(str, C18M.A00(607));
        tdx.A02 = "";
        return new LiveLocationSharer(tdx);
    }

    @Override // p000X.InterfaceC22098Afg
    public void BDZ(InterfaceC36417HRx interfaceC36417HRx, String str) {
        C24750yX.A0G(str, 0);
        MailboxFeature mailboxFeature = (MailboxFeature) AbstractC29061Hl.A06(this.A00, 65708);
        long jA00 = C8A2.A00(str);
        C22414AlE c22414AlE = new C22414AlE(interfaceC36417HRx, this, 4);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeature, 0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, c22414AlE);
        if (interfaceExecutorC879147rA0P.CtE(new Rz1(17, jA00, mailboxFeature, mailboxFutureImplA06))) {
            return;
        }
        mailboxFutureImplA06.cancel(false);
    }

    @Override // p000X.InterfaceC22098Afg
    public void DJp(InterfaceC36416HRw interfaceC36416HRw, LiveLocationSharer liveLocationSharer, String str) {
        interfaceC36416HRw.onSuccess();
    }
}
