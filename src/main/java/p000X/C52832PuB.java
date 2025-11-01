package p000X;

import android.os.Handler;
import android.os.HandlerThread;
import com.facebook.mobileconfig.init.MobileConfigSessionlessInit;
import com.facebook.stash.core.Stash;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import redex.C$StoreFenceHelper;

/* renamed from: X.PuB */
/* loaded from: classes10.dex */
public final class C52832PuB {
    public Handler A00;
    public HandlerThread A01;
    public Stash A02;
    public C96274f8 A03;
    public HashSet A04;
    public List A05;
    public List A06;
    public AtomicReference A07;

    public final void A00(C96224f2 c96224f2, EnumC96304fB enumC96304fB, String str) {
        C24750yX.A0G(c96224f2, 1);
        Integer numA01 = enumC96304fB.A01();
        if (numA01 != C0RG.A01 && numA01 != C0RG.A0C) {
            C18960nH.A0F("FOASignalStore", AnonymousClass001.A0Z(enumC96304fB, "Incorrect signal event type for event: ", AnonymousClass001.A0k()));
        }
        String strA0o = AbstractC10760Rg.A0o(enumC96304fB.name(), QAU.A00(c96224f2.A00), c96224f2.A01, ':', ':');
        try {
            C24750yX.A0C(C17980lP.A00);
            long jCurrentTimeMillis = System.currentTimeMillis();
            AtomicReference atomicReference = this.A07;
            Map map = (Map) atomicReference.get();
            Map mapA12 = C18N.A12(strA0o, map);
            if (mapA12 == null) {
                mapA12 = C18N.A10();
            }
            String strA0c = AnonymousClass001.A0c("timestamp", mapA12);
            long j = jCurrentTimeMillis - (strA0c != null ? Long.parseLong(strA0c) : 0L);
            int iOrdinal = enumC96304fB.ordinal();
            int i = MobileConfigSessionlessInit.SYNC_UPDATE_WAIT_TIME_MS;
            if (iOrdinal == 29) {
                i = 0;
            }
            if (j > i) {
                mapA12.put("data", str);
                mapA12.put("timestamp", String.valueOf(jCurrentTimeMillis));
                map.put(strA0o, mapA12);
                atomicReference.set(map);
            }
            Iterator itA0z = C18N.A0z(this.A04);
            while (itA0z.hasNext()) {
                QXV qxv = (QXV) C18N.A0o(itA0z);
                qxv.A00.Chn(new RV9(qxv, c96224f2, enumC96304fB, str));
            }
        } catch (IOException unused) {
        }
    }

    public final void A01(C96224f2 c96224f2, EnumC96304fB enumC96304fB, String str) {
        if (this.A06 == null) {
            ArrayList arrayListA0e = AbstractC12100Xa.A0e(this.A05, C24750yX.A07(new Pb4(AbstractC96264f7.A00())));
            ArrayList arrayListA1R = AnonymousClass177.A1R(arrayListA0e);
            Iterator it = arrayListA0e.iterator();
            while (it.hasNext()) {
                AbstractC50920Oh2 abstractC50920Oh2 = (AbstractC50920Oh2) it.next();
                C24750yX.A0G(abstractC50920Oh2, 1);
                C52488PoF c52488PoF = new C52488PoF();
                c52488PoF.A00 = abstractC50920Oh2;
                c52488PoF.A01 = AnonymousClass001.A0w();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA1R.add(c52488PoF);
            }
            this.A06 = arrayListA1R;
        }
        Integer numA01 = enumC96304fB.A01();
        if (numA01 != C0RG.A00 && numA01 != C0RG.A0C) {
            C18960nH.A0F("FOASignalStore", AnonymousClass001.A0Z(enumC96304fB, "Incorrect signal event type for event: ", AnonymousClass001.A0k()));
        }
        C52817Ptv c52817Ptv = new C52817Ptv();
        c52817Ptv.A01 = this;
        c52817Ptv.A00 = c96224f2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00.post(new RVU(c96224f2, enumC96304fB, this, c52817Ptv, str));
    }
}
