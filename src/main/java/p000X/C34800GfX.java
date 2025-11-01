package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.messaging.search.constants.DataSourceIdentifier;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.GfX */
/* loaded from: classes7.dex */
public final class C34800GfX implements InterfaceC36424HSe {
    public int A00;
    public InterfaceC36365HPq A01;
    public CharSequence A02;
    public Integer A03;
    public ScheduledFuture A04;
    public HMO A05;
    public final C0NH A06;
    public final InterfaceC17960lN A07;
    public final FSE A08;
    public final ImmutableList A0A;
    public final ScheduledExecutorService A0D;
    public final Set A0B = AnonymousClass001.A0x();
    public final Set A0C = AnonymousClass001.A0x();
    public final C30239EEm A09 = new C30239EEm();

    public C34800GfX(C0NH c0nh, InterfaceC17960lN interfaceC17960lN, FSE fse, ScheduledExecutorService scheduledExecutorService) {
        Integer num = C0RG.A01;
        this.A03 = num;
        this.A00 = 0;
        this.A08 = fse;
        ImmutableList.Builder builder = ImmutableList.builder();
        C4GG it = fse.A00.iterator();
        while (it.hasNext()) {
            G1t g1t = (G1t) it.next();
            C32811FcW c32811FcW = new C32811FcW();
            c32811FcW.A05 = num;
            c32811FcW.A07 = false;
            c32811FcW.A01 = null;
            c32811FcW.A00 = -1L;
            InterfaceC36424HSe interfaceC36424HSe = g1t.A00;
            c32811FcW.A03 = interfaceC36424HSe;
            c32811FcW.A04 = g1t.A01;
            boolean z = g1t.A02;
            c32811FcW.A08 = z;
            c32811FcW.A06 = AnonymousClass001.A0X(interfaceC36424HSe);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            builder.add((Object) c32811FcW);
            this.A00 += z ? 1 : 0;
        }
        this.A0A = builder.build();
        this.A07 = interfaceC17960lN;
        this.A0D = scheduledExecutorService;
        this.A06 = c0nh;
    }

