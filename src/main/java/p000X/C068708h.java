package p000X;

import com.google.android.gms.auth.blockstore.RetrieveBytesResponse;
import com.google.android.gms.auth.blockstore.StoreBytesData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import org.json.JSONException;
import redex.C$StoreFenceHelper;

/* renamed from: X.08h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C068708h {
    public static final byte[] A03 = new byte[0];
    public final C068408e A00;
    public final ScheduledThreadPoolExecutor A01 = new ScheduledThreadPoolExecutor(1);
    public final C48O A02;

    public C068708h(C068408e c068408e, C48O c48o) {
        this.A02 = c48o;
        this.A00 = c068408e;
    }

    private final C22I A00(final InterfaceC16840jB interfaceC16840jB, final InterfaceC14230dF interfaceC14230dF, String str, final boolean z) {
        final String str2 = str;
        final C22I c22i = new C22I();
        EnumC14340dR enumC14340dRAaz = interfaceC14230dF.Aaz();
        int iOrdinal = enumC14340dRAaz.ordinal();
        if (iOrdinal == 1) {
            str2 = "DEVICE_SCOPE_KEY_0";
        } else if (iOrdinal != 0) {
            throw new C0zg();
        }
        A01(enumC14340dRAaz, str2).A04(new C48Y() { // from class: X.0ix
            /* JADX INFO: Access modifiers changed from: private */
            @Override // p000X.C48Y
            /* renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void Ct4(C0SP c0sp) throws JSONException {
                List listA07;
                C15840g2 c15840g2A00;
                Object obj;
                Object next;
                byte[] bArr = null;
                if (C24750yX.areEqual(c0sp != null ? Boolean.valueOf(c0sp.A00) : null, true)) {
                    bArr = C068708h.A03;
                } else if (c0sp != null) {
                    bArr = c0sp.A01;
                }
                C068708h c068708h = this;
                String str3 = str2;
                InterfaceC14230dF interfaceC14230dF2 = interfaceC14230dF;
                byte[] byteArray = interfaceC16840jB.toByteArray();
                C24750yX.A0G(byteArray, 2);
                String id = interfaceC14230dF2.getId();
                C24750yX.A0G(id, 1);
                C16260gk c16260gk = new C16260gk();
                c16260gk.A00 = id;
                c16260gk.A01 = byteArray;
                List listA072 = C24750yX.A07(c16260gk);
                C16570ie c16570ie = new C16570ie();
                c16570ie.A00 = str3;
                c16570ie.A01 = listA072;
                if (bArr == null || (c15840g2A00 = C068008a.A00(bArr)) == null) {
                    listA07 = C24750yX.A07(c16570ie);
                } else {
                    List list = c15840g2A00.A00;
                    Iterator it = list.iterator();
                    while (true) {
                        obj = null;
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        } else {
                            next = it.next();
                            if (C24750yX.areEqual(((C16570ie) next).A00, str3)) {
                                break;
                            }
                        }
                    }
                    C16570ie c16570ie2 = (C16570ie) next;
                    ArrayList arrayListA0v = AnonymousClass001.A0v(list);
                    if (c16570ie2 == null) {
                        arrayListA0v.add(c16570ie);
                        listA07 = arrayListA0v;
                    } else {
                        List list2 = c16570ie2.A01;
                        Iterator it2 = list2.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            }
                            Object next2 = it2.next();
                            if (C24750yX.areEqual(((C16260gk) next2).A00, interfaceC14230dF2.getId())) {
                                obj = next2;
                                break;
                            }
                        }
                        ArrayList arrayListA0v2 = AnonymousClass001.A0v(list2);
                        if (obj != null) {
                            arrayListA0v2.remove(obj);
                        }
                        arrayListA0v2.add(c16260gk);
                        C16570ie c16570ie3 = new C16570ie();
                        c16570ie3.A00 = str3;
                        c16570ie3.A01 = arrayListA0v2;
                        arrayListA0v.remove(c16570ie2);
                        arrayListA0v.add(c16570ie3);
                        listA07 = arrayListA0v;
                    }
                }
                C15840g2 c15840g2 = new C15840g2();
                c15840g2.A00 = listA07;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                byte[] bArrA01 = C068008a.A01(c15840g2);
                if (bArrA01 == null) {
                    c22i.A05(new C0UP(AnonymousClass001.A0P("can't serialize data for user")));
                } else {
                    c068708h.A03(str3, bArrA01, z).A04(new C270117k(c22i, 0));
                }
            }
        });
        return c22i;
    }

    public C22I A09(InterfaceC16840jB interfaceC16840jB, InterfaceC14230dF interfaceC14230dF, String str) {
        return A00(interfaceC16840jB, interfaceC14230dF, str, false);
    }

    public C22I A0A(InterfaceC14230dF interfaceC14230dF, String str) {
        String str2 = str;
        C22I c22i = new C22I();
        EnumC14340dR enumC14340dRAaz = interfaceC14230dF.Aaz();
        int iOrdinal = enumC14340dRAaz.ordinal();
        if (iOrdinal == 1) {
            str2 = "DEVICE_SCOPE_KEY_0";
        } else if (iOrdinal != 0) {
            throw new C0zg();
        }
        A01(enumC14340dRAaz, str2).A04(new C270017j(c22i, interfaceC14230dF, this, str2, 0));
        return c22i;
    }

    public C22I A0B(InterfaceC14230dF interfaceC14230dF, String str) {
        String str2 = str;
        C22I c22i = new C22I();
        EnumC14340dR enumC14340dRAaz = interfaceC14230dF.Aaz();
        int iOrdinal = enumC14340dRAaz.ordinal();
        if (iOrdinal == 1) {
            str2 = "DEVICE_SCOPE_KEY_0";
        } else if (iOrdinal != 0) {
            throw new C0zg();
        }
        A01(enumC14340dRAaz, str2).A04(new C270017j(c22i, interfaceC14230dF, this, str2, 1));
        return c22i;
    }

    private final C22I A01(EnumC14340dR enumC14340dR, String str) {
        final List listA07;
        final C22I c22i = new C22I();
        int iOrdinal = enumC14340dR.ordinal();
        if (iOrdinal == 1) {
            listA07 = C24750yX.A07(str);
        } else {
            if (iOrdinal != 0) {
                throw new C0zg();
            }
            listA07 = AbstractC16250gj.A1H(str, "com.google.android.gms.auth.blockstore.DEFAULT_BYTES_DATA_KEY");
        }
        N1e n1e = new N1e();
        n1e.A01(listA07);
        this.A02.Csi(n1e.A00()).A08(new OVT() { // from class: X.0oV
            @Override // p000X.OVT
            public final void BwU(final AnonymousClass416 anonymousClass416) {
                C24750yX.A0G(anonymousClass416, 0);
                final C068708h c068708h = this;
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = c068708h.A01;
                final C22I c22i2 = c22i;
                final List list = listA07;
                scheduledThreadPoolExecutor.execute(new Runnable() { // from class: X.0mk
                    public static final String __redex_internal_original_name = "BlockStoreBackupHelper$restoreByteArrayWithKey$1$1";

                    @Override // java.lang.Runnable
                    public final void run() {
                        AnonymousClass416 anonymousClass4162 = anonymousClass416;
                        boolean zA0F = anonymousClass4162.A0F();
                        C22I c22i3 = c22i2;
                        if (!zA0F) {
                            c22i3.A03();
                            return;
                        }
                        Object objA05 = anonymousClass4162.A05();
                        C24750yX.A0C(objA05);
                        c22i3.A05(C068708h.A04((RetrieveBytesResponse) objA05, list));
                    }
                });
            }
        });
        return c22i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final C22I A03(final String str, final byte[] bArr, final boolean z) {
        final C22I c22i = new C22I();
        if (bArr.length > 4096) {
            c22i.A05(new C0UP(new C0XT("Storage full: can not save the backup data")));
            return c22i;
        }
        A07().A04(new C48Y() { // from class: X.0lb
            /* JADX INFO: Access modifiers changed from: private */
            @Override // p000X.C48Y
            /* renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void Ct4(Boolean bool) {
                boolean z2 = C24750yX.areEqual(bool, true) && z;
                N3W n3w = new N3W();
                n3w.A03(bArr);
                n3w.A01(str);
                n3w.A02(z2);
                StoreBytesData storeBytesDataA00 = n3w.A00();
                final C068708h c068708h = this;
                AnonymousClass416 anonymousClass416DDW = c068708h.A02.DDW(storeBytesDataA00);
                final C22I c22i2 = c22i;
                anonymousClass416DDW.A08(new OVT() { // from class: X.0kd
                    @Override // p000X.OVT
                    public final void BwU(final AnonymousClass416 anonymousClass416) {
                        C24750yX.A0G(anonymousClass416, 0);
                        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = c068708h.A01;
                        final C22I c22i3 = c22i2;
                        scheduledThreadPoolExecutor.execute(new Runnable() { // from class: X.0kZ
                            public static final String __redex_internal_original_name = "BlockStoreBackupHelper$backupByteArray$1$1$1";

                            /* JADX WARN: Removed duplicated region for block: B:42:0x009a  */
                            @Override // java.lang.Runnable
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public final void run() {
                                Exception excA04;
                                C22I c22i4;
                                String message;
                                List listA0N;
                                String str2;
                                Integer numA0f;
                                Object c0up;
                                AnonymousClass416 anonymousClass4162 = anonymousClass416;
                                if (!anonymousClass4162.A0F()) {
                                    Exception excA042 = anonymousClass4162.A04();
                                    if (excA042 == null || (message = excA042.getMessage()) == null || (listA0N = AbstractC18130li.A0N(message, new String[]{":"}, 0)) == null || (str2 = (String) AbstractC12100Xa.A0V(listA0N)) == null || (numA0f = AbstractC18180ln.A0f(str2, 10)) == null) {
                                        if (anonymousClass4162.A04() instanceof C74593bR) {
                                            Exception excA043 = anonymousClass4162.A04();
                                            excA04 = new C13170bP(excA043 != null ? excA043.getMessage() : null);
                                        } else {
                                            excA04 = anonymousClass4162.A04();
                                        }
                                        c22i4 = c22i3;
                                    } else {
                                        int iIntValue = numA0f.intValue();
                                        if (iIntValue == 40002 || iIntValue == 17) {
                                            Exception excA044 = anonymousClass4162.A04();
                                            excA04 = new C13170bP(excA044 != null ? excA044.getMessage() : null);
                                        } else if (iIntValue == 40000) {
                                            Exception excA045 = anonymousClass4162.A04();
                                            excA04 = new C0XT(excA045 != null ? excA045.getMessage() : null);
                                        } else if (iIntValue == 40001) {
                                            Exception excA046 = anonymousClass4162.A04();
                                            excA04 = new C12180Xi(excA046 != null ? excA046.getMessage() : null);
                                        }
                                        c22i4 = c22i3;
                                    }
                                    c22i4.A05(c0up);
                                }
                                int iA01 = AnonymousClass001.A01(anonymousClass4162.A05());
                                c22i4 = c22i3;
                                if (iA01 > 0) {
                                    c0up = C11260To.A00;
                                    c22i4.A05(c0up);
                                }
                                excA04 = new C12500aA("Blockstore API reported complete, but no bytes written");
                                c0up = new C0UP(excA04);
                                c22i4.A05(c0up);
                            }
                        });
                    }
                });
            }
        });
        return c22i;
    }

    public C22I A07() {
        final C22I c22i = new C22I();
        this.A02.BX1().A08(new OVT() { // from class: X.102
            @Override // p000X.OVT
            public final void BwU(final AnonymousClass416 anonymousClass416) {
                C24750yX.A0G(anonymousClass416, 0);
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = this.A01;
                final C22I c22i2 = c22i;
                scheduledThreadPoolExecutor.execute(new Runnable() { // from class: X.0zW
                    public static final String __redex_internal_original_name = "BlockStoreBackupHelper$isE2EEBackupAvailable$1$1";

                    @Override // java.lang.Runnable
                    public final void run() {
                        AnonymousClass416 anonymousClass4162 = anonymousClass416;
                        c22i2.A05(anonymousClass4162.A0F() ? anonymousClass4162.A05() : false);
                    }
                });
            }
        });
        return c22i;
    }

    public C22I A08(InterfaceC16840jB interfaceC16840jB, InterfaceC14230dF interfaceC14230dF) {
        return A00(interfaceC16840jB, interfaceC14230dF, "", true);
    }

    public static final C0SP A04(RetrieveBytesResponse retrieveBytesResponse, List list) {
        byte[] bArrA00;
        boolean zAreEqual;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                bArrA00 = A03;
                zAreEqual = false;
                break;
            }
            Object next = it.next();
            RetrieveBytesResponse.BlockstoreData blockstoreData = (RetrieveBytesResponse.BlockstoreData) retrieveBytesResponse.A00().get(next);
            if (blockstoreData != null && (bArrA00 = blockstoreData.A00()) != null) {
                zAreEqual = C24750yX.areEqual(next, "com.google.android.gms.auth.blockstore.DEFAULT_BYTES_DATA_KEY");
                break;
            }
        }
        C0SP c0sp = new C0SP();
        c0sp.A01 = bArrA00;
        c0sp.A00 = zAreEqual;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c0sp;
    }
}
