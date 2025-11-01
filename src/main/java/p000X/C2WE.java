package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.montage.model.art.BaseItem;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.facebook.systrace.Systrace;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* renamed from: X.2WE */
/* loaded from: classes2.dex */
public final class C2WE {
    public EffectItem A00;
    public C208729vu A01;
    public Boolean A02;
    public boolean A03;
    public final Context A04;
    public final FbUserSession A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C4GR A0A;
    public final InterfaceC76223ei A0B;
    public final List A0C;
    public final C0K4 A0D;

    public C2WE(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A05 = fbUserSession;
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A04 = contextA00;
        this.A0D = AnonymousClass016.A00(C0RG.A0C, new C61812rB(this, 26));
        this.A06 = C273318u.A00(100770);
        this.A07 = AbstractC29061Hl.A02(fbUserSession, 65611);
        this.A09 = C273518x.A00(16421);
        this.A0C = new ArrayList();
        this.A08 = C273518x.A00(68574);
        this.A0A = new C2WF();
        this.A0B = new C62622sW(this, 13);
    }

    public static final void A00(final C2WE c2we) {
        boolean zIsEmpty = c2we.A0C.isEmpty();
        C78353kW c78353kW = C78343kV.A03;
        if (zIsEmpty) {
            c78353kW.A07("AvatarEffectsLoader", "maybeRestartLoading returns without starting new loading", new Object[0]);
            return;
        }
        c78353kW.A07("AvatarEffectsLoader", "Loading (re)start", new Object[0]);
        C0K4 c0k4 = c2we.A0D;
        ((AbstractC36548HYb) c0k4.getValue()).AEA();
        C201629hV c201629hVA00 = ((C41733Jme) C273418w.A0D(c2we.A06)).A00();
        ((AbstractC36548HYb) c0k4.getValue()).A00 = new C36821iQ() { // from class: X.9CW
            /* JADX WARN: Removed duplicated region for block: B:16:0x0043  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            private final void A00(Throwable th) throws IOException {
                C198619Zv c198619Zv;
                Systrace.A05(32L, "LoadAvatar", 0);
                if (th == null) {
                    th = new UnknownError();
                }
                Integer numValueOf = (!(th instanceof C198619Zv) || (c198619Zv = (C198619Zv) th) == null) ? null : Integer.valueOf(c198619Zv.errorCode);
                if (AbstractC12100Xa.A15(AbstractC16250gj.A1H(0, 100), numValueOf)) {
                    C2WE c2we2 = this.A00;
                    if (numValueOf != null) {
                        boolean z = numValueOf.intValue() != 100;
                        c2we2.A02 = Boolean.valueOf(z);
                        c2we2.A00 = null;
                        c2we2.A03 = true;
                        C208729vu c208729vu = c2we2.A01;
                        if (c208729vu != null) {
                            c208729vu.A00();
                        }
                    }
                }
                C78343kV.A03.A06("AvatarEffectsLoader", "Loading failure: %s", th.toString());
                List list = this.A00.A0C;
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((C4GR) it.next()).C2W(th);
                }
                list.clear();
            }

            @Override // p000X.C36821iQ, p000X.C4G2
            public /* bridge */ /* synthetic */ void CCM(Object obj, Object obj2) throws IOException {
                A00((Throwable) obj2);
            }

            /* JADX WARN: Removed duplicated region for block: B:35:0x009a  */
            @Override // p000X.C36821iQ, p000X.C4G2
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public /* bridge */ /* synthetic */ void CCl(Object obj, Object obj2) throws IOException {
                Throwable thA0P;
                ImmutableList immutableList;
                C21065A0w c21065A0w = (C21065A0w) obj2;
                if (c21065A0w != null) {
                    thA0P = c21065A0w.A02;
                    if (thA0P == null) {
                        LinkedHashMap linkedHashMap = c21065A0w.A03;
                        if (linkedHashMap == null || linkedHashMap.isEmpty()) {
                            thA0P = AnonymousClass001.A0P("Result is empty");
                        } else {
                            Collection collectionValues = linkedHashMap.values();
                            if (collectionValues == null || (immutableList = (ImmutableList) AbstractC12100Xa.A0O(collectionValues)) == null || immutableList.isEmpty()) {
                                thA0P = AnonymousClass001.A0P("No base items are returned.");
                            } else {
                                C4GG c4ggA0e = C18N.A0e(immutableList);
                                while (true) {
                                    if (!c4ggA0e.hasNext()) {
                                        break;
                                    }
                                    BaseItem baseItem = (BaseItem) c4ggA0e.next();
                                    if (baseItem instanceof EffectItem) {
                                        EffectItem effectItem = (EffectItem) baseItem;
                                        if (effectItem != null) {
                                            boolean z = c21065A0w.A00 == EnumC94414bQ.A06;
                                            C78343kV.A03.A07("AvatarEffectsLoader", "Loading success: (isFromNetwork) %b / (effectId) %d / (instanceId) %s", Boolean.valueOf(z), AbstractC165617oR.A0k(effectItem), effectItem.A0W);
                                            Systrace.A05(32L, "LoadAvatar", 0);
                                            C2WE c2we2 = this.A00;
                                            List list = c2we2.A0C;
                                            Iterator it = list.iterator();
                                            while (it.hasNext()) {
                                                ((C4GR) it.next()).C2a(effectItem, z);
                                            }
                                            list.clear();
                                            c2we2.A00 = effectItem;
                                            c2we2.A03 = true;
                                            c2we2.A02 = true;
                                            C208729vu c208729vu = c2we2.A01;
                                            if (c208729vu != null) {
                                                c208729vu.A00();
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                }
                                thA0P = AnonymousClass001.A0P("No Avatar effect item is included in results.");
                            }
                        }
                    }
                }
                A00(thA0P);
            }
        };
        Systrace.A03(32L, "LoadAvatar", 0);
        ((AbstractC36548HYb) c0k4.getValue()).A0A(c201629hVA00);
    }

    public final void A01(C4GR c4gr) {
        C24750yX.A0G(c4gr, 0);
        List list = this.A0C;
        if (list.remove(c4gr) && list.isEmpty()) {
            ((AbstractC36548HYb) this.A0D.getValue()).AEA();
        }
    }

    @NeverInline
    public final void A02(C4GR c4gr) {
        C78343kV.A03.A07("AvatarEffectsLoader", "loadAvatarEffect", C18N.A1Z());
        if (c4gr != null) {
            this.A0C.add(c4gr);
        }
        List list = this.A0C;
        if (list.isEmpty()) {
            list.add(this.A0A);
        }
        A00(this);
    }
}
