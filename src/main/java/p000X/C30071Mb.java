package p000X;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.facebook.papaya.hash.DefaultHasher;
import com.facebook.papaya.mldw.Event;
import com.facebook.papaya.mldw.Host;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.collect.ImmutableMap;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1Mb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C30071Mb implements InterfaceC877246m {
    public C1UG A00;
    public final Context A01;
    public final C1MK A02;
    public final AnonymousClass471 A03;
    public final InterfaceC881148p A04;
    public final C4J7 A05;
    public final InterfaceC90324Jj A06;
    public final InterfaceC90324Jj A07;
    public final C1MP A08;
    public final C29921Ll A09;
    public final InterfaceC76433fJ A0A;
    public final Class A0B;
    public final boolean A0C;
    public final InterfaceC88444Ad A0D;
    public final HandlerC30211Mq A0E;

    /* JADX WARN: Type inference failed for: r0v9, types: [X.1Mq] */
    public C30071Mb(Context context, C1MK c1mk, InterfaceC88444Ad interfaceC88444Ad, AnonymousClass471 anonymousClass471, InterfaceC881148p interfaceC881148p, C4J7 c4j7, InterfaceC90324Jj interfaceC90324Jj, InterfaceC90324Jj interfaceC90324Jj2, C1MP c1mp, final C1LM c1lm, C29921Ll c29921Ll, InterfaceC76433fJ interfaceC76433fJ, Class cls, boolean z) {
        this.A01 = context;
        this.A02 = c1mk;
        this.A0B = cls;
        this.A0A = interfaceC76433fJ;
        this.A09 = c29921Ll;
        this.A03 = anonymousClass471;
        this.A0D = interfaceC88444Ad;
        this.A04 = interfaceC881148p;
        this.A05 = c4j7;
        this.A07 = interfaceC90324Jj;
        this.A06 = interfaceC90324Jj2;
        this.A0C = z;
        this.A08 = c1mp;
        final Looper looper = C30081Mc.A00(context).A04(this.A0B.getName()).AJW("Analytics2-EventProcessorProxy", 0).getLooper();
        if (looper == null) {
            throw AnonymousClass001.A0J("Event Proxy HandlerThread is not started.");
        }
        this.A0E = new Handler(looper, this, c1lm) { // from class: X.1Mq
            public boolean A00 = false;
            public final C1LM A01;
            public final /* synthetic */ C30071Mb A02;

            {
                this.A01 = c1lm;
            }

            /* JADX WARN: Removed duplicated region for block: B:112:0x0210  */
            /* JADX WARN: Removed duplicated region for block: B:84:0x012b  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            private void A00(C1UH c1uh, int i) throws Exception {
                C1UG c1ug;
                C1PK c1pk;
                String str;
                String str2;
                ImmutableMap immutableMap;
                ImmutableMap immutableMap2;
                String str3;
                String str4;
                if (!this.A00) {
                    synchronized (this) {
                        C1LM c1lm2 = this.A01;
                        if (c1lm2 != null && !this.A00) {
                            AbstractC12320Yq.A01("doWaitForColdStartCompletion");
                            synchronized (c1lm2) {
                                CountDownLatch countDownLatch = c1lm2.A01;
                                if (countDownLatch.getCount() > 0) {
                                    InterfaceC88614Az interfaceC88614Az = (InterfaceC88614Az) c1lm2.A00.get();
                                    RunnableC31511Ub runnableC31511Ub = new RunnableC31511Ub(countDownLatch);
                                    Integer num = C0RG.A01;
                                    interfaceC88614Az.DDo(num, num, runnableC31511Ub, "ColdStartCompletedLock-waitForInitialized");
                                    boolean z2 = false;
                                    while (true) {
                                        try {
                                            countDownLatch.await();
                                            break;
                                        } catch (InterruptedException unused) {
                                            z2 = true;
                                        } catch (Throwable th) {
                                            if (z2) {
                                                AnonymousClass001.A16();
                                            }
                                            throw th;
                                        }
                                    }
                                    if (z2) {
                                        AnonymousClass001.A16();
                                    }
                                }
                            }
                            AbstractC12330Yr.A00();
                        }
                        this.A00 = true;
                    }
                }
                C30071Mb c30071Mb = this.A02;
                C29921Ll c29921Ll2 = c30071Mb.A09;
                final int i2 = 0;
                if (c29921Ll2 != null && c29921Ll2.A03) {
                    final String str5 = c1uh.A09;
                    final String str6 = c1uh.A0A;
                    C06T c06t = c1uh.A07;
                    Set set = c29921Ll2.A02;
                    if (set.contains(str5) || c29921Ll2.A01.contains(str5)) {
                        final C3L2 c3l2 = (C3L2) c29921Ll2.A00.get();
                        final int i3 = 1;
                        C3L2.A00(c3l2, "event.federated.required", str5, str6);
                        if (C273418w.A0D(c3l2.A02) == null) {
                            C18960nH.A0E("MLDWFalcoHost", "Got null MLDW host for Falco");
                            str3 = "event.federated.not_processed.falco_mldw_host.null";
                        } else {
                            C48042Msc c48042Msc = (C48042Msc) C273418w.A0D(c3l2.A00);
                            synchronized (c48042Msc.A02) {
                                immutableMap = c48042Msc.A01;
                            }
                            if (immutableMap.containsKey(str5)) {
                                Host host = (Host) C273418w.A0D(c3l2.A02);
                                C48042Msc c48042Msc2 = (C48042Msc) C273418w.A0D(c3l2.A00);
                                synchronized (c48042Msc2.A02) {
                                    immutableMap2 = c48042Msc2.A01;
                                }
                                C1E6.A0D(new C4LW(c3l2, str5, str6, i3) { // from class: X.3VD

                                    /* renamed from: $t */
                                    public final int f326$t;
                                    public final Object A00;
                                    public final String A01;
                                    public final String A02;

                                    {
                                        this.f326$t = i3;
                                        this.A01 = str5;
                                        this.A00 = c3l2;
                                        this.A02 = str6;
                                    }

                                    @Override // p000X.C4LW
                                    public void onFailure(Throwable th2) {
                                        C3L2 c3l22;
                                        String str7;
                                        String str8;
                                        int i4 = this.f326$t;
                                        C24750yX.A0G(th2, 0);
                                        String str9 = this.A01;
                                        Object[] objArr = {str9};
                                        if (i4 != 0) {
                                            C18960nH.A0K("MLDWFalcoHost", "Failed to register event %s in MLDW", th2, objArr);
                                            c3l22 = (C3L2) this.A00;
                                            str7 = this.A02;
                                            str8 = "event.federated.not_processed.register.failed";
                                        } else {
                                            C18960nH.A0K("MLDWFalcoHost", "Failed to log event %s to MLDW", th2, objArr);
                                            c3l22 = (C3L2) this.A00;
                                            str7 = this.A02;
                                            str8 = "event.federated.not_processed.persist.failed";
                                        }
                                        C3L2.A00(c3l22, str8, str9, str7);
                                    }

                                    @Override // p000X.C4LW
                                    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
                                        int i4 = this.f326$t;
                                        String str7 = this.A01;
                                        C3L2.A00((C3L2) this.A00, i4 != 0 ? "event.federated.registered" : "event.federated.persisted", str7, this.A02);
                                    }
                                }, host.registerFeatures(str5, C18P.A03((Number) immutableMap2.get(str5))));
                                ImmutableMap.Builder builderA0O = C18O.A0O();
                                Object objA0F = c06t.A0F("extra");
                                if (objA0F instanceof C06T) {
                                    C06T c06t2 = (C06T) objA0F;
                                    int i4 = c06t2.A00;
                                    for (int i5 = 0; i5 < i4; i5++) {
                                        String strA0G = c06t2.A0G(i5);
                                        C24750yX.A0C(strA0G);
                                        C3L2.A01(builderA0O, c06t2.A0E(i5), str5, strA0G);
                                    }
                                } else if (objA0F instanceof String) {
                                    try {
                                        JSONObject jSONObjectA18 = C18N.A18((String) objA0F);
                                        Iterator<String> itKeys = jSONObjectA18.keys();
                                        C24750yX.A0C(itKeys);
                                        while (itKeys.hasNext()) {
                                            String strA0h = AnonymousClass001.A0h(itKeys);
                                            Object obj = jSONObjectA18.get(strA0h);
                                            C24750yX.A0F(strA0h);
                                            C3L2.A01(builderA0O, obj, str5, strA0h);
                                        }
                                    } catch (JSONException e) {
                                        C18960nH.A0K("MLDWFalcoHost", "Failed to deserialize string-based extras for event: %s", e, str5);
                                        C3L2.A00(c3l2, "event.federated.not_processed.deserialize.failed", str5, str6);
                                    }
                                } else {
                                    C18960nH.A0N("MLDWFalcoHost", "Event %s has null or invalid extras value!", str5);
                                    C3L2.A00(c3l2, "event.federated.not_processed.invalid_extras", str5, str6);
                                }
                                Host host2 = (Host) C273418w.A0D(c3l2.A02);
                                Event event = Event.$redex_init_class;
                                C1E6.A0D(new C4LW(c3l2, str5, str6, i2) { // from class: X.3VD

                                    /* renamed from: $t */
                                    public final int f326$t;
                                    public final Object A00;
                                    public final String A01;
                                    public final String A02;

                                    {
                                        this.f326$t = i2;
                                        this.A01 = str5;
                                        this.A00 = c3l2;
                                        this.A02 = str6;
                                    }

                                    @Override // p000X.C4LW
                                    public void onFailure(Throwable th2) {
                                        C3L2 c3l22;
                                        String str7;
                                        String str8;
                                        int i42 = this.f326$t;
                                        C24750yX.A0G(th2, 0);
                                        String str9 = this.A01;
                                        Object[] objArr = {str9};
                                        if (i42 != 0) {
                                            C18960nH.A0K("MLDWFalcoHost", "Failed to register event %s in MLDW", th2, objArr);
                                            c3l22 = (C3L2) this.A00;
                                            str7 = this.A02;
                                            str8 = "event.federated.not_processed.register.failed";
                                        } else {
                                            C18960nH.A0K("MLDWFalcoHost", "Failed to log event %s to MLDW", th2, objArr);
                                            c3l22 = (C3L2) this.A00;
                                            str7 = this.A02;
                                            str8 = "event.federated.not_processed.persist.failed";
                                        }
                                        C3L2.A00(c3l22, str8, str9, str7);
                                    }

                                    @Override // p000X.C4LW
                                    public /* bridge */ /* synthetic */ void onSuccess(Object obj2) {
                                        int i42 = this.f326$t;
                                        String str7 = this.A01;
                                        C3L2.A00((C3L2) this.A00, i42 != 0 ? "event.federated.registered" : "event.federated.persisted", str7, this.A02);
                                    }
                                }, host2.log(new Event(DefaultHasher.nativeHash(str5), builderA0O.build())));
                                if (!c29921Ll2.A01.contains(str5)) {
                                    C30071Mb.A00(c30071Mb, c06t, "event.filters.fully_federated_event", str5, str6);
                                    c06t.A02();
                                    return;
                                }
                                str4 = set.contains(str5) ? "event.filters.partially_federated_event" : "event.filters.not_federated";
                            } else {
                                C18960nH.A0N("MLDWFalcoHost", "Cannot find Falco event %s's version in the MLDW server", str5);
                                str3 = "event.federated.not_processed.falco_event_version.invalid";
                            }
                        }
                        C3L2.A00(c3l2, str3, str5, str6);
                        if (!c29921Ll2.A01.contains(str5)) {
                        }
                    }
                    C30071Mb.A00(c30071Mb, c06t, str4, str5, str6);
                }
                InterfaceC76433fJ interfaceC76433fJ2 = c30071Mb.A0A;
                if (interfaceC76433fJ2 != null && interfaceC76433fJ2.BbY() && (c1ug = c30071Mb.A00) != null && ((interfaceC76433fJ2.BbD() || ((c1pk = c1ug.A01) != null && (((str = c1pk.A00) != null && !str.equals(ConstantsKt.CAMERA_ID_FRONT)) || ((str2 = c1pk.A02) != null && !str2.equals(ConstantsKt.CAMERA_ID_FRONT))))) && (!c30071Mb.A0C || c30071Mb.A08 == null))) {
                    interfaceC76433fJ2.BTo();
                    String str7 = c1uh.A09;
                    if (interfaceC76433fJ2.BX6(str7)) {
                        C30071Mb.A00(c30071Mb, c1uh.A07, "event.streaming.eligible", str7, c1uh.A0A);
                        if (c30071Mb.A00 != null) {
                            InterfaceC881148p interfaceC881148p2 = c30071Mb.A04;
                            C4J7 c4j72 = c30071Mb.A05;
                            C94924cR c94924cR = new C94924cR(interfaceC881148p2, c30071Mb.A07, c30071Mb.A06, c4j72.B8v(), c4j72.B9G(), c4j72.Avh());
                            long j = c1uh.A00;
                            if (j != -1) {
                                c94924cR.A00(j);
                            }
                            c1uh.A00 = -4L;
                            interfaceC76433fJ2.DDf();
                            return;
                        }
                        return;
                    }
                }
                try {
                    if (i == 0) {
                        c30071Mb.A02.CjC(c1uh);
                    } else {
                        c30071Mb.A02.CjB(c1uh);
                    }
                } catch (Exception e2) {
                    C18960nH.A0K("LocalDebug:EventProcessorProxy", "Unhandled exception in batchUploadEvent for event '%s'", e2, c1uh.A09);
                    throw e2;
                }
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) throws Exception {
                int i = message.what;
                if (i == 1) {
                    Object obj = message.obj;
                    if (obj == null) {
                        throw AnonymousClass001.A0J("Cannot process null event.");
                    }
                    A00((C1UH) obj, 0);
                    return;
                }
                if (i == 2) {
                    C0OO.A01(message.obj, "Cannot process null event.");
                    A00((C1UH) message.obj, 1);
                    return;
                }
                if (i == 3) {
                    Object obj2 = message.obj;
                    if (obj2 == null) {
                        throw AnonymousClass001.A0J("Cannot start new session with null BatchSession.");
                    }
                    this.A02.A02.DCT((C1UG) obj2);
                    return;
                }
                if (i == 4) {
                    this.A02.A02.Bmn((C1PK) message.obj);
                } else {
                    if (i != 5) {
                        throw AbstractC10760Rg.A03("Unsupported handler message: msg.what = ", i);
                    }
                    this.A02.A02.DFy();
                }
            }
        };
    }

    public static void A00(C30071Mb c30071Mb, C06T c06t, String str, String str2, String str3) {
        InterfaceC88444Ad interfaceC88444Ad = c30071Mb.A0D;
        if (interfaceC88444Ad.BY7()) {
            interfaceC88444Ad.AW1().Bf1(str, str2, str3, new C62722sg(c06t, 1));
        }
    }

    @Override // p000X.InterfaceC877246m
    public synchronized void Bmn(C1PK c1pk) {
        C18N.A1C(this.A0E, c1pk, 4);
    }

    @Override // p000X.InterfaceC877246m
    public synchronized void CjB(C1UH c1uh) {
        C18N.A1C(this.A0E, c1uh, 2);
    }

    @Override // p000X.InterfaceC877246m
    public synchronized void CjC(C1UH c1uh) {
        HandlerC30211Mq handlerC30211Mq = this.A0E;
        handlerC30211Mq.sendMessage(handlerC30211Mq.obtainMessage(1, c1uh));
    }

    @Override // p000X.InterfaceC877246m
    public synchronized void DCT(C1UG c1ug) {
        InterfaceC76433fJ interfaceC76433fJ;
        this.A00 = c1ug;
        if (c1ug.A00() && (interfaceC76433fJ = this.A0A) != null) {
            interfaceC76433fJ.AOf();
        }
        HandlerC30211Mq handlerC30211Mq = this.A0E;
        handlerC30211Mq.sendMessage(handlerC30211Mq.obtainMessage(3, c1ug));
    }

    @Override // p000X.InterfaceC877246m
    public synchronized void DFy() {
        HandlerC30211Mq handlerC30211Mq = this.A0E;
        handlerC30211Mq.sendMessage(handlerC30211Mq.obtainMessage(5));
    }
}
