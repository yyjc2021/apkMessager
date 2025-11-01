package com.facebook.messaging.cuckoo.threadcreation.mvvm.model;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.cuckoo.apimanager.CuckooApiManager;
import com.facebook.messaging.cuckoo.apimanager.CuckooApiManager$fetchThirdPartyContact$2;
import java.util.List;
import p000X.AbstractC22353AkE;
import p000X.AbstractC42681u7;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0WC;
import p000X.C0WF;
import p000X.C17700kr;
import p000X.C22451Alr;
import p000X.C22938AuA;
import p000X.C23941BRs;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C29005Dkv;
import p000X.C29054DmG;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC12030Wt;
import p000X.InterfaceC17500kW;
import p000X.InterfaceC43091uq;

/* loaded from: classes6.dex */
public final class InteropAppRepository {
    public FbUserSession A00;
    public C273418w A01;
    public InterfaceC43091uq A02;
    public InterfaceC17500kW A03;
    public C0WC A04;
    public C0WF A05;

    /* JADX WARN: Removed duplicated region for block: B:40:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(String str, InterfaceC09350Kg interfaceC09350Kg, int i) throws Throwable {
        C29005Dkv c29005Dkv;
        InteropAppRepository interopAppRepository;
        String str2 = str;
        int i2 = i;
        if (C29005Dkv.A01(1, interfaceC09350Kg)) {
            c29005Dkv = (C29005Dkv) interfaceC09350Kg;
            int i3 = c29005Dkv.A01;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c29005Dkv.A01 = i3 - Integer.MIN_VALUE;
            } else {
                c29005Dkv = new C29005Dkv(this, interfaceC09350Kg, 1);
            }
        }
        Object objA00 = c29005Dkv.A04;
        C0AY c0ay = C0AY.A02;
        int i4 = c29005Dkv.A01;
        if (i4 == 0) {
            C0AX.A01(objA00);
            CuckooApiManager cuckooApiManager = (CuckooApiManager) C273418w.A0D(this.A01);
            c29005Dkv.A02 = this;
            c29005Dkv.A03 = str;
            c29005Dkv.A00 = i;
            c29005Dkv.A01 = 1;
            objA00 = AbstractC42681u7.A00(c29005Dkv, AbstractC22353AkE.A14(), new CuckooApiManager$fetchThirdPartyContact$2(cuckooApiManager, str2, null, i2, true));
            if (objA00 != c0ay) {
                interopAppRepository = this;
            }
        }
        if (i4 != 1) {
            if (i4 != 2) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA00);
            return objA00;
        }
        i2 = c29005Dkv.A00;
        str2 = (String) c29005Dkv.A03;
        interopAppRepository = (InteropAppRepository) c29005Dkv.A02;
        C0AX.A01(objA00);
        if (!AnonymousClass001.A1U(objA00)) {
            return null;
        }
        List listA07 = C24750yX.A07(new C23941BRs(str2, i2, 0));
        C17700kr c17700kr = C17700kr.A00;
        Object objA0D = C273418w.A0D(interopAppRepository.A01);
        c29005Dkv.A02 = null;
        c29005Dkv.A03 = null;
        c29005Dkv.A01 = 2;
        Object objA002 = AbstractC42681u7.A00(c29005Dkv, AbstractC22353AkE.A14(), new C22938AuA(objA0D, c17700kr, listA07, (InterfaceC09350Kg) null, 38));
        return objA002 != c0ay ? objA002 : c0ay;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A01(InterfaceC09350Kg interfaceC09350Kg) {
        C22451Alr c22451AlrA00;
        InterfaceC12030Wt interfaceC12030Wt;
        if (C22451Alr.A01(17, interfaceC09350Kg)) {
            c22451AlrA00 = (C22451Alr) interfaceC09350Kg;
            int i = c22451AlrA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22451AlrA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c22451AlrA00 = C22451Alr.A00(this, interfaceC09350Kg, 17);
            }
        }
        Object objA01 = c22451AlrA00.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c22451AlrA00.A00;
        if (i2 == 0) {
            C0AX.A01(objA01);
            interfaceC12030Wt = this.A04;
            Object objA0D = C273418w.A0D(this.A01);
            c22451AlrA00.A01 = interfaceC12030Wt;
            c22451AlrA00.A00 = 1;
            objA01 = C29054DmG.A01(objA0D, c22451AlrA00, AbstractC22353AkE.A14(), 1);
            if (objA01 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            interfaceC12030Wt = (InterfaceC12030Wt) c22451AlrA00.A01;
            C0AX.A01(objA01);
        }
        if (objA01 == null) {
            objA01 = C17700kr.A00;
        }
        interfaceC12030Wt.DG3(objA01);
        return C0Es.A00;
    }
}
