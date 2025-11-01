package com.facebook.rtc.expression.activities.effect;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.expression.effect.interactive.metadata.InteractiveEffectMetadata;
import com.facebook.messaging.montage.model.art.BaseItem;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.facebook.rtcactivity.RtcActivity;
import com.facebook.rtcactivity.interfaces.Version;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.Map;
import p000X.AGZ;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165647oU;
import p000X.AbstractC200779fq;
import p000X.AbstractC201999iE;
import p000X.AbstractC272018e;
import p000X.AbstractC29061Hl;
import p000X.AbstractC79973nY;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0K8;
import p000X.C0M4;
import p000X.C0OO;
import p000X.C0RG;
import p000X.C123995sc;
import p000X.C175488Hc;
import p000X.C18N;
import p000X.C18Q;
import p000X.C1917391q;
import p000X.C198629Zw;
import p000X.C1Ae;
import p000X.C1C7;
import p000X.C209399xV;
import p000X.C21153AAj;
import p000X.C24080wt;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C49W;
import p000X.C4GG;
import p000X.C80023nd;
import p000X.C80113nm;
import p000X.C8I3;
import p000X.C8I5;
import p000X.C8I7;
import p000X.C8JG;
import p000X.C9Y2;
import p000X.HTL;
import p000X.InterfaceC21872Abr;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class RtcEffectActivityBuilder {
    public static final /* synthetic */ C0K8[] $$delegatedProperties = {new C24080wt(RtcEffectActivityBuilder.class, "effectActivityBroadcaster", "<v#0>", 0)};
    public final C0M4 effectActivityProvider;
    public InterfaceC21872Abr interactiveEffectRequestCallback;
    public final C1Ae kinjector;

    public RtcEffectActivityBuilder(C1Ae c1Ae) {
        C24750yX.A0G(c1Ae, 1);
        this.kinjector = c1Ae;
        this.effectActivityProvider = AbstractC165647oU.A0L(c1Ae, 736);
    }

    public static final /* synthetic */ C1917391q access$buildActivity$lambda$0(C273418w c273418w) {
        return (C1917391q) C273418w.A0D(c273418w);
    }

    public static final C1917391q buildActivity$lambda$0(C273418w c273418w) {
        return (C1917391q) C273418w.A0D(c273418w);
    }

    public static /* synthetic */ void getInteractiveEffectRequestCallback$annotations() {
    }

    public ListenableFuture buildActivity(FbUserSession fbUserSession, String str, Version version, String str2, Map map) {
        EffectItem effectItem;
        C80023nd c80023ndA0u;
        C24750yX.A0G(fbUserSession, 0);
        C18Q.A0J(1, str, version, str2, map);
        AbstractC272018e.A09(this.kinjector.A00.A00, 66454);
        C273418w c273418wA01 = AbstractC29061Hl.A01(this.kinjector.A00.A00, fbUserSession, 67691);
        SettableFuture settableFutureA0f = C18N.A0f();
        Object obj = map.get("name");
        C0OO.A00(obj);
        String str3 = (String) obj;
        String strA0t = AbstractC93744aC.A0t("raw_effect_id", map);
        if (!C123995sc.A00()) {
            String strA00 = AbstractC201999iE.A00(C0RG.A0Y);
            C198629Zw c198629Zw = new C198629Zw();
            c198629Zw.message = strA00;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            settableFutureA0f.setException(c198629Zw);
            return settableFutureA0f;
        }
        Iterator itA0z = C18N.A0z(((AGZ) AbstractC93754aD.A0m(this.kinjector, fbUserSession, 67077)).A00());
        while (itA0z.hasNext()) {
            ((RtcActivity) C18N.A0o(itA0z)).finish();
        }
        C0M4 c0m4 = c273418wA01.A00;
        C4GG c4ggA0e = C18N.A0e(C175488Hc.A00((C175488Hc) c0m4.get()).A05());
        while (true) {
            if (!c4ggA0e.hasNext()) {
                effectItem = null;
                break;
            }
            effectItem = (EffectItem) c4ggA0e.next();
            String str4 = ((BaseItem) effectItem).A09;
            if ((str4 != null && str4.equals(strA0t)) || C24750yX.areEqual(effectItem.A0X, str3)) {
                break;
            }
        }
        if (!((C49W) AbstractC93754aD.A0m(this.kinjector, fbUserSession, 65713)).BYq()) {
            settableFutureA0f.set(null);
            return settableFutureA0f;
        }
        C80113nm c80113nmA00 = AbstractC79973nY.A00();
        if (c80113nmA00 != null && (c80023ndA0u = AbstractC165607oQ.A0u(c80113nmA00)) != null && C8JG.A00(c80023ndA0u).A00()) {
            settableFutureA0f.set(null);
            return settableFutureA0f;
        }
        if (((C8I7) AbstractC93754aD.A0m(this.kinjector, fbUserSession, 66475)).A0F()) {
            settableFutureA0f.set(null);
            return settableFutureA0f;
        }
        C273418w c273418wA012 = AbstractC29061Hl.A01(this.kinjector.A00.A00, fbUserSession, 66495);
        C175488Hc c175488Hc = (C175488Hc) c0m4.get();
        if (effectItem == null) {
            c175488Hc.A06(new C209399xV(C8I5.A0B, C9Y2.A03, AbstractC165607oQ.A0y(new EnumMap(C8I3.class)), null, strA0t));
            C1917391q c1917391q = (C1917391q) C273418w.A0D(c273418wA012);
            Integer num = C0RG.A01;
            C24750yX.A0G(num, 0);
            Iterator it = c1917391q.A01.iterator();
            while (it.hasNext()) {
                ((AbstractC200779fq) it.next()).A00(num, str, null);
            }
            String strA002 = AbstractC201999iE.A00(C0RG.A0u);
            C198629Zw c198629Zw2 = new C198629Zw();
            c198629Zw2.message = strA002;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            settableFutureA0f.setException(c198629Zw2);
            return settableFutureA0f;
        }
        if (c175488Hc.A0C(effectItem)) {
            C21153AAj c21153AAj = new C21153AAj(fbUserSession, c273418wA012, effectItem, this, settableFutureA0f, str, str2, str3, strA0t);
            this.interactiveEffectRequestCallback = c21153AAj;
            C1C7.A03(this.kinjector.A00.A00, fbUserSession, 66438);
            effectItem.A01();
            C1917391q c1917391q2 = (C1917391q) C273418w.A0D(c21153AAj.A01);
            EffectItem effectItem2 = c21153AAj.A02;
            InteractiveEffectMetadata interactiveEffectMetadata = effectItem2.A0F;
            if (interactiveEffectMetadata == null) {
                throw AnonymousClass001.A0O();
            }
            C24750yX.A0G(interactiveEffectMetadata.A00, 0);
            Iterator it2 = c1917391q2.A01.iterator();
            while (it2.hasNext()) {
                it2.next();
            }
            c21153AAj.A04.set(((HTL) c21153AAj.A03.effectActivityProvider.get()).A09((Context) AbstractC272018e.A05(66026), c21153AAj.A00, effectItem2, c21153AAj.A06, (String) AbstractC272018e.A05(66270), c21153AAj.A05, c21153AAj.A07, c21153AAj.A08));
            return settableFutureA0f;
        }
        ((C175488Hc) c0m4.get()).A0A(C8I5.A06, effectItem, true);
        C1917391q c1917391q3 = (C1917391q) C273418w.A0D(c273418wA012);
        Integer num2 = C0RG.A00;
        InteractiveEffectMetadata interactiveEffectMetadata2 = effectItem.A0F;
        if (interactiveEffectMetadata2 == null) {
            throw AnonymousClass001.A0O();
        }
        String str5 = interactiveEffectMetadata2.A00;
        C24750yX.A0G(num2, 0);
        Iterator it3 = c1917391q3.A01.iterator();
        while (it3.hasNext()) {
            ((AbstractC200779fq) it3.next()).A00(num2, str, str5);
        }
        String strA003 = AbstractC201999iE.A00(C0RG.A15);
        C198629Zw c198629Zw3 = new C198629Zw();
        c198629Zw3.message = strA003;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        settableFutureA0f.setException(c198629Zw3);
        return settableFutureA0f;
    }
}
