package p000X;

import android.content.Context;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.messaging.accountswitch.protocol.SwitchAccountFetchResult;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.papaya.store.PapayaStore;
import com.facebook.presence.api.model.NoteWithUserInfo;
import com.facebook.presence.note.models.NoteViewerDataModel;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function1;

/* loaded from: classes7.dex */
public final class H8L implements C4LW {

    /* renamed from: $t */
    public final int f2035$t;
    public final int A00;
    public final Object A01;
    public final Object A02;

    public H8L(int i, int i2, Object obj, Object obj2) {
        this.f2035$t = i2;
        this.A01 = obj2;
        this.A02 = obj;
        this.A00 = i;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        switch (this.f2035$t) {
            case 0:
                ((G34) this.A01).A02.get();
                NLO.A01(this.A00, -1L, th.getMessage());
                break;
            case 1:
                C24750yX.A0G(th, 0);
                C273418w.A0C(((C32927FfI) this.A02).A03).markerEnd(this.A00, (short) 3);
                HP7 hp7 = (HP7) this.A01;
                if (hp7 != null) {
                    hp7.Ccx();
                    break;
                }
                break;
            case 2:
                break;
            case 3:
                AbstractC165617oR.A1Z((Function1) this.A01, false);
                break;
            case 4:
                PapayaStore papayaStore = (PapayaStore) this.A01;
                AtomicInteger atomicInteger = PapayaStore.sSequenceId;
                InterfaceC55539Rk6 interfaceC55539Rk6 = papayaStore.mEventListener;
                if (interfaceC55539Rk6 != null) {
                    EnumC52174Pee enumC52174Pee = (EnumC52174Pee) this.A02;
                    int i = this.A00;
                    C54494R8b c54494R8b = (C54494R8b) interfaceC55539Rk6;
                    C24750yX.A0G(enumC52174Pee, 0);
                    if (th != null) {
                        Throwable cause = th.getCause();
                        if (cause != null && cause.getMessage() != null) {
                            th = th.getCause();
                            C24750yX.A0F(th);
                        }
                        String message = th.getMessage();
                        if (message != null) {
                            C273418w.A0C(c54494R8b.A01).markerAnnotate(AbstractC53186Q6c.A00(enumC52174Pee), i, "failure_reason", message);
                        }
                    }
                    C273418w.A0C(c54494R8b.A01).markerEnd(AbstractC53186Q6c.A00(enumC52174Pee), i, (short) 3);
                    break;
                }
                break;
            case 5:
                C24750yX.A0G(th, 0);
                C18960nH.A0R("ChainedViewerController", th, "Failed to resolve thread key for chained viewer.");
                C27770D3f c27770D3f = (C27770D3f) this.A02;
                c27770D3f.A0D = false;
                C27770D3f.A00(c27770D3f);
                break;
            default:
                JXJ jxj = (JXJ) this.A01;
                C18N.A0V(jxj.A06).markerPoint(238954909, this.A00, "fail_in_fetch_listener", th.getMessage());
                InterfaceC44542KyO interfaceC44542KyO = jxj.A00;
                if (interfaceC44542KyO != null) {
                    jxj.A00 = null;
                    interfaceC44542KyO.onFailure(th);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:178:0x027a  */
    @Override // p000X.C4LW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        int intValue;
        Object obj2;
        SwitchAccountFetchResult switchAccountFetchResult;
        HT4 ht4;
        HT4 ht4A0J;
        Object obj3;
        HT4 ht4A0F;
        C58462jc c58462jcA0K;
        switch (this.f2035$t) {
            case 0:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                if (abstractC1519679d == null || (obj2 = abstractC1519679d.A03) == null) {
                    intValue = 0;
                } else {
                    HT4 ht42 = (HT4) obj2;
                    if (ht42.A0L(1058926442, C30734Eb7.class, 851298678) != null) {
                        intValue = ht42.A0L(1058926442, C30734Eb7.class, 851298678).getIntValue(-891699686);
                    }
                }
                ((G34) this.A01).A02.get();
                NLO.A01(this.A00, intValue, null);
                break;
            case 1:
                Map map = (Map) obj;
                C24750yX.A0G(map, 0);
                boolean zIsEmpty = map.isEmpty();
                QuickPerformanceLogger quickPerformanceLoggerA0C = C273418w.A0C(((C32927FfI) this.A02).A03);
                int i = this.A00;
                if (!zIsEmpty) {
                    quickPerformanceLoggerA0C.markerEnd(i, (short) 2);
                    HP7 hp7 = (HP7) this.A01;
                    if (hp7 != null) {
                        hp7.CdC(map);
                        break;
                    }
                } else {
                    quickPerformanceLoggerA0C.markerEnd(i, (short) 3);
                    HP7 hp72 = (HP7) this.A01;
                    if (hp72 != null) {
                        hp72.Ccx();
                        break;
                    }
                }
                break;
            case 2:
                OperationResult operationResult = (OperationResult) obj;
                C34791GfN c34791GfN = (C34791GfN) this.A01;
                ((C51K) this.A02).A00();
                int i2 = this.A00;
                if (operationResult != null && (switchAccountFetchResult = (SwitchAccountFetchResult) operationResult.A0A()) != null) {
                    c34791GfN.A00.get();
                    long j = i2;
                    long j2 = switchAccountFetchResult.A00;
                    C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "profile_badging_consistency_check");
                    if (c62112rgA0A.isSampled()) {
                        c62112rgA0A.A7f("profile_badge_type", "switch_account");
                        c62112rgA0A.A6X("server_count", Long.valueOf(j2));
                        c62112rgA0A.A6X("client_count", Long.valueOf(j));
                        c62112rgA0A.Beo();
                        break;
                    }
                }
                break;
            case 3:
                AbstractC1519679d abstractC1519679d2 = (AbstractC1519679d) obj;
                if (abstractC1519679d2 != null && (ht4 = (HT4) abstractC1519679d2.A03) != null && (ht4A0J = C18N.A0J(ht4, C31397Elw.class, -1248657826, 309811595)) != null) {
                    H6M h6m = (H6M) this.A02;
                    int i3 = this.A00;
                    Function1 function1 = (Function1) this.A01;
                    ImmutableList immutableListA0x = AbstractC165607oQ.A0x(AbstractC165647oU.A0K(ht4A0J, C31396Elv.class, -112642303, 1034200123), C31395Elu.class, -1484620566, 172419224);
                    if (!immutableListA0x.isEmpty()) {
                        Iterator<E> it = immutableListA0x.iterator();
                        while (it.hasNext()) {
                            TreeJNI treeJNI = (TreeJNI) it.next();
                            C24750yX.A0F(treeJNI);
                            C22563Ani c22563Ani = new C22563Ani(i3, 13, treeJNI, function1);
                            if (treeJNI.hasFieldValue(-766126116)) {
                                String strA00 = AbstractC33413FpE.A00(treeJNI.getIntValue(-121883664));
                                Object obj4 = h6m.A04.A00.get(strA00);
                                if (obj4 == null) {
                                    obj4 = C7p8.A04;
                                }
                                boolean booleanValue = treeJNI.getBooleanValue(-766126116);
                                H6M.A00(h6m, strA00, booleanValue);
                                h6m.A05.A00(new HK9(c22563Ani, h6m, obj4, strA00, 14), treeJNI.getIntValue(-121883664), booleanValue);
                            } else {
                                c22563Ani.invoke(C18N.A0g());
                            }
                        }
                        break;
                    } else {
                        AbstractC165617oR.A1Z(function1, false);
                        break;
                    }
                } else {
                    AbstractC165617oR.A1Z((Function1) this.A01, false);
                    break;
                }
            case 4:
                PapayaStore papayaStore = (PapayaStore) this.A01;
                AtomicInteger atomicInteger = PapayaStore.sSequenceId;
                InterfaceC55539Rk6 interfaceC55539Rk6 = papayaStore.mEventListener;
                if (interfaceC55539Rk6 != null) {
                    EnumC52174Pee enumC52174Pee = (EnumC52174Pee) this.A02;
                    int i4 = this.A00;
                    C24750yX.A0G(enumC52174Pee, 0);
                    C273418w.A0C(((C54494R8b) interfaceC55539Rk6).A01).markerEnd(AbstractC53186Q6c.A00(enumC52174Pee), i4, (short) 2);
                    break;
                }
                break;
            case 5:
                if (obj == null) {
                    C27770D3f c27770D3f = (C27770D3f) this.A02;
                    c27770D3f.A0D = false;
                    C27770D3f.A00(c27770D3f);
                    break;
                } else {
                    EnumC131656Hr enumC131656Hr = EnumC131656Hr.A0D;
                    EnumC51172Oe enumC51172Oe = EnumC51172Oe.A0T;
                    NavigationTrigger navigationTriggerA03 = NavigationTrigger.A03("chained_viewer");
                    int i5 = this.A00;
                    NoteViewerDataModel noteViewerDataModel = new NoteViewerDataModel(enumC131656Hr, null, navigationTriggerA03, enumC51172Oe, i5, false);
                    C27770D3f c27770D3f2 = (C27770D3f) this.A02;
                    C08Q c08q = c27770D3f2.A0B;
                    if (c08q != null) {
                        NoteWithUserInfo noteWithUserInfo = (NoteWithUserInfo) this.A01;
                        c08q.invoke(noteWithUserInfo.A00, noteWithUserInfo.A01, obj, noteViewerDataModel);
                    }
                    c27770D3f2.A00 = i5;
                    c27770D3f2.A0D = false;
                    break;
                }
            default:
                AbstractC1519679d abstractC1519679d3 = (AbstractC1519679d) obj;
                JXJ jxj = (JXJ) this.A01;
                C0M4 c0m4 = jxj.A06;
                QuickPerformanceLogger quickPerformanceLoggerA0V = C18N.A0V(c0m4);
                int i6 = this.A00;
                quickPerformanceLoggerA0V.markerPoint(238954909, i6, "success_in_fetch_listener");
                if (abstractC1519679d3 != null && (obj3 = abstractC1519679d3.A03) != null && (ht4A0F = AbstractC165607oQ.A0F((HT4) obj3, C58462jc.class, 205093244)) != null && (c58462jcA0K = C18N.A0K(ht4A0F, -997810495, 175042524)) != null) {
                    C18N.A0V(c0m4).markerAnnotate(238954909, i6, "optin_flow_type_after_after", c58462jcA0K.getTypeName());
                    C18N.A0V(c0m4).markerPoint(238954909, i6, "on_save_fetched_to_shred_pref");
                    Context context = jxj.A02;
                    C0M4 c0m42 = jxj.A04;
                    new C39300Ile(context, c58462jcA0K, C18N.A0Q(c0m42)).A05();
                    C28991He c28991He = (C28991He) AbstractC272018e.A05(69206);
                    C48c c48cA0V = C18P.A0V(c0m42);
                    c48cA0V.CkB((C28051Cd) c28991He.A0p.getValue(), C18P.A0D(jxj.A03));
                    c48cA0V.CkF((C28051Cd) c28991He.A0r.getValue(), ((C36881iW) jxj.A05.get()).A09(C1O2.NORMAL));
                    c48cA0V.commitImmediately();
                    C18N.A0V(c0m4).markerPoint(238954909, i6, "on_finish_listener_successfully");
                    InterfaceC44542KyO interfaceC44542KyO = jxj.A00;
                    if (interfaceC44542KyO != null) {
                        jxj.A00 = null;
                        interfaceC44542KyO.onSuccess();
                        break;
                    }
                } else {
                    C18N.A0V(c0m4).markerPoint(238954909, i6, "fetched_result_is_null");
                    InterfaceC44542KyO interfaceC44542KyO2 = jxj.A00;
                    if (interfaceC44542KyO2 != null) {
                        jxj.A00 = null;
                        interfaceC44542KyO2.onFailure(ECF.A1I("Opt-in model is null"));
                        break;
                    }
                }
                break;
        }
    }
}
