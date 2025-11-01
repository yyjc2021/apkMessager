package p000X;

import com.facebookpay.offsite.models.message.MessageAvailabilityResponseId$Companion;
import com.facebookpay.offsite.models.message.PriceTableAnnotation$Companion;
import com.mapbox.mapboxsdk.C0424R;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.3om */
/* loaded from: classes3.dex */
public final class C80693om implements InterfaceC24060wq {
    public Map A00;
    public final boolean A01;

    public C80693om(boolean z) {
        this.A01 = z;
    }

    @Override // p000X.InterfaceC24060wq
    public Collection getDataPoints() {
        return getIndexedDataPoints().values();
    }

    @Override // p000X.InterfaceC24060wq
    public Map getIndexedDataPoints() {
        String str;
        C03A.A00();
        HashMap map = new HashMap();
        long[] jArr = C03A.A01;
        long j = jArr[3] + jArr[2] + jArr[4] + jArr[5] + jArr[12] + jArr[1];
        Integer num = C0RG.A00;
        long j2 = jArr[0];
        C0G0 c0g0 = C0G0.A16;
        map.put(c0g0, new C10460Pt(c0g0, j2, j2 - j));
        C0G0 c0g02 = C0G0.A13;
        map.put(c0g02, new C10460Pt(c0g02, -1L, jArr[8] + jArr[9] + jArr[10] + jArr[11]));
        C0G0 c0g03 = C0G0.A17;
        map.put(c0g03, new C10460Pt(c0g03, -1L, jArr[7]));
        C0G0 c0g04 = C0G0.A0z;
        map.put(c0g04, new C10460Pt(c0g04, j2, jArr[6]));
        C0G0 c0g05 = C0G0.A10;
        map.put(c0g05, new C10460Pt(c0g05, j2, jArr[13]));
        long j3 = jArr[30];
        long j4 = jArr[31];
        if (j3 > 0 || j4 > 0) {
            C0G0 c0g06 = C0G0.A11;
            map.put(c0g06, new C10460Pt(c0g06, -1L, j3));
            C0G0 c0g07 = C0G0.A12;
            map.put(c0g07, new C10460Pt(c0g07, -1L, j4));
        }
        if (this.A01) {
            if (this.A00 == null) {
                this.A00 = AnonymousClass001.A0w();
            }
            int i = 0;
            while (true) {
                Integer[] numArr = C03A.A00;
                if (i < 39) {
                    switch (numArr[i].intValue()) {
                        case 1:
                            str = "FREE";
                            break;
                        case 2:
                            str = "BUFFERS";
                            break;
                        case 3:
                            str = "CACHED";
                            break;
                        case 4:
                            str = "DIRTY";
                            break;
                        case 5:
                            str = "WRITEBACK";
                            break;
                        case 6:
                            str = "ANONYMOUS";
                            break;
                        case 7:
                            str = "SHARED";
                            break;
                        case 8:
                            str = "SLAB";
                            break;
                        case 9:
                            str = "KERNELSTACK";
                            break;
                        case 10:
                            str = "PAGETABLES";
                            break;
                        case 11:
                            str = "BOUNCE";
                            break;
                        case 12:
                            str = "WRITEBACKTMP";
                            break;
                        case 13:
                            str = MessageAvailabilityResponseId$Companion.AVAILABLE;
                            break;
                        case 14:
                            str = "SWAPCACHED";
                            break;
                        case 15:
                            str = "ACTIVE";
                            break;
                        case 16:
                            str = "INACTIVE";
                            break;
                        case 17:
                            str = "ACTIVEANON";
                            break;
                        case 18:
                            str = "INACTIVEANON";
                            break;
                        case 19:
                            str = "ACTIVEFILE";
                            break;
                        case 20:
                            str = "INACTIVEFILE";
                            break;
                        case 21:
                            str = "UNEVICTABLE";
                            break;
                        case 22:
                            str = "MLOCKED";
                            break;
                        case 23:
                            str = "SWAPTOTAL";
                            break;
                        case 24:
                            str = "SWAPFREE";
                            break;
                        case 25:
                            str = "MAPPED";
                            break;
                        case 26:
                            str = "SHMEM";
                            break;
                        case 27:
                            str = "SRECLAIMABLE";
                            break;
                        case 28:
                            str = "SUNRECLAIMABLE";
                            break;
                        case 29:
                            str = "NFSUNSTABLE";
                            break;
                        case 30:
                            str = "IONHEAP";
                            break;
                        case 31:
                            str = "IONPAGEPOOL";
                            break;
                        case 32:
                            str = "COMMITLIMIT";
                            break;
                        case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                            str = "COMMITTEDAS";
                            break;
                        case 34:
                            str = "VMALLOCTOTAL";
                            break;
                        case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                            str = "VMALLOCUSED";
                            break;
                        case 36:
                            str = "VMALLOCCHUNK";
                            break;
                        case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                            str = "CMATOTAL";
                            break;
                        case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                            str = "CMAFREE";
                            break;
                        default:
                            str = PriceTableAnnotation$Companion.TOTAL;
                            break;
                    }
                    C0G0 c0g08 = (C0G0) this.A00.get(str);
                    if (c0g08 == null) {
                        c0g08 = new C0G0(str, num);
                        this.A00.put(str, c0g08);
                    }
                    map.put(c0g08, new C10460Pt(c0g08, -1L, jArr[numArr[i].intValue()]));
                    i++;
                }
            }
        }
        return map;
    }

    @Override // p000X.InterfaceC24060wq
    public boolean shouldCollectMetrics(int i) {
        return (i & 2) != 0;
    }

    @Override // p000X.InterfaceC24060wq
    public boolean supportsIndexedDataPoints() {
        return true;
    }

    public C80693om() {
        this.A01 = false;
    }

    @Override // p000X.InterfaceC24060wq
    public /* synthetic */ boolean shouldCollectMetrics(int i, EnumC10440Pr enumC10440Pr) {
        return AbstractC10450Ps.A00(enumC10440Pr, this, i);
    }
}
