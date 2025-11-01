package p000X;

import com.facebook.common.network.FbNetworkManager;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mci.NotificationCenterInternal;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;

/* renamed from: X.2sB */
/* loaded from: classes2.dex */
public final class C62412sB implements NotificationCenterInternal.NotificationCallbackInternal, C4BH {

    /* renamed from: $t */
    public final int f161$t;
    public final Object A00;

    public C62412sB(Object obj, int i) {
        this.f161$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.facebook.msys.mci.NotificationCenterInternal.NotificationCallbackInternal
    public final void onNewNotification(String str, InterfaceC89124Do interfaceC89124Do, Map map) throws JSONException {
        Number number;
        long jLongValue;
        Number number2;
        long jLongValue2;
        C0WC c0wcA00;
        InterfaceC44357KvK interfaceC44357KvK;
        long jLongValue3;
        long j;
        Object obj;
        Object obj2;
        Number number3;
        Number number4;
        Number number5;
        Number number6;
        AbstractCollection abstractCollection;
        Object[] objArr;
        String str2;
        Object obj3;
        switch (this.f161$t) {
            case 0:
                if (str != null) {
                    switch (str.hashCode()) {
                        case -1919840420:
                            if (str.equals("MCAMailboxTransportAttachmentUploadProgressNotification")) {
                                C2X9 c2x9 = (C2X9) this.A00;
                                if (map != null) {
                                    Object obj4 = map.get("attachment_pk");
                                    if ((obj4 instanceof Long) && (number = (Number) obj4) != null) {
                                        jLongValue = number.longValue();
                                        Object obj5 = map.get("bytes_uploaded");
                                        if ((obj5 instanceof Long) && (number2 = (Number) obj5) != null) {
                                            jLongValue2 = number2.longValue();
                                            c0wcA00 = C2X9.A00(c2x9, jLongValue);
                                            interfaceC44357KvK = (InterfaceC44357KvK) c0wcA00.getValue();
                                            if (interfaceC44357KvK instanceof C5RI) {
                                                C5RI c5ri = (C5RI) interfaceC44357KvK;
                                                jLongValue3 = c5ri.A02;
                                                j = c5ri.A01;
                                                break;
                                            }
                                        }
                                    }
                                }
                            }
                            break;
                        case 424608347:
                            if (str.equals("MCAMailboxTransportAttachmentTranscodeStartNotification")) {
                                C2X9 c2x92 = (C2X9) this.A00;
                                if (map != null && (obj = map.get("attachment_pk_array")) != null && (obj2 = map.get("total_file_size_array")) != null && (obj instanceof List) && (obj2 instanceof List)) {
                                    List list = (List) obj;
                                    int size = list.size();
                                    List list2 = (List) obj2;
                                    int size2 = list2.size();
                                    if (size > size2) {
                                        size = size2;
                                    }
                                    for (int i = 0; i < size; i++) {
                                        Object obj6 = list.get(i);
                                        if ((obj6 instanceof Long) && (number3 = (Number) obj6) != null) {
                                            long jLongValue4 = number3.longValue();
                                            Object obj7 = list2.get(i);
                                            if ((obj7 instanceof Long) && (number4 = (Number) obj7) != null) {
                                                long jLongValue5 = number4.longValue();
                                                C0WC c0wcA002 = C2X9.A00(c2x92, jLongValue4);
                                                Object value = c0wcA002.getValue();
                                                if (value instanceof C5RG) {
                                                    c0wcA002.AH4(value, new C5RI(jLongValue4, 0L, jLongValue5, jLongValue5));
                                                }
                                            }
                                        }
                                    }
                                    break;
                                }
                            }
                            break;
                        case 997706856:
                            if (str.equals("MCAMailboxTransportAttachmentUploadCompleteNotification")) {
                                C2X9.A01((C2X9) this.A00, map);
                                break;
                            }
                            break;
                        case 1513723209:
                            if (str.equals("MCAMailboxTransportAttachmentUploadStartNotification")) {
                                C2X9 c2x93 = (C2X9) this.A00;
                                if (map != null) {
                                    Object obj8 = map.get("attachment_pk");
                                    if ((obj8 instanceof Long) && (number5 = (Number) obj8) != null) {
                                        jLongValue = number5.longValue();
                                        Object obj9 = map.get("total_file_size");
                                        if ((obj9 instanceof Long) && (number6 = (Number) obj9) != null) {
                                            jLongValue3 = number6.longValue();
                                            c0wcA00 = C2X9.A00(c2x93, jLongValue);
                                            interfaceC44357KvK = (InterfaceC44357KvK) c0wcA00.getValue();
                                            if (interfaceC44357KvK instanceof C5RI) {
                                                j = ((C5RI) interfaceC44357KvK).A01;
                                                jLongValue2 = 0;
                                                break;
                                            }
                                        }
                                    }
                                }
                            }
                            break;
                    }
                    c0wcA00.AH4(interfaceC44357KvK, new C5RI(jLongValue, jLongValue2, jLongValue3, j));
                    break;
                }
                break;
            case 1:
                C24750yX.A0G(str, 0);
                if (str.equals("MCIDatabaseCommitNotificationV1") && map != null) {
                    C1O5 c1o5 = (C1O5) this.A00;
                    if ((!((C1OI) C273418w.A0D(c1o5.A0H)).A01) && c1o5.A00 != null && (abstractCollection = (AbstractCollection) map.get("MCINotificationKeyUpdatedTables")) != null && abstractCollection.contains("threads_ranges_v2__generated")) {
                        ((C37771kB) C273418w.A0D(c1o5.A0A)).A03(new C187208rO(c1o5, 11), 0);
                        break;
                    }
                }
                break;
            case 2:
                C24750yX.A0G(str, 0);
                if (str.equals("MCDLSTaskDispatchNotification") && map != null) {
                    try {
                        String strA0c = AnonymousClass001.A0c("payload", map);
                        if (strA0c != null) {
                            int i2 = C18N.A18(strA0c).getInt("sync_group");
                            AbstractC63092tJ abstractC63092tJ = (AbstractC63092tJ) C273418w.A0D(((C1O5) this.A00).A0H);
                            if (i2 == 1) {
                                objArr = new Object[1];
                                str2 = "trq_open";
                            } else if (i2 == 95) {
                                objArr = new Object[1];
                                str2 = "trq_e2ee";
                            }
                            objArr[0] = str2;
                            String str3 = String.format("query/thread_list/task/%s/dispatched", Arrays.copyOf(objArr, 1));
                            C24750yX.A0C(str3);
                            abstractC63092tJ.A0I(str3);
                            break;
                        }
                    } catch (JSONException e) {
                        C18960nH.A0H("MsysThreadListAdapter", "Failed to parse payload from TRQ task dispatch notification!", e);
                        return;
                    }
                }
                break;
            case 3:
                if (map != null) {
                    String strA0c2 = AnonymousClass001.A0c("MEMOnScreenDisplayMessage", map);
                    if (strA0c2 == null) {
                        C18960nH.A0E("SecureMessageOverWAMailboxImpl", "message for OSD is null");
                        break;
                    } else {
                        ((C1XT) this.A00).A07.A04(C28Q.A01, strA0c2);
                        break;
                    }
                }
                break;
            case 4:
                if (map != null) {
                    map.get("migrated_thread_key");
                    C1XT c1xt = (C1XT) this.A00;
                    C1XI c1xi = c1xt.A0C;
                    C24750yX.A0G(c1xt.A04, 0);
                    C82913sv.A02((C82913sv) C273418w.A0D(c1xi.A00), null, C0RG.A1O, null, null, null, null, "Tincan migration handler called but tincan is deleted", null);
                    C18960nH.A0E(C1XI.A02, "Tincan migration handler called but tincan is deleted");
                    break;
                }
                break;
            case 5:
                final C1XT c1xt2 = (C1XT) this.A00;
                FbNetworkManager fbNetworkManager = c1xt2.A05;
                String strA0E = fbNetworkManager.A0X;
                if (strA0E == null) {
                    strA0E = fbNetworkManager.A0E();
                }
                if ("enabled".equals(strA0E)) {
                    c1xt2.A01.postDelayed(new Runnable() { // from class: X.3Wp
                        public static final String __redex_internal_original_name = "SecureMessageOverWAMailboxImpl$6";

                        @Override // java.lang.Runnable
                        public void run() {
                            C1XT.A00(c1xt2);
                        }
                    }, 2000L);
                    break;
                } else {
                    C1XT.A00(c1xt2);
                    break;
                }
            case 6:
                ((C54422bh) C1C7.A04(((C30761Pn) this.A00).A02, 68252)).A00.set(true);
                break;
            case 7:
                if (map != null) {
                    Mailbox mailbox = Mailbox.$redex_init_class;
                    Set setEmptySet = (!map.containsKey("MCINotificationKeyChangedStoredProcedures") || (obj3 = map.get("MCINotificationKeyChangedStoredProcedures")) == null) ? Collections.emptySet() : (Set) obj3;
                    for (InterfaceC76223ei interfaceC76223ei : ((Mailbox) this.A00).mStoredProcedureChangedListeners) {
                        interfaceC76223ei.CXC(setEmptySet);
                        interfaceC76223ei.CXD(setEmptySet, map);
                    }
                    break;
                }
                break;
            case 8:
                if (map != null) {
                    Mailbox mailbox2 = Mailbox.$redex_init_class;
                    if (map.containsKey("MCINotificationKeyChangedStoredProcedures")) {
                        map.get("MCINotificationKeyChangedStoredProcedures");
                    }
                    Iterator it = ((Mailbox) this.A00).mStoredProcedureChangedListeners.iterator();
                    while (it.hasNext()) {
                        it.next();
                    }
                    break;
                }
                break;
            default:
                if (interfaceC89124Do != null) {
                    C41651s1 c41651s1 = (C41651s1) this.A00;
                    InterfaceC90064Id interfaceC90064Id = (InterfaceC90064Id) c41651s1.A02.remove(interfaceC89124Do);
                    if (interfaceC90064Id != null) {
                        c41651s1.A01.removeObserver(c41651s1.A00, str, interfaceC89124Do);
                        interfaceC90064Id.CQS(map);
                        break;
                    }
                }
                break;
        }
    }
}
