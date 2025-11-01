package p000X;

import com.facebook.locationsharing.core.models.LiveLocationSession;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedList;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.K3k, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42331K3k implements HRT, InterfaceC36417HRx {

    /* renamed from: $t */
    public final int f2356$t;
    public final Object A00;
    public final Object A01;

    public C42331K3k(Object obj, Object obj2, int i) {
        this.f2356$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    @Override // p000X.HRT
    public void onError(Throwable th) {
        switch (this.f2356$t) {
            case 0:
                C37744Hvw c37744Hvw = (C37744Hvw) this.A00;
                c37744Hvw.A0E.A00(c37744Hvw);
                C37744Hvw.A04(c37744Hvw, th);
                break;
            case 1:
            case 2:
            case 3:
            default:
                ((HRT) this.A01).onError(th);
                break;
            case 4:
                C24750yX.A0G(this.A01, 1);
                C24750yX.A0C(ImmutableList.m410of());
                break;
            case 5:
                C18960nH.A0E("FiniteLiveLocationSendingEngine", "GetAllLiveLocationsSessions onError");
                break;
            case 6:
                C18960nH.A0Q("ShareLocationRequestHandler", th, AbstractC22351AkC.A00(311));
                GSH.A02(FN3.A0T, (AbstractC62992t9) this.A01);
                break;
        }
    }

    @Override // p000X.InterfaceC36417HRx
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) throws JSONException {
        switch (this.f2356$t) {
            case 0:
                int iOrdinal = ((FKK) obj).ordinal();
                if (iOrdinal == 1) {
                    C37744Hvw c37744Hvw = (C37744Hvw) this.A00;
                    c37744Hvw.A0E.A00(c37744Hvw);
                    break;
                } else if (iOrdinal == 2) {
                    C37744Hvw c37744Hvw2 = (C37744Hvw) this.A00;
                    c37744Hvw2.A0E.A01((C37744Hvw) this.A01, C0RG.A01, c37744Hvw2.A0L, false);
                    break;
                }
                break;
            case 1:
                LiveLocationSession liveLocationSession = (LiveLocationSession) obj;
                C42339K3s c42339K3s = (C42339K3s) this.A00;
                InterfaceC44516Kxy interfaceC44516Kxy = c42339K3s.A03;
                if (interfaceC44516Kxy instanceof AbstractC42502KAa) {
                    String str = c42339K3s.A05;
                    String str2 = liveLocationSession.A07;
                    Preconditions.checkNotNull(str2);
                    ((AbstractC42502KAa) interfaceC44516Kxy).A03(EnumC32492FMk.STARTED, str, str2, liveLocationSession.A08, liveLocationSession.A04, liveLocationSession.A03, c42339K3s.A06);
                }
                c42339K3s.A02.DJo(new C42329K3i(this, liveLocationSession, 1), liveLocationSession);
                break;
            case 2:
                new C42329K3i(this, new LinkedList((ImmutableCollection) obj), 2).onSuccess();
                break;
            case 3:
                ImmutableCollection immutableCollection = (ImmutableCollection) obj;
                if (!immutableCollection.isEmpty()) {
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                    C4GG it = immutableCollection.iterator();
                    while (it.hasNext()) {
                        LiveLocationSession liveLocationSession2 = (LiveLocationSession) it.next();
                        C24750yX.A0G(liveLocationSession2, 0);
                        int i = liveLocationSession2.A00;
                        if (i == -1 || i == -2) {
                            arrayListA0t.add(liveLocationSession2);
                        } else {
                            arrayListA0t2.add(liveLocationSession2);
                        }
                    }
                    C42338K3r c42338K3r = (C42338K3r) this.A00;
                    InterfaceC44515Kxx interfaceC44515Kxx = c42338K3r.A00;
                    if (interfaceC44515Kxx != null && !arrayListA0t.isEmpty()) {
                        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) arrayListA0t);
                        interfaceC44515Kxx.DJA((InterfaceC36416HRw) this.A01, c42338K3r.A03, immutableListCopyOf);
                    }
                    InterfaceC44515Kxx interfaceC44515Kxx2 = c42338K3r.A01;
                    if (interfaceC44515Kxx2 != null && !arrayListA0t2.isEmpty()) {
                        ImmutableList immutableListCopyOf2 = ImmutableList.copyOf((Collection) arrayListA0t2);
                        interfaceC44515Kxx2.DJA((InterfaceC36416HRw) this.A01, c42338K3r.A03, immutableListCopyOf2);
                    }
                }
                ((InterfaceC36416HRw) this.A01).onSuccess();
                break;
            case 4:
                ImmutableCollection immutableCollection2 = (ImmutableCollection) obj;
                C24750yX.A0G(immutableCollection2, 0);
                Object obj2 = this.A01;
                C4GG c4ggA0e = C18N.A0e(immutableCollection2);
                while (c4ggA0e.hasNext()) {
                    Object next = c4ggA0e.next();
                    C24750yX.A0F(next);
                    C24750yX.A0G(next, 0);
                }
                C4GG c4ggA0e2 = C18N.A0e(immutableCollection2);
                while (c4ggA0e2.hasNext()) {
                    Object next2 = c4ggA0e2.next();
                    C24750yX.A0F(next2);
                    C24750yX.A0G(next2, 0);
                }
                C24750yX.A0G(obj2, 1);
                break;
            case 5:
                if (!((AbstractCollection) obj).isEmpty()) {
                    C41699Jm1 c41699Jm1 = (C41699Jm1) this.A00;
                    C117245fE c117245fE = (C117245fE) ECG.A0t(c41699Jm1.A05.A01.A00);
                    AbstractC272018e.A09(c117245fE.A01, 82532);
                    Integer num = C0RG.A0N;
                    C117245fE.A00(c117245fE, num);
                    c41699Jm1.A06 = num;
                    C41699Jm1.A00(c41699Jm1);
                    break;
                }
                break;
            default:
                LiveLocationSession liveLocationSession3 = (LiveLocationSession) obj;
                AbstractC40987JaH abstractC40987JaH = ((C38823Iad) this.A00).A03;
                if (!abstractC40987JaH.A02 || abstractC40987JaH.A01) {
                    abstractC40987JaH.A01();
                    abstractC40987JaH.A02 = true;
                }
                try {
                    JSONObject jSONObjectA15 = AnonymousClass001.A15();
                    jSONObjectA15.put("success", true);
                    jSONObjectA15.put("session_id", liveLocationSession3.A08);
                    ((AbstractC62992t9) this.A01).set(GSH.success(jSONObjectA15.toString()));
                    break;
                } catch (JSONException e) {
                    C18960nH.A0Q("ShareLocationRequestHandler", e, ECE.A00(306));
                    GSH.A02(FN3.A0U, (AbstractC62992t9) this.A01);
                    return;
                }
                break;
        }
    }
}
