package com.facebook.fbavatar.config;

import com.facebook.auth.usersession.FbUserSession;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Deprecated;
import p000X.AbstractC07270Ab;
import p000X.AbstractC42681u7;
import p000X.AbstractC43031uk;
import p000X.AbstractC45281yp;
import p000X.AbstractC63382tr;
import p000X.AnonymousClass001;
import p000X.AnonymousClass016;
import p000X.AnonymousClass189;
import p000X.C07370Ao;
import p000X.C07380Ap;
import p000X.C08O;
import p000X.C0AW;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Am;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C0VW;
import p000X.C0WC;
import p000X.C141286jJ;
import p000X.C141296jK;
import p000X.C141316jM;
import p000X.C141326jN;
import p000X.C141366jS;
import p000X.C186568qF;
import p000X.C186608qJ;
import p000X.C22401Al1;
import p000X.C24750yX;
import p000X.C44832L7p;
import p000X.C7N3;
import p000X.C8q0;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC12030Wt;
import p000X.InterfaceC162157iH;
import p000X.InterfaceC17500kW;

/* loaded from: classes4.dex */
public final class AvatarConfigRepository {
    public C141366jS A00;
    public final FbUserSession A01;
    public final List A02;
    public final C0K4 A03;
    public final InterfaceC17500kW A04;
    public final InterfaceC17500kW A05;
    public final InterfaceC17500kW A06;
    public final InterfaceC12030Wt A07;
    public final C0WC A08;
    public final List A09;
    public final AtomicBoolean A0A;
    public volatile boolean A0B;

    public AvatarConfigRepository(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A01 = fbUserSession;
        this.A02 = new ArrayList();
        this.A09 = new ArrayList();
        this.A03 = AnonymousClass016.A01(new C186568qF(this, 12));
        this.A0A = new AtomicBoolean(false);
        C0VW c0vwA00 = AbstractC07270Ab.A00(C141286jJ.A00);
        this.A08 = c0vwA00;
        this.A06 = new C22401Al1(new AnonymousClass189(new C08O(C141296jK.class), c0vwA00, 3), 0);
        C07370Ao c07370AoA00 = C0Am.A00(C0RG.A00, 0, 0);
        this.A07 = c07370AoA00;
        this.A05 = new C07380Ap(null, c07370AoA00);
        this.A04 = new C22401Al1(c0vwA00, 1);
        C141316jM c141316jM = (C141316jM) this.A03.getValue();
        c141316jM.A00 = new C141326jN(this);
        c141316jM.A00(new C186608qJ(c141316jM, 1));
        AbstractC45281yp.A00(c141316jM.A01, c141316jM.A02);
    }

    public static final void A00(AvatarConfigRepository avatarConfigRepository, boolean z) {
        ArrayList arrayList = new ArrayList();
        List list = avatarConfigRepository.A09;
        synchronized (list) {
            arrayList.addAll(list);
            list.clear();
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((InterfaceC162157iH) it.next()).CYE(z);
        }
        arrayList.clear();
        avatarConfigRepository.A0A.set(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A01(InterfaceC09350Kg interfaceC09350Kg) throws Throwable {
        C8q0 c8q0;
        boolean z;
        String str;
        if (interfaceC09350Kg instanceof C8q0) {
            c8q0 = (C8q0) interfaceC09350Kg;
            if (c8q0.f424$t == 1) {
                int i = c8q0.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c8q0.A00 = i - Integer.MIN_VALUE;
                } else {
                    c8q0 = new C8q0(this, interfaceC09350Kg, 1);
                }
            }
        }
        Object objA00 = c8q0.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c8q0.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            C7N3 c7n3 = (C7N3) this.A08.getValue();
            if (c7n3 instanceof C141296jK) {
                C141366jS c141366jS = ((C141296jK) c7n3).A00;
                if (c141366jS == null || (str = c141366jS.A04) == null) {
                    z = true;
                } else {
                    int length = str.length();
                    z = false;
                    if (length == 0) {
                    }
                }
                return Boolean.valueOf(!z);
            }
            AbstractC63382tr abstractC63382trA02 = AbstractC43031uk.A02(C0RG.A00);
            C44832L7p c44832L7p = new C44832L7p(this, null, 49);
            c8q0.A00 = 1;
            objA00 = AbstractC42681u7.A00(c8q0, abstractC63382trA02, c44832L7p);
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA00);
        }
        return ((C0AW) objA00).value;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0014  */
    @Deprecated(message = "Use fetchHasAvatarAsync instead")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A02(InterfaceC162157iH interfaceC162157iH) {
        boolean z;
        List list = this.A09;
        synchronized (list) {
            list.add(interfaceC162157iH);
        }
        if (this.A0B) {
            C141366jS c141366jS = this.A00;
            if (c141366jS != null) {
                z = c141366jS.A04 != null;
            }
            A00(this, z);
        }
    }
}