    private void A00(C32811FcW c32811FcW, ImmutableList.Builder builder, Set set) {
        String strA0z;
        String str;
        String str2;
        C34381GKv c34381GKv = c32811FcW.A07 ? c32811FcW.A01 : c32811FcW.A02;
        if (c34381GKv == null || c34381GKv.A03 != C0RG.A00) {
            return;
        }
        CharSequence charSequence = this.A02;
        CharSequence charSequence2 = c34381GKv.A02;
        if (charSequence == null) {
            if (charSequence2 != null) {
                return;
            }
        } else if (charSequence2 == null || !charSequence.toString().equals(charSequence2.toString())) {
            return;
        }
        ImmutableList immutableList = c34381GKv.A01;
        String str3 = c32811FcW.A04.A01;
        C4GG it = immutableList.iterator();
        boolean z = false;
        while (it.hasNext()) {
            C32657FTw c32657FTw = (C32657FTw) it.next();
            C4GG it2 = c32657FTw.A00.iterator();
            boolean z2 = false;
            while (it2.hasNext()) {
                InterfaceC36419HRz interfaceC36419HRz = (InterfaceC36419HRz) it2.next();
                if (interfaceC36419HRz instanceof EYA) {
                    str = "thread_key";
                    strA0z = ((EYA) interfaceC36419HRz).A02.A0i.A0z();
                } else if (interfaceC36419HRz instanceof EYC) {
                    strA0z = ((EYC) interfaceC36419HRz).A06.A17;
                    str = "user_id";
                } else {
                    if (!z && str3 != null) {
                        builder.add((Object) new C34806Gfd(str3, null));
                    }
                    if (!z2 && (str2 = c32657FTw.A01) != null) {
                        builder.add((Object) new C34806Gfd(str2, null));
                    }
                    builder.add((Object) interfaceC36419HRz);
                    z2 = true;
                    z = true;
                }
                String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%s:%s", str, strA0z);
                C32955Ffx c32955Ffx = new C32955Ffx();
                Preconditions.checkNotNull(strLocaleSafe);
                c32955Ffx.A00 = strLocaleSafe;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                if (!set.contains(c32955Ffx)) {
                    set.add(c32955Ffx);
                    if (!z) {
                        builder.add((Object) new C34806Gfd(str3, null));
                    }
                    if (!z2) {
                        builder.add((Object) new C34806Gfd(str2, null));
                    }
                    builder.add((Object) interfaceC36419HRz);
                    z2 = true;
                    z = true;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void A01(C34800GfX c34800GfX) {
        String str;
        ImmutableList immutableList = c34800GfX.A0A;
        C32811FcW c32811FcW = (C32811FcW) immutableList.get(0);
        C34381GKv c34381GKvA00 = c32811FcW.A07 ? c32811FcW.A01 : c32811FcW.A02;
        if (c34381GKvA00 != null) {
            CharSequence charSequence = c34800GfX.A02;
            CharSequence charSequence2 = c34381GKvA00.A02;
            if (charSequence == null) {
                if (charSequence2 != null) {
                    return;
                }
            } else if (charSequence2 == null || !charSequence.toString().equals(charSequence2.toString())) {
                return;
            }
            Integer num = c34381GKvA00.A03;
            Integer num2 = C0RG.A01;
            if (num != num2 && num != C0RG.A0C) {
                HashSet hashSetA0x = AnonymousClass001.A0x();
                ImmutableList.Builder builder = ImmutableList.builder();
                ArrayList arrayListA00 = AbstractC29301Ir.A00(immutableList.size());
                ScheduledFuture scheduledFuture = c34800GfX.A04;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                    c34800GfX.A04 = null;
                }
                C4GG it = immutableList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    C32811FcW c32811FcW2 = (C32811FcW) it.next();
                    str = c32811FcW2.A06;
                    Integer num3 = c32811FcW2.A05;
                    if (num3 == num2 || c32811FcW2.A07) {
                        long j = c32811FcW2.A00;
                        if (j != -1) {
                            if (!arrayListA00.isEmpty()) {
                                arrayListA00.size();
                                long jNow = c34800GfX.A07.now() - j;
                                if (jNow < 4000) {
                                    c34800GfX.A04 = c34800GfX.A0D.schedule(new H9O(c34800GfX), 4000 - jNow, TimeUnit.MILLISECONDS);
                                    break;
                                }
                                Iterator it2 = arrayListA00.iterator();
                                while (it2.hasNext()) {
                                    C32811FcW c32811FcW3 = (C32811FcW) it2.next();
                                    c32811FcW3.A07 = true;
                                    c32811FcW3.A01 = c32811FcW3.A02;
                                    c34800GfX.A00(c32811FcW3, builder, hashSetA0x);
                                }
                                arrayListA00.clear();
                            }
                            c34800GfX.A00(c32811FcW2, builder, hashSetA0x);
                        }
                    }
                    if (num3 == num2 && c32811FcW2.A00 == -1) {
                        C0NH c0nh = c34800GfX.A06;
                        StringBuilder sb = new StringBuilder(200);
                        sb.append("Bad results: [");
                        C4GG it3 = immutableList.iterator();
                        while (it3.hasNext()) {
                            C32811FcW c32811FcW4 = (C32811FcW) it3.next();
                            sb.append(c32811FcW4.A06);
                            if (c32811FcW4 == c32811FcW2) {
                                sb.append("*");
                            }
                            sb.append(" : ");
                            sb.append(c32811FcW4.A07 ? c32811FcW4.A01 : c32811FcW4.A02);
                            sb.append(", ");
                        }
                        c0nh.DBI("ContactPickerMergedFilter", AnonymousClass001.A0e("]", sb));
                    }
                    arrayListA00.add(c32811FcW2);
                    if (c32811FcW2.A08) {
                        break;
                    }
                }
                str = null;
                if (!arrayListA00.isEmpty()) {
                    c34800GfX.A00((C32811FcW) arrayListA00.get(0), builder, hashSetA0x);
                }
                if (c34800GfX.A00 > 1 && hashSetA0x.isEmpty() && str != null) {
                    return;
                } else {
                    c34381GKvA00 = C34381GKv.A00(builder.build(), c34800GfX.A02);
                }
            }
            HMO hmo = c34800GfX.A05;
            if (hmo != null) {
                hmo.ClI(c34381GKvA00, c34800GfX.A02);
            }
            C30239EEm c30239EEm = c34800GfX.A09;
            CharSequence charSequence3 = c34800GfX.A02;
            c30239EEm.BzG(new EMV(c34381GKvA00.A01(), num2), c34800GfX, null, charSequence3 == null ? null : charSequence3.toString());
            InterfaceC36365HPq interfaceC36365HPq = c34800GfX.A01;
            if (interfaceC36365HPq != null) {
                int iIntValue = c34381GKvA00.A03.intValue();
                interfaceC36365HPq.C5c(iIntValue != 1 ? iIntValue != 0 ? 0 : c34381GKvA00.A00 : -1);
            }
        }
    }

    @Override // p000X.InterfaceC36393HQs
    public void A5S(HNX hnx) {
        this.A09.A00(hnx);
    }

    @Override // p000X.HQQ
    public void ATy(CharSequence charSequence) {
        AU0(null, charSequence);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.HQQ
    public void AU0(InterfaceC36365HPq interfaceC36365HPq, CharSequence charSequence) {
        this.A0B.clear();
        this.A0C.clear();
        this.A01 = interfaceC36365HPq;
        this.A02 = charSequence;
        int i = 0;
        while (true) {
            ImmutableList immutableList = this.A0A;
            if (i >= immutableList.size()) {
                return;
            }
            C32811FcW c32811FcW = (C32811FcW) immutableList.get(i);
            if (i + 1 < immutableList.size()) {
                immutableList.get(i + 1);
            }
            C35870H5i c35870H5i = new C35870H5i(c32811FcW, this, 0);
            c32811FcW.A07 = false;
            c32811FcW.A01 = null;
            c32811FcW.A00 = -1L;
            c32811FcW.A03.AU0(c35870H5i, charSequence);
            i++;
        }
    }

    @Override // p000X.InterfaceC36393HQs
    public DataSourceIdentifier Aie() {
        return null;
    }

    @Override // p000X.HQQ
    public Integer BFO() {
        return this.A03;
    }

    @Override // p000X.InterfaceC36424HSe
    public void BTM(HMO hmo) {
        this.A05 = hmo;
        C4GG it = this.A0A.iterator();
        while (it.hasNext()) {
            C32811FcW c32811FcW = (C32811FcW) it.next();
            c32811FcW.A03.BTM(new C34801GfY(c32811FcW, this));
        }
    }

    @Override // p000X.InterfaceC36424HSe
    public void BUY() {
        C4GG it = this.A0A.iterator();
        while (it.hasNext()) {
            ((C32811FcW) it.next()).A03.BUY();
        }
    }

    @Override // p000X.InterfaceC36393HQs
    public void CoM(HNX hnx) {
        this.A09.A01(hnx);
    }

    @Override // p000X.InterfaceC36424HSe
    public void Cw2(ImmutableList immutableList) {
        C4GG it = this.A0A.iterator();
        while (it.hasNext()) {
            ((C32811FcW) it.next()).A03.Cw2(immutableList);
        }
    }

    @Override // p000X.InterfaceC36393HQs
    public /* bridge */ /* synthetic */ EMV D02(G65 g65, Object obj) {
        AU0(null, (String) obj);
        return EMV.A05;
    }

    @Override // p000X.InterfaceC36424HSe
    public void D4E(HMN hmn) {
        C4GG it = this.A0A.iterator();
        while (it.hasNext()) {
            ((C32811FcW) it.next()).A03.D4E(hmn);
        }
    }

    @Override // p000X.InterfaceC36424HSe
    public void D4X(String str) {
        C4GG it = this.A0A.iterator();
        while (it.hasNext()) {
            ((C32811FcW) it.next()).A03.D4X(str);
        }
    }

    @Override // p000X.InterfaceC36393HQs
    public String getFriendlyName() {
        return "ContactPickerMergedFilter";
    }
}
